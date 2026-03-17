package com.facetec.sdk;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class o {
    String a;
    String b;
    String c;
    p d;
    ArrayList<String> e;
    int f;
    String g;
    String h;
    String i;
    boolean j;

    o(String str, p pVar, ArrayList<String> arrayList, String str2, String str3, String str4, String str5, boolean z) {
        this.a = str;
        this.d = pVar;
        this.e = arrayList;
        this.c = null;
        this.b = str2;
        this.i = str3;
        this.h = str4;
        this.g = str5;
        this.j = z;
        this.f = 0;
    }

    static o e(byte[] bArr) throws Exception {
        return (o) new el().d().c().e(new String(bArr, 0, bArr.length, StandardCharsets.UTF_8), o.class);
    }

    public /* synthetic */ o() {
    }
}
