package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.dynatrace.android.agent.Global;
import com.google.common.net.HttpHeaders;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ml {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final Pattern a;
    private static final Pattern b;
    private static final Pattern c;
    private static final Pattern f;
    private static int l;
    private static char[] n;
    private static boolean p;
    private static boolean s;
    public final String d;
    public final String e;
    private final String g;
    private final boolean h;
    private final String i;
    private final long j;
    private final boolean k;
    private final boolean m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f197o;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, byte r7, short r8) {
        /*
            byte[] r0 = com.facetec.sdk.ml.$$a
            int r7 = r7 + 65
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ml.$$c(byte, byte, short):java.lang.String");
    }

    static void c() {
        n = new char[]{5988, 5999, 6008, 6048, 5986, 5984, 5993, 6045, 6007, 6013, 6010, 5995, 5987, 5997, 6011, 6012, 6042, 5991, 6019};
        l = -1919674418;
        s = true;
        p = true;
    }

    static void init$0() {
        $$a = new byte[]{106, 35, -52, -34};
        $$b = 76;
    }

    static {
        init$0();
        c();
        b = Pattern.compile("(\\d{2,4})[^\\d]*");
        c = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
        a = Pattern.compile("(\\d{1,2})[^\\d]*");
        f = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    }

    private ml(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = str;
        this.d = str2;
        this.j = j;
        this.g = str3;
        this.i = str4;
        this.h = z;
        this.k = z2;
        this.m = z3;
        this.f197o = z4;
    }

    private static void q(int[] iArr, String str, int i, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        hn hnVar = new hn();
        char[] cArr = n;
        int i2 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i3 = 0;
            while (i3 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i2] = Integer.valueOf(cArr[i3]);
                    Object objD = al.d(484843984);
                    if (objD == null) {
                        char trimmedLength = (char) TextUtils.getTrimmedLength("");
                        long packedPositionForChild = ExpandableListView.getPackedPositionForChild(i2, i2);
                        float fComplexToFraction = TypedValue.complexToFraction(i2, 0.0f, 0.0f);
                        byte b2 = (byte) i2;
                        String str$$c = $$c(b2, b2, b2);
                        Class[] clsArr = new Class[1];
                        clsArr[i2] = Integer.TYPE;
                        objD = al.c(trimmedLength, (packedPositionForChild > 0L ? 1 : (packedPositionForChild == 0L ? 0 : -1)) + 1812, (fComplexToFraction > 0.0f ? 1 : (fComplexToFraction == 0.0f ? 0 : -1)) + 23, -1157014744, false, str$$c, clsArr);
                    }
                    cArr2[i3] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i3++;
                    i2 = 0;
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
        Object[] objArr3 = {Integer.valueOf(l)};
        Object objD2 = al.d(-1796435875);
        if (objD2 == null) {
            byte b3 = (byte) 0;
            byte b4 = (byte) (b3 + 1);
            objD2 = al.c((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), Color.red(0) + 662, 22 - TextUtils.indexOf((CharSequence) "", '0'), 855894693, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
        int i4 = 870267758;
        if (p) {
            hnVar.c = bArr.length;
            char[] cArr3 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                cArr3[hnVar.a] = (char) (cArr[bArr[(hnVar.c - 1) - hnVar.a] + i] - iIntValue);
                Object[] objArr4 = {hnVar, hnVar};
                Object objD3 = al.d(i4);
                if (objD3 == null) {
                    byte b5 = (byte) 0;
                    objD3 = al.c((char) Drawable.resolveOpacity(0, 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1235, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, -1808776810, false, $$c(b5, (byte) (b5 | 57), b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
                i4 = 870267758;
            }
            objArr[0] = new String(cArr3);
            return;
        }
        if (s) {
            hnVar.c = charArray.length;
            char[] cArr4 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                cArr4[hnVar.a] = (char) (cArr[charArray[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
                Object[] objArr5 = {hnVar, hnVar};
                Object objD4 = al.d(870267758);
                if (objD4 == null) {
                    byte b6 = (byte) 0;
                    objD4 = al.c((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 1237 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 24 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -1808776810, false, $$c(b6, (byte) (b6 | 57), b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        hnVar.c = iArr.length;
        char[] cArr5 = new char[hnVar.c];
        int i5 = 0;
        while (true) {
            hnVar.a = i5;
            if (hnVar.a < hnVar.c) {
                cArr5[hnVar.a] = (char) (cArr[iArr[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
                i5 = hnVar.a + 1;
            } else {
                objArr[0] = new String(cArr5);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0264 A[PHI: r0
      0x0264: PHI (r0v4 long) = (r0v3 long), (r0v30 long) binds: [B:118:0x0238, B:129:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0304 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc A[Catch: IllegalArgumentException -> 0x0127, TryCatch #2 {IllegalArgumentException -> 0x0127, blocks: (B:25:0x0087, B:27:0x0091, B:29:0x009d, B:47:0x0118, B:33:0x00c3, B:35:0x00cf, B:38:0x00dc, B:40:0x00e8, B:44:0x0103, B:46:0x010f), top: B:192:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean, int] */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.facetec.sdk.ml b(long r29, com.facetec.sdk.mv r31, java.lang.String r32) {
        /*
            Method dump skipped, instruction units count: 827
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ml.b(long, com.facetec.sdk.mv, java.lang.String):com.facetec.sdk.ml");
    }

    private static int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static long e(String str) {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith(Global.HYPHEN) ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ml)) {
            return false;
        }
        ml mlVar = (ml) obj;
        return mlVar.e.equals(this.e) && mlVar.d.equals(this.d) && mlVar.g.equals(this.g) && mlVar.i.equals(this.i) && mlVar.j == this.j && mlVar.h == this.h && mlVar.k == this.k && mlVar.f197o == this.f197o && mlVar.m == this.m;
    }

    public final int hashCode() {
        int iHashCode = this.e.hashCode();
        int iHashCode2 = this.d.hashCode();
        int iHashCode3 = this.g.hashCode();
        int iHashCode4 = this.i.hashCode();
        long j = this.j;
        return ((((((((((((((((iHashCode + 527) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + ((int) ((j >>> 32) ^ j))) * 31) + (!this.h ? 1 : 0)) * 31) + (!this.k ? 1 : 0)) * 31) + (!this.f197o ? 1 : 0)) * 31) + (!this.m ? 1 : 0);
    }

    public static List<ml> b(mv mvVar, mm mmVar) throws Throwable {
        List listEmptyList;
        int iE = mmVar.e();
        ArrayList arrayList = null;
        for (int i = 0; i < iE; i++) {
            if (HttpHeaders.SET_COOKIE.equalsIgnoreCase(mmVar.a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(mmVar.e(i));
            }
        }
        if (arrayList != null) {
            listEmptyList = Collections.unmodifiableList(arrayList);
        } else {
            listEmptyList = Collections.emptyList();
        }
        int size = listEmptyList.size();
        ArrayList arrayList2 = null;
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) listEmptyList.get(i2);
            try {
                Object[] objArr = new Object[1];
                q(null, null, 127 - TextUtils.indexOf("", ""), "\u008d\u008c\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0081", objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                q(null, null, 127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "\u008a\u0092\u0085\u0085\u0092\u0093\u008c\u008d\u0092\u0091\u008b\u0086\u008c\u0090\u0090\u008f\u008e", objArr2);
                ml mlVarB = b(((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue(), mvVar, str);
                if (mlVarB != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(mlVarB);
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (arrayList2 != null) {
            return Collections.unmodifiableList(arrayList2);
        }
        return Collections.emptyList();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append('=');
        sb.append(this.d);
        if (this.f197o) {
            if (this.j == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(ny.a(new Date(this.j)));
            }
        }
        if (!this.m) {
            sb.append("; domain=");
            sb.append(this.g);
        }
        sb.append("; path=");
        sb.append(this.i);
        if (this.h) {
            sb.append("; secure");
        }
        if (this.k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
