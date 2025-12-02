
public class CacheEntry<V> {
    private V value;
    private long expireAt; 

    public CacheEntry(V value) {
        this.value = value;
    }

    public CacheEntry(V value, long expireAt) {
        this.value = value;
        this.expireAt = System.currentTimeMillis()+ expireAt;
    }

    public V getValue() {
        return value;
    }
public boolean isExpired() {
        return expireAt > 0 && System.currentTimeMillis() > expireAt;
    }
    public long getExpireAt() {
        return expireAt;
    }
}
