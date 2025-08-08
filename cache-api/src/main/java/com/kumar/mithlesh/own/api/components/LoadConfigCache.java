package com.kumar.mithlesh.own.api.components;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "cache")
public class LoadConfigCache {
    private Config config = new Config();
    private Discoverable discoverable = new Discoverable();

    public Config getConfig() {
        return config;
    }
    public void setConfig(Config config) {
        this.config = config;
    }
    public Discoverable getDiscoverable() {
        return discoverable;
    }
    public void setDiscoverable(Discoverable discoverable) {
        this.discoverable = discoverable;
    }

    public static class Config {
        private String classpath;
        private String external;
        public String getClasspath() { return classpath; }
        public void setClasspath(String classpath) { this.classpath = classpath; }
        public String getExternal() { return external; }
        public void setExternal(String external) { this.external = external; }
    }

    public static class Discoverable {
        private List<String> cacheManagers;
        public List<String> getCacheManagers() { return cacheManagers; }
        public void setCacheManagers(List<String> cacheManagers) { this.cacheManagers = cacheManagers; }
    }
}
