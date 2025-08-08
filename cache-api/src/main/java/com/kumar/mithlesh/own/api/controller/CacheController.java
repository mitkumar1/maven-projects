package com.kumar.mithlesh.own.api.controller;

import com.kumar.mithlesh.own.api.exception.CacheApiException;
import com.kumar.mithlesh.own.api.service.CacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cache")
public class CacheController<K, V> {
  @Autowired
  CacheService<K, V> cacheService;

  @GetMapping(value = "/{cacheManager}/{cacheAlias}/{key}", produces = MediaType.TEXT_PLAIN_VALUE)
  public ResponseEntity<String> getEntry(@PathVariable("cacheManager") String cacheManagerName,
                                         @PathVariable("cacheAlias") String cacheAlias,
                                         @PathVariable("key") K key) {
    V value = cacheService.getEntry(cacheManagerName, cacheAlias, key);
    return ResponseEntity.ok(value != null ? value.toString() : "");
  }

  @PostMapping(value = "/{cacheManager}/{cacheAlias}/{key}/{value}")
  public ResponseEntity<Object> addEntry(@PathVariable("cacheManager") String cacheManagerName,
                                         @PathVariable("cacheAlias") String cacheAlias,
                                         @PathVariable("key") K key,
                                         @PathVariable("value") V value) {

    try {
      boolean isSuccess = cacheService.addEntry(cacheManagerName, cacheAlias, key, value);
      return new ResponseEntity<>(isSuccess, HttpStatus.OK);
    } catch (CacheApiException ex) {
      return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
  }

  @DeleteMapping(value = "/{cacheManager}/{cacheAlias}/{key}", produces = MediaType.TEXT_PLAIN_VALUE)
  public ResponseEntity<String> deleteEntry(@PathVariable("cacheManager") String cacheManagerName,
                                            @PathVariable("cacheAlias") String cacheAlias,
                                            @PathVariable("key") K key) {
    V value = cacheService.deleteEntry(cacheManagerName, cacheAlias, key);
    return ResponseEntity.ok(value != null ? value.toString() : "");
  }

}
