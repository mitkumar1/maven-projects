package com.kumar.mithlesh.own.api.service;
import com.kumar.mithlesh.own.api.components.CacheProvider;
import com.kumar.mithlesh.own.api.exception.CacheApiException;

public interface CacheService<K, V> {
    V getEntry(String cacheName, String keyType, K key);
    boolean addEntry(String cacheName, String keyType, K key, V value) throws CacheApiException;
    V deleteEntry(String cacheName, String keyType, K key);
}
