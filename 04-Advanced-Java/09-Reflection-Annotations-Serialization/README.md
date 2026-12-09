# 09 - Reflection, Annotations & Serialization

> These three features are **how frameworks work**. Spring scans your `@Component`s,
> Hibernate reads your `@Column`s and Jackson turns objects into JSON, all using reflection
> and annotations.

## 1. Annotations

Metadata attached to code: `@Override`, `@Deprecated`, `@FunctionalInterface`, `@Autowired`, `@Entity`.

```java
@Retention(RetentionPolicy.RUNTIME)   // when the annotation is available
@Target(ElementType.FIELD)            // where it can be placed
@interface Min { int value(); String message() default "too small"; }
```

| Retention | Available | Example |
|-----------|-----------|---------|
| `SOURCE` | only in source code, discarded by the compiler | `@Override`, Lombok |
| `CLASS` (default) | in `.class` files, not at runtime | bytecode tools |
| `RUNTIME` | readable via reflection at runtime | `@Autowired`, `@Entity`, `@Test` |

`@Target`: TYPE, FIELD, METHOD, PARAMETER, CONSTRUCTOR …  `@Inherited`, `@Repeatable`, `@Documented` are meta-annotations.

## 2. Reflection

Inspect and use classes **at runtime** without knowing them at compile time.

```java
Class<?> c = obj.getClass();               // or Foo.class, Class.forName("com.x.Foo")
c.getDeclaredFields(); c.getDeclaredMethods(); c.getDeclaredConstructors();
field.setAccessible(true); field.get(obj); method.invoke(obj, args);
constructor.newInstance(args);
field.getAnnotation(Min.class);
```

**Used by:** Spring (DI, component scanning), Hibernate (entity mapping), JUnit (finding `@Test`), Jackson (JSON),
IDEs, debuggers.
**Downsides:** slower, breaks encapsulation (`setAccessible`), no compile-time checks, and restricted by the module system.

**Dynamic proxies** (`java.lang.reflect.Proxy`) create an object at runtime that implements interfaces and
routes every call through an `InvocationHandler`. **Spring AOP** uses this (or CGLIB subclassing for classes)
to add transactions, caching and security around your methods.

Code: [ReflectionAnnotationsDemo.java](ReflectionAnnotationsDemo.java) builds a mini `@NotBlank`/`@Min` validator, `@RunOnStartup` method discovery, private access and a logging dynamic proxy.

## 3. Serialization

Object ↔ bytes, to store in a file, cache or send over the network.

| Concept | Meaning |
|---------|---------|
| `Serializable` | marker interface; required, or you get `NotSerializableException` |
| `ObjectOutputStream.writeObject` / `ObjectInputStream.readObject` | serialize / deserialize |
| `transient` | field skipped (passwords, caches); restored as the default value (null/0) |
| `static` fields | not serialized (they belong to the class) |
| `serialVersionUID` | version number; a mismatch throws `InvalidClassException`. Always declare it |
| `Externalizable` | full manual control (`writeExternal` / `readExternal`) |
| `readResolve()` | return the existing instance, which keeps singletons single |

Deserialization **doesn't call your constructor** (it calls the no-arg constructor of the first non-serializable parent).
**Security:** deserializing untrusted data can run malicious code paths. Modern apps prefer **JSON
(Jackson)** or Protobuf over Java serialization.

Code: [SerializationDemo.java](SerializationDemo.java)

## 4. Interview questions

1. **What is reflection, and where is it used?** Inspecting and modifying classes, fields and methods at runtime. Spring DI, Hibernate, JUnit, Jackson.
2. **Disadvantages of reflection?** Performance, security/encapsulation, no compile-time safety.
3. **How do you create a custom annotation?** `@interface` with `@Retention(RUNTIME)` and `@Target`, then read it with reflection.
4. **What does `@Retention(RUNTIME)` mean?** The annotation stays in bytecode and is readable via reflection at runtime.
5. **What is `serialVersionUID`?** A version id. If the class changes incompatibly and the ids differ, deserialization fails, so declare it explicitly.
6. **`transient` vs `static` in serialization?** Neither is serialized. transient is per-object and skipped on purpose; static belongs to the class.
7. **Is the constructor called during deserialization?** No (except the no-arg constructor of the first non-serializable superclass).
8. **How does Spring create proxies?** JDK dynamic proxies for interfaces, CGLIB subclass proxies for classes (the default in Spring Boot).

## 5. Quick revision

- Annotation = metadata; RUNTIME retention + reflection = framework magic.
- Reflection: `getDeclaredFields/Methods`, `setAccessible`, `invoke`, `newInstance`; slow and unsafe if overused.
- Dynamic proxy = runtime wrapper (Spring AOP).
- Serialization: Serializable, transient skipped, static skipped, serialVersionUID, prefer JSON.
