# Lesson 8: Transfer money with plain JDBC

JDBC is the standard way for Java to talk to a database. We move money between two wallets and make sure it never gets lost halfway. No Spring yet: first you see what it will do for you later.

The code goes in `mini-apps/jdbc-transfer`, package `learn.jdbc`. The database from lesson 7 must be running.

## Steps

- [x] 1. Connect to the database from Java and run `SELECT 2 + 3`.
- [x] 2. `WalletRepository.balance(walletId)`: read one balance.
- [x] 3. `TransferService.transfer(from, to, amount)`: take from one wallet, add to the other.
- [x] 4. Break it on purpose: an error between the two updates. See the money disappear in a failing test.
- [x] 5. Fix it with a transaction: `commit` and `rollback`.
- [x] 6. Not enough money: a clear exception, and no balance changes.
- [x] 7. Save a row in `transfers` in the same transaction.
- [x] 8. Many transfers at once: lock the rows with `SELECT ... FOR UPDATE`, always in id order.

## Done when

- `./mvnw -pl mini-apps/jdbc-transfer test` passes
- After an error in the middle, both balances are unchanged
- After 100 transfers from many threads, the total amount of money is the same
- All values go into SQL through `?`, never by joining strings
- Your work is committed in small steps

## Think about it

- What does a transaction promise?
- Why use `?` in SQL instead of joining strings?
- What does `FOR UPDATE` do, and what is it similar to from lesson 4?
