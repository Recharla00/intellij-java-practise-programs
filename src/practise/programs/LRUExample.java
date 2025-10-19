package practise.programs;

import java.util.LinkedHashMap;
import java.util.Map;

//Cache = temporary storage for fast access.
//LRU (Least Recently Used) = when the cache is full, remove the least recently used item first.
class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    public LRUCache(int capacity) {
        super(capacity, 0.75f, true); // 'true' = access-order
        this.capacity = capacity;
    }
//    @Override
//    public int get(int key) {
//        return super.getOrDefault(key, -1);
//    }
//    @Override
//    public void put(int key, int value) {
//        super.put(key, value);
//    }
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity; // remove least recently used
    }
}

public class LRUExample {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(3);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        System.out.println(cache); // {1=A, 2=B, 3=C}
        cache.get(1); // Access 1, moves it to "most recent"
        System.out.println(cache); // {2=B, 3=C, 1=A}
        cache.put(4, "D"); // Evicts 2 (least recently used)
        System.out.println(cache); // {3=C, 1=A, 4=D}
    }
}