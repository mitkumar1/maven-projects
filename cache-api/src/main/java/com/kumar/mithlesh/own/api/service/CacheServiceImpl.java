package com.kumar.mithlesh.own.api.service;

import com.kumar.mithlesh.own.api.components.CacheProvider;
import com.kumar.mithlesh.own.api.exception.CacheApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@Primary
public class CacheServiceImpl<K, V> implements CacheService<K, V> {
    private static final Logger logger = LoggerFactory.getLogger(CacheServiceImpl.class);
    @PostConstruct
    public void init() {
        logger.info("CacheServiceImpl initialized. Scheduler is active.");
    }

    // Scheduled task runs every minute
    @Scheduled(fixedRate = 60000)
    public void scheduledCacheStatusTask() {
        logger.info("[Scheduler] Cache status check running...");
        // Example: log the number of caches and their sizes
        // (Assumes cacheProvider exposes a method to get cache stats; otherwise, this is a placeholder)
        // logger.info("Cache stats: {}", cacheProvider.getStats());
    }
    @Autowired
    private CacheProvider cacheProvider;

    @Override
    public V getEntry(String cacheName, String keyType, K key) {
        return (V) cacheProvider.get(cacheName, key);
    }

    @Override
    public boolean addEntry(String cacheName, String keyType, K key, V value) throws CacheApiException {
        return cacheProvider.put(cacheName, key, value);
    }

    @Override
    public V deleteEntry(String cacheName, String keyType, K key) {
        return (V) cacheProvider.remove(cacheName, key);
    }
}
