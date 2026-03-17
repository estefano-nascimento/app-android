package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.by;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class me {
    public static final me c = new a().a();

    @Nullable
    final pg d;
    final Set<c> e;

    me(Set<c> set, @Nullable pg pgVar) {
        this.e = set;
        this.d = pgVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof me)) {
            return false;
        }
        me meVar = (me) obj;
        return nh.d(this.d, meVar.d) && this.e.equals(meVar.e);
    }

    public final int hashCode() {
        pg pgVar = this.d;
        return ((pgVar != null ? pgVar.hashCode() : 0) * 31) + this.e.hashCode();
    }

    public static String e(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        StringBuilder sb = new StringBuilder("sha256/");
        sb.append(e((X509Certificate) certificate).d());
        return sb.toString();
    }

    private static pq e(X509Certificate x509Certificate) {
        return pq.d(x509Certificate.getPublicKey().getEncoded()).b();
    }

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int a;
        private static int g;
        final String b;
        final String c;
        final pq d;
        final String e;

        static {
            init$0();
            a = 0;
            g = 1;
        }

        private static void f(short s, byte b, byte b2, Object[] objArr) {
            int i = (s * 2) + 99;
            int i2 = 20 - (b2 * 17);
            byte[] bArr = $$a;
            int i3 = b * 17;
            byte[] bArr2 = new byte[i3 + 1];
            int i4 = -1;
            if (bArr == null) {
                i = i3 + (-i) + 3;
            }
            while (true) {
                i4++;
                bArr2[i4] = (byte) i;
                i2++;
                if (i4 == i3) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                i = i + (-bArr[i2]) + 3;
            }
        }

        static void init$0() {
            $$a = new byte[]{90, -25, 39, -86, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -49, -20};
            $$b = 180;
        }

        public c(String str, String str2) {
            String strG;
            this.c = str;
            if (str.startsWith("*.")) {
                StringBuilder sb = new StringBuilder("http://");
                sb.append(str.substring(2));
                strG = mv.c(sb.toString()).g();
            } else {
                strG = mv.c("http://".concat(String.valueOf(str))).g();
            }
            this.b = strG;
            if (str2.startsWith("sha1/")) {
                this.e = "sha1/";
                this.d = pq.e(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.e = "sha256/";
                this.d = pq.e(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': ".concat(String.valueOf(str2)));
            }
            if (this.d == null) {
                throw new IllegalArgumentException("pins must be base64: ".concat(String.valueOf(str2)));
            }
        }

        public static void c(long j, long j2) throws Throwable {
            int i = g;
            int i2 = (i ^ 11) + ((i & 11) << 1);
            a = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                by.e.class.getField("b").get(null);
                obj.hashCode();
                throw null;
            }
            Object obj2 = by.e.class.getField("b").get(null);
            a = (g + 105) % 128;
            try {
                Object[] objArr = {null, obj2};
                byte[] bArr = $$a;
                byte b = bArr[9];
                byte b2 = (byte) (b - 1);
                byte b3 = b;
                Object[] objArr2 = new Object[1];
                f(b2, b3, b3, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                byte b4 = bArr[9];
                byte b5 = (byte) (b4 - 1);
                Object[] objArr3 = new Object[1];
                f(b4, b5, b5, objArr3);
                Method method = cls.getMethod((String) objArr3[0], Context.class, by.e.class);
                method.setAccessible(true);
                method.invoke(null, objArr);
                int i3 = g + 84;
                a = ((~i3) + (i3 << 1)) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.c.equals(cVar.c) && this.e.equals(cVar.e) && this.d.equals(cVar.d);
        }

        public final int hashCode() {
            int iHashCode = this.c.hashCode();
            return ((((iHashCode + 527) * 31) + this.e.hashCode()) * 31) + this.d.hashCode();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.e);
            sb.append(this.d.d());
            return sb.toString();
        }
    }

    public static final class a {
        public final List<c> c = new ArrayList();

        public final me a() {
            return new me(new LinkedHashSet(this.c), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.lang.String r13, java.util.List<java.security.cert.Certificate> r14) throws javax.net.ssl.SSLPeerUnverifiedException {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.me.e(java.lang.String, java.util.List):void");
    }
}
