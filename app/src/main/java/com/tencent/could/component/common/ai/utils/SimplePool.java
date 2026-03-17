package com.tencent.could.component.common.ai.utils;

/* JADX INFO: loaded from: classes10.dex */
public class SimplePool<T> {
    public static final String TAG = "SimplePool";
    public final Object[] pool;
    public String poolName;
    public int poolSize;

    public SimplePool(int i, String str) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.pool = new Object[i];
        this.poolName = str;
    }

    public boolean release(T t) {
        if (isInPool(t)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i = this.poolSize;
        Object[] objArr = this.pool;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.poolSize = i + 1;
        return true;
    }

    private boolean isInPool(T t) {
        for (int i = 0; i < this.poolSize; i++) {
            if (this.pool[i] == t) {
                return true;
            }
        }
        return false;
    }

    public T acquire() {
        int i = this.poolSize;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.pool;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.poolSize = i2;
        return t;
    }
}
