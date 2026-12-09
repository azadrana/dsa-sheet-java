# 07 · Microservices Security

Related: [Spring Security + JWT lesson](../../05-Spring-Boot/05-Spring-Security-JWT/)

## Layers
```
Client ──HTTPS──► API Gateway ──(JWT / mTLS)──► Service A ──(JWT / mTLS)──► Service B
          authenticate once,           validate token, authorize       zero trust: verify every hop
          rate limit
```

## Authentication with OAuth 2.0 + OpenID Connect
| Role | Who |
|---|---|
| Resource owner | the user |
| Client | the web/mobile app |
| **Authorization server** | issues tokens (Keycloak, Okta, Auth0, AWS Cognito, Spring Authorization Server) |
| **Resource server** | your microservices (validate tokens) |

- **OAuth 2.0** = authorization (access tokens). **OIDC** = authentication on top (ID token: who the user is).
- Flows: **Authorization Code + PKCE** (web/mobile users), **Client Credentials** (service-to-service, no user).
- **JWT access token**: signed (RS256), short-lived (5–15 min), contains `sub`, `roles/scope`, `exp`, `iss`, `aud`. Services validate the signature with the auth server's **public key (JWKS)**, with no DB call.
- **Refresh token**: long-lived, used only with the auth server to get a new access token. Revocable.

```yaml
# Every service as an OAuth2 resource server (Spring Boot)
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://auth.example.com/realms/shop   # keys fetched from its JWKS endpoint
```
```java
@PreAuthorize("hasAuthority('SCOPE_orders:write')")
@PostMapping("/orders") ...
```

### Token propagation
The gateway validates the user's token and forwards it (or exchanges it for a narrower internal token). Service-to-service calls without a user use **client credentials**.

## Service-to-service trust
- **mTLS** (mutual TLS): both sides present certificates. A **service mesh** (Istio, Linkerd) does this automatically with sidecars.
- **Zero trust**: never trust the network; authenticate and authorize every call.
- Network policies: only the gateway is public; services live in private subnets.

## Checklist
1. HTTPS everywhere, HSTS.
2. Validate JWT signature, `exp`, `iss`, `aud`. Never accept `alg: none`.
3. Short access token lifetime; rotate refresh tokens.
4. Least privilege: scopes/roles per endpoint; separate DB users per service.
5. Secrets in Vault / Secrets Manager / K8s Secrets, never in Git or images.
6. Input validation, parameterized queries (SQL injection), output encoding (XSS).
7. Rate limiting and WAF at the edge.
8. Dependency scanning (OWASP Dependency-Check, Snyk, Dependabot), container image scanning.
9. Audit logs for sensitive actions; never log tokens, passwords or card numbers.
10. CORS restricted to known origins.

## Quick revision
- OAuth2 = authorization, OIDC = authentication. Auth code + PKCE for users, client credentials for services.
- JWT: short-lived, signed, validated locally via JWKS.
- Gateway authenticates; services still authorize (zero trust). mTLS via service mesh.
