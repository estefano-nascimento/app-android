package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.text.AndroidCharacter;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import com.google.maps.android.BuildConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class gt implements Closeable {
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static char[] p;
    private final Reader a;
    private long g;
    private int i;
    private String k;
    private String[] l;
    private int[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f190o;
    private boolean c = false;
    private final char[] e = new char[1024];
    private int d = 0;
    private int h = 0;
    private int j = 0;
    private int f = 0;
    int b = 0;
    private int m = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, byte r7, short r8) {
        /*
            byte[] r0 = com.facetec.sdk.gt.$$c
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r6 = r6 * 3
            int r7 = r7 + 98
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            r5 = r8
            r8 = r7
            r7 = r5
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r5
        L2b:
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gt.$$e(byte, byte, short):java.lang.String");
    }

    static void init$0() {
        $$c = new byte[]{Ascii.SI, -47, 74, -93};
        $$d = 146;
    }

    static void w() {
        p = new char[]{47289, 47346, 47357, 47108, 47111, 47351, 47305, 47315, 47347, 47344, 47351, 47326, 47312, 47356, 47356, 47350, 47283, 47339, 47344, 47337, 47341, 47350, 47341, 47337, 47338};
    }

    public final void e(boolean z) {
        this.c = z;
    }

    public final boolean q() {
        return this.c;
    }

    private static void D(String str, int[] iArr, boolean z, Object[] objArr) throws Throwable {
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        hj hjVar = new hj();
        int i = iArr[0];
        byte b = 1;
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        char[] cArr = p;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objD = al.d(-1287922392);
                    if (objD == null) {
                        objD = al.c((char) View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2459, (Process.myTid() >> 22) + 24, 349480912, false, com.appsamurai.storyly.util.ui.blur.c.c, new Class[]{Integer.TYPE});
                    }
                    cArr2[i5] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i2];
        System.arraycopy(cArr, i, cArr3, 0, i2);
        if (bArr != null) {
            char[] cArr4 = new char[i2];
            hjVar.c = 0;
            char c = 0;
            while (hjVar.c < i2) {
                if (bArr[hjVar.c] == b) {
                    int i6 = hjVar.c;
                    char c2 = cArr3[hjVar.c];
                    Object[] objArr3 = new Object[2];
                    objArr3[b] = Integer.valueOf(c);
                    objArr3[0] = Integer.valueOf(c2);
                    Object objD2 = al.d(966199657);
                    if (objD2 == null) {
                        char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                        int fadingEdgeLength = ViewConfiguration.getFadingEdgeLength();
                        int iArgb = Color.argb(0, 0, 0, 0);
                        byte b2 = (byte) 0;
                        String str$$e = $$e(b2, b2, b2);
                        Class[] clsArr = new Class[2];
                        clsArr[0] = Integer.TYPE;
                        clsArr[b] = Integer.TYPE;
                        objD2 = al.c(mirror, 2054 - (fadingEdgeLength >> 16), 24 - iArgb, -1636273263, false, str$$e, clsArr);
                    }
                    cArr4[i6] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                } else {
                    int i7 = hjVar.c;
                    char c3 = cArr3[hjVar.c];
                    Object[] objArr4 = new Object[2];
                    objArr4[b] = Integer.valueOf(c);
                    objArr4[0] = Integer.valueOf(c3);
                    Object objD3 = al.d(-1755423365);
                    if (objD3 == null) {
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        int edgeSlop = ViewConfiguration.getEdgeSlop();
                        char mirror2 = AndroidCharacter.getMirror('0');
                        byte b3 = (byte) 0;
                        String str$$e2 = $$e(b3, (byte) (b3 | 6), b3);
                        Class[] clsArr2 = new Class[2];
                        clsArr2[0] = Integer.TYPE;
                        clsArr2[b] = Integer.TYPE;
                        objD3 = al.c(cResolveSizeAndState, 964 - (edgeSlop >> 16), mirror2 - 24, 816916355, false, str$$e2, clsArr2);
                    }
                    cArr4[i7] = ((Character) ((Method) objD3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[hjVar.c];
                Object[] objArr5 = new Object[2];
                objArr5[0] = hjVar;
                objArr5[b] = hjVar;
                Object objD4 = al.d(-1890346561);
                if (objD4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 + 5);
                    objD4 = al.c((char) (58394 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 1763 - View.getDefaultSize(0, 0), View.resolveSizeAndState(0, 0, 0) + 24, 683467591, false, $$e(b4, b5, (byte) (b5 - 5)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
                b = 1;
            }
            cArr3 = cArr4;
        }
        if (i4 > 0) {
            char[] cArr5 = new char[i2];
            System.arraycopy(cArr3, 0, cArr5, 0, i2);
            int i8 = i2 - i4;
            System.arraycopy(cArr5, 0, cArr3, i8, i4);
            System.arraycopy(cArr5, i4, cArr3, 0, i8);
        }
        if (z) {
            char[] cArr6 = new char[i2];
            int i9 = 0;
            while (true) {
                hjVar.c = i9;
                if (hjVar.c >= i2) {
                    break;
                }
                cArr6[hjVar.c] = cArr3[(i2 - hjVar.c) - 1];
                i9 = hjVar.c + 1;
            }
            cArr3 = cArr6;
        }
        if (i3 > 0) {
            int i10 = 0;
            while (true) {
                hjVar.c = i10;
                if (hjVar.c >= i2) {
                    break;
                }
                cArr3[hjVar.c] = (char) (cArr3[hjVar.c] - iArr[2]);
                i10 = hjVar.c + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    public gt(Reader reader) {
        int[] iArr = new int[32];
        this.n = iArr;
        iArr[0] = 6;
        this.l = new String[32];
        this.f190o = new int[32];
        this.a = (Reader) Objects.requireNonNull(reader, "in == null");
    }

    public void a() throws IOException {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 3) {
            c(1);
            this.f190o[this.m - 1] = 0;
            this.b = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(f());
            sb.append(p());
            throw new IllegalStateException(sb.toString());
        }
    }

    public void e() throws IOException {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 4) {
            int i = this.m;
            this.m = i - 1;
            int[] iArr = this.f190o;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            this.b = 0;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
        sb.append(f());
        sb.append(p());
        throw new IllegalStateException(sb.toString());
    }

    public void b() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 1) {
            c(3);
            this.b = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(f());
            sb.append(p());
            throw new IllegalStateException(sb.toString());
        }
    }

    public void c() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 2) {
            int i = this.m;
            int i2 = i - 1;
            this.m = i2;
            this.l[i2] = null;
            int[] iArr = this.f190o;
            int i3 = i - 2;
            iArr[i3] = iArr[i3] + 1;
            this.b = 0;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
        sb.append(f());
        sb.append(p());
        throw new IllegalStateException(sb.toString());
    }

    public boolean d() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        return (iR == 2 || iR == 4 || iR == 17) ? false : true;
    }

    public gs f() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        switch (iR) {
            case 1:
                return gs.BEGIN_OBJECT;
            case 2:
                return gs.END_OBJECT;
            case 3:
                return gs.BEGIN_ARRAY;
            case 4:
                return gs.END_ARRAY;
            case 5:
            case 6:
                return gs.BOOLEAN;
            case 7:
                return gs.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return gs.STRING;
            case 12:
            case 13:
            case 14:
                return gs.NAME;
            case 15:
            case 16:
                return gs.NUMBER;
            case 17:
                return gs.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    final int r() throws Throwable {
        int iA;
        int[] iArr = this.n;
        int i = this.m - 1;
        int i2 = iArr[i];
        if (i2 == 1) {
            iArr[i] = 2;
        } else if (i2 == 2) {
            int iA2 = a(true);
            if (iA2 != 44) {
                if (iA2 != 59) {
                    if (iA2 != 93) {
                        throw e("Unterminated array");
                    }
                    this.b = 4;
                    return 4;
                }
                y();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i] = 4;
                if (i2 == 5 && (iA = a(true)) != 44) {
                    if (iA != 59) {
                        if (iA != 125) {
                            throw e("Unterminated object");
                        }
                        this.b = 2;
                        return 2;
                    }
                    y();
                }
                int iA3 = a(true);
                if (iA3 == 34) {
                    this.b = 13;
                    return 13;
                }
                if (iA3 == 39) {
                    y();
                    this.b = 12;
                    return 12;
                }
                if (iA3 == 125) {
                    if (i2 == 5) {
                        throw e("Expected name");
                    }
                    this.b = 2;
                    return 2;
                }
                y();
                this.d--;
                if (!c((char) iA3)) {
                    throw e("Expected name");
                }
                this.b = 14;
                return 14;
            }
            if (i2 == 4) {
                iArr[i] = 5;
                int iA4 = a(true);
                if (iA4 != 58) {
                    if (iA4 == 61) {
                        y();
                        if (this.d < this.h || b(1)) {
                            char[] cArr = this.e;
                            int i3 = this.d;
                            if (cArr[i3] == '>') {
                                this.d = i3 + 1;
                            }
                        }
                    } else {
                        throw e("Expected ':'");
                    }
                }
            } else if (i2 == 6) {
                if (this.c) {
                    z();
                }
                this.n[this.m - 1] = 7;
            } else if (i2 == 7) {
                if (a(false) == -1) {
                    this.b = 17;
                    return 17;
                }
                y();
                this.d--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iA5 = a(true);
        if (iA5 == 34) {
            this.b = 9;
            return 9;
        }
        if (iA5 == 39) {
            y();
            this.b = 8;
            return 8;
        }
        if (iA5 != 44 && iA5 != 59) {
            if (iA5 == 91) {
                this.b = 3;
                return 3;
            }
            if (iA5 != 93) {
                if (iA5 == 123) {
                    this.b = 1;
                    return 1;
                }
                this.d--;
                int iH = h();
                if (iH != 0) {
                    return iH;
                }
                int iU = u();
                if (iU != 0) {
                    return iU;
                }
                if (!c(this.e[this.d])) {
                    throw e("Expected value");
                }
                y();
                this.b = 10;
                return 10;
            }
            if (i2 == 1) {
                this.b = 4;
                return 4;
            }
        }
        if (i2 == 1 || i2 == 2) {
            y();
            this.d--;
            this.b = 7;
            return 7;
        }
        throw e("Unexpected value");
    }

    private int h() throws IOException {
        String str;
        String str2;
        int i;
        char c = this.e[this.d];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = BuildConfig.TRAVIS;
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.d + i2 >= this.h && !b(i2 + 1)) {
                return 0;
            }
            char c2 = this.e[this.d + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.d + length < this.h || b(length + 1)) && c(this.e[this.d + length])) {
            return 0;
        }
        this.d += length;
        this.b = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x008f, code lost:
    
        if (c(r14) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0093, code lost:
    
        if (r9 != 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0095, code lost:
    
        if (r10 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009b, code lost:
    
        if (r12 != Long.MIN_VALUE) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x009d, code lost:
    
        if (r11 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a3, code lost:
    
        if (r12 != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a5, code lost:
    
        if (r11 != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a7, code lost:
    
        if (r11 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00aa, code lost:
    
        r12 = -r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ab, code lost:
    
        r18.g = r12;
        r18.d += r8;
        r1 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b4, code lost:
    
        r18.b = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b6, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b7, code lost:
    
        if (r9 == 2) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ba, code lost:
    
        if (r9 == 4) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00bd, code lost:
    
        if (r9 != 7) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c0, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c2, code lost:
    
        r18.i = r8;
        r1 = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int u() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gt.u():int");
    }

    private boolean c(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        y();
        return false;
    }

    public String i() throws Throwable {
        String strD;
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 14) {
            strD = v();
        } else if (iR == 12) {
            strD = d('\'');
        } else if (iR == 13) {
            strD = d('\"');
        } else {
            StringBuilder sb = new StringBuilder("Expected a name but was ");
            sb.append(f());
            sb.append(p());
            throw new IllegalStateException(sb.toString());
        }
        this.b = 0;
        this.l[this.m - 1] = strD;
        return strD;
    }

    public String g() throws Throwable {
        String str;
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 10) {
            str = v();
        } else if (iR == 8) {
            str = d('\'');
        } else if (iR == 9) {
            str = d('\"');
        } else if (iR == 11) {
            str = this.k;
            this.k = null;
        } else if (iR == 15) {
            str = Long.toString(this.g);
        } else if (iR == 16) {
            str = new String(this.e, this.d, this.i);
            this.d += this.i;
        } else {
            StringBuilder sb = new StringBuilder("Expected a string but was ");
            sb.append(f());
            sb.append(p());
            throw new IllegalStateException(sb.toString());
        }
        this.b = 0;
        int[] iArr = this.f190o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public boolean j() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 5) {
            this.b = 0;
            int[] iArr = this.f190o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iR == 6) {
            this.b = 0;
            int[] iArr2 = this.f190o;
            int i2 = this.m - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        StringBuilder sb = new StringBuilder("Expected a boolean but was ");
        sb.append(f());
        sb.append(p());
        throw new IllegalStateException(sb.toString());
    }

    public void k() throws IOException {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 7) {
            this.b = 0;
            int[] iArr = this.f190o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        StringBuilder sb = new StringBuilder("Expected null but was ");
        sb.append(f());
        sb.append(p());
        throw new IllegalStateException(sb.toString());
    }

    public double m() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 15) {
            this.b = 0;
            int[] iArr = this.f190o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.g;
        }
        if (iR == 16) {
            this.k = new String(this.e, this.d, this.i);
            this.d += this.i;
        } else if (iR == 8 || iR == 9) {
            this.k = d(iR == 8 ? '\'' : '\"');
        } else if (iR == 10) {
            this.k = v();
        } else if (iR != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(f());
            sb.append(p());
            throw new IllegalStateException(sb.toString());
        }
        this.b = 11;
        double d = Double.parseDouble(this.k);
        if (!this.c && (Double.isNaN(d) || Double.isInfinite(d))) {
            StringBuilder sb2 = new StringBuilder("JSON forbids NaN and infinities: ");
            sb2.append(d);
            sb2.append(p());
            throw new gv(sb2.toString());
        }
        this.k = null;
        this.b = 0;
        int[] iArr2 = this.f190o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public long l() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 15) {
            this.b = 0;
            int[] iArr = this.f190o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.g;
        }
        if (iR == 16) {
            this.k = new String(this.e, this.d, this.i);
            this.d += this.i;
        } else if (iR == 8 || iR == 9 || iR == 10) {
            if (iR == 10) {
                this.k = v();
            } else {
                this.k = d(iR == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.k);
                this.b = 0;
                int[] iArr2 = this.f190o;
                int i2 = this.m - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder sb = new StringBuilder("Expected a long but was ");
            sb.append(f());
            sb.append(p());
            throw new IllegalStateException(sb.toString());
        }
        this.b = 11;
        double d = Double.parseDouble(this.k);
        long j2 = (long) d;
        if (j2 != d) {
            StringBuilder sb2 = new StringBuilder("Expected a long but was ");
            sb2.append(this.k);
            sb2.append(p());
            throw new NumberFormatException(sb2.toString());
        }
        this.k = null;
        this.b = 0;
        int[] iArr3 = this.f190o;
        int i3 = this.m - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    private String d(char c) throws IOException {
        char[] cArr = this.e;
        StringBuilder sb = null;
        while (true) {
            int i = this.d;
            int i2 = this.h;
            int i3 = i;
            while (true) {
                if (i3 < i2) {
                    int i4 = i3 + 1;
                    char c2 = cArr[i3];
                    if (c2 == c) {
                        this.d = i4;
                        int i5 = (i4 - i) - 1;
                        if (sb == null) {
                            return new String(cArr, i, i5);
                        }
                        sb.append(cArr, i, i5);
                        return sb.toString();
                    }
                    if (c2 == '\\') {
                        this.d = i4;
                        int i6 = i4 - i;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i6 << 1, 16));
                        }
                        sb.append(cArr, i, i6 - 1);
                        sb.append(A());
                    } else {
                        if (c2 == '\n') {
                            this.j++;
                            this.f = i4;
                        }
                        i3 = i4;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i3 - i) << 1, 16));
                    }
                    sb.append(cArr, i, i3 - i);
                    this.d = i3;
                    if (!b(1)) {
                        throw e("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
    
        y();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String v() throws java.io.IOException {
        /*
            r5 = this;
            r0 = 0
        L1:
            r1 = 0
            r2 = r1
        L3:
            int r3 = r5.d
            int r3 = r3 + r2
            int r4 = r5.h
            if (r3 >= r4) goto L4c
            char[] r4 = r5.e
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5a
            r4 = 10
            if (r3 == r4) goto L5a
            r4 = 12
            if (r3 == r4) goto L5a
            r4 = 13
            if (r3 == r4) goto L5a
            r4 = 32
            if (r3 == r4) goto L5a
            r4 = 35
            if (r3 == r4) goto L48
            r4 = 44
            if (r3 == r4) goto L5a
            r4 = 47
            if (r3 == r4) goto L48
            r4 = 61
            if (r3 == r4) goto L48
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5a
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5a
            r4 = 58
            if (r3 == r4) goto L5a
            r4 = 59
            if (r3 == r4) goto L48
            switch(r3) {
                case 91: goto L5a;
                case 92: goto L48;
                case 93: goto L5a;
                default: goto L45;
            }
        L45:
            int r2 = r2 + 1
            goto L3
        L48:
            r5.y()
            goto L5a
        L4c:
            char[] r3 = r5.e
            int r3 = r3.length
            if (r2 >= r3) goto L5c
            int r3 = r2 + 1
            boolean r3 = r5.b(r3)
            if (r3 == 0) goto L5a
            goto L3
        L5a:
            r1 = r2
            goto L7c
        L5c:
            if (r0 != 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L69:
            char[] r3 = r5.e
            int r4 = r5.d
            r0.append(r3, r4, r2)
            int r3 = r5.d
            int r3 = r3 + r2
            r5.d = r3
            r2 = 1
            boolean r2 = r5.b(r2)
            if (r2 != 0) goto L1
        L7c:
            if (r0 != 0) goto L88
            java.lang.String r0 = new java.lang.String
            char[] r2 = r5.e
            int r3 = r5.d
            r0.<init>(r2, r3, r1)
            goto L93
        L88:
            char[] r2 = r5.e
            int r3 = r5.d
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L93:
            int r2 = r5.d
            int r2 = r2 + r1
            r5.d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gt.v():java.lang.String");
    }

    private void a(char c) throws IOException {
        char[] cArr = this.e;
        while (true) {
            int i = this.d;
            int i2 = this.h;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.d = i3;
                        return;
                    }
                    if (c2 == '\\') {
                        this.d = i3;
                        A();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.j++;
                            this.f = i3;
                        }
                        i = i3;
                    }
                } else {
                    this.d = i;
                    if (!b(1)) {
                        throw e("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
    
        y();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void x() throws java.io.IOException {
        /*
            r3 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r3.d
            int r1 = r1 + r0
            int r2 = r3.h
            if (r1 >= r2) goto L4f
            char[] r2 = r3.e
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L49
            r2 = 10
            if (r1 == r2) goto L49
            r2 = 12
            if (r1 == r2) goto L49
            r2 = 13
            if (r1 == r2) goto L49
            r2 = 32
            if (r1 == r2) goto L49
            r2 = 35
            if (r1 == r2) goto L46
            r2 = 44
            if (r1 == r2) goto L49
            r2 = 47
            if (r1 == r2) goto L46
            r2 = 61
            if (r1 == r2) goto L46
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L49
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L49
            r2 = 58
            if (r1 == r2) goto L49
            r2 = 59
            if (r1 == r2) goto L46
            switch(r1) {
                case 91: goto L49;
                case 92: goto L46;
                case 93: goto L49;
                default: goto L43;
            }
        L43:
            int r0 = r0 + 1
            goto L1
        L46:
            r3.y()
        L49:
            int r1 = r3.d
            int r1 = r1 + r0
            r3.d = r1
            return
        L4f:
            r3.d = r1
            r0 = 1
            boolean r0 = r3.b(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gt.x():void");
    }

    public int o() throws Throwable {
        int iR = this.b;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 15) {
            long j = this.g;
            int i = (int) j;
            if (j != i) {
                StringBuilder sb = new StringBuilder("Expected an int but was ");
                sb.append(this.g);
                sb.append(p());
                throw new NumberFormatException(sb.toString());
            }
            this.b = 0;
            int[] iArr = this.f190o;
            int i2 = this.m - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iR == 16) {
            this.k = new String(this.e, this.d, this.i);
            this.d += this.i;
        } else if (iR == 8 || iR == 9 || iR == 10) {
            if (iR == 10) {
                this.k = v();
            } else {
                this.k = d(iR == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.k);
                this.b = 0;
                int[] iArr2 = this.f190o;
                int i4 = this.m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder sb2 = new StringBuilder("Expected an int but was ");
            sb2.append(f());
            sb2.append(p());
            throw new IllegalStateException(sb2.toString());
        }
        this.b = 11;
        double d = Double.parseDouble(this.k);
        int i5 = (int) d;
        if (i5 != d) {
            StringBuilder sb3 = new StringBuilder("Expected an int but was ");
            sb3.append(this.k);
            sb3.append(p());
            throw new NumberFormatException(sb3.toString());
        }
        this.k = null;
        this.b = 0;
        int[] iArr3 = this.f190o;
        int i6 = this.m - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b = 0;
        this.n[0] = 8;
        this.m = 1;
        this.a.close();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void n() throws Throwable {
        int i = 0;
        do {
            int iR = this.b;
            if (iR == 0) {
                iR = r();
            }
            switch (iR) {
                case 1:
                    c(3);
                    i++;
                    this.b = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.l[this.m - 1] = null;
                    }
                    this.m--;
                    i--;
                    this.b = 0;
                    break;
                case 3:
                    c(1);
                    i++;
                    this.b = 0;
                    break;
                case 4:
                    this.m--;
                    i--;
                    this.b = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.b = 0;
                    break;
                case 8:
                    a('\'');
                    this.b = 0;
                    break;
                case 9:
                    a('\"');
                    this.b = 0;
                    break;
                case 10:
                    x();
                    this.b = 0;
                    break;
                case 12:
                    a('\'');
                    if (i == 0) {
                        this.l[this.m - 1] = "<skipped>";
                    }
                    this.b = 0;
                    break;
                case 13:
                    a('\"');
                    if (i == 0) {
                        this.l[this.m - 1] = "<skipped>";
                    }
                    this.b = 0;
                    break;
                case 14:
                    x();
                    if (i == 0) {
                        this.l[this.m - 1] = "<skipped>";
                    }
                    this.b = 0;
                    break;
                case 16:
                    this.d += this.i;
                    this.b = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.f190o;
        int i2 = this.m - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    private void c(int i) {
        int i2 = this.m;
        int[] iArr = this.n;
        if (i2 == iArr.length) {
            int i3 = i2 << 1;
            this.n = Arrays.copyOf(iArr, i3);
            this.f190o = Arrays.copyOf(this.f190o, i3);
            this.l = (String[]) Arrays.copyOf(this.l, i3);
        }
        int[] iArr2 = this.n;
        int i4 = this.m;
        this.m = i4 + 1;
        iArr2[i4] = i;
    }

    private boolean b(int i) throws Throwable {
        int i2;
        int i3;
        char[] cArr = this.e;
        int i4 = this.f;
        int i5 = this.d;
        this.f = i4 - i5;
        int i6 = this.h;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.h = i7;
            try {
                Object[] objArr = {cArr, Integer.valueOf(i5), cArr, 0, Integer.valueOf(i7)};
                Object[] objArr2 = new Object[1];
                D("\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{0, 16, 13, 0}, true, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                D("\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{16, 9, 0, 3}, false, objArr3);
                cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } else {
            this.h = 0;
        }
        this.d = 0;
        do {
            Reader reader = this.a;
            int i8 = this.h;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.h + i9;
            this.h = i2;
            if (this.j == 0 && (i3 = this.f) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.d++;
                this.f = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private int a(boolean z) throws Throwable {
        char[] cArr = this.e;
        int i = this.d;
        int i2 = this.h;
        while (true) {
            if (i == i2) {
                this.d = i;
                if (!b(1)) {
                    if (!z) {
                        return -1;
                    }
                    StringBuilder sb = new StringBuilder("End of input");
                    sb.append(p());
                    throw new EOFException(sb.toString());
                }
                i = this.d;
                i2 = this.h;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.j++;
                this.f = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.d = i3;
                    if (i3 == i2) {
                        this.d = i;
                        boolean zB = b(2);
                        this.d++;
                        if (!zB) {
                            return c;
                        }
                    }
                    y();
                    int i4 = this.d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.d = i4 + 1;
                        if (!d("*/")) {
                            throw e("Unterminated comment");
                        }
                        i = this.d + 2;
                        i2 = this.h;
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.d = i4 + 1;
                        B();
                        i = this.d;
                        i2 = this.h;
                    }
                } else {
                    if (c != '#') {
                        this.d = i3;
                        return c;
                    }
                    this.d = i3;
                    y();
                    B();
                    i = this.d;
                    i2 = this.h;
                }
            }
            i = i3;
        }
    }

    private void y() throws IOException {
        if (!this.c) {
            throw e("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void B() throws IOException {
        char c;
        do {
            if (this.d >= this.h && !b(1)) {
                return;
            }
            char[] cArr = this.e;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            c = cArr[i];
            if (c == '\n') {
                this.j++;
                this.f = i2;
                return;
            }
        } while (c != '\r');
    }

    private boolean d(String str) throws IOException {
        int i;
        int length = str.length();
        while (true) {
            if (this.d + length > this.h && !b(length)) {
                return false;
            }
            char[] cArr = this.e;
            int i2 = this.d;
            if (cArr[i2] != '\n') {
                while (i < length) {
                    i = this.e[this.d + i] == str.charAt(i) ? i + 1 : 0;
                }
                return true;
            }
            this.j++;
            this.f = i2 + 1;
            this.d++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(p());
        return sb.toString();
    }

    final String p() {
        int i = this.j;
        int i2 = this.d;
        int i3 = this.f;
        StringBuilder sb = new StringBuilder(" at line ");
        sb.append(i + 1);
        sb.append(" column ");
        sb.append((i2 - i3) + 1);
        sb.append(" path ");
        sb.append(t());
        return sb.toString();
    }

    private String c(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.m;
            if (i < i2) {
                int i3 = this.n[i];
                if (i3 == 1 || i3 == 2) {
                    int i4 = this.f190o[i];
                    if (z && i4 > 0 && i == i2 - 1) {
                        i4--;
                    }
                    sb.append('[');
                    sb.append(i4);
                    sb.append(']');
                } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                    sb.append('.');
                    String str = this.l[i];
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

    public String s() {
        return c(true);
    }

    public String t() {
        return c(false);
    }

    private char A() throws IOException {
        int i;
        if (this.d == this.h && !b(1)) {
            throw e("Unterminated escape sequence");
        }
        char[] cArr = this.e;
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.j++;
            this.f = i3;
        } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c == 'u') {
                if (i2 + 5 > this.h && !b(4)) {
                    throw e("Unterminated escape sequence");
                }
                int i4 = this.d;
                char c2 = 0;
                for (int i5 = i4; i5 < i4 + 4; i5++) {
                    char c3 = this.e[i5];
                    char c4 = (char) (c2 << 4);
                    if (c3 >= '0' && c3 <= '9') {
                        i = c3 - '0';
                    } else if (c3 >= 'a' && c3 <= 'f') {
                        i = c3 - 'W';
                    } else {
                        if (c3 < 'A' || c3 > 'F') {
                            throw new NumberFormatException("\\u".concat(new String(this.e, this.d, 4)));
                        }
                        i = c3 - '7';
                    }
                    c2 = (char) (c4 + i);
                }
                this.d += 4;
                return c2;
            }
            throw e("Invalid escape sequence");
        }
        return c;
    }

    private IOException e(String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(p());
        throw new gv(sb.toString());
    }

    private void z() throws Throwable {
        a(true);
        int i = this.d;
        this.d = i - 1;
        if (i + 4 <= this.h || b(5)) {
            int i2 = this.d;
            char[] cArr = this.e;
            if (cArr[i2] == ')' && cArr[i2 + 1] == ']' && cArr[i2 + 2] == '}' && cArr[i2 + 3] == '\'' && cArr[i2 + 4] == '\n') {
                this.d = i2 + 5;
            }
        }
    }

    static {
        init$0();
        w();
        fr.d = new fr() { // from class: com.facetec.sdk.gt.5
            @Override // com.facetec.sdk.fr
            public final void a(gt gtVar) throws Throwable {
                if (gtVar instanceof fz) {
                    fz fzVar = (fz) gtVar;
                    fzVar.e(gs.NAME);
                    Map.Entry entry = (Map.Entry) ((Iterator) fzVar.h()).next();
                    fzVar.e(entry.getValue());
                    fzVar.e(new ex((String) entry.getKey()));
                    return;
                }
                int iR = gtVar.b;
                if (iR == 0) {
                    iR = gtVar.r();
                }
                if (iR == 13) {
                    gtVar.b = 9;
                    return;
                }
                if (iR == 12) {
                    gtVar.b = 8;
                } else {
                    if (iR == 14) {
                        gtVar.b = 10;
                        return;
                    }
                    StringBuilder sb = new StringBuilder("Expected a name but was ");
                    sb.append(gtVar.f());
                    sb.append(gtVar.p());
                    throw new IllegalStateException(sb.toString());
                }
            }
        };
    }
}
