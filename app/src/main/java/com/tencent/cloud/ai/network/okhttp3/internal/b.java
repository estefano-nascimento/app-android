package com.tencent.cloud.ai.network.okhttp3.internal;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b implements Runnable {
    public final String IsEnabledMessageCompanion;

    public b(String str, Object... objArr) {
        this.IsEnabledMessageCompanion = c.IsEnabledMessageCompanion(str, objArr);
    }

    public abstract void FlutterError();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.IsEnabledMessageCompanion);
        try {
            FlutterError();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
