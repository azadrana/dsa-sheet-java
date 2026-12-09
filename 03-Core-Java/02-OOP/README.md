# 02 - Object-Oriented Programming (OOP)

> OOP models a program as **objects** that hold data (fields) and behaviour (methods).
> The 4 pillars (encapsulation, inheritance, polymorphism, abstraction) are the
> **most asked Core Java interview topic**.

## 1. Class, object, constructor

| Term | Simple meaning | Example |
|------|----------------|---------|
| Class | blueprint | `class Student { String name; }` |
| Object | a real thing made from the blueprint | `new Student()` |
| Constructor | runs when an object is created; same name as the class, no return type | `Student(String name) {...}` |
| `this` | the current object | `this.name = name;` |
| `this(...)` | call another constructor of the same class (constructor chaining) | `this(name, 18);` |
| `super(...)` | call the parent's constructor (must be the first line) | `super(name);` |

- If you write **no** constructor, Java adds a default no-arg one. Once you write any constructor, it doesn't.
- Constructors are **not inherited** and can't be `static`, `final` or `abstract`.

Code: [ClassesAndConstructors.java](ClassesAndConstructors.java) has overloading, chaining, a copy constructor and a static counter.

## 2. The four pillars

### Encapsulation: "protect your data"
Make fields `private`, expose methods that **validate** changes.
```java
private double balance;
public void deposit(double amount) {
    if (amount <= 0) throw new IllegalArgumentException();
    balance += amount;
}
```
Benefit: rules live in one place; you can change the inside without breaking callers.

### Inheritance: "is-a, reuse"
`class Dog extends Animal`. The child gets the parent's non-private members and can add or override.
- Java allows **single class inheritance** only (no `extends A, B`), to avoid the **diamond problem**.
- Multiple inheritance of type is done with **interfaces**.
- Every class ultimately extends `Object`.

### Polymorphism: "one name, many forms"

| | Overloading (compile time) | Overriding (run time) |
|---|---------------------------|----------------------|
| Where | same class | parent and child |
| Signature | same name, **different parameters** | **same** name and parameters |
| Return type | can differ | same or a subtype (covariant) |
| Decided by | compiler (reference type and arguments) | JVM (**actual object type**) |
| `static` / `private` / `final` | can be overloaded | **cannot** be overridden |

```java
Animal a = new Dog();   // reference type Animal, object type Dog
a.sound();              // "Woof" → the object type decides (dynamic dispatch)
```

Overriding rules: same signature; you can't reduce visibility (public → private ✗); you can't throw broader
checked exceptions; always use `@Override` so the compiler checks it.

### Abstraction: "show what, hide how"
Users call `shape.area()` without knowing the formula. Achieved with **abstract classes** and **interfaces**.

Code: [OopPillars.java](OopPillars.java) has all 4 pillars, plus upcasting and downcasting with `instanceof`.

## 3. Abstract class vs interface

| | Abstract class | Interface |
|---|---------------|-----------|
| Keyword | `abstract class`, `extends` | `interface`, `implements` |
| Multiple | a class extends **one** | a class implements **many** |
| Methods | abstract + concrete | abstract + `default` + `static` + `private` (Java 9) |
| Fields | any instance fields | only `public static final` constants |
| Constructor | yes | no |
| Access modifiers | any | methods are `public` |
| Use when | related classes share **state and code** ("is-a") | unrelated classes share a **capability** ("can-do") |

**Default methods** (Java 8) let an interface add a method without breaking existing implementations.
If two interfaces provide the same default method, the class **must override** it
(and can call `A.super.method()`).

Code: [InterfacesAndAbstractClasses.java](InterfacesAndAbstractClasses.java)

## 4. Relationships: association, aggregation, composition

| Relationship | Meaning | Lifetime | Example |
|--------------|---------|----------|---------|
| Association | objects use each other | independent | Teacher ↔ Student |
| Aggregation ("has-a", weak) | whole contains parts that can live alone | parts survive | Department has Teachers |
| Composition ("has-a", strong) | parts belong only to the whole | parts die with the whole | House has Rooms |

**Favour composition over inheritance.** Inheritance couples you to the parent's internals; composition
(`Car` holds an `Engine` interface) lets you swap behaviour at runtime. This is the base of
**dependency injection** in Spring.

## 5. Common mistakes

- Calling an overridable method from a constructor: the child's version runs before the child's fields are set.
- Thinking `static` methods can be overridden. They are **hidden**, not overridden; the reference type decides.
- Overloading by return type only, which doesn't compile.
- Public fields with no validation, which breaks encapsulation.

## 6. Interview questions

1. **What are the 4 pillars?** Encapsulation, inheritance, polymorphism, abstraction (explain each with a one-line example).
2. **Why doesn't Java support multiple inheritance of classes?** The diamond problem: if B and C both override A's method and D extends both, which one does D get? Interfaces solve this by forcing D to choose.
3. **Overloading vs overriding?** See the table above. Compile-time vs run-time; different vs same parameters.
4. **Can we override a static or private method?** No. Static methods are hidden; private methods aren't visible to the child.
5. **Can a constructor be private?** Yes. That's how Singleton and utility classes (`Math`) stop others from creating objects.
6. **Abstract class vs interface, when to use which?** Shared state/code for a family of related classes → abstract class. A capability many unrelated classes can have → interface.
7. **Can an abstract class have a constructor?** Yes. It runs when a child object is created (via `super()`).
8. **What is dynamic method dispatch?** The JVM picks the overridden method at runtime based on the actual object, not the reference type.
9. **What is covariant return type?** An overriding method may return a subtype of the parent method's return type.
10. **Composition vs inheritance?** Composition = "has-a", flexible and loosely coupled. Inheritance = "is-a", tightly coupled. Prefer composition.

## 7. Quick revision

- Encapsulation = private fields + validating methods.
- Inheritance = `extends`, single class only, `super()` first.
- Polymorphism = overloading (compile time) + overriding (run time, object type decides).
- Abstraction = abstract class (state, one parent) / interface (contract, many).
- Favour composition over inheritance.
