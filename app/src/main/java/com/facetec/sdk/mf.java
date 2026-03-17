package com.facetec.sdk;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class mf {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    private final boolean e;
    private final int f;
    private final boolean g;
    private final int h;
    private final int i;
    private final int j;

    @Nullable
    private String k;
    private final boolean m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f196o;

    public final boolean a() {
        return this.e;
    }

    public final int b() {
        return this.f;
    }

    public final int c() {
        return this.i;
    }

    public final boolean d() {
        return this.g;
    }

    public final int e() {
        return this.j;
    }

    static {
        e eVar = new e();
        eVar.c = true;
        eVar.e();
        e eVar2 = new e();
        eVar2.g = true;
        long seconds = TimeUnit.SECONDS.toSeconds(2147483647L);
        eVar2.b = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
        eVar2.e();
    }

    private mf(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.e = z;
        this.g = z2;
        this.i = i;
        this.h = i2;
        this.c = z3;
        this.d = z4;
        this.a = z5;
        this.f = i3;
        this.j = i4;
        this.b = z6;
        this.f196o = z7;
        this.m = z8;
        this.k = str;
    }

    mf(e eVar) {
        this.e = eVar.c;
        this.g = eVar.e;
        this.i = eVar.a;
        this.h = -1;
        this.c = false;
        this.d = false;
        this.a = false;
        this.f = eVar.b;
        this.j = eVar.d;
        this.b = eVar.g;
        this.f196o = eVar.j;
        this.m = eVar.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facetec.sdk.mf d(com.facetec.sdk.mm r24) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mf.d(com.facetec.sdk.mm):com.facetec.sdk.mf");
    }

    public static final class e {
        boolean c;
        boolean e;
        boolean f;
        boolean g;
        boolean j;
        int a = -1;
        int b = -1;
        int d = -1;

        public final mf e() {
            return new mf(this);
        }
    }

    public final String toString() {
        String string;
        String str = this.k;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.e) {
            sb.append("no-cache, ");
        }
        if (this.g) {
            sb.append("no-store, ");
        }
        if (this.i != -1) {
            sb.append("max-age=");
            sb.append(this.i);
            sb.append(", ");
        }
        if (this.h != -1) {
            sb.append("s-maxage=");
            sb.append(this.h);
            sb.append(", ");
        }
        if (this.c) {
            sb.append("private, ");
        }
        if (this.d) {
            sb.append("public, ");
        }
        if (this.a) {
            sb.append("must-revalidate, ");
        }
        if (this.f != -1) {
            sb.append("max-stale=");
            sb.append(this.f);
            sb.append(", ");
        }
        if (this.j != -1) {
            sb.append("min-fresh=");
            sb.append(this.j);
            sb.append(", ");
        }
        if (this.b) {
            sb.append("only-if-cached, ");
        }
        if (this.f196o) {
            sb.append("no-transform, ");
        }
        if (this.m) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            string = "";
        } else {
            sb.delete(sb.length() - 2, sb.length());
            string = sb.toString();
        }
        this.k = string;
        return string;
    }
}
