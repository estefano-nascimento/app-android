package com.facetec.sdk;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ob extends nf {
    public static int a;
    public static int d;

    @Nullable
    private final String b;
    private final long c;
    private final pr e;

    @Override // com.facetec.sdk.nf
    public final pr b() {
        return this.e;
    }

    @Override // com.facetec.sdk.nf
    public final long d() {
        return this.c;
    }

    public ob(@Nullable String str, long j, pr prVar) {
        this.b = str;
        this.c = j;
        this.e = prVar;
    }

    @Override // com.facetec.sdk.nf
    public final mr e() {
        String str = this.b;
        if (str != null) {
            return mr.d(str);
        }
        return null;
    }

    public static int c() {
        int i = a;
        a = i + 1;
        if (i % 9742853 != 0) {
            return d;
        }
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        d = iMaxMemory;
        return iMaxMemory;
    }
}
