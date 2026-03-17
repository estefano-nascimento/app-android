package com.tencent.could.huiyansdk.exception;

/* JADX INFO: loaded from: classes10.dex */
public class a extends Exception {
    public int a;
    public String b;

    public a(String str) {
        super(str);
        this.a = -1;
        this.b = str;
    }

    public a(int i, String str) {
        this(str);
        this.a = i;
    }
}
