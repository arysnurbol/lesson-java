# Lesson 4: Bank Simulator

A bank moves money between accounts, and many transfers happen at the same time. Money must never appear or disappear: the total over all accounts stays the same.

Example:

```
Asan 1000, Dana 500      total 1500
transfer 300 Asan -> Dana
Asan 700, Dana 800       total 1500
```

## Steps

- [x] 1. `Account` with a starting balance and `getBalance`.
- [x] 2. `transfer` between two accounts, in one thread.
- [x] 3. Reject an amount below 1 and a transfer bigger than the balance.
- [x] 4. Run transfers from many threads and see the total go wrong.
- [x] 5. Explain why it goes wrong, then fix it with a lock.
- [ ] 6. Make two opposite transfers block each other forever (deadlock).
- [ ] 7. Fix the deadlock.

## Done when

- `./mvnw -pl mini-apps/bank-simulator test` passes
- Tests cover a normal transfer, a bad amount, too little money, many threads at once, and opposite transfers
- Your work is committed in small steps

## Think about it

- Why is the balance a `long` and not a `double`?
- Why can a test with many threads pass even when the code is wrong?
- What happens if two threads use the LRU cache from lesson 3 at once?
