package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
enum x {
    NOT_RAN(0),
    NOT_DETECTED(1),
    DETECTED(2);

    final int a;

    x(int i) {
        this.a = i;
    }

    static x a(int i) {
        for (x xVar : values()) {
            if (xVar.a == i) {
                return xVar;
            }
        }
        throw new IllegalArgumentException();
    }
}
