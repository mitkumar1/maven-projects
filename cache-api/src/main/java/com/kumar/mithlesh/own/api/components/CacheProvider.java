package com.kumar.mithlesh.own.api.components;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CacheProvider {
    private final Map<String, Map<Object, Object>> cacheStore = new ConcurrentHashMap<>();

    public Object get(String cacheName, Object key) {
        return cacheStore.getOrDefault(cacheName, new ConcurrentHashMap<>()).get(key);
    }

    public boolean put(String cacheName, Object key, Object value) {
        cacheStore.computeIfAbsent(cacheName, k -> new ConcurrentHashMap<>()).put(key, value);
        return true;
    }

    public Object remove(String cacheName, Object key) {
        Map<Object, Object> cache = cacheStore.get(cacheName);
        if (cache != null) {
            return cache.remove(key);
        }
        return null;
    }
}
