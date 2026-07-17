package com.arjun.desktop_search_engine.mapreduce;

import java.util.Objects;

public class Pair<K,V>{
    private final K key;
    private final   V value;
    public Pair(K key, V value){
        this.key = Objects.requireNonNull(key);
        this.value = Objects.requireNonNull(value);
    }
    public K getKey(){
        return key;
    }
    public V getValue(){
        return value;
    }
    @Override
    public String toString() {
        return "Pair{" +
                "key=" + key +
                ", value=" + value +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Pair<?, ?> pair = (Pair<?, ?>) o;

        if (!key.equals(pair.key)) return false;
        return value.equals(pair.value);
    }

    @Override
    public int hashCode() {
        int result = key.hashCode();
        result = 31 * result + value.hashCode();
        return result;
    }
    
}
