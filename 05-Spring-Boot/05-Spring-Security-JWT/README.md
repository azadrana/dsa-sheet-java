# 05 - Spring Security & JWT

> Security answers two questions: **who are you?** (authentication) and **what may you do?**
> (authorization). Most Spring Boot APIs use **stateless JWT** authentication.

## 1. Authentication vs authorization

| | Authentication | Authorization |
|---|----------------|---------------|
| Question | who are you? | are you allowed? |
| Example | login with email + password | only ADMIN can delete users |
| Failure | **401** Unauthorized | **403** Forbidden |

## 2. How Spring Security works: the filter chain

```
Request → DelegatingFilterProxy → FilterChainProxy (SecurityFilterChain)
    → CorsFilter → CsrfFilter → (your JwtAuthFilter) → UsernamePasswordAuthenticationFilter
    → ExceptionTranslationFilter → AuthorizationFilter → DispatcherServlet → Controller
```
- **AuthenticationManager / AuthenticationProvider**: checks credentials (`DaoAuthenticationProvider` uses
  `UserDetailsService` + `PasswordEncoder`).
- **SecurityContextHolder**: holds the current user's `Authentication` (ThreadLocal) for the request.
- **UserDetailsService**: loads the user from your DB by username.
- **PasswordEncoder**: **BCrypt**. Never store plain text passwords.

Adding `spring-boot-starter-security` alone secures **every** endpoint (form login, generated password in the logs).

## 3. Session-based vs token-based (JWT)

| | Session (stateful) | JWT (stateless) |
|---|--------------------|-----------------|
| Server stores | session in memory/Redis | nothing (the token carries the claims) |
| Client sends | `JSESSIONID` cookie | `Authorization: Bearer <token>` |
| Scaling | needs sticky sessions or a shared session store | any server can verify the token |
| Logout / revoke | delete the session | hard: short expiry + refresh tokens + denylist |
| Good for | server-rendered web apps | REST APIs, mobile, microservices |

## 4. JWT (JSON Web Token)

```
xxxxx.yyyyy.zzzzz
header.payload.signature
```
- **Header**: algorithm (`HS256`, `RS256`), type.
- **Payload (claims)**: `sub` (user), `roles`, `iat` (issued at), `exp` (expiry). Base64 **encoded, not encrypted**,
  so anyone can read it. Never put secrets inside.
- **Signature**: `HMAC(header + payload, secret)`. If anyone changes the payload, the signature no longer matches.

### Flow
```
1. POST /auth/login {email, password}
2. Server verifies credentials → creates a JWT signed with its secret (expires in ~15 min) (+ a refresh token)
3. Client stores the token and sends  Authorization: Bearer <jwt>  on every request
4. JwtAuthFilter: validate signature + expiry → load the user → put it in the SecurityContext
5. Authorization rules check roles → controller runs
6. Access token expired → POST /auth/refresh with the refresh token → new access token
```

## 5. Configuration (Spring Security 6 / Boot 3 style)

```java
@Configuration
@EnableMethodSecurity                       // enables @PreAuthorize
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http, JwtAuthFilter jwtFilter) throws Exception {
        return http
            .csrf(csrf -> csrf.disable())                         // stateless API with tokens, no cookies
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**", "/actuator/health").permitAll()
                .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
```

**JWT filter (outline)**
```java
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) {
        String header = req.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            String username = jwtService.extractUsername(token);               // parse + verify signature
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails user = userDetailsService.loadUserByUsername(username);
                if (jwtService.isValid(token, user)) {                           // not expired, same user
                    var auth = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        }
        chain.doFilter(req, res);
    }
}
```
(Libraries: `io.jsonwebtoken:jjwt`, or Spring's `spring-boot-starter-oauth2-resource-server` with `NimbusJwtDecoder`.)

**Method-level security**
```java
@PreAuthorize("hasRole('ADMIN')")
@PreAuthorize("#userId == authentication.principal.id")   // users can only access their own data
```

## 6. Other security topics

| Topic | Key point |
|-------|-----------|
| **CSRF** | an attack that abuses browser cookies. Keep protection on for cookie/session apps; disable for stateless token APIs |
| **CORS** | browser rule for cross-origin calls. Configure allowed origins (`http.cors(...)` + a `CorsConfigurationSource` bean) |
| **OAuth2 / OpenID Connect** | "Login with Google"; delegated authorization; an authorization server (Keycloak, Okta, Auth0) issues tokens; your API is a **resource server** |
| Roles vs authorities | `hasRole('ADMIN')` checks the authority `ROLE_ADMIN` |
| Secrets | JWT secret / DB passwords come from env vars or a vault, never from git |
| HTTPS | always in production, because tokens in headers can be stolen over HTTP |
| Rate limiting | protect login from brute force (Bucket4j, API gateway) |

## 7. Interview questions

1. **Authentication vs authorization?** Who you are (401) vs what you can do (403).
2. **How does Spring Security work internally?** A chain of servlet filters; AuthenticationManager/Provider verifies credentials; SecurityContextHolder stores the user for the request.
3. **What is a JWT and what are its parts?** A signed token: header, payload (claims), signature. Encoded, not encrypted.
4. **Why is JWT stateless, and what are the downsides?** The server stores nothing. Revoking tokens is hard, so use short expiry + refresh tokens.
5. **Where do you validate the JWT in Spring?** A custom `OncePerRequestFilter` before `UsernamePasswordAuthenticationFilter`, or the OAuth2 resource server support.
6. **Why BCrypt?** It is slow on purpose, salted and adaptive, which resists brute force and rainbow tables.
7. **Why disable CSRF for JWT APIs?** CSRF exploits cookies that browsers send automatically. Bearer tokens in headers aren't sent automatically.
8. **What is CORS?** The browser's same-origin policy. The server must allow other origins explicitly.
9. **What is OAuth2?** A delegated authorization framework: the client gets an access token from an authorization server to call a resource server.
10. **`@PreAuthorize` vs URL rules?** Method-level, fine-grained (SpEL) vs path-based rules in the filter chain.

## 8. Quick revision

- Filter chain → AuthenticationManager → UserDetailsService + BCrypt → SecurityContext.
- JWT = header.payload.signature; stateless; short-lived access + refresh token.
- `SecurityFilterChain` bean: csrf off (stateless), STATELESS sessions, `requestMatchers`, JWT filter.
- 401 vs 403; CORS config; OAuth2 resource server; secrets from env vars.
