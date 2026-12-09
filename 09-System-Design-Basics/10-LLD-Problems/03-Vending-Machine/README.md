# LLD 03 · Vending Machine

Code: [`VendingMachine.java`](VendingMachine.java) · Run: `java VendingMachine.java`

## Requirements
- Select product → insert money → product + change. Cancel refunds.
- Reject unknown denominations, out-of-stock products, money before selection.
- Change with the fewest coins.

## State pattern (the main point of this problem)
```mermaid
stateDiagram-v2
    [*] --> Idle
    Idle --> HasSelection : select(valid, in stock)
    HasSelection --> HasSelection : insert(amount < price)
    HasSelection --> Idle : insert(balance >= price) / dispense + change
    HasSelection --> Idle : cancel / refund
```
Each state is a class implementing `State`. The machine just delegates: `state.insert(this, amount)`.
Invalid actions get a default "not allowed now" from the interface's default methods.
Without the pattern you'd have `if (status == IDLE) ... else if (status == SELECTED) ...` in every method.

## Design notes
- `Product` (code, name, price) is separate from stock count (`Map<code, qty>`).
- **Greedy change**: largest denomination first. It's optimal for canonical coin systems like ₹1/2/5/10/20/50/100. For arbitrary coins use DP (coin change).
- Money in integers (rupees/paise), never `double`.

## Follow-ups
- Limited coins inside the machine → change may be impossible → refuse the sale (DP with coin counts).
- Admin mode to refill stock and collect cash (another State).
- Card/UPI payment → a `PaymentStrategy`.
