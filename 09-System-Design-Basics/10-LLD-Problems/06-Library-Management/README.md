# LLD 06 · Library Management System

Code: [`LibraryManagement.java`](LibraryManagement.java) · Run: `java LibraryManagement.java`

## Requirements
- Catalog of books; each book can have several physical copies.
- Members borrow max 3 books for 14 days; fine ₹10/day when late; no borrowing with unpaid fines.
- Search by title or author.
- Reserve when no copy is free; when a copy returns, notify the first person in the queue and hold it for them.

## Class diagram
```mermaid
classDiagram
    Library "1" --> "*" Book
    Book "1" --> "*" BookItem : copies
    Member "1" --> "*" BookItem : borrowed
    Library --> "*" Notifier
    class Book { isbn; title; author }
    class BookItem { barcode; borrowedBy; dueDay +available() }
    class Member { id; name; finesDue }
    class Notifier { <<interface>> +notify(message) }
```

## Design decisions
- **Book vs BookItem**: the info ("Clean Code") vs a physical copy (barcode CC-1). A classic modeling question.
- **Reservation queue** per ISBN (`Deque<Member>`), so first come, first served. A reserved copy can only be borrowed by the person at the head.
- **Observer**: notifiers (email/SMS/push) subscribe; the library doesn't know how messages are delivered.
- Business rules (limits, fines) are constants and could become a `LoanPolicy` strategy per member type (student vs faculty).

## Follow-ups
- Search at scale → full-text index (Elasticsearch) on title/author.
- Renewals, lost books, multiple branches.
- Concurrency: two members borrowing the last copy → DB row lock / conditional update on `borrowed_by IS NULL`.
