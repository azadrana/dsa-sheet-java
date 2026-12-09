# 06 - Exception Handling

> An exception is an event that breaks the normal flow (file missing, null value, bad input).
> Handling it properly keeps the program running and gives clear error messages.

## 1. Hierarchy

```
                     Throwable
                    /         \
               Error           Exception
       (don't catch:           /        \
   OutOfMemoryError,   (checked)      RuntimeException  (unchecked)
   StackOverflowError) IOException,    NullPointerException
                       SQLException,   ArithmeticException
                       FileNotFound…   ArrayIndexOutOfBounds…
                                       IllegalArgumentException
                                       ClassCastException
                                       NumberFormatException
```

| | Checked | Unchecked |
|---|---------|-----------|
| Extends | `Exception` (not Runtime) | `RuntimeException` |
| Checked by | **compiler**: you must catch or declare with `throws` | not enforced |
| Meaning | expected, recoverable problems from outside (file, network, DB) | programming bugs / bad input |
| Examples | `IOException`, `SQLException` | `NullPointerException`, `IllegalArgumentException` |

`Error` = serious JVM problems. Don't catch them.

## 2. Keywords

| Keyword | Purpose |
|---------|---------|
| `try` | code that might fail |
| `catch` | handle a specific exception (most specific first; multi-catch `A \| B`) |
| `finally` | **always runs** (cleanup), even after `return`. Skipped only by `System.exit()` or a JVM crash |
| `throw` | actually throw an exception object: `throw new IllegalArgumentException("...")` |
| `throws` | declare in the method signature: `void read() throws IOException` |

## 3. try-with-resources (Java 7+)

```java
try (BufferedReader reader = new BufferedReader(new FileReader("a.txt"))) {
    return reader.readLine();
}   // reader.close() called automatically, even on exceptions
```
Works with anything that implements `AutoCloseable`. Resources close in **reverse order** of opening.
Exceptions thrown by `close()` are added as **suppressed** exceptions (`e.getSuppressed()`).

## 4. Custom exceptions

```java
class InsufficientBalanceException extends Exception {          // checked
    InsufficientBalanceException(String msg) { super(msg); }
}
class InvalidAmountException extends RuntimeException { ... }   // unchecked
```
In Spring Boot apps, custom **unchecked** exceptions (`ResourceNotFoundException`) + a global
`@ControllerAdvice` handler is the standard pattern (see [05-Spring-Boot](../../05-Spring-Boot/)).

## 5. Best practices

- Catch **specific** exceptions, not `Exception` or `Throwable`.
- **Never swallow** exceptions (`catch (Exception e) {}`). At least log them.
- Wrap low-level exceptions with context and keep the cause: `throw new ServiceException("Order failed", e);`
- Use try-with-resources for files, streams and DB connections.
- Validate input early and throw `IllegalArgumentException` with a clear message.
- Don't use exceptions for normal control flow (they are slow to create because of the stack trace).

Code: [ExceptionsDemo.java](ExceptionsDemo.java) has try/catch/finally, multi-catch, custom checked/unchecked exceptions, try-with-resources order, finally vs return, chaining and common runtime exceptions.

## 6. Interview questions

1. **Checked vs unchecked?** Checked must be handled or declared (compile time); unchecked extends RuntimeException and isn't enforced.
2. **`throw` vs `throws`?** `throw` throws an object inside a method; `throws` declares possible exceptions in the signature.
3. **Does `finally` run if `try` has a `return`?** Yes, before the method actually returns. Not after `System.exit()`.
4. **If both try and finally return a value, which wins?** finally's. Never return from finally, because it also swallows exceptions.
5. **`final` vs `finally` vs `finalize`?** Keyword vs always-run block vs deprecated GC method.
6. **Can we have try without catch?** Yes: try-finally, or try-with-resources.
7. **What is exception propagation?** An uncaught exception moves up the call stack until some method catches it; if none does, the thread dies with a stack trace.
8. **Rules for exceptions when overriding?** The child method can't throw new or broader **checked** exceptions; it can throw fewer, narrower or unchecked ones.
9. **What is `ConcurrentModificationException`?** Modifying a collection while iterating it with for-each. Use `Iterator.remove()` or `removeIf`.
10. **Why do custom exceptions usually extend RuntimeException in Spring?** Cleaner signatures, and Spring rolls back `@Transactional` methods on unchecked exceptions by default.

## 7. Quick revision

- Throwable → Error (don't catch) / Exception → checked vs RuntimeException (unchecked).
- Checked: compiler forces handling. Unchecked: bugs and validation.
- finally always runs (except `System.exit`). Don't return from finally.
- try-with-resources closes automatically, in reverse order.
- Catch specific, never swallow, wrap with context.
