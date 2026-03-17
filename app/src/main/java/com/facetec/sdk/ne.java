package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ne implements Runnable {
    private String b;

    protected abstract void c();

    public ne(String str, Object... objArr) {
        this.b = nh.c(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.b);
        try {
            c();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
