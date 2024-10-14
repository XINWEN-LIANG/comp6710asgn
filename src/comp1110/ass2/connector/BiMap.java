package comp1110.ass2.connector;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BiMap<K, V> implements Map<K, V> {
    private Map<K, V> keyToValue = new HashMap<>();
    private Map<V, K> valueToKey = new HashMap<>();

    @Override
    public int size() {
        return this.keyToValue.size();
    }

    @Override
    public boolean isEmpty() {
        return this.keyToValue.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        return this.keyToValue.containsKey(key);
    }

    @Override
    public boolean containsValue(Object value) {
        return this.valueToKey.containsKey(value);
    }

    @Override
    public V get(Object key) {
        return this.keyToValue.get(key);
    }

    @Override
    public V put(K key, V value) {
        if (this.keyToValue.containsKey(key)) {
            this.valueToKey.remove(this.keyToValue.get(key));
        }
        if (this.valueToKey.containsKey(value)) {
            this.keyToValue.remove(this.valueToKey.get(value));
        }
        this.keyToValue.put(key, value);
        this.valueToKey.put(value, key);
        return value;
    }

    @Override
    public V remove(Object key) {
        V value = this.keyToValue.remove(key);
        if (value != null) {
            this.valueToKey.remove(value);
        }
        return value;
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        for (Map.Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public void clear() {
        this.keyToValue.clear();
        this.valueToKey.clear();
    }

    @Override
    public Set<K> keySet() {
        return this.keyToValue.keySet();
    }

    @Override
    public Collection<V> values() {
        return this.keyToValue.values();
    }

    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        return this.keyToValue.entrySet();
    }

    public K getKey(V value) {
        return this.valueToKey.get(value);
    }
}
