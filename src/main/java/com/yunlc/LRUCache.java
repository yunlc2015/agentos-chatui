package com.yunlc;

import java.util.LinkedHashMap;

public class LRUCache<K, V> {
    int cap;
    LinkedHashMap<K, V> cache = new LinkedHashMap<>();
    private static Object writeLock = new Object();

    public LRUCache(int capacity) { 
        this.cap = capacity;
    }
    
    public V get(K key) {
        if (!cache.containsKey(key)) {
            return null;
        }

        synchronized (writeLock) {
            // 将 key 变为最近使用
            V val = cache.get(key);
            cache.remove(key);
            cache.put(key, val);

            return val;
        }
    }
    
    public void put(K key, V val) {
        synchronized (writeLock) {
            if (cache.containsKey(key)) {
                // 将 key 变为最近使用
                cache.remove(key);
                cache.put(key, val);
                return;
            }
            
            if (cache.size() >= this.cap) {
                // 链表头部就是最久未使用的 key
                K oldestKey = cache.keySet().iterator().next();
                cache.remove(oldestKey);
            }
            // 将新的 key 添加链表尾部
            cache.put(key, val);
        }
    }
    
}
