# Lesson 5: Bank Simulator with a thread pool

In lesson 4 every job got its own new thread. A real bank has a few cashiers and one queue: a free cashier takes the next client. That is a thread pool.

Example:

```
2 cashiers, 5 clients
cashier 1: client 1, client 3, client 5
cashier 2: client 2, client 4
```

## Steps

- [x] 1. Run 5 tasks on a pool of 2 threads and see which thread takes each task.
- [x] 2. Close the pool so the program can end.
- [x] 3. Test: many transfers through a pool, the total stays the same.
- [x] 4. Get a result back from a task with `Future`.
- [x] 5. See what happens to an exception thrown inside a task.
- [x] 6. Chain two actions with `CompletableFuture`.
- [x] 7. Run 10,000 waiting tasks on a pool, then on virtual threads, and compare the time.

## Done when

- `./mvnw -pl mini-apps/bank-simulator test` passes
- Tests cover many transfers through a pool, a task result, and a failed transfer inside a task
- Your work is committed in small steps

## Think about it

- Why not create a new thread for every client?
- What happens to a task when all threads in the pool are busy?
- When do virtual threads help, and when do they not?
