package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.common.net.HttpHeaders;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class ni implements mu {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static char[] e;
    private no d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001e -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r5, int r6, byte r7) {
        /*
            byte[] r0 = com.facetec.sdk.ni.$$a
            int r6 = r6 + 4
            int r5 = r5 * 4
            int r7 = r7 + 98
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L12
            r4 = r5
            r3 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L1e
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L1e:
            int r6 = r6 + 1
            r4 = r0[r6]
            int r3 = r3 + 1
        L24:
            int r7 = r7 + r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ni.$$c(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        e = new char[]{47120, 47527, 47533, 47533, 47489, 47503, 47520, 47521, 47532, 47500, 47226, 47520, 47536, 47541, 47534, 47523, 47293, 47338, 47342, 47336, 47342, 47327, 47325, 47341, 47343, 47322, 47328, 47349, 47341, 47343, 47350, 47351, 47336};
    }

    static void init$0() {
        $$a = new byte[]{127, 2, -117, -41};
        $$b = 151;
    }

    public ni(no noVar) {
        this.d = noVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f8  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22, types: [com.facetec.sdk.mw, com.facetec.sdk.mx] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v48 */
    @Override // com.facetec.sdk.mu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.facetec.sdk.mw e(com.facetec.sdk.mu.e r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1133
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ni.e(com.facetec.sdk.mu$e):com.facetec.sdk.mw");
    }

    private static mw c(mw mwVar) {
        return (mwVar == null || mwVar.b() == null) ? mwVar : mwVar.g().d((nf) null).b();
    }

    private static void a(String str, int[] iArr, boolean z, Object[] objArr) throws Throwable {
        byte[] bArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = (byte[]) bytes;
        hj hjVar = new hj();
        int i = 0;
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        char[] cArr = e;
        char c = '0';
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = new Object[i3];
                    objArr2[i] = Integer.valueOf(cArr[i7]);
                    Object objD = al.d(-1287922392);
                    if (objD == null) {
                        objD = al.c((char) View.MeasureSpec.getSize(i), TextUtils.indexOf("", c, i) + 2461, 23 - ImageFormat.getBitsPerPixel(i), 349480912, false, com.appsamurai.storyly.util.ui.blur.c.c, new Class[]{Integer.TYPE});
                    }
                    cArr2[i7] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i7++;
                    i = 0;
                    i3 = 1;
                    c = '0';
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
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i2, cArr3, 0, i4);
        if (bArr2 != null) {
            char[] cArr4 = new char[i4];
            hjVar.c = 0;
            char c2 = 0;
            while (hjVar.c < i4) {
                if (bArr2[hjVar.c] == 1) {
                    int i8 = hjVar.c;
                    Object[] objArr3 = {Integer.valueOf(cArr3[hjVar.c]), Integer.valueOf(c2)};
                    Object objD2 = al.d(966199657);
                    if (objD2 == null) {
                        byte b = (byte) 0;
                        byte b2 = (byte) (b - 1);
                        bArr = bArr2;
                        objD2 = al.c((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 2055 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), Color.alpha(0) + 24, -1636273263, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    } else {
                        bArr = bArr2;
                    }
                    cArr4[i8] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                } else {
                    bArr = bArr2;
                    int i9 = hjVar.c;
                    Object[] objArr4 = {Integer.valueOf(cArr3[hjVar.c]), Integer.valueOf(c2)};
                    Object objD3 = al.d(-1755423365);
                    if (objD3 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 - 1);
                        objD3 = al.c((char) TextUtils.getOffsetAfter("", 0), 964 - Color.blue(0), 23 - MotionEvent.axisFromString(""), 816916355, false, $$c(b3, b4, (byte) (b4 & 6)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i9] = ((Character) ((Method) objD3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[hjVar.c];
                Object[] objArr5 = {hjVar, hjVar};
                Object objD4 = al.d(-1890346561);
                if (objD4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = (byte) (b5 - 1);
                    objD4 = al.c((char) (58393 - TextUtils.lastIndexOf("", '0')), TextUtils.indexOf("", "") + 1763, (Process.myTid() >> 22) + 24, 683467591, false, $$c(b5, b6, (byte) (b6 & 5)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
                bArr2 = bArr;
            }
            cArr3 = cArr4;
        }
        if (i6 > 0) {
            char[] cArr5 = new char[i4];
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i10 = i4 - i6;
            System.arraycopy(cArr5, 0, cArr3, i10, i6);
            System.arraycopy(cArr5, i6, cArr3, 0, i10);
        }
        if (z) {
            char[] cArr6 = new char[i4];
            int i11 = 0;
            while (true) {
                hjVar.c = i11;
                if (hjVar.c >= i4) {
                    break;
                }
                cArr6[hjVar.c] = cArr3[(i4 - hjVar.c) - 1];
                i11 = hjVar.c + 1;
            }
            cArr3 = cArr6;
        }
        if (i5 > 0) {
            int i12 = 0;
            while (true) {
                hjVar.c = i12;
                if (hjVar.c >= i4) {
                    break;
                }
                cArr3[hjVar.c] = (char) (cArr3[hjVar.c] - iArr[2]);
                i12 = hjVar.c + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private static boolean d(String str) {
        return (HttpHeaders.CONNECTION.equalsIgnoreCase(str) || HttpHeaders.KEEP_ALIVE.equalsIgnoreCase(str) || HttpHeaders.PROXY_AUTHENTICATE.equalsIgnoreCase(str) || HttpHeaders.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || HttpHeaders.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.TRANSFER_ENCODING.equalsIgnoreCase(str) || HttpHeaders.UPGRADE.equalsIgnoreCase(str)) ? false : true;
    }

    private static boolean e(String str) {
        return HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(str) || HttpHeaders.CONTENT_ENCODING.equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }
}
