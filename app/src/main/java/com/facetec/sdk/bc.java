package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
final class bc {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static HashMap<String, Long> a;
    private static int b;
    private static long c;
    private static char e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, int r7, int r8) {
        /*
            int r8 = 116 - r8
            int r7 = r7 * 3
            int r7 = r7 + 1
            int r6 = r6 * 4
            int r6 = r6 + 4
            byte[] r0 = com.facetec.sdk.bc.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r6
            r4 = r7
            r3 = r2
            goto L28
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L28:
            int r6 = r6 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bc.$$c(int, int, int):java.lang.String");
    }

    static void b() {
        c = -3184111599068468481L;
        b = 603544875;
        e = (char) 23851;
    }

    static void init$0() {
        $$a = new byte[]{33, 2, 62, Ascii.ETB};
        $$b = 102;
    }

    bc() {
    }

    static {
        init$0();
        b();
        a = new HashMap<>();
    }

    static void c(String str) throws Throwable {
        if (!a.containsKey(e(str)) || a.containsKey(d(str))) {
            return;
        }
        HashMap<String, Long> map = a;
        String strD = d(str);
        try {
            Object[] objArr = new Object[1];
            f("\uf7d4쾫쪝껅", (char) (36740 - TextUtils.getTrimmedLength("")), "\uea39㗈䤯؛턯䇭剱ꭑ䂦\uf227ᐃ鮢箁ꪕ橀꾛", "㒓亽蒀\uf88f", ViewConfiguration.getTouchSlop() >> 8, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            f("\uf7d4쾫쪝껅", (char) (Color.rgb(0, 0, 0) + 16777216), "\ud87a蘞俉๐缠᫈鈧ں", "ﭞ歔ڑ攢", Color.blue(0), objArr2);
            map.put(strD, Long.valueOf(((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    static long b(String str) throws Throwable {
        long jLongValue = a.containsKey(e(str)) ? a.get(e(str)).longValue() : -1L;
        long jLongValue2 = a.containsKey(d(str)) ? a.get(d(str)).longValue() : -1L;
        if (jLongValue == -1) {
            return 0L;
        }
        if (jLongValue2 != -1) {
            return jLongValue2 - jLongValue;
        }
        try {
            Object[] objArr = new Object[1];
            f("\uf7d4쾫쪝껅", (char) (36741 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\uea39㗈䤯؛턯䇭剱ꭑ䂦\uf227ᐃ鮢箁ꪕ橀꾛", "㒓亽蒀\uf88f", 16777216 + Color.rgb(0, 0, 0), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            f("\uf7d4쾫쪝껅", (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), "\ud87a蘞俉๐缠᫈鈧ں", "ﭞ歔ڑ攢", View.MeasureSpec.makeMeasureSpec(0, 0), objArr2);
            return ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() - jLongValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static String e(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("__S");
        return sb.toString();
    }

    private static String d(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("__E");
        return sb.toString();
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
                    char cBlue = (char) Color.blue(i2);
                    int maxKeyCode = KeyEvent.getMaxKeyCode();
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L);
                    byte b2 = (byte) i2;
                    byte b3 = b2;
                    String str$$c = $$c(b2, b3, (byte) (b3 + 5));
                    Class[] clsArr = new Class[1];
                    clsArr[i2] = Object.class;
                    objD = al.c(cBlue, 988 - (maxKeyCode >> 16), 24 - packedPositionType, 326823045, false, str$$c, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i2] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    char cRed = (char) Color.red(i2);
                    int iResolveSize = View.resolveSize(i2, i2);
                    int size = View.MeasureSpec.getSize(i2);
                    byte b4 = (byte) i2;
                    byte b5 = b4;
                    String str$$c2 = $$c(b4, b5, (byte) (b5 | 8));
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i2] = Object.class;
                    objD2 = al.c(cRed, iResolveSize + 1505, size + 24, -750364609, false, str$$c2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                char c4 = cArr[hsVar.d % 4];
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr2[iIntValue]);
                objArr4[1] = Integer.valueOf(c4 * 32718);
                objArr4[i2] = hsVar;
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b6 = (byte) i2;
                    objD3 = al.c((char) (26699 - (ViewConfiguration.getFadingEdgeLength() >> 16)), ExpandableListView.getPackedPositionType(0L) + 639, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 510477072, false, $$c(b6, b6, $$a[1]), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr[iIntValue2] * 32718), Integer.valueOf(cArr2[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    c3 = 2;
                    objD4 = al.c((char) (410 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), TextUtils.getOffsetBefore("", 0) + 2198, 24 - View.resolveSizeAndState(0, 0, 0), -340948215, false, $$c(b7, b8, b8), new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c3 = 2;
                }
                cArr2[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr[iIntValue2] = hsVar.b;
                cArr3[hsVar.d] = (char) (((((long) (cArr[iIntValue2] ^ charArray2[hsVar.d])) ^ (c ^ 9010024738234916139L)) ^ ((long) ((int) (((long) b) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) e) ^ 9010024738234916139L))));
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

    static void a(String str) throws Throwable {
        a.remove(e(str));
        a.remove(d(str));
        HashMap<String, Long> map = a;
        String strE = e(str);
        try {
            Object[] objArr = new Object[1];
            f("\uf7d4쾫쪝껅", (char) (Color.rgb(0, 0, 0) + 16813956), "\uea39㗈䤯؛턯䇭剱ꭑ䂦\uf227ᐃ鮢箁ꪕ橀꾛", "㒓亽蒀\uf88f", ViewConfiguration.getScrollDefaultDelay() >> 16, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            f("\uf7d4쾫쪝껅", (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), "\ud87a蘞俉๐缠᫈鈧ں", "ﭞ歔ڑ攢", ExpandableListView.getPackedPositionChild(0L) + 1, objArr2);
            map.put(strE, Long.valueOf(((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }
}
