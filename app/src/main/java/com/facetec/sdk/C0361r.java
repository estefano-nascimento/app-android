package com.facetec.sdk;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.facetec.sdk.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C0361r {
    C0361r() {
    }

    static String e(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
