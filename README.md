# Java Backend Interview Prep

Everything needed for a Java backend interview in one place, written in simple language
for learning and quick revision.

| # | Section | What's inside | Status |
|---|---------|---------------|--------|
| 01 | [DSA Sheet](01-DSA-Sheet/) | 375 interview questions solved in Java, topic-wise | Done |
| 02 | [DSA Fundamentals](02-DSA-Fundamentals/) | Complexity, searching & sorting algorithms, data structures from scratch, patterns | Done |
| 03 | [Core Java](03-Core-Java/) | OOP, strings, collections, exceptions, interview Q&A | Done |
| 04 | [Advanced Java](04-Advanced-Java/) | Multithreading, Java 8-21, JVM & GC, design patterns | Done |
| 05 | [Spring Boot](05-Spring-Boot/) | Basics to advanced, plus a runnable sample REST API | Done |
| 06 | [Hibernate & JPA](06-Hibernate-JPA/) | ORM, mappings, relationships, N+1, caching, transactions | Done |
| 07 | [SQL](07-SQL/) | Basics to advanced, window functions, query practice | Done |
| 08 | [Microservices](08-Microservices/) | Patterns, communication, resilience, Spring Cloud | Done |
| 09 | [System Design Basics](09-System-Design-Basics/) | HLD building blocks and LLD | Done |
| 10 | [System Design Problems](10-System-Design-Problems/) | Real-world designs with full solutions | Done |

## Running the code

```bash
bash run-all.sh                 # compile and run every standalone Java program
bash run-all.sh 01-DSA-Sheet    # one section
python 07-SQL/run_sql.py        # verify every SQL lesson's stored output
cd 05-Spring-Boot/student-api && ./mvnw verify   # any Maven project
```

GitHub Actions runs the same checks, the SQL check, and builds the Maven projects, on every push and pull request.
