package com.tencent.turingcam;

import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes10.dex */
public class tZ3Yi {
    public int a;
    public int b;
    public long c;
    public String d;
    public int e;
    public int f;

    public tZ3Yi(int i, int i2, long j, String str, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        this.e = i3;
        this.f = i4;
    }

    public static tZ3Yi a(int i) {
        return new tZ3Yi(i, 100, -1L, "", -1, -2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(Global.UNDERSCORE);
        sb.append(this.b);
        sb.append(Global.UNDERSCORE);
        sb.append(this.c);
        sb.append(Global.UNDERSCORE);
        sb.append(this.e);
        sb.append(Global.UNDERSCORE);
        sb.append(this.d);
        sb.append(Global.UNDERSCORE);
        sb.append(this.f);
        return sb.toString();
    }

    public static tZ3Yi a(int i, int i2) {
        return new tZ3Yi(i, 200, -1L, "", -1, i2);
    }
}
