
package com.kumar.mithlesh.own.api.controller;

import com.kumar.mithlesh.own.api.service.CacheService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

@SpringBootTest
@AutoConfigureMockMvc
class CacheControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CacheService<String, String> cacheService;

    private final java.util.Map<String, String> statefulCache = new java.util.HashMap<>();

    @org.junit.jupiter.api.BeforeEach
    void setupMock() throws Exception {
        // Simulate addEntry
        org.mockito.Mockito.when(cacheService.addEntry(org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString()))
                .thenAnswer(invocation -> {
                    String key = invocation.getArgument(2);
                    String value = invocation.getArgument(3);
                    statefulCache.put(key, value);
                    return true;
                });

        // Simulate getEntry
        org.mockito.Mockito.when(cacheService.getEntry(org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString()))
                .thenAnswer(invocation -> {
                    String key = invocation.getArgument(2);
                    return statefulCache.get(key);
                });

        // Simulate deleteEntry
        org.mockito.Mockito.when(cacheService.deleteEntry(org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString(), org.mockito.Mockito.anyString()))
                .thenAnswer(invocation -> {
                    String key = invocation.getArgument(2);
                    return statefulCache.remove(key);
                });
        statefulCache.clear();
    }

    @Test
    void testGetCacheValue() throws Exception {
        // First, add the value
        mockMvc.perform(post("/cache/manager1/alias1/key1/value1")
                .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk());

        // Now, get the value
        mockMvc.perform(get("/cache/manager1/alias1/key1")
                .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(content().string("value1"));
    }

    @Test
    void testPutCacheValue() throws Exception {
        mockMvc.perform(post("/cache/manager1/alias1/key2/value2")
                .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    void testRemoveCacheValue() throws Exception {
        // First, add the value
        mockMvc.perform(post("/cache/manager1/alias1/key3/value3")
                .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk());

        // Now, remove the value
        mockMvc.perform(delete("/cache/manager1/alias1/key3")
                .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(content().string("value3"));
    }
}
