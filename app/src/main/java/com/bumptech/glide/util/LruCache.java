package com.bumptech.glide.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class LruCache<T, Y> {
    private final Map<T, Y> cache = new LinkedHashMap(100, 0.75f, true);
    private long currentSize;
    private final long initialMaxSize;
    private long maxSize;

    public int getSize(Y y) {
        return 1;
    }

    protected void onItemEvicted(T t, Y y) {
    }

    public LruCache(long j) {
        this.initialMaxSize = j;
        this.maxSize = j;
    }

    public void setSizeMultiplier(float f) {
        synchronized (this) {
            if (f < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.maxSize = Math.round(this.initialMaxSize * f);
            evict();
        }
    }

    protected int getCount() {
        int size;
        synchronized (this) {
            size = this.cache.size();
        }
        return size;
    }

    public long getMaxSize() {
        long j;
        synchronized (this) {
            j = this.maxSize;
        }
        return j;
    }

    public long getCurrentSize() {
        long j;
        synchronized (this) {
            j = this.currentSize;
        }
        return j;
    }

    public boolean contains(T t) {
        boolean zContainsKey;
        synchronized (this) {
            zContainsKey = this.cache.containsKey(t);
        }
        return zContainsKey;
    }

    public Y get(T t) {
        Y y;
        synchronized (this) {
            y = this.cache.get(t);
        }
        return y;
    }

    public Y put(T t, Y y) {
        synchronized (this) {
            long size = getSize(y);
            if (size >= this.maxSize) {
                onItemEvicted(t, y);
                return null;
            }
            if (y != null) {
                this.currentSize += size;
            }
            Y yPut = this.cache.put(t, y);
            if (yPut != null) {
                this.currentSize -= (long) getSize(yPut);
                if (!yPut.equals(y)) {
                    onItemEvicted(t, yPut);
                }
            }
            evict();
            return yPut;
        }
    }

    public Y remove(T t) {
        Y yRemove;
        synchronized (this) {
            yRemove = this.cache.remove(t);
            if (yRemove != null) {
                this.currentSize -= (long) getSize(yRemove);
            }
        }
        return yRemove;
    }

    public void clearMemory() {
        trimToSize(0L);
    }

    protected void trimToSize(long j) {
        synchronized (this) {
            while (this.currentSize > j) {
                Iterator<Map.Entry<T, Y>> it = this.cache.entrySet().iterator();
                Map.Entry<T, Y> next = it.next();
                Y value = next.getValue();
                this.currentSize -= (long) getSize(value);
                T key = next.getKey();
                it.remove();
                onItemEvicted(key, value);
            }
        }
    }

    private void evict() {
        trimToSize(this.maxSize);
    }
}
