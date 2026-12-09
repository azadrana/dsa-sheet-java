# 04 · Entity Lifecycle and Persistence Context

Tests: [`EntityLifecycleTest`](../jpa-playground/src/test/java/com/learning/jpa/EntityLifecycleTest.java)

## The four states
```
              new Book()
                  │
             TRANSIENT  (plain object, not tracked, no row)
                  │ persist()
                  ▼
   ┌────────►  MANAGED  (tracked by the persistence context; changes auto-saved)
   │              │  │
merge()  detach()/clear()/close()     remove()
   │              │  │                   │
   │              ▼  └──────────►     REMOVED (row deleted at flush)
   └──────── DETACHED (has id + row, but no longer tracked)
```

| State | In DB? | Tracked? | How you get there |
|---|---|---|---|
| Transient | No | No | `new` |
| Managed | Yes (or soon) | Yes | `persist`, `find`, query results, `merge` return value |
| Detached | Yes | No | transaction/EM closed, `detach`, `clear` |
| Removed | Deleted at flush | Yes, scheduled for delete | `remove` |

## Persistence context = first-level cache
- Every `EntityManager` has a map: `(EntityType, id) → object`.
- `em.find(Book.class, 1)` twice in the same transaction runs **one** SELECT and returns the **same instance**.
- Guarantees one Java object per DB row per transaction.
- Scope is a single transaction. It is not shared between users/requests (that's the second-level cache, lesson 07).

## Dirty checking
When an entity becomes managed, Hibernate keeps a **snapshot** of its values.
At flush it compares the current values with the snapshot and generates UPDATEs for changed entities.

```java
@Transactional
public void rename(Long id, String title) {
    Book book = bookRepository.findById(id).orElseThrow();
    book.setTitle(title);        // no save() needed: dirty checking writes the UPDATE at commit
}
```

## Flush
Flush = send pending SQL (INSERT/UPDATE/DELETE) to the DB. It is **not** commit.
Flush happens automatically:
1. Before transaction commit.
2. Before a JPQL/native query whose result could be affected (FlushMode AUTO).
3. When you call `em.flush()`.

## persist vs merge (and Spring Data `save`)
| | `persist(entity)` | `merge(entity)` |
|---|---|---|
| Input | New (transient) entity | Detached (or new) entity |
| Result | Same object becomes managed | Returns a **different managed copy**; the argument stays detached |
| SQL | INSERT | SELECT (to load) + UPDATE if changed |

Spring Data's `save()` calls `persist` if the entity is new (id null or version null), otherwise `merge`.
So **always use the returned value**: `book = repo.save(book);`

## Why open-in-view=false (set in our `application.yml`)
Open Session In View keeps the EM open until the HTTP response is written, so lazy loads in the controller/JSON layer silently hit the DB. Turning it off makes data access explicit (and shows a `LazyInitializationException` where you forgot to fetch).

## Common mistakes
- Calling `save()` on a managed entity "to be safe". It's not needed (harmless, but shows a misunderstanding).
- Using the argument of `merge()` instead of its return value.
- Expecting changes on a **detached** entity to be saved (`changesToDetachedEntityAreNotSaved` test).
- Huge loops in one transaction → the persistence context grows → memory and slow flushes. Flush + clear every N items.

## Quick revision
- Transient → persist → Managed → detach/close → Detached → merge → Managed. remove → Removed.
- First-level cache: same id in same transaction = same object, one SELECT.
- Dirty checking: modify managed entity, UPDATE at flush, no save needed.
- Flush ≠ commit.
