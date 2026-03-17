package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Ww1Z6<T> {
    public volatile T a;

    public abstract T a();

    public final T b() {
        T tA = this.a;
        if (tA == null) {
            synchronized (this) {
                tA = this.a;
                if (tA == null) {
                    tA = a();
                    this.a = tA;
                }
            }
        }
        return tA;
    }
}
