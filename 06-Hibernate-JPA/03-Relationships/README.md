# 03 · Relationships

Model used in the playground:
```
AuthorProfile 1──1 Author 1──* Book *──* Tag
```
Tests: [`RelationshipsTest`](../jpa-playground/src/test/java/com/learning/jpa/RelationshipsTest.java)

## The four relationship types
| Type | Example | FK lives in | Default fetch |
|---|---|---|---|
| `@OneToOne` | Author ↔ AuthorProfile | One of the two tables (`author.profile_id`) | **EAGER** ⚠️ |
| `@ManyToOne` | Book → Author | The "many" table (`book.author_id`) | **EAGER** ⚠️ |
| `@OneToMany` | Author → Books | The *other* table (`book.author_id`) | LAZY |
| `@ManyToMany` | Book ↔ Tag | A **join table** (`book_tags`) | LAZY |

> Rule: put `fetch = FetchType.LAZY` on **every** `@ManyToOne` and `@OneToOne`. Load data when you need it (lesson 05).

## Owning side vs inverse side (most asked!)
- The **owning side** is the side that has the foreign key. **Only it is written to the DB.**
- The **inverse side** has `mappedBy` and is just a mirror for navigation.

```java
// Book (owning side): has the FK column author_id
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "author_id")
private Author author;

// Author (inverse side): mappedBy = name of the field in Book
@OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Book> books = new ArrayList<>();
```

The test `onlyTheOwningSideIsWrittenToTheDatabase` proves it: adding a book only to `author.getBooks()` saves `author_id = NULL`.

### Fix: helper methods that keep both sides in sync
```java
public void addBook(Book book)    { books.add(book);    book.setAuthor(this); }
public void removeBook(Book book) { books.remove(book); book.setAuthor(null); }
```

## Cascade types
Cascade = "when I do X to the parent, do X to the children too".

| Cascade | Propagates |
|---|---|
| `PERSIST` | `persist()` |
| `MERGE` | `merge()` |
| `REMOVE` | `remove()` (delete children with parent) |
| `REFRESH`, `DETACH` | those operations |
| `ALL` | everything above |

- Use cascade only from a **parent to children it owns** (Author → Books, Order → OrderItems).
- **Never** cascade REMOVE on `@ManyToMany` or from child to parent (deleting a Book must not delete the Author or a shared Tag).

## orphanRemoval vs CascadeType.REMOVE
| | Parent deleted | Child removed from collection |
|---|---|---|
| `CascadeType.REMOVE` | children deleted | child stays (FK set to null) |
| `orphanRemoval = true` | children deleted | **child deleted** |

Test: `orphanRemovalDeletesBookRemovedFromTheCollection`.

## Many-to-many tips
- Use a `Set` (not a `List`) to avoid Hibernate deleting and re-inserting all join rows.
- If the link needs extra columns (quantity, date, role), **replace** `@ManyToMany` with an entity for the link table (`Enrollment` between `Student` and `Course`) plus two `@ManyToOne`.

## Unidirectional vs bidirectional
- Unidirectional: only one side knows the other (`Book.author`). Simplest. Prefer this when you don't need the other direction.
- Bidirectional: both sides (`Author.books` + `Book.author`). Needs `mappedBy` + helper methods.
- Avoid unidirectional `@OneToMany` without `@JoinColumn`: Hibernate creates an extra join table.

## Common mistakes
- Forgetting `mappedBy` → two FKs/join table are created.
- Setting only one side of a bidirectional relationship.
- `CascadeType.ALL` on `@ManyToOne` or `@ManyToMany`.
- Jackson serializing bidirectional entities → infinite recursion. Return **DTOs** from APIs.

## Quick revision
- Owning side = has the FK = gets saved. `mappedBy` = inverse, read only.
- ManyToOne/OneToOne default EAGER → make them LAZY.
- Helper methods sync both sides. Cascade parent → owned children only.
- orphanRemoval deletes children removed from the collection.
