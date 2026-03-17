package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import kotlin.io.encoding.Base64;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
public final class pt {
    static final Logger e = Logger.getLogger(pt.class.getName());

    private pt() {
    }

    public static pr d(pz pzVar) {
        return new pw(pzVar);
    }

    public static pj e(qa qaVar) {
        return new px(qaVar);
    }

    public static qa a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        final pn pnVarB = b(socket);
        final OutputStream outputStream = socket.getOutputStream();
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        final qa qaVar = new qa() { // from class: com.facetec.sdk.pt.4
            @Override // com.facetec.sdk.qa
            public final qe d() {
                return pnVarB;
            }

            @Override // com.facetec.sdk.qa
            public final void c(pk pkVar, long j) throws Throwable {
                qd.b(pkVar.b, 0L, j);
                while (j > 0) {
                    pnVarB.j();
                    qc qcVar = pkVar.c;
                    int iMin = (int) Math.min(j, qcVar.a - qcVar.e);
                    outputStream.write(qcVar.d, qcVar.e, iMin);
                    qcVar.e += iMin;
                    long j2 = iMin;
                    j -= j2;
                    pkVar.b -= j2;
                    if (qcVar.e == qcVar.a) {
                        pkVar.c = qcVar.e();
                        py.b(qcVar);
                    }
                }
            }

            @Override // com.facetec.sdk.qa, java.io.Flushable
            public final void flush() throws IOException {
                outputStream.flush();
            }

            @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                outputStream.close();
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("sink(");
                sb.append(outputStream);
                sb.append(")");
                return sb.toString();
            }
        };
        return new qa() { // from class: com.facetec.sdk.pn.3
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10;
            private static int $11;
            private static char a;
            private static char d;
            private static char e;
            private static int f;
            private static char g;
            private static int h;
            private static byte[] i;
            private static int j;
            private static short[] k;
            private static int l;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private static int f211o;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(byte r5, int r6, byte r7) {
                /*
                    int r6 = r6 * 4
                    int r6 = r6 + 1
                    int r7 = r7 + 68
                    int r5 = r5 * 2
                    int r5 = r5 + 4
                    byte[] r0 = com.facetec.sdk.pn.AnonymousClass3.$$c
                    byte[] r1 = new byte[r6]
                    r2 = 0
                    if (r0 != 0) goto L15
                    r7 = r5
                    r4 = r6
                    r3 = r2
                    goto L25
                L15:
                    r3 = r2
                L16:
                    byte r4 = (byte) r7
                    r1[r3] = r4
                    int r3 = r3 + 1
                    if (r3 != r6) goto L23
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r1, r2)
                    return r5
                L23:
                    r4 = r0[r5]
                L25:
                    int r5 = r5 + 1
                    int r4 = -r4
                    int r7 = r7 + r4
                    goto L16
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pn.AnonymousClass3.$$e(byte, int, byte):java.lang.String");
            }

            static {
                init$1();
                $10 = 0;
                $11 = 1;
                init$0();
                l = 0;
                f211o = 1;
                e = (char) 26150;
                a = (char) 31504;
                d = (char) 57934;
                g = (char) 22271;
                h = -484998804;
                j = -1358030269;
                f = 646606696;
                i = new byte[]{-119, 82, 82, 69, 89, 32, 90, 95, 87, 47, 92, 90, ByteSourceJsonBootstrapper.UTF8_BOM_1, -110, 44, 69, 85, 90, 46, 16, -103, 102, SignedBytes.MAX_POWER_OF_TWO, 118, 78, 105, 70, 101, Ascii.FF, -120, 120, 123, 118, 71, 127, 70, 32, ByteSourceJsonBootstrapper.UTF8_BOM_3, 74, 70, 120, 58, -78, 119, 73, 33, -121, 102, SignedBytes.MAX_POWER_OF_TWO, 118, 62, -121, 102, SignedBytes.MAX_POWER_OF_TWO, 118, 62, -117, -123, 85, -40, 109, -115, 111, -123, 82, -34, 111, -97, -107, 94, -84, -117, 107, 66, -124, -57, -82, -16, -35, -62, -73, -84, 9, -35, -40, -16, -35, -62, -41, -116, Ascii.EM, -58, -55, -60, -43, -51, -44, -76, 106, 78, -80, -122, 96, -106, -72, SignedBytes.MAX_POWER_OF_TWO, PSSSigner.TRAILER_IMPLICIT, -115, -113, ByteSourceJsonBootstrapper.UTF8_BOM_3, -73, -89, -75, ByteSourceJsonBootstrapper.UTF8_BOM_2, -86, 77, 17, -70, -77, -66, 113, -24, -66, ByteSourceJsonBootstrapper.UTF8_BOM_2, 105, -115, 109, -110, -99, 100, 122, 72, -87, -105, 99, -101, 80, -93, -123, 123, -103, -74, 9, -78, -84, -118, -71, -88, -43, -88, -128, 44, -23, -5, -25, Ascii.NAK, -22, -25, -71, 40, -90, 44, Ascii.SYN, -12, -19, Ascii.DC4, -8, -92, 86, -20, -75, 45, -24, -18, -28, -31, -52, -119, -78, 99, 98, 97, 78, 102, 113, 43, -67, 126, 112, 85, -119, 126, 118, 102, 116, 122, 109, -75, 95, 52, Ascii.FF, 60, 10, 48, 35, -114, 124, -104, -105, -105, -107, 99, -104, -112, -104, -127, 99, -109, -98, -41, -93, -70, -11, -87, -92, -42, -82, -82, -86, -47, -125, -72, Ascii.NAK, -87, -92, -36, -87, -82, -93, -104, -27, -46, -43, -48, -95, -39, -96};
            }

            static void init$0() {
                $$a = new byte[]{52, Base64.padSymbol, -78, -87};
                $$b = 98;
            }

            static void init$1() {
                $$c = new byte[]{87, -7, 5, -116};
                $$d = 4;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void p(short r6, short r7, short r8, java.lang.Object[] r9) {
                /*
                    int r7 = 101 - r7
                    int r8 = r8 * 2
                    byte[] r0 = com.facetec.sdk.pn.AnonymousClass3.$$a
                    int r6 = r6 * 4
                    int r6 = 4 - r6
                    int r1 = 1 - r8
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    int r8 = 0 - r8
                    if (r0 != 0) goto L17
                    r3 = r7
                    r4 = r2
                    r7 = r6
                    goto L2e
                L17:
                    r3 = r2
                L18:
                    byte r4 = (byte) r7
                    r1[r3] = r4
                    if (r3 != r8) goto L25
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    r9[r2] = r6
                    return
                L25:
                    r4 = r0[r6]
                    int r3 = r3 + 1
                    r5 = r7
                    r7 = r6
                    r6 = r4
                    r4 = r3
                    r3 = r5
                L2e:
                    int r6 = -r6
                    int r6 = r6 + r3
                    int r7 = r7 + 1
                    r3 = r4
                    r5 = r7
                    r7 = r6
                    r6 = r5
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pn.AnonymousClass3.p(short, short, short, java.lang.Object[]):void");
            }

            private static void m(String str, int i2, Object[] objArr) throws Throwable {
                char[] charArray = str != null ? str.toCharArray() : str;
                ho hoVar = new ho();
                char[] cArr = new char[charArray.length];
                hoVar.b = 0;
                char[] cArr2 = new char[2];
                while (hoVar.b < charArray.length) {
                    cArr2[0] = charArray[hoVar.b];
                    cArr2[1] = charArray[hoVar.b + 1];
                    $11 = ($10 + 117) % 128;
                    int i3 = 58224;
                    for (int i4 = 0; i4 < 16; i4++) {
                        $10 = ($11 + 83) % 128;
                        char c = cArr2[1];
                        char c2 = cArr2[0];
                        try {
                            Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf(((c2 << 4) + ((char) (((long) d) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c2 >>> 5), Integer.valueOf(g)};
                            int i5 = c2 + i3;
                            Object objD = al.d(1497828241);
                            if (objD == null) {
                                objD = al.c((char) (ImageFormat.getBitsPerPixel(0) + 1), TextUtils.lastIndexOf("", '0') + 212, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 22, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                            }
                            char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                            cArr2[1] = cCharValue;
                            Object[] objArr3 = {Integer.valueOf(cArr2[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) e) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(a)};
                            int i6 = cCharValue + i3;
                            Object objD2 = al.d(1497828241);
                            if (objD2 == null) {
                                objD2 = al.c((char) ('0' - AndroidCharacter.getMirror('0')), (ViewConfiguration.getWindowTouchSlop() >> 8) + Primes.SMALL_FACTOR_LIMIT, 23 - (ViewConfiguration.getFadingEdgeLength() >> 16), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                            }
                            cArr2[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                            i3 -= 40503;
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
                        char edgeSlop = (char) (31541 - (ViewConfiguration.getEdgeSlop() >> 16));
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0);
                        int iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
                        byte b = (byte) ($$d - 4);
                        objD3 = al.c(edgeSlop, 1913 - iResolveOpacity, iCombineMeasuredStates + 23, 635836640, false, $$e(b, b, (byte) (b | 44)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD3).invoke(null, objArr4);
                }
                objArr[0] = new String(cArr, 0, i2);
            }

            @Override // com.facetec.sdk.qa
            public final void c(pk pkVar, long j2) throws IOException {
                qc qcVar;
                qd.b(pkVar.b, 0L, j2);
                while (true) {
                    long j3 = 0;
                    if (j2 <= 0) {
                        return;
                    }
                    int i2 = f211o + 53;
                    l = i2 % 128;
                    if (i2 % 2 != 0) {
                        qcVar = pkVar.c;
                        j3 = 1;
                    } else {
                        qcVar = pkVar.c;
                    }
                    while (true) {
                        if (j3 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                            break;
                        }
                        l = (f211o + 75) % 128;
                        j3 += (long) (qcVar.a - qcVar.e);
                        if (j3 < j2) {
                            qcVar = qcVar.j;
                        } else {
                            int i3 = l + 95;
                            f211o = i3 % 128;
                            if (i3 % 2 == 0) {
                                int i4 = 77 / 0;
                            }
                            j3 = j2;
                        }
                    }
                    pn.this.b();
                    try {
                        try {
                            qaVar.c(pkVar, j3);
                            j2 -= j3;
                            pn.this.e(true);
                        } catch (IOException e2) {
                            throw pn.this.d(e2);
                        }
                    } catch (Throwable th) {
                        pn.this.e(false);
                        throw th;
                    }
                }
            }

            private static void n(int i2, short s, int i3, int i4, byte b, Object[] objArr) throws Throwable {
                boolean z;
                long j2;
                char c;
                hm hmVar = new hm();
                StringBuilder sb = new StringBuilder();
                try {
                    Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(j)};
                    Object objD = al.d(-852176267);
                    if (objD == null) {
                        char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        int iGreen = Color.green(0);
                        int iBlue = Color.blue(0);
                        byte b2 = (byte) ($$d - 4);
                        objD = al.c(threadPriority, 2222 - iGreen, 24 - iBlue, 1792780429, false, $$e(b2, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                    if (iIntValue == -1) {
                        z = true;
                    } else {
                        $10 = ($11 + 13) % 128;
                        z = false;
                    }
                    if (z) {
                        byte[] bArr = i;
                        if (bArr != null) {
                            int length = bArr.length;
                            byte[] bArr2 = new byte[length];
                            for (int i5 = 0; i5 < length; i5++) {
                                $10 = ($11 + 101) % 128;
                                Object[] objArr3 = {Integer.valueOf(bArr[i5])};
                                Object objD2 = al.d(-1856077218);
                                if (objD2 == null) {
                                    objD2 = al.c((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 94 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), Process.getGidForName("") + 24, 917633190, false, "E", new Class[]{Integer.TYPE});
                                }
                                bArr2[i5] = ((Byte) ((Method) objD2).invoke(null, objArr3)).byteValue();
                            }
                            bArr = bArr2;
                        }
                        if (bArr != null) {
                            byte[] bArr3 = i;
                            Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(h)};
                            Object objD3 = al.d(-852176267);
                            if (objD3 == null) {
                                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                                long zoomControlsTimeout = ViewConfiguration.getZoomControlsTimeout();
                                int gidForName = Process.getGidForName("");
                                byte b3 = (byte) ($$d - 4);
                                objD3 = al.c(cNormalizeMetaState, 2223 - (zoomControlsTimeout > 0L ? 1 : (zoomControlsTimeout == 0L ? 0 : -1)), 23 - gidForName, 1792780429, false, $$e(b3, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objD3).invoke(null, objArr4)).intValue()]) ^ 1009991189275744878L)) + ((int) (((long) j) ^ 1009991189275744878L)));
                            $11 = ($10 + 53) % 128;
                            j2 = 1009991189275744878L;
                        } else {
                            j2 = 1009991189275744878L;
                            iIntValue = (short) (((short) (((long) k[i3 + ((int) (((long) h) ^ 1009991189275744878L))]) ^ 1009991189275744878L)) + ((int) (((long) j) ^ 1009991189275744878L)));
                        }
                    } else {
                        j2 = 1009991189275744878L;
                    }
                    if (iIntValue > 0) {
                        hmVar.b = ((i3 + iIntValue) - 2) + ((int) (((long) h) ^ j2)) + (!(z ^ true) ? 1 : 0);
                        Object[] objArr5 = {hmVar, Integer.valueOf(i2), Integer.valueOf(f), sb};
                        Object objD4 = al.d(-1371371196);
                        if (objD4 == null) {
                            char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                            int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                            int packedPositionType = ExpandableListView.getPackedPositionType(0L);
                            byte b4 = (byte) ($$d - 4);
                            objD4 = al.c(packedPositionChild, 884 - bitsPerPixel, 32 - packedPositionType, 162395068, false, $$e(b4, b4, (byte) (b4 + 3)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                        }
                        ((StringBuilder) ((Method) objD4).invoke(null, objArr5)).append(hmVar.c);
                        hmVar.d = hmVar.c;
                        byte[] bArr4 = i;
                        if (bArr4 != null) {
                            int length2 = bArr4.length;
                            byte[] bArr5 = new byte[length2];
                            loop1: while (true) {
                                int i6 = 0;
                                while (i6 < length2) {
                                    int i7 = $11 + 1;
                                    $10 = i7 % 128;
                                    if (i7 % 2 != 0) {
                                        break;
                                    }
                                    bArr5[i6] = (byte) (((long) bArr4[i6]) ^ 1009991189275744878L);
                                    i6++;
                                }
                                bArr5[i6] = (byte) (((long) bArr4[i6]) | 1009991189275744878L);
                            }
                            bArr4 = bArr5;
                        }
                        boolean z2 = bArr4 != null;
                        hmVar.e = 1;
                        while (hmVar.e < iIntValue) {
                            if (z2) {
                                int i8 = $10 + 101;
                                $11 = i8 % 128;
                                if (i8 % 2 == 0) {
                                    byte[] bArr6 = i;
                                    hmVar.b = hmVar.b;
                                    c = (char) (hmVar.d << (((byte) (((byte) (((long) bArr6[r8]) & 1009991189275744878L)) / s)) ^ b));
                                } else {
                                    byte[] bArr7 = i;
                                    hmVar.b = hmVar.b - 1;
                                    c = (char) (hmVar.d + (((byte) (((byte) (((long) bArr7[r8]) ^ 1009991189275744878L)) + s)) ^ b));
                                }
                                hmVar.c = c;
                            } else {
                                short[] sArr = k;
                                hmVar.b = hmVar.b - 1;
                                hmVar.c = (char) (hmVar.d + (((short) (((short) (((long) sArr[r8]) ^ 1009991189275744878L)) + s)) ^ b));
                            }
                            sb.append(hmVar.c);
                            hmVar.d = hmVar.c;
                            hmVar.e++;
                        }
                    }
                    objArr[0] = sb.toString();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }

            @Override // com.facetec.sdk.qa, java.io.Flushable
            public void flush() throws IOException {
                l = (f211o + 77) % 128;
                pn.this.b();
                try {
                    try {
                        qaVar.flush();
                        pn.this.e(true);
                        f211o = (l + 67) % 128;
                    } catch (IOException e2) {
                        throw pn.this.d(e2);
                    }
                } catch (Throwable th) {
                    pn.this.e(false);
                    throw th;
                }
            }

            @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                pn pnVar;
                int i2 = f211o + 65;
                l = i2 % 128;
                boolean z = false;
                try {
                    try {
                        if (i2 % 2 != 0) {
                            pn.this.b();
                            qaVar.close();
                            pnVar = pn.this;
                        } else {
                            pn.this.b();
                            qaVar.close();
                            pnVar = pn.this;
                            z = true;
                        }
                        pnVar.e(z);
                        f211o = (l + 115) % 128;
                    } catch (IOException e2) {
                        throw pn.this.d(e2);
                    }
                } catch (Throwable th) {
                    pn.this.e(z);
                    throw th;
                }
            }

            @Override // com.facetec.sdk.qa
            public final qe d() {
                int i2 = f211o + 61;
                l = i2 % 128;
                if (i2 % 2 == 0) {
                    return pn.this;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("AsyncTimeout.sink(");
                sb.append(qaVar);
                sb.append(")");
                String string = sb.toString();
                l = (f211o + 11) % 128;
                return string;
            }

            /* JADX WARN: Code restructure failed: missing block: B:160:0x1597, code lost:
            
                r10.close();
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:169:0x172a A[Catch: IOException -> 0x1a7c, Exception -> 0x1a86, all -> 0x1b8e, TRY_ENTER, TRY_LEAVE, TryCatch #22 {IOException -> 0x1a7c, blocks: (B:133:0x14b6, B:166:0x1719, B:169:0x172a, B:172:0x177f), top: B:426:0x14b6 }] */
            /* JADX WARN: Removed duplicated region for block: B:172:0x177f A[Catch: IOException -> 0x1a7c, Exception -> 0x1a86, all -> 0x1b8e, TRY_ENTER, TRY_LEAVE, TryCatch #22 {IOException -> 0x1a7c, blocks: (B:133:0x14b6, B:166:0x1719, B:169:0x172a, B:172:0x177f), top: B:426:0x14b6 }] */
            /* JADX WARN: Removed duplicated region for block: B:176:0x17eb A[Catch: IOException -> 0x1a14, all -> 0x1b8e, TryCatch #25 {IOException -> 0x1a14, blocks: (B:167:0x171c, B:170:0x1767, B:173:0x17bf, B:174:0x17d0, B:176:0x17eb, B:178:0x1806), top: B:408:0x171c }] */
            /* JADX WARN: Removed duplicated region for block: B:194:0x19ec  */
            /* JADX WARN: Removed duplicated region for block: B:279:0x1c24 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:280:0x1c25  */
            /* JADX WARN: Removed duplicated region for block: B:311:0x205d A[PHI: r1 r2
              0x205d: PHI (r1v203 int) = (r1v26 int), (r1v26 int), (r1v222 int) binds: [B:287:0x1d67, B:289:0x1da6, B:452:0x205d] A[DONT_GENERATE, DONT_INLINE]
              0x205d: PHI (r2v218 int) = (r2v18 int), (r2v18 int), (r2v220 int) binds: [B:287:0x1d67, B:289:0x1da6, B:452:0x205d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:314:0x20c7 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0eea  */
            /* JADX WARN: Removed duplicated region for block: B:99:0x10fb  */
            /* JADX WARN: Type inference failed for: r13v45 */
            /* JADX WARN: Type inference failed for: r13v46 */
            /* JADX WARN: Type inference failed for: r13v47 */
            /* JADX WARN: Type inference failed for: r13v48 */
            /* JADX WARN: Type inference failed for: r13v50, types: [int] */
            /* JADX WARN: Type inference failed for: r13v51 */
            /* JADX WARN: Type inference failed for: r13v52 */
            /* JADX WARN: Type inference failed for: r13v53 */
            /* JADX WARN: Type inference failed for: r13v54 */
            /* JADX WARN: Type inference failed for: r13v55 */
            /* JADX WARN: Type inference failed for: r13v56 */
            /* JADX WARN: Type inference failed for: r13v57 */
            /* JADX WARN: Type inference failed for: r13v58 */
            /* JADX WARN: Type inference failed for: r13v62 */
            /* JADX WARN: Type inference failed for: r13v84 */
            /* JADX WARN: Type inference failed for: r13v85 */
            /* JADX WARN: Type inference failed for: r13v86 */
            /* JADX WARN: Type inference failed for: r13v92 */
            /* JADX WARN: Type inference failed for: r13v95, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r13v96 */
            /* JADX WARN: Type inference failed for: r14v101 */
            /* JADX WARN: Type inference failed for: r14v105, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r14v106 */
            /* JADX WARN: Type inference failed for: r14v17 */
            /* JADX WARN: Type inference failed for: r14v18 */
            /* JADX WARN: Type inference failed for: r14v19 */
            /* JADX WARN: Type inference failed for: r14v20 */
            /* JADX WARN: Type inference failed for: r14v41, types: [int] */
            /* JADX WARN: Type inference failed for: r14v42 */
            /* JADX WARN: Type inference failed for: r14v45 */
            /* JADX WARN: Type inference failed for: r14v46 */
            /* JADX WARN: Type inference failed for: r14v48 */
            /* JADX WARN: Type inference failed for: r14v49 */
            /* JADX WARN: Type inference failed for: r14v52 */
            /* JADX WARN: Type inference failed for: r14v57 */
            /* JADX WARN: Type inference failed for: r14v67 */
            /* JADX WARN: Type inference failed for: r14v69 */
            /* JADX WARN: Type inference failed for: r14v95 */
            /* JADX WARN: Type inference failed for: r14v96 */
            /* JADX WARN: Type inference failed for: r14v97 */
            /* JADX WARN: Type inference failed for: r1v310, types: [java.lang.reflect.Field] */
            /* JADX WARN: Type inference failed for: r29v33 */
            /* JADX WARN: Type inference failed for: r29v34 */
            /* JADX WARN: Type inference failed for: r29v35 */
            /* JADX WARN: Type inference failed for: r29v36 */
            /* JADX WARN: Type inference failed for: r29v37 */
            /* JADX WARN: Type inference failed for: r29v38 */
            /* JADX WARN: Type inference failed for: r29v56 */
            /* JADX WARN: Type inference failed for: r29v57 */
            /* JADX WARN: Type inference failed for: r29v58 */
            /* JADX WARN: Type inference failed for: r30v18 */
            /* JADX WARN: Type inference failed for: r30v19 */
            /* JADX WARN: Type inference failed for: r30v20 */
            /* JADX WARN: Type inference failed for: r30v21 */
            /* JADX WARN: Type inference failed for: r30v22 */
            /* JADX WARN: Type inference failed for: r30v23 */
            /* JADX WARN: Type inference failed for: r30v25 */
            /* JADX WARN: Type inference failed for: r30v26 */
            /* JADX WARN: Type inference failed for: r30v27 */
            /* JADX WARN: Type inference failed for: r42v1 */
            /* JADX WARN: Type inference failed for: r42v13 */
            /* JADX WARN: Type inference failed for: r42v16 */
            /* JADX WARN: Type inference failed for: r42v17 */
            /* JADX WARN: Type inference failed for: r42v2 */
            /* JADX WARN: Type inference failed for: r42v26 */
            /* JADX WARN: Type inference failed for: r42v27 */
            /* JADX WARN: Type inference failed for: r42v28 */
            /* JADX WARN: Type inference failed for: r42v29 */
            /* JADX WARN: Type inference failed for: r42v3 */
            /* JADX WARN: Type inference failed for: r42v4 */
            /* JADX WARN: Type inference failed for: r42v5 */
            /* JADX WARN: Type inference failed for: r42v9 */
            /* JADX WARN: Type inference failed for: r7v138 */
            /* JADX WARN: Type inference failed for: r7v139 */
            /* JADX WARN: Type inference failed for: r7v294 */
            /* JADX WARN: Type inference failed for: r8v230 */
            /* JADX WARN: Type inference failed for: r8v231 */
            /* JADX WARN: Type inference failed for: r8v525 */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static java.lang.Object[] a(android.content.Context r51, int r52, int r53, int r54) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 11332
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pn.AnonymousClass3.a(android.content.Context, int, int, int):java.lang.Object[]");
            }
        };
    }

    public static pz e(InputStream inputStream) {
        return d(inputStream, new qe());
    }

    private static pz d(final InputStream inputStream, final qe qeVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (qeVar == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new pz() { // from class: com.facetec.sdk.pt.2
            @Override // com.facetec.sdk.pz
            public final qe d() {
                return qeVar;
            }

            @Override // com.facetec.sdk.pz
            public final long b(pk pkVar, long j) throws Throwable {
                if (j < 0) {
                    throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
                }
                if (j == 0) {
                    return 0L;
                }
                try {
                    qeVar.j();
                    qc qcVarC = pkVar.c(1);
                    int i = inputStream.read(qcVarC.d, qcVarC.a, (int) Math.min(j, 8192 - qcVarC.a));
                    if (i == -1) {
                        return -1L;
                    }
                    qcVarC.a += i;
                    long j2 = i;
                    pkVar.b += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (pt.b(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
            }

            @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                inputStream.close();
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("source(");
                sb.append(inputStream);
                sb.append(")");
                return sb.toString();
            }
        };
    }

    public static pz d(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        final pn pnVarB = b(socket);
        final pz pzVarD = d(socket.getInputStream(), pnVarB);
        return new pz() { // from class: com.facetec.sdk.pn.5
            @Override // com.facetec.sdk.pz
            public final qe d() {
                return pn.this;
            }

            @Override // com.facetec.sdk.pz
            public final long b(pk pkVar, long j) throws IOException {
                pn.this.b();
                try {
                    try {
                        long jB = pzVarD.b(pkVar, j);
                        pn.this.e(true);
                        return jB;
                    } catch (IOException e2) {
                        throw pn.this.d(e2);
                    }
                } catch (Throwable th) {
                    pn.this.e(false);
                    throw th;
                }
            }

            @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                try {
                    try {
                        pzVarD.close();
                        pn.this.e(true);
                    } catch (IOException e2) {
                        throw pn.this.d(e2);
                    }
                } catch (Throwable th) {
                    pn.this.e(false);
                    throw th;
                }
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("AsyncTimeout.source(");
                sb.append(pzVarD);
                sb.append(")");
                return sb.toString();
            }
        };
    }

    private static pn b(final Socket socket) {
        return new pn() { // from class: com.facetec.sdk.pt.1
            @Override // com.facetec.sdk.pn
            protected final IOException b(@Nullable IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // com.facetec.sdk.pn
            protected final void a() {
                try {
                    socket.close();
                } catch (AssertionError e2) {
                    if (pt.b(e2)) {
                        Logger logger = pt.e;
                        Level level = Level.WARNING;
                        StringBuilder sb = new StringBuilder("Failed to close timed out socket ");
                        sb.append(socket);
                        logger.log(level, sb.toString(), (Throwable) e2);
                        return;
                    }
                    throw e2;
                } catch (Exception e3) {
                    Logger logger2 = pt.e;
                    Level level2 = Level.WARNING;
                    StringBuilder sb2 = new StringBuilder("Failed to close timed out socket ");
                    sb2.append(socket);
                    logger2.log(level2, sb2.toString(), (Throwable) e3);
                }
            }
        };
    }

    static boolean b(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
