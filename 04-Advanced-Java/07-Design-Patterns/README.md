# 07 - Design Patterns

> Design patterns are **proven solutions to common design problems**, named so developers
> can say "use a Strategy here" instead of explaining the whole idea. Spring itself is built
> on them (Singleton beans, Factory, Proxy for `@Transactional`, Template for `JdbcTemplate`).

## 1. The three groups (Gang of Four)

| Group | Question it answers | Patterns here |
|-------|--------------------|---------------|
| **Creational** | How do I create objects? | Singleton, Factory Method, Abstract Factory, Builder, Prototype |
| **Structural** | How do I combine classes/objects? | Adapter, Decorator, Proxy, Facade, Composite |
| **Behavioral** | How do objects communicate? | Strategy, Observer, Template Method, Chain of Responsibility, Command, State |

## 2. Cheat sheet

| Pattern | One line | Real-world example | In Java / Spring |
|---------|----------|--------------------|------------------|
| **Singleton** | only one instance | config, logger, connection pool | Spring beans (default scope), `Runtime.getRuntime()` |
| **Factory Method** | a method decides which class to instantiate | notification by channel | `Calendar.getInstance()`, `BeanFactory` |
| Abstract Factory | create families of related objects | light/dark UI kits | `DocumentBuilderFactory` |
| **Builder** | step-by-step construction, many optional fields | pizza, HTTP request | `StringBuilder`, `HttpRequest.newBuilder()`, Lombok `@Builder` |
| Prototype | clone an existing object | document templates | `clone()`, copy constructors |
| **Adapter** | convert one interface to another | power plug adapter, legacy API | `Arrays.asList`, `InputStreamReader`, Spring `HandlerAdapter` |
| **Decorator** | add behaviour by wrapping | coffee + milk + caramel | `BufferedReader(new FileReader())`, `Collections.unmodifiableList` |
| **Proxy** | a stand-in that controls access | cache, lazy loading, security | **Spring AOP**: `@Transactional`, `@Cacheable`; Hibernate lazy proxies |
| **Facade** | one simple entry point to a complex subsystem | "place order" calls inventory + payment + shipping | service layer, `JdbcTemplate` |
| Composite | treat single items and groups alike | files and folders | UI component trees |
| **Strategy** | swap algorithms at runtime | discount types, payment methods | `Comparator`, Spring `Resource` loaders |
| **Observer** | notify subscribers on change | stock price alerts, YouTube subscribe | Spring `ApplicationEvent` + `@EventListener`, Kafka consumers |
| **Template Method** | fixed algorithm skeleton, steps overridden | data export pipeline | `JdbcTemplate`, `AbstractList`, `HttpServlet.service()` |
| Chain of Responsibility | pass the request along handlers | support escalation | **Servlet filters**, Spring Security filter chain |
| Command | request as an object | undo/redo, task queues | `Runnable`, job queues |
| State | behaviour depends on internal state | order lifecycle | state machines (Spring Statemachine) |

## 3. Singleton: the most asked pattern

| Way | Lazy? | Thread-safe? | Notes |
|-----|-------|--------------|-------|
| Eager static field | No | Yes | simplest |
| `synchronized getInstance()` | Yes | Yes | slow: locks every call |
| **Double-checked locking** | Yes | Yes (needs `volatile`) | classic interview answer |
| **Bill Pugh holder class** | Yes | Yes | clean, no locks |
| **Enum** | No | Yes | also safe from reflection and serialization |

**Why `volatile` in double-checked locking?** Without it, another thread may see a non-null reference to a
**partially constructed** object, because instructions can be reordered.

**Breaking a singleton:** reflection (call the private constructor; guard by throwing if the instance exists),
serialization (add `readResolve()`), cloning (override `clone()` to throw). Enum handles all three.

## 4. Decorator vs Proxy vs Adapter

All three wrap an object, but for different reasons:
- **Adapter** changes the **interface** (makes it fit).
- **Decorator** keeps the interface and **adds features** (stackable).
- **Proxy** keeps the interface and **controls access** (caching, lazy loading, security, transactions).

## 5. Code

| File | Patterns |
|------|----------|
| [CreationalPatterns.java](CreationalPatterns.java) | 4 singleton styles, factory method, abstract factory, builder, prototype |
| [StructuralPatterns.java](StructuralPatterns.java) | adapter, decorator, caching proxy, facade, composite |
| [BehavioralPatterns.java](BehavioralPatterns.java) | strategy (with lambdas), observer, template method, chain of responsibility, command (undo), state |

Low-level design problems that combine these patterns (parking lot, LRU cache, elevator …) are in
[09-System-Design-Basics](../../09-System-Design-Basics/).

## 6. Interview questions

1. **Write a thread-safe singleton.** Double-checked locking with `volatile`, or the holder class, or an enum.
2. **Factory vs Abstract Factory?** One product chosen by input vs a family of related products that belong together.
3. **When do you use Builder?** Many optional parameters, immutable objects, readable construction (avoids "telescoping constructors").
4. **Strategy vs State?** Strategy: the client picks an algorithm. State: the object switches behaviour itself as its state changes.
5. **Which patterns does Spring use?** Singleton (beans), Factory (BeanFactory), Proxy (AOP, transactions), Template (JdbcTemplate, RestTemplate), Observer (events), Front Controller (DispatcherServlet), Dependency Injection.
6. **Decorator vs inheritance?** Decorators combine features at runtime without a class explosion (`MilkCaramelCoffee`, `MilkCoffee` …).
7. **Where is Chain of Responsibility used?** Servlet filters and the Spring Security filter chain, where each filter handles the request or passes it on.
8. **Observer in distributed systems?** Pub/sub messaging: Kafka, RabbitMQ, event-driven microservices.

## 7. Quick revision

- Creational: Singleton (volatile DCL / holder / enum), Factory, Builder.
- Structural: Adapter (convert), Decorator (add), Proxy (control), Facade (simplify).
- Behavioral: Strategy (swap algorithm), Observer (notify), Template (skeleton), Chain (pass along).
- Spring = Singleton + Factory + Proxy + Template + Observer.
