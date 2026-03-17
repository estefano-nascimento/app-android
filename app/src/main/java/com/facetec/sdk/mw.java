package com.facetec.sdk;

import com.facetec.sdk.by;
import com.facetec.sdk.mm;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.Closeable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class mw implements Closeable {
    final mx a;
    final na b;

    @Nullable
    public final mn c;
    final int d;
    public final String e;
    final mm f;

    @Nullable
    final mw g;

    @Nullable
    final mw h;

    @Nullable
    public final nf i;

    @Nullable
    final mw j;
    final long k;
    final long m;

    @Nullable
    private volatile mf n;

    public final boolean a() {
        int i = this.d;
        return i >= 200 && i < 300;
    }

    @Nullable
    public final nf b() {
        return this.i;
    }

    public final mm c() {
        return this.f;
    }

    public final mx d() {
        return this.a;
    }

    public final int e() {
        return this.d;
    }

    public final long f() {
        return this.k;
    }

    public final long h() {
        return this.m;
    }

    @Nullable
    public final mw i() {
        return this.g;
    }

    mw(c cVar) {
        this.a = cVar.e;
        this.b = cVar.c;
        this.d = cVar.d;
        this.e = cVar.b;
        this.c = cVar.a;
        this.f = cVar.f.b();
        this.i = cVar.h;
        this.j = cVar.j;
        this.h = cVar.i;
        this.g = cVar.g;
        this.m = cVar.m;
        this.k = cVar.l;
    }

    public final c g() {
        return new c(this);
    }

    public final mf j() {
        mf mfVar = this.n;
        if (mfVar != null) {
            return mfVar;
        }
        mf mfVarD = mf.d(this.f);
        this.n = mfVarD;
        return mfVarD;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        nf nfVar = this.i;
        if (nfVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        nfVar.close();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Response{protocol=");
        sb.append(this.b);
        sb.append(", code=");
        sb.append(this.d);
        sb.append(", message=");
        sb.append(this.e);
        sb.append(", url=");
        sb.append(this.a.c());
        sb.append('}');
        return sb.toString();
    }

    public static class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static int f202o;

        @Nullable
        mn a;
        String b;

        @Nullable
        na c;
        int d;

        @Nullable
        mx e;
        public mm.b f;

        @Nullable
        public mw g;

        @Nullable
        nf h;

        @Nullable
        mw i;

        @Nullable
        mw j;
        long l;
        long m;

        static {
            init$0();
            f202o = 0;
            n = 1;
        }

        static void init$0() {
            $$a = new byte[]{126, Ascii.VT, Ascii.CAN, 51, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -49, -20};
            $$b = 147;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void k(short r6, short r7, int r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 3
                byte[] r0 = com.facetec.sdk.mw.c.$$a
                int r6 = r6 + 4
                int r8 = r8 * 3
                int r8 = r8 + 99
                int r1 = 18 - r7
                byte[] r1 = new byte[r1]
                int r7 = 17 - r7
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r8
                r4 = r2
                r8 = r6
                goto L2f
            L17:
                r3 = r2
            L18:
                int r6 = r6 + 1
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L29
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L29:
                r3 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r3
                r3 = r5
            L2f:
                int r6 = -r6
                int r3 = r3 + r6
                int r6 = r3 + 3
                r3 = r4
                r5 = r8
                r8 = r6
                r6 = r5
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mw.c.k(short, short, int, java.lang.Object[]):void");
        }

        public final c c(@Nullable mn mnVar) {
            this.a = mnVar;
            return this;
        }

        public final c c(mx mxVar) {
            this.e = mxVar;
            return this;
        }

        public final c c(na naVar) {
            this.c = naVar;
            return this;
        }

        public final c d(int i) {
            this.d = i;
            return this;
        }

        public final c d(long j) {
            this.m = j;
            return this;
        }

        public final c d(@Nullable nf nfVar) {
            this.h = nfVar;
            return this;
        }

        public final c d(String str) {
            this.b = str;
            return this;
        }

        public final c e(long j) {
            this.l = j;
            return this;
        }

        public static void a(long j, long j2) throws Throwable {
            f202o = (n + 75) % 128;
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[9]);
            byte b2 = (byte) (b + 1);
            Object[] objArr = new Object[1];
            k(b, b2, b2, objArr);
            if (Class.forName((String) objArr[0]).getField("e").getBoolean(null)) {
                int i = f202o;
                int i2 = i & 71;
                int i3 = (i ^ 71) | i2;
                int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
                n = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                return;
            }
            byte b3 = (byte) (-bArr[9]);
            byte b4 = (byte) (b3 + 1);
            Object[] objArr2 = new Object[1];
            k(b3, b4, b4, objArr2);
            Class.forName((String) objArr2[0]).getField("e").setBoolean(null, true);
            int i5 = n;
            f202o = ((-2) - (~(i5 + 64))) % 128;
            f202o = (i5 + 19) % 128;
            try {
                Constructor declaredConstructor = by.AnonymousClass3.class.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                Object[] objArr3 = {declaredConstructor.newInstance(null)};
                Method method = dk.class.getMethod("e", Runnable.class);
                method.setAccessible(true);
                method.invoke(null, objArr3);
                int i6 = f202o;
                int i7 = ((i6 & (-34)) | ((~i6) & 33)) + ((i6 & 33) << 1);
                n = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        public c() {
            this.d = -1;
            this.f = new mm.b();
        }

        c(mw mwVar) {
            this.d = -1;
            this.e = mwVar.a;
            this.c = mwVar.b;
            this.d = mwVar.d;
            this.b = mwVar.e;
            this.a = mwVar.c;
            this.f = mwVar.f.c();
            this.h = mwVar.i;
            this.j = mwVar.j;
            this.i = mwVar.h;
            this.g = mwVar.g;
            this.m = mwVar.m;
            this.l = mwVar.k;
        }

        public final c c(String str, String str2) {
            this.f.b(str, str2);
            return this;
        }

        public final c a(mm mmVar) {
            this.f = mmVar.c();
            return this;
        }

        public final c e(@Nullable mw mwVar) {
            if (mwVar != null) {
                a("networkResponse", mwVar);
            }
            this.j = mwVar;
            return this;
        }

        public final c c(@Nullable mw mwVar) {
            if (mwVar != null) {
                a("cacheResponse", mwVar);
            }
            this.i = mwVar;
            return this;
        }

        private static void a(String str, mw mwVar) {
            if (mwVar.i != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(".body != null");
                throw new IllegalArgumentException(sb.toString());
            }
            if (mwVar.j != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(".networkResponse != null");
                throw new IllegalArgumentException(sb2.toString());
            }
            if (mwVar.h != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(".cacheResponse != null");
                throw new IllegalArgumentException(sb3.toString());
            }
            if (mwVar.g == null) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append(".priorResponse != null");
            throw new IllegalArgumentException(sb4.toString());
        }

        public final mw b() {
            if (this.e == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.c == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.d >= 0) {
                if (this.b == null) {
                    throw new IllegalStateException("message == null");
                }
                return new mw(this);
            }
            StringBuilder sb = new StringBuilder("code < 0: ");
            sb.append(this.d);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Nullable
    public final String b(String str) {
        String strC = this.f.c(str);
        if (strC != null) {
            return strC;
        }
        return null;
    }
}
