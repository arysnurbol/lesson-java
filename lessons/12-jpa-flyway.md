# Lesson 13: Move to JPA, add migrations

Until now you created the tables by hand and wrote every SQL query yourself. In this lesson Flyway creates and changes the tables, and Hibernate writes most of the SQL. The work is in `payflow/wallet-service`.

## Steps

- [x] 1. Add Flyway. The current tables become version 1 in `src/main/resources/db/migration`.
- [x] 2. Write your first migration, `V2`: a new column `created_at` in `wallets`.
- [x] 3. Add JPA and turn `Wallet` from a record into an entity.
- [x] 4. Turn `WalletRepository` into an interface that extends `JpaRepository`.
- [x] 5. Change the balance through the entity in `transfer`, without writing `UPDATE`.
- [x] 6. Keep the money correct when many transfers run at once: a failing test, then a row lock.

## Done when

- `./mvnw -pl payflow/wallet-service test` passes
- The API answers the same JSON as before
- The service can create all its tables in an empty database
- Your work is committed

## Think about it

- Why must you never change a migration that has already run?
- How does Hibernate know that it has to send an `UPDATE`?
- What is a managed entity, and when does it stop being managed?
