package com.kumar.mithlesh.own.api.model;

public class CacheDetail {
    private String cacheName;
    private Object key;
    private Object value;

    public CacheDetail() {}

    public CacheDetail(String cacheName, Object key, Object value) {
        this.cacheName = cacheName;
        this.key = key;
        this.value = value;
    }

    public String getCacheName() {
        return cacheName;
    }

    public void setCacheName(String cacheName) {
        this.cacheName = cacheName;
    }

    public Object getKey() {
        return key;
    }

    public void setKey(Object key) {
        this.key = key;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}
