# Lesson 7: PayFlow schema and 15 queries

PayFlow is a wallet and payments system. Before the Java code we build its database: tables that cannot hold wrong data, and queries that answer real questions.

The SQL goes in `payflow/sql/`: `schema.sql` (tables), `data.sql` (test rows), `queries.sql` (the 15 queries).

## Steps

- [x] 1. Start PostgreSQL with Podman and run a first query.
- [x] 2. Table `customers`: id, name, email. Two customers cannot have the same email.
- [x] 3. Table `wallets`: id, owner, currency, balance. No wallet without a customer, no balance below 0.
- [x] 4. Table `transfers`: id, from wallet, to wallet, amount, status, time. The amount is above 0.
- [x] 5. Test data: 4 customers, 5 wallets, 8 transfers. One customer has no wallet.
- [x] 6. Queries 1-5: one table.
- [x] 7. Queries 6-10: joins.
- [x] 8. Queries 11-15: grouping.

## Queries

One table:

1. All customers, sorted by name.
2. Wallets with a balance above 1000.
3. The 3 biggest transfers.
4. Failed transfers.
5. How many customers there are.

Joins:

6. Every wallet with the name of its owner.
7. Wallets of one customer, found by email.
8. Every transfer with the names of the sender and the receiver.
9. Every customer with their wallets, also those who have none.
10. Customers without a wallet.

Grouping:

11. Total balance for each currency.
12. How many wallets each customer has.
13. How much each wallet has sent.
14. Customers who have more than one wallet.
15. Number of transfers and total amount for each status.

## Done when

- `schema.sql` and `data.sql` run on an empty database without errors
- The database itself rejects a repeated email, a wallet without a customer and a negative balance
- All 15 queries are in `queries.sql`
- Your work is committed in small steps

## Think about it

- Why check the balance in the database when Java checks it too?
- What is the difference between `JOIN` and `LEFT JOIN`?
- What is the difference between `WHERE` and `HAVING`?
