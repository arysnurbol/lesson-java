# Lesson 14: Find and fix N+1 queries

Hibernate writes the SQL for you, so it is easy to miss how many queries it sends. In this lesson one request sends a separate query for every customer. You find it, prove it with a test and fix it. The work is in `payflow/wallet-service`.

## Steps

- [x] 1. Add a `Customer` entity and `GET /customers`.
- [x] 2. Show the wallets of each customer, then count the queries in the log.
- [x] 3. Write a failing test that counts the queries.
- [x] 4. Load customers and wallets with one query.
- [x] 5. Find out when `@Transactional` does nothing.
- [x] 6. Protect a row without a lock: optimistic locking with `@Version`.

## Done when

- `./mvnw -pl payflow/wallet-service test` passes
- `GET /customers` sends one query, and a test checks it
- Your work is committed

## Think about it

- Why is N+1 hard to notice on your own computer?
- Why does `@Transactional` not work when a method calls another method of the same class?
- When is optimistic locking better than a row lock?
