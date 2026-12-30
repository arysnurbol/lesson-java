# Lesson 9: Make a slow query fast on 1 million rows

With 8 rows every query is fast. Real tables have millions. We build a big table, find out why a query is slow, and make it fast with an index.

The SQL goes in `payflow/sql/slow-query.sql`. We use a separate table, `big_transfers`, so the data from lesson 7 stays as it is.

## Steps

- [x] 1. Table `big_transfers` with 1 million generated rows.
- [x] 2. Find the transfers of one wallet and measure it with `EXPLAIN ANALYZE`.
- [x] 3. Add an index on `from_wallet_id` and measure again.
- [x] 4. The last 10 transfers of one wallet: an index on two columns.
- [x] 5. A query that does not use the index, and why.
- [x] 6. The price of an index: slower inserts and more disk space.
- [x] 7. Write down the times before and after in a small table.

## Results

| Query | Before | After |
|---|---|---|
| All transfers of one wallet | 41.901 ms | 0.428 ms |
| Last 10 transfers of one wallet | 0.447 ms | 0.118 ms |
| Insert 100,000 rows | 164.693 ms | 474.359 ms |
| All transfers of one wallet | 41.901 ms | ___ ms |
| Last 10 transfers of one wallet | ___ ms | 0.118 ms |
| Insert 100,000 rows | ___ ms | ___ ms |

## Done when

- `slow-query.sql` has the table, the data, the queries and the indexes
- The query from step 2 is at least 10 times faster than before
- You can show in the `EXPLAIN ANALYZE` output where the time goes
- Your work is committed in small steps

## Think about it

- What does an index do, and what is it like in everyday life?
- Why not add an index to every column?
- Why does the order of columns in an index matter?
