package com.facetec.sdk;

import com.facetec.sdk.gr;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class fz extends gt {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final Object d;
    private int a;
    private String[] c;
    private Object[] e;
    private int[] i;

    private static void C(int i, short s, byte b, Object[] objArr) {
        int i2 = s * 2;
        int i3 = (b * 3) + 99;
        byte[] bArr = $$a;
        int i4 = 4 - (i * 3);
        byte[] bArr2 = new byte[i2 + 18];
        int i5 = -1;
        if (bArr == null) {
            i4++;
            i3 = i4 + (-i3) + 3;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i2 + 17) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i4++;
                i3 = i3 + (-bArr[i4]) + 3;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{98, -6, -121, 125, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -52, -16};
        $$b = 216;
    }

    @Override // com.facetec.sdk.gt, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.e = new Object[]{d};
        this.a = 1;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.fz$2 */
    final class AnonymousClass2 extends Reader {
        AnonymousClass2() {
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            throw new AssertionError();
        }
    }

    static {
        init$0();
        new Reader() { // from class: com.facetec.sdk.fz.2
            AnonymousClass2() {
            }

            @Override // java.io.Reader
            public final int read(char[] cArr, int i, int i2) throws IOException {
                throw new AssertionError();
            }

            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                throw new AssertionError();
            }
        };
        d = new Object();
    }

    @Override // com.facetec.sdk.gt
    public final void a() throws IOException {
        e(gs.BEGIN_ARRAY);
        e(((en) h()).iterator());
        this.i[this.a - 1] = 0;
    }

    @Override // com.facetec.sdk.gt
    public final void e() throws IOException {
        e(gs.END_ARRAY);
        y();
        y();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.facetec.sdk.gt
    public final void b() throws IOException {
        e(gs.BEGIN_OBJECT);
        e(((ep) h()).m().iterator());
    }

    @Override // com.facetec.sdk.gt
    public final void c() throws IOException {
        e(gs.END_OBJECT);
        this.c[this.a - 1] = null;
        y();
        y();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.facetec.sdk.gt
    public final boolean d() throws Throwable {
        gs gsVarF = f();
        return (gsVarF == gs.END_OBJECT || gsVarF == gs.END_ARRAY || gsVarF == gs.END_DOCUMENT) ? false : true;
    }

    @Override // com.facetec.sdk.gt
    public final gs f() throws IOException {
        while (this.a != 0) {
            Object objH = h();
            if (objH instanceof Iterator) {
                boolean z = this.e[this.a - 2] instanceof ep;
                Iterator it = (Iterator) objH;
                if (!it.hasNext()) {
                    return z ? gs.END_OBJECT : gs.END_ARRAY;
                }
                if (z) {
                    return gs.NAME;
                }
                e(it.next());
            } else {
                if (objH instanceof ep) {
                    return gs.BEGIN_OBJECT;
                }
                if (objH instanceof en) {
                    return gs.BEGIN_ARRAY;
                }
                byte b = (byte) ($$a[9] - 1);
                byte b2 = b;
                Object[] objArr = new Object[1];
                C(b, b2, b2, objArr);
                if (Class.forName((String) objArr[0]).isInstance(objH)) {
                    ex exVar = (ex) objH;
                    if (((Boolean) ex.b(132102006, new Object[]{exVar}, -132102006, gr.b.c(), gr.b.c(), gr.b.c(), gr.b.c())).booleanValue()) {
                        return gs.STRING;
                    }
                    if (exVar.m()) {
                        return gs.BOOLEAN;
                    }
                    if (exVar.o()) {
                        return gs.NUMBER;
                    }
                    throw new AssertionError();
                }
                if (objH instanceof eq) {
                    return gs.NULL;
                }
                if (objH == d) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                StringBuilder sb = new StringBuilder("Custom JsonElement subclass ");
                sb.append(objH.getClass().getName());
                sb.append(" is not supported");
                throw new gv(sb.toString());
            }
        }
        return gs.END_DOCUMENT;
    }

    public final Object h() {
        return this.e[this.a - 1];
    }

    private Object y() {
        Object[] objArr = this.e;
        int i = this.a - 1;
        this.a = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void e(gs gsVar) throws IOException {
        if (f() == gsVar) {
            return;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(gsVar);
        sb.append(" but was ");
        sb.append(f());
        sb.append(u());
        throw new IllegalStateException(sb.toString());
    }

    private String c(boolean z) throws IOException {
        e(gs.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) h()).next();
        String str = (String) entry.getKey();
        this.c[this.a - 1] = z ? "<skipped>" : str;
        e(entry.getValue());
        return str;
    }

    @Override // com.facetec.sdk.gt
    public final String i() throws IOException {
        return c(false);
    }

    @Override // com.facetec.sdk.gt
    public final String g() throws Throwable {
        gs gsVarF = f();
        if (gsVarF != gs.STRING && gsVarF != gs.NUMBER) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(gs.STRING);
            sb.append(" but was ");
            sb.append(gsVarF);
            sb.append(u());
            throw new IllegalStateException(sb.toString());
        }
        String strC = ((es) y()).c();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strC;
    }

    @Override // com.facetec.sdk.gt
    public final boolean j() throws IOException {
        e(gs.BOOLEAN);
        boolean zH = ((es) y()).h();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zH;
    }

    @Override // com.facetec.sdk.gt
    public final void k() throws IOException {
        e(gs.NULL);
        y();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.facetec.sdk.gt
    public final double m() throws Throwable {
        gs gsVarF = f();
        if (gsVarF != gs.NUMBER && gsVarF != gs.STRING) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(gs.NUMBER);
            sb.append(" but was ");
            sb.append(gsVarF);
            sb.append(u());
            throw new IllegalStateException(sb.toString());
        }
        double d2 = ((es) h()).d();
        if (!q() && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            throw new gv("JSON forbids NaN and infinities: ".concat(String.valueOf(d2)));
        }
        y();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return d2;
    }

    @Override // com.facetec.sdk.gt
    public final long l() throws Throwable {
        gs gsVarF = f();
        if (gsVarF != gs.NUMBER && gsVarF != gs.STRING) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(gs.NUMBER);
            sb.append(" but was ");
            sb.append(gsVarF);
            sb.append(u());
            throw new IllegalStateException(sb.toString());
        }
        long jA = ((es) h()).a();
        y();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jA;
    }

    @Override // com.facetec.sdk.gt
    public final int o() throws Throwable {
        gs gsVarF = f();
        if (gsVarF != gs.NUMBER && gsVarF != gs.STRING) {
            StringBuilder sb = new StringBuilder("Expected ");
            sb.append(gs.NUMBER);
            sb.append(" but was ");
            sb.append(gsVarF);
            sb.append(u());
            throw new IllegalStateException(sb.toString());
        }
        int iE = ((es) h()).e();
        y();
        int i = this.a;
        if (i > 0) {
            int[] iArr = this.i;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iE;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.fz$4 */
    static final /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[gs.values().length];
            d = iArr;
            try {
                iArr[gs.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[gs.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[gs.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[gs.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.facetec.sdk.gt
    public final void n() throws Throwable {
        int i = AnonymousClass4.d[f().ordinal()];
        if (i == 1) {
            c(true);
            return;
        }
        if (i == 2) {
            e();
            return;
        }
        if (i == 3) {
            c();
            return;
        }
        if (i != 4) {
            y();
            int i2 = this.a;
            if (i2 > 0) {
                int[] iArr = this.i;
                int i3 = i2 - 1;
                iArr[i3] = iArr[i3] + 1;
            }
        }
    }

    @Override // com.facetec.sdk.gt
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(u());
        return sb.toString();
    }

    public final void e(Object obj) {
        int i = this.a;
        Object[] objArr = this.e;
        if (i == objArr.length) {
            int i2 = i << 1;
            this.e = Arrays.copyOf(objArr, i2);
            this.i = Arrays.copyOf(this.i, i2);
            this.c = (String[]) Arrays.copyOf(this.c, i2);
        }
        Object[] objArr2 = this.e;
        int i3 = this.a;
        this.a = i3 + 1;
        objArr2[i3] = obj;
    }

    private String b(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.a;
            if (i < i2) {
                Object[] objArr = this.e;
                Object obj = objArr[i];
                if (obj instanceof en) {
                    i++;
                    if (i < i2 && (objArr[i] instanceof Iterator)) {
                        int i3 = this.i[i];
                        if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                            i3--;
                        }
                        sb.append('[');
                        sb.append(i3);
                        sb.append(']');
                    }
                } else if ((obj instanceof ep) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                    sb.append('.');
                    String str = this.c[i];
                    if (str != null) {
                        sb.append(str);
                    }
                }
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override // com.facetec.sdk.gt
    public final String s() {
        return b(true);
    }

    @Override // com.facetec.sdk.gt
    public final String t() {
        return b(false);
    }

    private String u() {
        StringBuilder sb = new StringBuilder(" at path ");
        sb.append(t());
        return sb.toString();
    }
}
