package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.mu;
import com.facetec.sdk.mw;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes4.dex */
public final class nw implements mu {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int a;
    private static char c;
    private static long d;
    private final boolean b;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r5, short r6, byte r7) {
        /*
            int r7 = r7 + 108
            int r5 = r5 * 4
            int r5 = 4 - r5
            byte[] r0 = com.facetec.sdk.nw.$$a
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r6
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L21:
            int r3 = r3 + 1
            r4 = r0[r5]
        L25:
            int r5 = r5 + 1
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nw.$$c(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        d = 9010024738234916139L;
        a = 1288910299;
        c = (char) 23851;
    }

    static void init$0() {
        $$a = new byte[]{Ascii.SO, -110, -105, 88};
        $$b = 108;
    }

    public nw(boolean z) {
        this.b = z;
    }

    @Override // com.facetec.sdk.mu
    public final mw e(mu.e eVar) throws Throwable {
        mw.c cVarD;
        mw mwVarB;
        mw.c cVarD2;
        mw.c cVar;
        oc ocVar = (oc) eVar;
        nx nxVar = ocVar.b;
        nu nuVarD = ocVar.d();
        nl nlVar = ocVar.d;
        mx mxVarA = ocVar.a();
        try {
            Object[] objArr = new Object[1];
            f("\u0000\u0000\u0000\u0000", (char) (15756 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "杄캤狓խ쫕ᣫ昺彻齘鈌臰\uf412\uf498땹\uddb4궸", "윊Ｚ謋=", View.resolveSizeAndState(0, 0, 0), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            f("\u0000\u0000\u0000\u0000", (char) (TextUtils.lastIndexOf("", '0') + 34927), "\uf34fᆎȾ䗩⟚싿鲰㟗챐蟇ࣕ瑓輈\udd4d럨臏\u0ee7", "ﶲꅥ渹岈", 966878717 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr2);
            long jLongValue = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue();
            ocVar.j();
            ocVar.i();
            nxVar.b(mxVarA);
            ocVar.j();
            ocVar.i();
            if (!nv.e(mxVarA.a()) || mxVarA.b() == null) {
                cVarD = null;
            } else {
                if ("100-continue".equalsIgnoreCase(mxVarA.d(HttpHeaders.EXPECT))) {
                    nxVar.e();
                    ocVar.j();
                    ocVar.i();
                    cVarD2 = nxVar.d(true);
                } else {
                    cVarD2 = null;
                }
                if (cVarD2 == null) {
                    ocVar.j();
                    ocVar.i();
                    cVar = cVarD2;
                    c cVar2 = new c(nxVar.e(mxVarA, mxVarA.b().a()));
                    pj pjVarE = pt.e(cVar2);
                    mxVarA.b().d(pjVarE);
                    pjVarE.close();
                    ocVar.j();
                    ocVar.i();
                    long j = cVar2.c;
                } else {
                    cVar = cVarD2;
                    if (!nlVar.b()) {
                        nuVarD.b();
                    }
                }
                cVarD = cVar;
            }
            nxVar.a();
            if (cVarD == null) {
                ocVar.j();
                ocVar.i();
                cVarD = nxVar.d(false);
            }
            mw.c cVarD3 = cVarD.c(mxVarA).c(nuVarD.a().c()).d(jLongValue);
            Object[] objArr3 = new Object[1];
            f("\u0000\u0000\u0000\u0000", (char) (15756 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "杄캤狓խ쫕ᣫ昺彻齘鈌臰\uf412\uf498땹\uddb4궸", "윊Ｚ謋=", TextUtils.indexOf("", ""), objArr3);
            Class<?> cls2 = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            f("\u0000\u0000\u0000\u0000", (char) (34926 - (ViewConfiguration.getTapTimeout() >> 16)), "\uf34fᆎȾ䗩⟚싿鲰㟗챐蟇ࣕ瑓輈\udd4d럨臏\u0ee7", "ﶲꅥ渹岈", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 966878716, objArr4);
            mw mwVarB2 = cVarD3.e(((Long) cls2.getMethod((String) objArr4[0], null).invoke(null, null)).longValue()).b();
            int iE = mwVarB2.e();
            if (iE == 100) {
                mw.c cVarD4 = nxVar.d(false).c(mxVarA).c(nuVarD.a().c()).d(jLongValue);
                Object[] objArr5 = new Object[1];
                f("\u0000\u0000\u0000\u0000", (char) (15755 - Gravity.getAbsoluteGravity(0, 0)), "杄캤狓խ쫕ᣫ昺彻齘鈌臰\uf412\uf498땹\uddb4궸", "윊Ｚ謋=", Process.getGidForName("") + 1, objArr5);
                Class<?> cls3 = Class.forName((String) objArr5[0]);
                Object[] objArr6 = new Object[1];
                f("\u0000\u0000\u0000\u0000", (char) (34925 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), "\uf34fᆎȾ䗩⟚싿鲰㟗챐蟇ࣕ瑓輈\udd4d럨臏\u0ee7", "ﶲꅥ渹岈", 966878717 - (ViewConfiguration.getTouchSlop() >> 8), objArr6);
                mwVarB2 = cVarD4.e(((Long) cls3.getMethod((String) objArr6[0], null).invoke(null, null)).longValue()).b();
                iE = mwVarB2.e();
            }
            ocVar.j();
            ocVar.i();
            if (this.b && iE == 101) {
                mwVarB = mwVarB2.g().d(nh.c).b();
            } else {
                mwVarB = mwVarB2.g().d(nxVar.c(mwVarB2)).b();
            }
            if ("close".equalsIgnoreCase(mwVarB.d().d(HttpHeaders.CONNECTION)) || "close".equalsIgnoreCase(mwVarB.b(HttpHeaders.CONNECTION))) {
                nuVarD.b();
            }
            if ((iE != 204 && iE != 205) || mwVarB.b().d() <= 0) {
                return mwVarB;
            }
            StringBuilder sb = new StringBuilder("HTTP ");
            sb.append(iE);
            sb.append(" had non-zero Content-Length: ");
            sb.append(mwVarB.b().d());
            throw new ProtocolException(sb.toString());
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void f(String str, char c2, String str2, String str3, int i, Object[] objArr) throws Throwable {
        char c3;
        char[] charArray = str3 != null ? str3.toCharArray() : str3;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        hs hsVar = new hs();
        int length = charArray.length;
        char[] cArr = new char[length];
        int length2 = charArray3.length;
        char[] cArr2 = new char[length2];
        int i2 = 0;
        System.arraycopy(charArray, 0, cArr, 0, length);
        System.arraycopy(charArray3, 0, cArr2, 0, length2);
        cArr[0] = (char) (cArr[0] ^ c2);
        cArr2[2] = (char) (cArr2[2] + ((char) i));
        int length3 = charArray2.length;
        char[] cArr3 = new char[length3];
        hsVar.d = 0;
        while (hsVar.d < length3) {
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i2] = hsVar;
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iIndexOf = TextUtils.indexOf("", "", i2, i2);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', i2, i2);
                    byte b = (byte) i2;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, (byte) (b2 + 3));
                    Class[] clsArr = new Class[1];
                    clsArr[i2] = Object.class;
                    objD = al.c(windowTouchSlop, iIndexOf + 988, 23 - iLastIndexOf, 326823045, false, str$$c, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i2] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    byte b3 = (byte) i2;
                    byte b4 = b3;
                    objD2 = al.c((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 1505 - ExpandableListView.getPackedPositionGroup(0L), 24 - (ViewConfiguration.getLongPressTimeout() >> 16), -750364609, false, $$c(b3, b4, b4), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {hsVar, Integer.valueOf(cArr[hsVar.d % 4] * 32718), Integer.valueOf(cArr2[iIntValue])};
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objD3 = al.c((char) (26699 - TextUtils.indexOf("", "", 0)), View.MeasureSpec.getSize(0) + 639, 22 - TextUtils.indexOf((CharSequence) "", '0'), 510477072, false, $$c(b5, b6, (byte) (b6 | 6)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr[iIntValue2] * 32718), Integer.valueOf(cArr2[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    char defaultSize = (char) (409 - View.getDefaultSize(0, 0));
                    int edgeSlop = ViewConfiguration.getEdgeSlop();
                    int scrollBarSize = ViewConfiguration.getScrollBarSize();
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    String str$$c2 = $$c(b7, b8, (byte) (b8 | 8));
                    c3 = 2;
                    objD4 = al.c(defaultSize, (edgeSlop >> 16) + 2198, (scrollBarSize >> 8) + 24, -340948215, false, str$$c2, new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c3 = 2;
                }
                cArr2[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr[iIntValue2] = hsVar.b;
                cArr3[hsVar.d] = (char) (((((long) (cArr[iIntValue2] ^ charArray2[hsVar.d])) ^ (d ^ 9010024738234916139L)) ^ ((long) ((int) (((long) a) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) c) ^ 9010024738234916139L))));
                hsVar.d++;
                i2 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static final class c extends po {
        long c;

        c(qa qaVar) {
            super(qaVar);
        }

        @Override // com.facetec.sdk.po, com.facetec.sdk.qa
        public final void c(pk pkVar, long j) throws IOException {
            super.c(pkVar, j);
            this.c += j;
        }
    }
}
