package learn.cache;

import java.util.HashMap;
import java.util.Optional;

public class LruCache<K, V> {

    private static class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> prev;
        private Node<K, V> next;
        private Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final HashMap<K, Node<K, V>> hashMap = new HashMap<>();
    private final int capacity;

    private final Node<K, V> head = new Node<>(null, null);
    private final Node<K, V> tail = new Node<>(null, null);

    public LruCache(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Сыйымдылық кемінде 1 болуы керек: " + capacity);
        }
        this.capacity = capacity;
        this.head.next = tail;
        this.tail.prev = this.head;
    }

    public void put(K key, V value) {

        Node<K, V> node = hashMap.get(key);

        if (node != null) {          // бұл кілт бұрыннан бар
            node.value = value;      // мәнін жаңарту

            // 1. node-ты кезектен шығар
            unlink(node);
            // 2. node-ты кезектің соңына қой
            addLast(node);

            return;                  // бітті, төмен қарай жүрмейміз
        }

        if (hashMap.size() == capacity) {
            Node<K, V> oldest = head.next;          // кезекте бірінші тұрған адам
            unlink(oldest);                 // кезектен шығару
            hashMap.remove(oldest.key);     // HashMap-тан да өшіру
        }

        Node<K, V> newNode = new Node<>(key, value);
        hashMap.put(key, newNode);
        addLast(newNode);
    }

    public Optional<V> get(K key) {
        Node<K, V> node = hashMap.get(key);

        if (node == null) {
            return Optional.empty();
        }

        unlink(node);
        addLast(node);

        return Optional.ofNullable(node.value);
    }

    private void addLast(Node<K, V> node) {
        Node<K, V> last = tail.prev;   // қазір соңында тұрған адам (Асан)

        node.prev = last;              // 1. Дананың алдында Асан
        node.next = tail;              // 2. Дананың артында tail
        // 3. Асанның артында Дана
        last.next = node;
        // 4. tail-дің алдында Дана
        tail.prev = node;
    }

    private void unlink(Node<K, V> node) {
        Node<K, V> before = node.prev;   // Дананың алдындағы (Асан)
        Node<K, V> after = node.next;    // Дананың артындағы (Болат)

        // 1. Асанның артында Болат
        before.next = after;
        // 2. Болаттың алдында Асан
        after.prev = before;
    }
}
