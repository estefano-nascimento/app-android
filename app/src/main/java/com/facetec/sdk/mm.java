package com.facetec.sdk;

import android.content.Context;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.by;
import com.facetec.sdk.gr;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes4.dex */
public final class mm {
    private final String[] b;

    mm(b bVar) {
        this.b = (String[]) bVar.e.toArray(new String[bVar.e.size()]);
    }

    public final int e() {
        return this.b.length / 2;
    }

    public final String a(int i) {
        return this.b[i << 1];
    }

    public final String e(int i) {
        return this.b[(i << 1) + 1];
    }

    public final b c() {
        b bVar = new b();
        Collections.addAll(bVar.e, this.b);
        return bVar;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof mm) && Arrays.equals(((mm) obj).b, this.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iE = e();
        for (int i = 0; i < iE; i++) {
            sb.append(a(i));
            sb.append(": ");
            sb.append(e(i));
            sb.append(Global.NEWLINE);
        }
        return sb.toString();
    }

    static void a(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                throw new IllegalArgumentException(nh.c("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
            }
        }
    }

    static void b(String str, String str2) {
        if (str == null) {
            StringBuilder sb = new StringBuilder("value for name ");
            sb.append(str2);
            sb.append(" == null");
            throw new NullPointerException(sb.toString());
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                throw new IllegalArgumentException(nh.c("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str));
            }
        }
    }

    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int b;
        private static int c;
        final List<String> e = new ArrayList(20);

        static {
            init$0();
            c = 0;
            b = 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void d(byte r6, short r7, short r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 17
                int r6 = 20 - r6
                int r8 = r8 * 2
                int r8 = 101 - r8
                int r7 = r7 * 17
                byte[] r0 = com.facetec.sdk.mm.b.$$a
                int r1 = 18 - r7
                byte[] r1 = new byte[r1]
                int r7 = 17 - r7
                r2 = 0
                if (r0 != 0) goto L19
                r8 = r6
                r3 = r7
                r4 = r2
                goto L32
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r6 = r6 + 1
                if (r3 != r7) goto L29
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L29:
                r4 = r0[r6]
                int r3 = r3 + 1
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r5
            L32:
                int r6 = -r6
                int r3 = r3 + r6
                int r6 = r3 + 3
                r3 = r4
                r5 = r8
                r8 = r6
                r6 = r5
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mm.b.d(byte, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{52, Base64.padSymbol, -78, -87, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -49, -20};
            $$b = 116;
        }

        public static void b(long j, long j2) throws Throwable {
            int i = c + 117;
            b = i % 128;
            Object obj = null;
            if (i % 2 == 0) {
                by.e.class.getField("a").get(null);
                throw null;
            }
            Object obj2 = by.e.class.getField("a").get(null);
            gr.b.c();
            gr.b.c();
            int i2 = b;
            int i3 = i2 & 55;
            int i4 = (i2 | 55) & (~i3);
            int i5 = i3 << 1;
            c = ((i4 & i5) + (i4 | i5)) % 128;
            try {
                Object[] objArr = {null, obj2};
                byte[] bArr = $$a;
                byte b2 = bArr[9];
                Object[] objArr2 = new Object[1];
                d(b2, (byte) (b2 - 1), b2, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                byte b3 = bArr[9];
                byte b4 = (byte) (b3 - 1);
                byte b5 = b3;
                Object[] objArr3 = new Object[1];
                d(b4, b5, (byte) (b5 - 1), objArr3);
                Method method = cls.getMethod((String) objArr3[0], Context.class, by.e.class);
                method.setAccessible(true);
                method.invoke(null, objArr);
                int i6 = b;
                int i7 = i6 ^ 125;
                int i8 = -(-((i6 & 125) << 1));
                int i9 = (i7 & i8) + (i8 | i7);
                c = i9 % 128;
                if (i9 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        public final b b(String str, String str2) {
            mm.a(str);
            mm.b(str2, str);
            return a(str, str2);
        }

        public final b e(String str, String str2) {
            mm.a(str);
            return a(str, str2);
        }

        final b a(String str, String str2) {
            this.e.add(str);
            this.e.add(str2.trim());
            return this;
        }

        public final b e(String str) {
            int i = 0;
            while (i < this.e.size()) {
                if (str.equalsIgnoreCase(this.e.get(i))) {
                    this.e.remove(i);
                    this.e.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public final b c(String str, String str2) {
            mm.a(str);
            mm.b(str2, str);
            e(str);
            a(str, str2);
            return this;
        }

        public final mm b() {
            return new mm(this);
        }
    }

    @Nullable
    public final String c(String str) {
        String[] strArr = this.b;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }
}
