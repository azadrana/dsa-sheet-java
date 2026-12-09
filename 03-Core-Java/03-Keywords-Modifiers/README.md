# 03 - Keywords & Access Modifiers

> `static`, `final`, `this`, `super` and the four access levels decide **who owns** a member
> and **who can see** it. Small topic, very frequently asked.

## 1. Access modifiers

| Modifier | Same class | Same package | Subclass (other package) | Everywhere |
|----------|-----------|--------------|--------------------------|------------|
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(default / package-private)* | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

- A top-level class can only be `public` or default.
- Good practice: fields `private`, methods as restrictive as possible.

## 2. `static`

Belongs to the **class**, so there is one copy shared by every object.

| Use | Meaning |
|-----|---------|
| static variable | shared counter / constant (`static int count`) |
| static method | call without an object (`Math.max`); cannot use `this` or instance fields |
| static block | runs **once** when the class is loaded (setup code) |
| static nested class | a nested class that doesn't need an outer object |

**Order of initialization** (see the demo output):
1. Parent static block → 2. Child static block *(once, at class load)*
3. Parent instance block → 4. Parent constructor → 5. Child instance block → 6. Child constructor *(every `new`)*

## 3. `final`

| On | Effect |
|----|--------|
| variable | assign **once** (constant). For objects, the **reference** is fixed, not the object's contents |
| method | can't be **overridden** |
| class | can't be **extended** (`String`, `Integer`, `LocalDate`) |
| parameter | can't be reassigned inside the method |

`final`, `finally` and `finalize` are different:
- `final`: keyword described above.
- `finally`: block that always runs after try/catch.
- `finalize()`: old GC callback, **deprecated** since Java 9. Don't use it.

## 4. `this` and `super`

| | `this` | `super` |
|---|--------|---------|
| Refers to | current object | parent part of the current object |
| Field access | `this.name = name` | `super.name` |
| Method call | `this.method()` | `super.method()` (call the parent's version) |
| Constructor call | `this(...)` (same class) | `super(...)` (parent), **first line only** |

You can't have both `this(...)` and `super(...)` in one constructor, because each must be the first line.

## 5. Other keywords worth knowing

| Keyword | Meaning |
|---------|---------|
| `instanceof` | type check; `if (o instanceof Dog d)` binds a variable (Java 16+) |
| `transient` | skip this field during serialization |
| `volatile` | reads/writes go to main memory; visibility between threads (see Advanced Java) |
| `synchronized` | only one thread at a time runs this block/method |
| `native` | method implemented in C/C++ (JNI) |
| `strictfp` | strict floating-point (no effect since Java 17) |
| `record`, `sealed`, `var`, `yield` | modern Java features (see Advanced Java) |

Code: [StaticFinalDemo.java](StaticFinalDemo.java) has a static counter, initialization order, final class/method/field, a utility class and final references.

## 6. Interview questions

1. **Can a static method use instance variables?** Not directly, because there is no `this`. It needs an object reference.
2. **Can we override static methods?** No. A child static method with the same signature **hides** the parent's; the reference type decides which runs.
3. **Why is `main` static?** So the JVM can call it without creating an object.
4. **What is a static block for?** One-time class setup such as loading config or initialising static maps. It runs when the class loads.
5. **`final` list: can I add elements?** Yes. Only the reference is final. Use `List.of` or `Collections.unmodifiableList` for immutability.
6. **Why is String final?** Security (class names, URLs, passwords as keys), the string pool (sharing is only safe if immutable), thread-safety and hashCode caching.
7. **protected vs default?** Protected adds access for subclasses in **other** packages.
8. **Can a class be both abstract and final?** No. Abstract needs subclasses, final forbids them.

## 7. Quick revision

- private < default < protected < public.
- static = class-level, one copy, static block runs once at class load.
- final variable / method / class = no reassign / no override / no extend.
- Init order: static (parent → child) once, then per object: parent instance block + constructor, child instance block + constructor.
- `this(...)`/`super(...)` must be the first line.
