package com.facetec.sdk;

import java.util.Arrays;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public final class mj {
    public static final mj a;
    public static final mj e;
    private static final mc[] f;
    private static final mc[] j;

    @Nullable
    final String[] b;
    final boolean c;
    final boolean d;

    @Nullable
    final String[] h;

    public final boolean c() {
        return this.c;
    }

    static {
        mc[] mcVarArr = {mc.l, mc.p, mc.q, mc.r, mc.s, mc.h, mc.k, mc.g, mc.n, mc.m, mc.f195o};
        f = mcVarArr;
        mc[] mcVarArr2 = {mc.l, mc.p, mc.q, mc.r, mc.s, mc.h, mc.k, mc.g, mc.n, mc.m, mc.f195o, mc.f, mc.j, mc.d, mc.i, mc.b, mc.a, mc.c};
        j = mcVarArr2;
        new b(true).c(mcVarArr).c(nb.TLS_1_3, nb.TLS_1_2).a().e();
        a = new b(true).c(mcVarArr2).c(nb.TLS_1_3, nb.TLS_1_2, nb.TLS_1_1, nb.TLS_1_0).a().e();
        new b(true).c(mcVarArr2).c(nb.TLS_1_0).a().e();
        e = new b(false).e();
    }

    mj(b bVar) {
        this.d = bVar.c;
        this.b = bVar.a;
        this.h = bVar.b;
        this.c = bVar.d;
    }

    public final boolean e(SSLSocket sSLSocket) {
        if (!this.d) {
            return false;
        }
        if (this.h == null || nh.d(nh.i, this.h, sSLSocket.getEnabledProtocols())) {
            return this.b == null || nh.d(mc.e, this.b, sSLSocket.getEnabledCipherSuites());
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof mj)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        mj mjVar = (mj) obj;
        boolean z = this.d;
        if (z != mjVar.d) {
            return false;
        }
        return !z || (Arrays.equals(this.b, mjVar.b) && Arrays.equals(this.h, mjVar.h) && this.c == mjVar.c);
    }

    public final int hashCode() {
        if (!this.d) {
            return 17;
        }
        return ((((Arrays.hashCode(this.b) + 527) * 31) + Arrays.hashCode(this.h)) * 31) + (!this.c ? 1 : 0);
    }

    public static final class b {

        @Nullable
        String[] a;

        @Nullable
        String[] b;
        boolean c;
        boolean d;

        b(boolean z) {
            this.c = z;
        }

        public b(mj mjVar) {
            this.c = mjVar.d;
            this.a = mjVar.b;
            this.b = mjVar.h;
            this.d = mjVar.c;
        }

        public final b c(mc... mcVarArr) {
            if (!this.c) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[mcVarArr.length];
            for (int i = 0; i < mcVarArr.length; i++) {
                strArr[i] = mcVarArr[i].t;
            }
            return c(strArr);
        }

        public final b c(String... strArr) {
            if (!this.c) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.a = (String[]) strArr.clone();
            return this;
        }

        public final b c(nb... nbVarArr) {
            if (!this.c) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[nbVarArr.length];
            for (int i = 0; i < nbVarArr.length; i++) {
                strArr[i] = nbVarArr[i].c;
            }
            return b(strArr);
        }

        public final b b(String... strArr) {
            if (!this.c) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.b = (String[]) strArr.clone();
            return this;
        }

        public final b a() {
            if (!this.c) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.d = true;
            return this;
        }

        public final mj e() {
            return new mj(this);
        }
    }

    public final String toString() {
        String string;
        if (!this.d) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.b;
        String string2 = "[all enabled]";
        if (strArr != null) {
            string = (strArr != null ? mc.a(strArr) : null).toString();
        } else {
            string = "[all enabled]";
        }
        String[] strArr2 = this.h;
        if (strArr2 != null) {
            string2 = (strArr2 != null ? nb.b(strArr2) : null).toString();
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(string);
        sb.append(", tlsVersions=");
        sb.append(string2);
        sb.append(", supportsTlsExtensions=");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }
}
