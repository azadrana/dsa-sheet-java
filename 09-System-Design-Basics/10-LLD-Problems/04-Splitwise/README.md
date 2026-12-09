# LLD 04 · Splitwise (Expense Sharing)

Code: [`Splitwise.java`](Splitwise.java) · Run: `java Splitwise.java`

## Requirements
- Add an expense: payer, amount, participants, split type **EQUAL / EXACT / PERCENT**.
- Show net balance per user and a settlement plan.
- **Simplify debts**: fewest transactions to settle up.

## Class diagram
```mermaid
classDiagram
    Splitwise --> SplitStrategy
    SplitStrategy <|.. EqualSplit
    SplitStrategy <|.. ExactSplit
    SplitStrategy <|.. PercentSplit
    class Splitwise { balance: Map~user,paise~ +addExpense(...) +simplify() List }
    class SplitStrategy { <<interface>> +split(amount, users, values) Map }
```

## Key ideas
- **Net balance**: payer gets `+amount`, each participant gets `−share`. The sum of all balances is always 0.
- **Paise as `long`**, never `double`: ₹100 split 3 ways = 33.34 + 33.33 + 33.33 (the remainder paise go to the first people).
- **Simplify debts (greedy)**: repeatedly match the biggest debtor with the biggest creditor using two heaps. At most n−1 payments.
  (The true minimum is NP-hard in general; greedy is what real apps use.)
- **Strategy** for split types; validation lives inside each strategy (exact amounts must sum to the total, percents to 100).

## Follow-ups
- Groups, expense history, edit/delete (store `Expense` objects and recompute balances).
- Multi-currency (store currency per expense, convert at settlement).
- Concurrency: balance updates in a DB transaction per expense.
