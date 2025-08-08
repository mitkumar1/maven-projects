
package com.kumar.mithlesh.own.api.components;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CacheProviderTest {

    private CacheProvider cacheProvider;

    @BeforeEach
    void setUp() {
        cacheProvider = new CacheProvider();
    }

    @Test
    void testPutAndGet() {
        String cacheName = "testCache";
        String key = "key1";
        String value = "value1";
        cacheProvider.put(cacheName, key, value);
        assertEquals(value, cacheProvider.get(cacheName, key));
    }

    @Test
    void testRemove() {
        String cacheName = "testCache";
        String key = "key2";
        String value = "value2";
        cacheProvider.put(cacheName, key, value);
        cacheProvider.remove(cacheName, key);
        assertNull(cacheProvider.get(cacheName, key));
    }

    @Test
    void testOverwriteValue() {
        String cacheName = "testCache";
        String key = "key3";
        cacheProvider.put(cacheName, key, "value3");
        cacheProvider.put(cacheName, key, "value4");
        assertEquals("value4", cacheProvider.get(cacheName, key));
    }
}
