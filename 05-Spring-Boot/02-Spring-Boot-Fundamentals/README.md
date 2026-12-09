# 02 - Spring Boot Fundamentals

> Spring Boot = Spring + **sensible defaults**. It removes the setup work (XML, server
> installation, dependency version clashes) so you can start a production-ready app in minutes.

## 1. Spring vs Spring Boot

| | Spring Framework | Spring Boot |
|---|------------------|-------------|
| Configuration | you configure everything (XML / Java config) | **auto-configuration** based on the classpath |
| Server | deploy a WAR to an external Tomcat | **embedded** Tomcat/Jetty/Undertow, run with `java -jar` |
| Dependencies | pick compatible versions yourself | **starters** with tested versions |
| Production features | add them yourself | **Actuator**: health, metrics, info |
| Goal | flexibility | convention over configuration, quick start |

## 2. Key features

### Starters
One dependency pulls in everything for a feature, with compatible versions:

| Starter | Brings |
|---------|--------|
| `spring-boot-starter-web` | Spring MVC, embedded Tomcat, Jackson |
| `spring-boot-starter-data-jpa` | Spring Data JPA, Hibernate, HikariCP |
| `spring-boot-starter-validation` | Hibernate Validator (Jakarta Bean Validation) |
| `spring-boot-starter-security` | Spring Security |
| `spring-boot-starter-test` | JUnit 5, Mockito, AssertJ, MockMvc |
| `spring-boot-starter-actuator` | health, metrics, monitoring endpoints |

### Auto-configuration
At startup Boot checks the classpath and your properties and creates beans for you, using
`@Conditional` annotations:
- H2 on the classpath, no DataSource defined → creates an in-memory DataSource.
- `spring-webmvc` on the classpath → configures DispatcherServlet + Tomcat.
- Your own bean always **wins** (`@ConditionalOnMissingBean`).

See what was configured: run with `--debug` (condition evaluation report).
Exclude something: `@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)`.

### `@SpringBootApplication`
```
@SpringBootApplication = @SpringBootConfiguration   (a @Configuration class)
                       + @EnableAutoConfiguration   (turn on auto-config)
                       + @ComponentScan             (scan this package + sub-packages)
```

### What happens on `SpringApplication.run()`
1. Create the `ApplicationContext`.
2. Load properties (application.yml, env vars, command-line args).
3. Scan components and apply auto-configuration.
4. Create singleton beans and inject dependencies.
5. Start the embedded web server.
6. Run `CommandLineRunner` / `ApplicationRunner` beans.

## 3. Configuration

`application.properties` or `application.yml` in `src/main/resources`:
```yaml
server:
  port: 8081
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/shop
    username: ${DB_USER}          # read from an environment variable
    password: ${DB_PASSWORD}
app:
  max-upload-mb: 10
```

**Reading values**
```java
@Value("${app.max-upload-mb:5}") int maxUpload;           // single value, :5 = default

@ConfigurationProperties(prefix = "app")                  // type-safe group of settings (preferred)
public record AppProperties(int maxUploadMb) { }
// enable with @ConfigurationPropertiesScan or @EnableConfigurationProperties(AppProperties.class)
```

**Priority (highest first):** command-line args → OS environment variables → `application-{profile}.yml`
→ `application.yml` → defaults. So you can override any property in production without rebuilding.

### Profiles
Different settings per environment:
```
application.yml            common settings
application-dev.yml        H2, debug logging
application-prod.yml       MySQL, minimal logging
```
Activate: `spring.profiles.active=prod` or `java -jar app.jar --spring.profiles.active=prod`.
Beans can be profile-specific: `@Profile("dev")`.

## 4. Project structure (package by layer)

```
com.company.app
├── Application.java          (@SpringBootApplication, at the ROOT package)
├── controller/               REST endpoints
├── service/                  business logic (+ impl)
├── repository/               data access
├── entity/  (or model/)      JPA entities
├── dto/                      request/response objects
├── exception/                custom exceptions + global handler
└── config/                   @Configuration classes, security, beans
```
Large apps often use **package by feature** instead (`student/`, `course/`, each with its own controller,
service and repository).

## 5. Embedded server and packaging

- `spring-boot-maven-plugin` builds an executable **fat jar** (your code + all dependencies + Tomcat).
- Run it with `java -jar app.jar`. That's ideal for Docker and cloud deployments.
- To switch servers, exclude Tomcat and add `spring-boot-starter-jetty` / `undertow`.
- Change the port with `server.port`; `server.port=0` gives a random port.

## 6. DevTools and logging

- `spring-boot-devtools`: automatic restart on code change, LiveReload (development only).
- Logging: SLF4J + Logback by default. `logging.level.com.company=DEBUG`, `logging.file.name=app.log`.

The runnable example of all of this is [student-api](../student-api/).

## 7. Interview questions

1. **Spring vs Spring Boot?** Boot adds auto-configuration, starters, an embedded server and Actuator on top of Spring.
2. **What does `@SpringBootApplication` contain?** `@SpringBootConfiguration` + `@EnableAutoConfiguration` + `@ComponentScan`.
3. **How does auto-configuration work?** Configuration classes listed in `META-INF/spring/...AutoConfiguration.imports` are applied conditionally (`@ConditionalOnClass`, `@ConditionalOnMissingBean`, `@ConditionalOnProperty`).
4. **How do you disable one auto-configuration?** `exclude = XyzAutoConfiguration.class` or `spring.autoconfigure.exclude`.
5. **What is a starter?** A curated dependency bundle for a feature, with compatible versions.
6. **`@Value` vs `@ConfigurationProperties`?** Single values vs type-safe, validated groups of related properties.
7. **What are profiles?** Environment-specific configuration and beans (dev/test/prod).
8. **Can you change the embedded server?** Yes: exclude Tomcat, add the Jetty/Undertow starter.
9. **What is the property priority order?** Command line > environment variables > profile files > application.yml.
10. **What do CommandLineRunner / ApplicationRunner do?** Run code once after the application starts (seeding data, checks).

## 8. Quick revision

- Boot = auto-config + starters + embedded server + Actuator.
- `@SpringBootApplication` = configuration + auto-config + component scan (root package!).
- application.yml + profiles; `@ConfigurationProperties` for groups; env vars override files.
- Fat jar → `java -jar`.
