# Lesson 3: LRU cache

A cache keeps a few results in memory so the program does not have to load them again. Memory is limited, so when the cache is full it removes the entry that was not used for the longest time: the **l**east **r**ecently **u**sed one.

Example with capacity 2:

```
put A, put B, get A, put C  ->  B is removed, A and C stay
```

## Steps

- [x] 1. `LruCache<K, V>` with `put` and `get`, on top of a `HashMap`, no size limit. `get` returns `Optional<V>`.
- [x] 2. Add a capacity to the constructor. Reject a capacity below 1.
- [x] 3. Remove the least recently used entry when the cache is full. Both `get` and `put` count as use.
- [ ] 4. Keep the order in your own doubly linked list, so `get` and `put` stay fast at any size.
- [ ] 5. Use your own class as a key. See what breaks without `equals` and `hashCode`, then fix it.

Do not use `LinkedHashMap`: it already does most of this work.

## Done when

- `./mvnw -pl mini-apps/lru-cache test` passes
- Tests cover a stored value, a missing key, an updated value, eviction, and `get` changing the eviction order
- Your work is committed in small steps

## Think about it

- Why does `get` return `Optional` and not `null`?
- What does `HashMap` do when two keys have the same `hashCode`?
- What happens if two threads use this cache at once? We answer this in lesson 4.
