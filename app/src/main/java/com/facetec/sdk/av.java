package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
final class av extends Exception {
    av(String str) {
        super(str);
    }

    av(Throwable th) {
        super(th.getMessage(), th);
    }

    av(String str, Throwable th) {
        super(str, th);
    }
}
