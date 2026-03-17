package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class IyjbE<T> {
    public T a;
    public long b;
    public long c;

    public final T a() {
        synchronized (this) {
            T t = this.a;
            if (t == null) {
                return null;
            }
            long j = this.c;
            if (j < 0) {
                return t;
            }
            if (j != 0 && Math.abs(System.currentTimeMillis() - this.b) <= this.c) {
                return this.a;
            }
            this.a = null;
            return null;
        }
    }
}
