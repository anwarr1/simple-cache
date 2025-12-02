import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

public class LRUCache <K,V>{
    ConcurrentHashMap<K, CacheEntry<V>> store = new ConcurrentHashMap<>();
    LinkedList<K> lruQueue = new LinkedList<>();
    private int maxSize = 100;
    private long ttl = 5000;
    synchronized void put(K key, V value) {
        if(store.size() >= maxSize){
            store.remove(lruQueue.removeFirst());
        }
        lruQueue.remove(key);
        store.put(key, new CacheEntry<>(value, ttl));
        lruQueue.addLast(key);
    }
    synchronized V get(K key) {
        CacheEntry<V> entry = store.get(key);
        if(entry != null){  
              if(entry.isExpired()){              
            store.remove(key);
            lruQueue.remove(key);
            return null;
        } else {                                   
            lruQueue.remove(key);
            lruQueue.addLast(key);
            return entry.getValue();
        }
        }
        return null;
    }
    synchronized void evict(K key) {
        store.remove(key);
        lruQueue.remove(key);
    }
}
