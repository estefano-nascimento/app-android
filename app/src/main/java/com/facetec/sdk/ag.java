package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
class ag {
    static final /* synthetic */ boolean c = true;
    final Object a = new Object();
    boolean e = false;

    ag() {
    }

    final void d(boolean z) {
        synchronized (this.a) {
            if (this.e != z) {
                this.e = z;
                this.a.notifyAll();
            }
        }
    }
}
