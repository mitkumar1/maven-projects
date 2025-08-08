
package com.kumar.mithlesh.own.api.components;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class LoadConfigCacheTest {

    @Autowired
    private LoadConfigCache loadConfigCache;

    @Test
    void testConfigPropertiesLoaded() {
        assertNotNull(loadConfigCache.getConfig());
        assertEquals("/cache", loadConfigCache.getConfig().getClasspath());
        // external is blank in test config
        assertTrue(loadConfigCache.getConfig().getExternal() == null || loadConfigCache.getConfig().getExternal().isEmpty());
    }

    @Test
    void testDiscoverableCacheManagers() {
        assertNotNull(loadConfigCache.getDiscoverable());
        assertNotNull(loadConfigCache.getDiscoverable().getCacheManagers());
        assertTrue(loadConfigCache.getDiscoverable().getCacheManagers().contains("cache-manager1"));
        assertEquals(4, loadConfigCache.getDiscoverable().getCacheManagers().size());
    }
}
