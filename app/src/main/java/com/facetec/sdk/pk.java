package com.facetec.sdk;

import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.MediaPeriodQueue;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.dynatrace.android.agent.events.eventsapi.EnrichmentAttributesGenerator;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.Typography;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
public final class pk implements pj, pr, Cloneable, ByteChannel {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] a;
    private static char d;
    private static char e;
    private static char g;
    private static char j;
    long b;

    @Nullable
    qc c;

    private static String $$c(byte b, int i, int i2) {
        int i3 = (i2 * 2) + 112;
        int i4 = (i * 2) + 4;
        int i5 = b * 2;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i5 + 1];
        int i6 = -1;
        if (bArr == null) {
            i3 = i5 + i3;
            i4++;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i3;
            if (i6 == i5) {
                return new String(bArr2, 0);
            }
            i3 += bArr[i4];
            i4++;
        }
    }

    static {
        init$0();
        s();
        a = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    }

    static void init$0() {
        $$a = new byte[]{19, -95, -85, 74};
        $$b = 209;
    }

    static void s() {
        d = (char) 55484;
        e = (char) 10431;
        g = (char) 7626;
        j = (char) 14498;
    }

    @Override // com.facetec.sdk.pr
    public final boolean b() {
        return this.b == 0;
    }

    @Override // com.facetec.sdk.pj, com.facetec.sdk.pr
    public final pk c() {
        return this;
    }

    @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final long e() {
        return this.b;
    }

    @Override // com.facetec.sdk.pj, com.facetec.sdk.qa, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // com.facetec.sdk.pj
    public final /* bridge */ /* synthetic */ pj t() throws IOException {
        return this;
    }

    private static void r(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        ho hoVar = new ho();
        char[] cArr = new char[charArray.length];
        hoVar.b = 0;
        char[] cArr2 = new char[2];
        while (hoVar.b < charArray.length) {
            cArr2[0] = charArray[hoVar.b];
            cArr2[1] = charArray[hoVar.b + 1];
            int i2 = 58224;
            for (int i3 = 0; i3 < 16; i3++) {
                char c = cArr2[1];
                char c2 = cArr2[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf(((c2 << 4) + ((char) (((long) g) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c2 >>> 5), Integer.valueOf(j)};
                    int i4 = c2 + i2;
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        objD = al.c((char) TextUtils.indexOf("", ""), 210 - Process.getGidForName(""), View.MeasureSpec.getSize(0) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr2[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr2[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) d) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(e)};
                    int i5 = cCharValue + i2;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getTapTimeout() >> 16) + Primes.SMALL_FACTOR_LIMIT, 23 - View.getDefaultSize(0, 0), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr2[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i2 -= 40503;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr[hoVar.b] = cArr2[0];
            cArr[hoVar.b + 1] = cArr2[1];
            Object[] objArr4 = {hoVar, hoVar};
            Object objD3 = al.d(-2113314280);
            if (objD3 == null) {
                byte b = (byte) 0;
                objD3 = al.c((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 31542), (Process.myTid() >> 22) + 1913, KeyEvent.normalizeMetaState(0) + 23, 635836640, false, $$c(b, b, b), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr, 0, i);
    }

    @Override // com.facetec.sdk.pr
    public final void b(long j2) throws EOFException {
        if (this.b < j2) {
            throw new EOFException();
        }
    }

    public final pk b(pk pkVar, long j2, long j3) {
        if (pkVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        qd.b(this.b, j2, j3);
        if (j3 == 0) {
            return this;
        }
        pkVar.b += j3;
        qc qcVar = this.c;
        while (j2 >= qcVar.a - qcVar.e) {
            j2 -= (long) (qcVar.a - qcVar.e);
            qcVar = qcVar.j;
        }
        while (j3 > 0) {
            qc qcVarB = qcVar.b();
            qcVarB.e = (int) (((long) qcVarB.e) + j2);
            qcVarB.a = Math.min(qcVarB.e + ((int) j3), qcVarB.a);
            qc qcVar2 = pkVar.c;
            if (qcVar2 == null) {
                qcVarB.i = qcVarB;
                qcVarB.j = qcVarB;
                pkVar.c = qcVarB;
            } else {
                qcVar2.i.b(qcVarB);
            }
            j3 -= (long) (qcVarB.a - qcVarB.e);
            qcVar = qcVar.j;
            j2 = 0;
        }
        return this;
    }

    public final long a() {
        long j2 = this.b;
        if (j2 == 0) {
            return 0L;
        }
        qc qcVar = this.c.i;
        return (qcVar.a >= 8192 || !qcVar.b) ? j2 : j2 - ((long) (qcVar.a - qcVar.e));
    }

    @Override // com.facetec.sdk.pr
    public final byte j() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        qc qcVar = this.c;
        int i = qcVar.e;
        int i2 = qcVar.a;
        int i3 = i + 1;
        byte b = qcVar.d[i];
        this.b--;
        if (i3 == i2) {
            this.c = qcVar.e();
            py.b(qcVar);
        } else {
            qcVar.e = i3;
        }
        return b;
    }

    public final byte d(long j2) {
        qd.b(this.b, j2, 1L);
        long j3 = this.b;
        if (j3 - j2 <= j2) {
            long j4 = j2 - j3;
            qc qcVar = this.c;
            do {
                qcVar = qcVar.i;
                j4 += (long) (qcVar.a - qcVar.e);
            } while (j4 < 0);
            return qcVar.d[qcVar.e + ((int) j4)];
        }
        qc qcVar2 = this.c;
        while (true) {
            long j5 = qcVar2.a - qcVar2.e;
            if (j2 >= j5) {
                j2 -= j5;
                qcVar2 = qcVar2.j;
            } else {
                return qcVar2.d[qcVar2.e + ((int) j2)];
            }
        }
    }

    @Override // com.facetec.sdk.pr
    public final short g() {
        int iJ;
        int iJ2;
        if (this.b < 2) {
            StringBuilder sb = new StringBuilder("size < 2: ");
            sb.append(this.b);
            throw new IllegalStateException(sb.toString());
        }
        qc qcVar = this.c;
        int i = qcVar.e;
        int i2 = qcVar.a;
        if (i2 - i < 2) {
            iJ = (j() & 255) << 8;
            iJ2 = j() & 255;
        } else {
            byte[] bArr = qcVar.d;
            byte b = bArr[i];
            int i3 = i + 2;
            byte b2 = bArr[i + 1];
            this.b -= 2;
            if (i3 == i2) {
                this.c = qcVar.e();
                py.b(qcVar);
            } else {
                qcVar.e = i3;
            }
            iJ = b2 & 255;
            iJ2 = (b & 255) << 8;
        }
        return (short) (iJ | iJ2);
    }

    @Override // com.facetec.sdk.pr
    public final int f() {
        int iJ;
        int iJ2;
        if (this.b < 4) {
            StringBuilder sb = new StringBuilder("size < 4: ");
            sb.append(this.b);
            throw new IllegalStateException(sb.toString());
        }
        qc qcVar = this.c;
        int i = qcVar.e;
        int i2 = qcVar.a;
        if (i2 - i < 4) {
            iJ = ((j() & 255) << 24) | ((j() & 255) << 16) | ((j() & 255) << 8);
            iJ2 = j() & 255;
        } else {
            byte[] bArr = qcVar.d;
            byte b = bArr[i];
            byte b2 = bArr[i + 1];
            byte b3 = bArr[i + 2];
            int i3 = i + 4;
            byte b4 = bArr[i + 3];
            this.b -= 4;
            if (i3 == i2) {
                this.c = qcVar.e();
                py.b(qcVar);
            } else {
                qcVar.e = i3;
            }
            iJ = b4 & 255;
            iJ2 = ((b2 & 255) << 16) | ((b & 255) << 24) | ((b3 & 255) << 8);
        }
        return iJ | iJ2;
    }

    @Override // com.facetec.sdk.pr
    public final short i() {
        return qd.e(g());
    }

    @Override // com.facetec.sdk.pr
    public final int h() {
        return qd.b(f());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[EDGE_INSN: B:43:0x009c->B:37:0x009c BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // com.facetec.sdk.pr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long l() {
        /*
            r14 = this;
            long r0 = r14.b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La3
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            com.facetec.sdk.qc r6 = r14.c
            byte[] r7 = r6.d
            int r8 = r6.e
            int r9 = r6.a
        L13:
            if (r8 >= r9) goto L88
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L37
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-87)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6c
            r11 = 70
            if (r10 > r11) goto L6c
            int r11 = r10 + (-55)
        L37:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L47
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L47:
            com.facetec.sdk.pk r0 = new com.facetec.sdk.pk
            r0.<init>()
            com.facetec.sdk.pk r0 = r0.h(r4)
            com.facetec.sdk.pk r0 = r0.g(r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Number too large: "
            r1.<init>(r2)
            java.lang.String r0 = r0.k()
            r1.append(r0)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L6c:
            if (r0 == 0) goto L70
            r1 = 1
            goto L88
        L70:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            r0.<init>(r1)
            java.lang.String r1 = java.lang.Integer.toHexString(r10)
            r0.append(r1)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L88:
            if (r8 != r9) goto L94
            com.facetec.sdk.qc r7 = r6.e()
            r14.c = r7
            com.facetec.sdk.py.b(r6)
            goto L96
        L94:
            r6.e = r8
        L96:
            if (r1 != 0) goto L9c
            com.facetec.sdk.qc r6 = r14.c
            if (r6 != 0) goto Lb
        L9c:
            long r1 = r14.b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.b = r1
            return r4
        La3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pk.l():long");
    }

    public final pq o() {
        return new pq(n());
    }

    @Override // com.facetec.sdk.pr
    public final pq a(long j2) throws EOFException {
        return new pq(i(j2));
    }

    public final String k() {
        try {
            return d(this.b, qd.e);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    private String n(long j2) throws EOFException {
        return d(j2, qd.e);
    }

    @Override // com.facetec.sdk.pr
    public final String d(Charset charset) {
        try {
            return d(this.b, charset);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    private String d(long j2, Charset charset) throws EOFException {
        qd.b(this.b, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j2)));
        }
        if (j2 == 0) {
            return "";
        }
        qc qcVar = this.c;
        if (((long) qcVar.e) + j2 > qcVar.a) {
            return new String(i(j2), charset);
        }
        String str = new String(qcVar.d, qcVar.e, (int) j2, charset);
        qcVar.e = (int) (((long) qcVar.e) + j2);
        this.b -= j2;
        if (qcVar.e == qcVar.a) {
            this.c = qcVar.e();
            py.b(qcVar);
        }
        return str;
    }

    @Override // com.facetec.sdk.pr
    public final String m() throws EOFException {
        return e(Long.MAX_VALUE);
    }

    @Override // com.facetec.sdk.pr
    public final String e(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j2)));
        }
        long j3 = j2 != Long.MAX_VALUE ? j2 + 1 : Long.MAX_VALUE;
        long jC = c((byte) 10, 0L, j3);
        if (jC != -1) {
            return c(jC);
        }
        if (j3 < e() && d(j3 - 1) == 13 && d(j3) == 10) {
            return c(j3);
        }
        pk pkVar = new pk();
        b(pkVar, 0L, Math.min(32L, e()));
        StringBuilder sb = new StringBuilder("\\n not found: limit=");
        sb.append(Math.min(e(), j2));
        sb.append(" content=");
        sb.append(pkVar.o().a());
        sb.append(Typography.ellipsis);
        throw new EOFException(sb.toString());
    }

    final String c(long j2) throws EOFException {
        if (j2 > 0) {
            long j3 = j2 - 1;
            if (d(j3) == 13) {
                String strN = n(j3);
                g(2L);
                return strN;
            }
        }
        String strN2 = n(j2);
        g(1L);
        return strN2;
    }

    public final byte[] n() {
        try {
            return i(this.b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.facetec.sdk.pr
    public final byte[] i(long j2) throws Throwable {
        qd.b(this.b, 0L, j2);
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j2)));
        }
        byte[] bArr = new byte[(int) j2];
        d(bArr);
        return bArr;
    }

    @Override // com.facetec.sdk.pr
    public final void d(byte[] bArr) throws Throwable {
        int i = 0;
        while (i < bArr.length) {
            int iC = c(bArr, i, bArr.length - i);
            if (iC == -1) {
                throw new EOFException();
            }
            i += iC;
        }
    }

    public final int c(byte[] bArr, int i, int i2) throws Throwable {
        qd.b(bArr.length, i, i2);
        qc qcVar = this.c;
        if (qcVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, qcVar.a - qcVar.e);
        try {
            Object[] objArr = {qcVar.d, Integer.valueOf(qcVar.e), bArr, Integer.valueOf(i), Integer.valueOf(iMin)};
            Object[] objArr2 = new Object[1];
            r("둪\ueae7뉀쯋\u0083踵鄥쯀懶࣫셊\u2fd9쌆⌵䄝븸", 16 - ((Process.getThreadPriority(0) + 20) >> 6), objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            r("鉤ⶊ\uecfd校侫ퟘ♭ᶙ형\ued57", 9 - (ViewConfiguration.getTouchSlop() >> 8), objArr3);
            cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
            qcVar.e += iMin;
            this.b -= (long) iMin;
            if (qcVar.e == qcVar.a) {
                this.c = qcVar.e();
                py.b(qcVar);
            }
            return iMin;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) throws IOException {
        qc qcVar = this.c;
        if (qcVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), qcVar.a - qcVar.e);
        byteBuffer.put(qcVar.d, qcVar.e, iMin);
        qcVar.e += iMin;
        this.b -= (long) iMin;
        if (qcVar.e == qcVar.a) {
            this.c = qcVar.e();
            py.b(qcVar);
        }
        return iMin;
    }

    public final void q() {
        try {
            g(this.b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.facetec.sdk.pr
    public final void g(long j2) throws EOFException {
        while (j2 > 0) {
            if (this.c == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j2, r0.a - this.c.e);
            long j3 = iMin;
            this.b -= j3;
            j2 -= j3;
            this.c.e += iMin;
            if (this.c.e == this.c.a) {
                qc qcVar = this.c;
                this.c = qcVar.e();
                py.b(qcVar);
            }
        }
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final pk b(pq pqVar) {
        if (pqVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        pqVar.b(this);
        return this;
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final pk c(String str) {
        return e(str, 0, str.length());
    }

    public final pk e(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            StringBuilder sb = new StringBuilder("endIndex < beginIndex: ");
            sb.append(i2);
            sb.append(" < ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > str.length()) {
            StringBuilder sb2 = new StringBuilder("endIndex > string.length: ");
            sb2.append(i2);
            sb2.append(" > ");
            sb2.append(str.length());
            throw new IllegalArgumentException(sb2.toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                qc qcVarC = c(1);
                byte[] bArr = qcVarC.d;
                int i3 = qcVarC.a - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = (i3 + i) - qcVarC.a;
                qcVarC.a += i5;
                this.b += (long) i5;
            } else {
                if (cCharAt2 < 2048) {
                    g((cCharAt2 >> 6) | 192);
                    g((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    g((cCharAt2 >> '\f') | 224);
                    g(((cCharAt2 >> 6) & 63) | 128);
                    g((cCharAt2 & '?') | 128);
                } else {
                    int i6 = i + 1;
                    char cCharAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        g(63);
                        i = i6;
                    } else {
                        int i7 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        g((i7 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        g(((i7 >> 12) & 63) | 128);
                        g(((i7 >> 6) & 63) | 128);
                        g((i7 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public final pk d(int i) {
        if (i < 128) {
            g(i);
        } else if (i < 2048) {
            g((i >> 6) | 192);
            g((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                g(63);
            } else {
                g((i >> 12) | 224);
                g(((i >> 6) & 63) | 128);
                g((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            g((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            g(((i >> 12) & 63) | 128);
            g(((i >> 6) & 63) | 128);
            g((i & 63) | 128);
        } else {
            StringBuilder sb = new StringBuilder("Unexpected code point: ");
            sb.append(Integer.toHexString(i));
            throw new IllegalArgumentException(sb.toString());
        }
        return this;
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final pk c(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return e(bArr, 0, bArr.length);
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final pk e(byte[] bArr, int i, int i2) throws Throwable {
        int i3 = i;
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = i2;
        qd.b(bArr.length, i3, j2);
        int i4 = i2 + i3;
        while (i3 < i4) {
            qc qcVarC = c(1);
            int iMin = Math.min(i4 - i3, 8192 - qcVarC.a);
            try {
                Object[] objArr = {bArr, Integer.valueOf(i3), qcVarC.d, Integer.valueOf(qcVarC.a), Integer.valueOf(iMin)};
                Object[] objArr2 = new Object[1];
                r("둪\ueae7뉀쯋\u0083踵鄥쯀懶࣫셊\u2fd9쌆⌵䄝븸", 15 - Process.getGidForName(""), objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                r("鉤ⶊ\uecfd校侫ퟘ♭ᶙ형\ued57", View.resolveSizeAndState(0, 0, 0) + 9, objArr3);
                cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                i3 += iMin;
                qcVarC.a += iMin;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        this.b += j2;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            qc qcVarC = c(1);
            int iMin = Math.min(i, 8192 - qcVarC.a);
            byteBuffer.get(qcVarC.d, qcVarC.a, iMin);
            i -= iMin;
            qcVarC.a += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    public final long e(pz pzVar) throws IOException {
        if (pzVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = 0;
        while (true) {
            long jB = pzVar.b(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jB == -1) {
                return j2;
            }
            j2 += jB;
        }
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final pk g(int i) {
        qc qcVarC = c(1);
        byte[] bArr = qcVarC.d;
        int i2 = qcVarC.a;
        qcVarC.a = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final pk j(int i) {
        qc qcVarC = c(2);
        byte[] bArr = qcVarC.d;
        int i2 = qcVarC.a;
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
        qcVarC.a = i2 + 2;
        this.b += 2;
        return this;
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final pk h(int i) {
        qc qcVarC = c(4);
        byte[] bArr = qcVarC.d;
        int i2 = qcVarC.a;
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
        qcVarC.a = i2 + 4;
        this.b += 4;
        return this;
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final pk l(long j2) {
        boolean z;
        if (j2 == 0) {
            return g(48);
        }
        if (j2 < 0) {
            j2 = -j2;
            if (j2 < 0) {
                return c("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        int i = j2 < 100000000 ? j2 < RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT ? j2 < 100 ? j2 < 10 ? 1 : 2 : j2 < 1000 ? 3 : 4 : j2 < 1000000 ? j2 < 100000 ? 5 : 6 : j2 < 10000000 ? 7 : 8 : j2 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j2 < 10000000000L ? j2 < C.NANOS_PER_SECOND ? 9 : 10 : j2 < 100000000000L ? 11 : 12 : j2 < 1000000000000000L ? j2 < 10000000000000L ? 13 : j2 < 100000000000000L ? 14 : 15 : j2 < 100000000000000000L ? j2 < 10000000000000000L ? 16 : 17 : j2 < EnrichmentAttributesGenerator.SEND_NOW_PLACEHOLDER ? 18 : 19;
        if (z) {
            i++;
        }
        qc qcVarC = c(i);
        byte[] bArr = qcVarC.d;
        int i2 = qcVarC.a + i;
        while (j2 != 0) {
            i2--;
            bArr[i2] = a[(int) (j2 % 10)];
            j2 /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        qcVarC.a += i;
        this.b += (long) i;
        return this;
    }

    @Override // com.facetec.sdk.pj
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final pk h(long j2) {
        if (j2 == 0) {
            return g(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        qc qcVarC = c(iNumberOfTrailingZeros);
        byte[] bArr = qcVarC.d;
        int i = qcVarC.a;
        for (int i2 = (qcVarC.a + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = a[(int) (15 & j2)];
            j2 >>>= 4;
        }
        qcVarC.a += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    final qc c(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        qc qcVar = this.c;
        if (qcVar == null) {
            qc qcVarC = py.c();
            this.c = qcVarC;
            qcVarC.i = qcVarC;
            qcVarC.j = qcVarC;
            return qcVarC;
        }
        qc qcVar2 = qcVar.i;
        return (qcVar2.a + i > 8192 || !qcVar2.b) ? qcVar2.b(py.c()) : qcVar2;
    }

    @Override // com.facetec.sdk.qa
    public final void c(pk pkVar, long j2) throws Throwable {
        qc qcVarB;
        if (pkVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (pkVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        qd.b(pkVar.b, 0L, j2);
        long j3 = j2;
        while (j3 > 0) {
            if (j3 < pkVar.c.a - pkVar.c.e) {
                qc qcVar = this.c;
                qc qcVar2 = qcVar != null ? qcVar.i : null;
                if (qcVar2 != null && qcVar2.b) {
                    if ((((long) qcVar2.a) + j3) - ((long) (qcVar2.c ? 0 : qcVar2.e)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        pkVar.c.d(qcVar2, (int) j3);
                        pkVar.b -= j3;
                        this.b += j3;
                        return;
                    }
                }
                qc qcVar3 = pkVar.c;
                int i = (int) j3;
                if (i <= 0 || i > qcVar3.a - qcVar3.e) {
                    throw new IllegalArgumentException();
                }
                if (i >= 1024) {
                    qcVarB = qcVar3.b();
                } else {
                    qc qcVarC = py.c();
                    try {
                        Object[] objArr = {qcVar3.d, Integer.valueOf(qcVar3.e), qcVarC.d, 0, Integer.valueOf(i)};
                        Object[] objArr2 = new Object[1];
                        r("둪\ueae7뉀쯋\u0083踵鄥쯀懶࣫셊\u2fd9쌆⌵䄝븸", Gravity.getAbsoluteGravity(0, 0) + 16, objArr2);
                        Class<?> cls = Class.forName((String) objArr2[0]);
                        Object[] objArr3 = new Object[1];
                        r("鉤ⶊ\uecfd校侫ퟘ♭ᶙ형\ued57", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 8, objArr3);
                        cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                        qcVarB = qcVarC;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                qcVarB.a = qcVarB.e + i;
                qcVar3.e += i;
                qcVar3.i.b(qcVarB);
                pkVar.c = qcVarB;
            }
            qc qcVar4 = pkVar.c;
            long j4 = qcVar4.a - qcVar4.e;
            pkVar.c = qcVar4.e();
            qc qcVar5 = this.c;
            if (qcVar5 == null) {
                this.c = qcVar4;
                qcVar4.i = qcVar4;
                qcVar4.j = qcVar4;
            } else {
                qc qcVarB2 = qcVar5.i.b(qcVar4);
                if (qcVarB2.i == qcVarB2) {
                    throw new IllegalStateException();
                }
                if (qcVarB2.i.b) {
                    int i2 = qcVarB2.a - qcVarB2.e;
                    if (i2 <= (8192 - qcVarB2.i.a) + (qcVarB2.i.c ? 0 : qcVarB2.i.e)) {
                        qcVarB2.d(qcVarB2.i, i2);
                        qcVarB2.e();
                        py.b(qcVarB2);
                    }
                }
            }
            pkVar.b -= j4;
            this.b += j4;
            j3 -= j4;
        }
    }

    @Override // com.facetec.sdk.pz
    public final long b(pk pkVar, long j2) throws Throwable {
        if (pkVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j2)));
        }
        long j3 = this.b;
        if (j3 == 0) {
            return -1L;
        }
        if (j2 > j3) {
            j2 = j3;
        }
        pkVar.c(this, j2);
        return j2;
    }

    @Override // com.facetec.sdk.pr
    public final long p() {
        return c((byte) 0, 0L, Long.MAX_VALUE);
    }

    public final long c(byte b, long j2, long j3) {
        qc qcVar;
        long j4 = 0;
        if (j2 < 0 || j3 < j2) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j2), Long.valueOf(j3)));
        }
        long j5 = this.b;
        long j6 = j3 > j5 ? j5 : j3;
        if (j2 == j6 || (qcVar = this.c) == null) {
            return -1L;
        }
        if (j5 - j2 < j2) {
            while (j5 > j2) {
                qcVar = qcVar.i;
                j5 -= (long) (qcVar.a - qcVar.e);
            }
        } else {
            while (true) {
                long j7 = ((long) (qcVar.a - qcVar.e)) + j4;
                if (j7 >= j2) {
                    break;
                }
                qcVar = qcVar.j;
                j4 = j7;
            }
            j5 = j4;
        }
        long j8 = j2;
        while (j5 < j6) {
            byte[] bArr = qcVar.d;
            int iMin = (int) Math.min(qcVar.a, (((long) qcVar.e) + j6) - j5);
            for (int i = (int) ((((long) qcVar.e) + j8) - j5); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - qcVar.e)) + j5;
                }
            }
            j5 += (long) (qcVar.a - qcVar.e);
            qcVar = qcVar.j;
            j8 = j5;
        }
        return -1L;
    }

    @Override // com.facetec.sdk.pr
    public final boolean e(pq pqVar) {
        int iJ = pqVar.j();
        if (iJ < 0 || this.b < iJ || pqVar.j() < iJ) {
            return false;
        }
        for (int i = 0; i < iJ; i++) {
            if (d(i) != pqVar.c(i)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facetec.sdk.qa
    public final qe d() {
        return qe.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk)) {
            return false;
        }
        pk pkVar = (pk) obj;
        long j2 = this.b;
        if (j2 != pkVar.b) {
            return false;
        }
        long j3 = 0;
        if (j2 == 0) {
            return true;
        }
        qc qcVar = this.c;
        qc qcVar2 = pkVar.c;
        int i = qcVar.e;
        int i2 = qcVar2.e;
        while (j3 < this.b) {
            long jMin = Math.min(qcVar.a - i, qcVar2.a - i2);
            int i3 = 0;
            while (i3 < jMin) {
                if (qcVar.d[i] != qcVar2.d[i2]) {
                    return false;
                }
                i3++;
                i++;
                i2++;
            }
            if (i == qcVar.a) {
                qcVar = qcVar.j;
                i = qcVar.e;
            }
            if (i2 == qcVar2.a) {
                qcVar2 = qcVar2.j;
                i2 = qcVar2.e;
            }
            j3 += jMin;
        }
        return true;
    }

    public final int hashCode() {
        qc qcVar = this.c;
        if (qcVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = qcVar.a;
            for (int i3 = qcVar.e; i3 < i2; i3++) {
                i = (i * 31) + qcVar.d[i3];
            }
            qcVar = qcVar.j;
        } while (qcVar != this.c);
        return i;
    }

    public final String toString() {
        pq qbVar;
        long j2 = this.b;
        if (j2 <= 2147483647L) {
            int i = (int) j2;
            if (i == 0) {
                qbVar = pq.b;
            } else {
                qbVar = new qb(this, i);
            }
            return qbVar.toString();
        }
        StringBuilder sb = new StringBuilder("size > Integer.MAX_VALUE: ");
        sb.append(this.b);
        throw new IllegalArgumentException(sb.toString());
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        pk pkVar = new pk();
        if (this.b == 0) {
            return pkVar;
        }
        qc qcVarB = this.c.b();
        pkVar.c = qcVarB;
        qcVarB.i = qcVarB;
        qcVarB.j = qcVarB;
        qc qcVar = this.c;
        while (true) {
            qcVar = qcVar.j;
            if (qcVar == this.c) {
                pkVar.b = this.b;
                return pkVar;
            }
            pkVar.c.i.b(qcVar.b());
        }
    }
}
