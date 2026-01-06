package com.gomolemo.lrucache;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LRUCacheTest {

    @Test
    void testBasicPutAndGet() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);

        assertEquals(1, cache.get(1));
        assertEquals(2, cache.get(2));
    }

    @Test
    void testEvictionPolicy() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(3, 3); // evicts key 1

        assertEquals(-1, cache.get(1));
        assertEquals(2, cache.get(2));
        assertEquals(3, cache.get(3));
    }

    @Test
    void testUpdateExistingKey() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(1, 10);

        assertEquals(10, cache.get(1));
    }

    @Test
    void testAccessUpdatesRecency() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);

        cache.get(1);    // makes key 1 most recently used
        cache.put(3, 3); // evicts key 2

        assertEquals(-1, cache.get(2));
        assertEquals(1, cache.get(1));
        assertEquals(3, cache.get(3));
    }

    @Test
    void testGetNonExistentKey() {
        LRUCache cache = new LRUCache(2);

        assertEquals(-1, cache.get(99));
    }
}
