# 01 - Spring Core: IoC, Dependency Injection, Beans

> Spring's core idea: **you don't create your objects, the container does**, and it hands
> each object the dependencies it needs. Everything else in Spring builds on this.

## 1. The problem Spring solves

```java
// Without Spring: the class builds its own dependencies → tightly coupled, hard to test
class OrderService {
    private final PaymentService payment = new RazorpayPaymentService();   // stuck with Razorpay
}

// With Spring: the dependency is given from outside (injected)
@Service
class OrderService {
    private final PaymentService payment;               // any implementation
    OrderService(PaymentService payment) { this.payment = payment; }   // Spring passes it in
}
```

## 2. IoC and DI

- **Inversion of Control (IoC)**: control of object creation and wiring moves from your code to the
  **Spring container** (the `ApplicationContext`).
- **Dependency Injection (DI)**: the way IoC is done here. The container *injects* dependencies through a constructor, setter or field.
- **Bean**: any object created and managed by the Spring container.

## 3. Types of injection

| Type | Code | Verdict |
|------|------|---------|
| **Constructor** | `OrderService(PaymentService p) { this.p = p; }` | ✅ **recommended**: fields can be `final`, dependencies are explicit, easy to unit test, fails fast if missing. `@Autowired` is optional with one constructor |
| Setter | `@Autowired void setPayment(PaymentService p)` | for **optional** dependencies |
| Field | `@Autowired private PaymentService p;` | ❌ avoid: hidden dependencies, can't be final, needs reflection in tests |

## 4. Declaring beans

| Way | Example |
|-----|---------|
| **Stereotype annotations** + component scanning | `@Component`, `@Service` (business logic), `@Repository` (data access, also translates DB exceptions), `@Controller` / `@RestController` (web) |
| **`@Bean` methods** in a `@Configuration` class | for third-party classes you can't annotate: `@Bean RestTemplate restTemplate() { return new RestTemplate(); }` |

`@SpringBootApplication` scans its own package and every **sub-package**. Classes outside it aren't found.

## 5. When there are multiple implementations

```java
@Service @Primary class RazorpayPayment implements PaymentService { }   // the default choice
@Service("stripe") class StripePayment implements PaymentService { }

OrderService(@Qualifier("stripe") PaymentService payment)               // pick a specific one
OrderService(List<PaymentService> all)                                   // inject ALL implementations
OrderService(Map<String, PaymentService> byName)                         // bean name → bean (strategy pattern!)
```
No `@Primary` or `@Qualifier` with 2 candidates → `NoUniqueBeanDefinitionException`.
No candidate at all → `NoSuchBeanDefinitionException`.

## 6. Bean scopes

| Scope | Instances | Use |
|-------|-----------|-----|
| **singleton** (default) | one per container | stateless services, repositories |
| prototype | a new one every time it's requested | stateful helper objects |
| request | one per HTTP request | request-scoped data (web) |
| session | one per HTTP session | user session data (web) |
| application | one per ServletContext | |

**Singleton beans must be stateless** (no per-user fields), because one instance serves all threads.
Injecting a prototype into a singleton gives you **one** prototype instance forever. Use
`ObjectProvider<T>` / `@Lookup` to get a fresh one each time.

## 7. Bean lifecycle

```
Instantiate → Inject dependencies → Aware callbacks (BeanNameAware...) →
BeanPostProcessor.before → @PostConstruct / afterPropertiesSet() / init-method →
BeanPostProcessor.after (proxies for @Transactional etc. are created here) →
  ... bean in use ...
→ @PreDestroy / destroy() on shutdown
```
- `@PostConstruct`: run setup after injection (warm caches, validate config).
- `@PreDestroy`: clean up (close connections). Not called for prototype beans.

## 8. BeanFactory vs ApplicationContext

| | BeanFactory | ApplicationContext |
|---|-------------|--------------------|
| What | basic container | full-featured container (extends BeanFactory) |
| Bean creation | lazy | **eager** for singletons (errors found at startup) |
| Extras | — | events, i18n messages, AOP integration, environment/profiles |
| Use | rarely | **always** (Spring Boot creates one for you) |

## 9. Circular dependencies

A needs B and B needs A. With constructor injection Spring fails at startup (Spring Boot 2.6+ forbids cycles
by default). Fix the **design**: extract the shared logic into a third bean, or use events. `@Lazy` is a last resort.

## 10. Interview questions

1. **What is IoC / DI?** The container creates objects and supplies their dependencies, instead of the classes doing it themselves.
2. **Which injection type is best and why?** Constructor: immutable, explicit, testable, fail-fast.
3. **`@Component` vs `@Service` vs `@Repository` vs `@Controller`?** All create beans. The specialised ones document the layer, and `@Repository` also translates persistence exceptions into Spring's `DataAccessException`.
4. **`@Bean` vs `@Component`?** A method in a `@Configuration` class (good for third-party classes) vs class-level annotation picked up by scanning.
5. **Default bean scope? Are singleton beans thread-safe?** Singleton. Not automatically, so keep them stateless.
6. **How do you resolve multiple beans of the same type?** `@Primary`, `@Qualifier`, or inject a List/Map.
7. **What is the bean lifecycle?** Instantiate → inject → post-processors → `@PostConstruct` → use → `@PreDestroy`.
8. **ApplicationContext vs BeanFactory?** Eager, feature-rich container vs basic lazy container.
9. **What happens with circular dependencies?** Startup failure with constructor injection. Redesign to fix it.
10. **What does `@Autowired` do on a single constructor?** Nothing extra. It has been optional since Spring 4.3.

## 11. Quick revision

- IoC container (ApplicationContext) creates beans and injects dependencies.
- Constructor injection + final fields. Avoid field injection.
- Stereotypes + component scan, or `@Bean` in `@Configuration`.
- `@Primary` / `@Qualifier` for multiple implementations.
- Singleton by default: keep beans stateless. Lifecycle: `@PostConstruct` / `@PreDestroy`.
