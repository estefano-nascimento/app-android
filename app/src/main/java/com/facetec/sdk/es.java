package com.facetec.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes4.dex */
public abstract class es {
    private static final byte[] $$d = {111, -119, 0, 123, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -52, -16};
    private static final int $$e = 48;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void l(byte r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 99
            int r6 = r6 * 4
            int r5 = r5 * 4
            int r5 = 3 - r5
            byte[] r0 = com.facetec.sdk.es.$$d
            int r1 = 18 - r6
            byte[] r1 = new byte[r1]
            int r6 = 17 - r6
            r2 = 0
            if (r0 != 0) goto L19
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2d
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L27:
            int r5 = r5 + 1
            int r3 = r3 + 1
            r4 = r0[r5]
        L2d:
            int r4 = -r4
            int r7 = r7 + r4
            int r7 = r7 + 3
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.es.l(byte, int, int, java.lang.Object[]):void");
    }

    @Deprecated
    public es() {
    }

    public final boolean j() {
        return this instanceof en;
    }

    public final boolean f() {
        return this instanceof ep;
    }

    public final boolean g() {
        byte b = $$d[2];
        Object[] objArr = new Object[1];
        l(b, b, b, objArr);
        return Class.forName((String) objArr[0]).isInstance(this);
    }

    public final boolean i() {
        return this instanceof eq;
    }

    public final ex n() {
        if (g()) {
            return (ex) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(this)));
    }

    public boolean h() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public long a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            gu guVar = new gu(stringWriter);
            guVar.e(true);
            fv.c(this, guVar);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
