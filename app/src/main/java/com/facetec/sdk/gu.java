package com.facetec.sdk;

import com.dynatrace.android.agent.Global;
import com.google.maps.android.BuildConfig;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class gu implements Closeable, Flushable {
    private static final String[] a;
    private final Writer b;
    private boolean f;
    private String g;
    private String h;
    private boolean i;
    private boolean k;
    private String l;
    private static final Pattern d = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] c = new String[128];
    private int[] e = new int[32];
    private int j = 0;

    public final void c(boolean z) {
        this.f = z;
    }

    public final void d(boolean z) {
        this.k = z;
    }

    public final void e(boolean z) {
        this.i = z;
    }

    public final boolean f() {
        return this.i;
    }

    public final boolean h() {
        return this.f;
    }

    public final boolean j() {
        return this.k;
    }

    static {
        for (int i = 0; i <= 31; i++) {
            c[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = c;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        a = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public gu(Writer writer) {
        c(6);
        this.g = Global.COLON;
        this.k = true;
        this.b = (Writer) Objects.requireNonNull(writer, "out == null");
    }

    public final void e(String str) {
        String str2;
        if (str.length() == 0) {
            this.h = null;
            str2 = Global.COLON;
        } else {
            this.h = str;
            str2 = ": ";
        }
        this.g = str2;
    }

    public gu a() throws IOException {
        i();
        return b(1, '[');
    }

    public gu b() throws IOException {
        return c(1, 2, ']');
    }

    public gu e() throws IOException {
        i();
        return b(3, '{');
    }

    public gu d() throws IOException {
        return c(3, 5, '}');
    }

    private gu b(int i, char c2) throws IOException {
        n();
        c(i);
        this.b.write(c2);
        return this;
    }

    private gu c(int i, int i2, char c2) throws IOException {
        int iC = c();
        if (iC != i2 && iC != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.l != null) {
            StringBuilder sb = new StringBuilder("Dangling name: ");
            sb.append(this.l);
            throw new IllegalStateException(sb.toString());
        }
        this.j--;
        if (iC == i2) {
            m();
        }
        this.b.write(c2);
        return this;
    }

    private void c(int i) {
        int i2 = this.j;
        int[] iArr = this.e;
        if (i2 == iArr.length) {
            this.e = Arrays.copyOf(iArr, i2 << 1);
        }
        int[] iArr2 = this.e;
        int i3 = this.j;
        this.j = i3 + 1;
        iArr2[i3] = i;
    }

    private int c() {
        int i = this.j;
        if (i == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        return this.e[i - 1];
    }

    private void e(int i) {
        this.e[this.j - 1] = i;
    }

    public gu c(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.l != null) {
            throw new IllegalStateException();
        }
        if (this.j == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.l = str;
        return this;
    }

    private void i() throws IOException {
        if (this.l != null) {
            k();
            a(this.l);
            this.l = null;
        }
    }

    public gu d(String str) throws IOException {
        if (str == null) {
            return g();
        }
        i();
        n();
        a(str);
        return this;
    }

    public gu g() throws IOException {
        if (this.l != null) {
            if (!this.k) {
                this.l = null;
                return this;
            }
            i();
        }
        n();
        this.b.write(BuildConfig.TRAVIS);
        return this;
    }

    public gu b(boolean z) throws IOException {
        i();
        n();
        this.b.write(z ? "true" : "false");
        return this;
    }

    public gu d(Boolean bool) throws IOException {
        if (bool == null) {
            return g();
        }
        i();
        n();
        this.b.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public gu d(double d2) throws IOException {
        i();
        if (!this.i && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(d2)));
        }
        n();
        this.b.append((CharSequence) Double.toString(d2));
        return this;
    }

    public gu e(long j) throws IOException {
        i();
        n();
        this.b.write(Long.toString(j));
        return this;
    }

    public gu e(Number number) throws IOException {
        if (number == null) {
            return g();
        }
        i();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !d.matcher(string).matches()) {
                StringBuilder sb = new StringBuilder("String created by ");
                sb.append(cls);
                sb.append(" is not a valid JSON number: ");
                sb.append(string);
                throw new IllegalArgumentException(sb.toString());
            }
        } else if (!this.i) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(string)));
        }
        n();
        this.b.append((CharSequence) string);
        return this;
    }

    public void flush() throws IOException {
        if (this.j == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
        int i = this.j;
        if (i > 1 || (i == 1 && this.e[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.j = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.facetec.sdk.gu.a
            goto L9
        L7:
            java.lang.String[] r0 = com.facetec.sdk.gu.c
        L9:
            java.io.Writer r1 = r8.b
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.b
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.b
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.b
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.b
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gu.a(java.lang.String):void");
    }

    private void m() throws IOException {
        if (this.h == null) {
            return;
        }
        this.b.write(10);
        int i = this.j;
        for (int i2 = 1; i2 < i; i2++) {
            this.b.write(this.h);
        }
    }

    private void k() throws IOException {
        int iC = c();
        if (iC == 5) {
            this.b.write(44);
        } else if (iC != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m();
        e(4);
    }

    private void n() throws IOException {
        int iC = c();
        if (iC == 1) {
            e(2);
            m();
            return;
        }
        if (iC == 2) {
            this.b.append(',');
            m();
        } else {
            if (iC != 4) {
                if (iC != 6) {
                    if (iC != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.i) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                e(7);
                return;
            }
            this.b.append((CharSequence) this.g);
            e(5);
        }
    }
}
