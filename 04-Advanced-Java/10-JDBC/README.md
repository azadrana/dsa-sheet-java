# 10 - JDBC (Java Database Connectivity)

> JDBC is the low-level Java API for talking to relational databases. Spring Data JPA and
> Hibernate are built on top of it, so knowing JDBC explains what they do for you.
> (This lesson is notes only. A runnable database example is in the Spring Boot project in
> [05-Spring-Boot](../../05-Spring-Boot/), and SQL practice is in [07-SQL](../../07-SQL/).)

## 1. Architecture

```
Your code ──► JDBC API (java.sql) ──► Driver (MySQL / PostgreSQL / H2 jar) ──► Database
```

The driver is a JAR that implements the JDBC interfaces for one specific database.

## 2. The 6 steps

```java
String url = "jdbc:mysql://localhost:3306/shop";

// 1-2. Get a connection (the driver is auto-loaded since JDBC 4) - try-with-resources closes everything
try (Connection conn = DriverManager.getConnection(url, "user", "password");
     // 3. Create a statement - PreparedStatement with ? placeholders
     PreparedStatement ps = conn.prepareStatement(
         "SELECT id, name, price FROM products WHERE price > ?")) {

    ps.setDouble(1, 500.0);                      // 4. Bind parameters (1-based index)

    try (ResultSet rs = ps.executeQuery()) {     // 5. Execute
        while (rs.next()) {                      // 6. Process the results row by row
            System.out.println(rs.getInt("id") + " " + rs.getString("name"));
        }
    }
}
```

| Method | Use | Returns |
|--------|-----|---------|
| `executeQuery()` | SELECT | `ResultSet` |
| `executeUpdate()` | INSERT / UPDATE / DELETE / DDL | rows affected (`int`) |
| `execute()` | anything | `boolean` (true if a ResultSet came back) |
| `addBatch()` + `executeBatch()` | many inserts at once | `int[]` |

## 3. Statement vs PreparedStatement vs CallableStatement

| | Statement | PreparedStatement | CallableStatement |
|---|-----------|-------------------|-------------------|
| SQL | built by string concatenation | precompiled with `?` placeholders | calls stored procedures |
| **SQL injection** | **vulnerable** | **safe** (values are bound, never parsed as SQL) | safe |
| Performance | parsed every time | parsed once, reused | — |
| Use | almost never | **always** for queries with input | `{call proc(?)}` |

**SQL injection example**, the reason PreparedStatement exists:
```java
String sql = "SELECT * FROM users WHERE name = '" + input + "'";
// input = "x' OR '1'='1"  →  returns every user!
```

## 4. Transactions

```java
conn.setAutoCommit(false);          // start a transaction
try {
    debit.executeUpdate();
    credit.executeUpdate();
    conn.commit();                  // both succeed together
} catch (SQLException e) {
    conn.rollback();                // or neither happens
}
```
Isolation level: `conn.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED)`.
(ACID and isolation levels: [07-SQL](../../07-SQL/).) In Spring you write `@Transactional` instead.

## 5. Connection pooling

Opening a DB connection takes tens of milliseconds. A **pool** keeps connections open and lends them out.
Spring Boot uses **HikariCP** by default (`spring.datasource.hikari.maximum-pool-size=10`).
`connection.close()` on a pooled connection **returns it to the pool**.

## 6. JDBC vs JPA/Hibernate

| | JDBC | JPA / Hibernate |
|---|------|-----------------|
| You write | SQL + manual mapping from ResultSet to objects | entity classes + annotations, the SQL is generated |
| Boilerplate | a lot | little |
| Control / performance | full control | good, but watch out for N+1 queries |
| Spring helper | `JdbcTemplate` (removes the boilerplate) | Spring Data JPA repositories |

## 7. Interview questions

1. **Steps to connect with JDBC?** Load the driver (automatic now), get a Connection, create a PreparedStatement, execute, process the ResultSet, close (try-with-resources).
2. **Statement vs PreparedStatement?** PreparedStatement is precompiled, faster when reused, and prevents SQL injection.
3. **How do you prevent SQL injection?** PreparedStatement/parameter binding, never string concatenation. ORM parameter binding also works.
4. **`execute` vs `executeQuery` vs `executeUpdate`?** Any SQL / SELECT returning a ResultSet / DML returning a row count.
5. **What is connection pooling?** Reusing open connections (HikariCP) to avoid the cost of opening new ones.
6. **How do you manage a transaction in JDBC?** `setAutoCommit(false)`, `commit()`, `rollback()` on error.
7. **What is batch processing?** `addBatch()` + `executeBatch()` sends many statements in one round trip.

## 8. Quick revision

- Connection → PreparedStatement (`?`) → execute → ResultSet → close (try-with-resources).
- Always PreparedStatement: no SQL injection.
- Transactions: autoCommit false, commit, rollback.
- HikariCP pooling. Spring: `JdbcTemplate` / JPA on top.
