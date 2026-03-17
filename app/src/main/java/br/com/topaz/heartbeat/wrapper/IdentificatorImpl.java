package br.com.topaz.heartbeat.wrapper;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.topaz.i1.b;
import br.com.topaz.o.c;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes2.dex */
public class IdentificatorImpl implements b {
    private static final byte[] $$a;
    private static final int $$b;
    private static final byte[] $$d;
    private static final int $$e;
    private static Context b;
    private c a;

    private static native String function394(int i);

    private static native String getNativeDigest1();

    private static native String getNativeDigest2();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void h(byte r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = 108 - r8
            int r7 = r7 + 6
            int r6 = 106 - r6
            byte[] r0 = br.com.topaz.heartbeat.wrapper.IdentificatorImpl.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L11
            r4 = r8
            r3 = r2
            r8 = r6
            goto L26
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L21:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L26:
            int r4 = -r4
            int r6 = r6 + r4
            int r8 = r8 + 1
            int r6 = r6 + (-5)
            r5 = r8
            r8 = r6
            r6 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.wrapper.IdentificatorImpl.h(byte, int, int, java.lang.Object[]):void");
    }

    private static void i(int i, short s, short s2, Object[] objArr) {
        int i2 = 67 - (i * 2);
        byte[] bArr = $$d;
        int i3 = 4 - (s * 4);
        int i4 = s2 * 4;
        byte[] bArr2 = new byte[10 - i4];
        int i5 = 9 - i4;
        int i6 = -1;
        if (bArr == null) {
            int i7 = i3 + (-i5) + 7;
            i3++;
            i2 = i7;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i2;
            if (i6 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i8 = i3;
            i3 = i8 + 1;
            i2 = i2 + (-bArr[i3]) + 7;
        }
    }

    static {
        byte[] bArr = {75, -15, 104, -30, -37, 10, 4, 4, 36, -24, Ascii.DC2, 4, 0};
        $$d = bArr;
        $$e = 195;
        byte[] bArr2 = {42, -27, Ascii.SUB, 101, 45, -52, -10, 49, -5, 4, -26, 16, 46, -67, 6, -18, 2, 52, -41, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, 4, -26, 16, 46, -67, 6, -18, 2, 52, -42, -38, -3, 4, -10, 2, -3, -20, Ascii.GS, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, -3, -20, 44, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, 68};
        $$a = bArr2;
        $$b = 66;
        byte b2 = (byte) 0;
        try {
            Object[] objArr = new Object[1];
            h((byte) (66 | 36), b2, (byte) (-bArr2[42]), objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = IdentificatorImpl.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror('0')), TextUtils.indexOf((CharSequence) "", '0') + 1393, 33 - ExpandableListView.getPackedPositionType(0L), -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {str, classLoader, false, -1658847938, ((Constructor) objColorUtils).newInstance(objArr2), -1658847938};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                    if (objColorUtils2 == null) {
                        char cCombineMeasuredStates = (char) (View.combineMeasuredStates(0, 0) + 49854);
                        int longPressTimeout = 1253 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int iAlpha = Color.alpha(0) + 38;
                        byte b3 = bArr[12];
                        byte b4 = b3;
                        Object[] objArr4 = new Object[1];
                        i(b3, b4, b4, objArr4);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, longPressTimeout, iAlpha, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0')), 455 - TextUtils.getOffsetBefore("", 0), 58 - (ViewConfiguration.getTouchSlop() >> 8)), Integer.TYPE});
                    }
                    Object[] objArr5 = (Object[]) ((Method) objColorUtils2).invoke(null, objArr3);
                    if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
                        ArrayList arrayList = new ArrayList();
                        String[] strArr = (String[]) objArr5[2];
                        if (strArr != null) {
                            for (String str2 : strArr) {
                                arrayList.add(str2);
                            }
                        }
                    }
                    byte b5 = (byte) 97;
                    try {
                        byte[] bArr3 = $$a;
                        Object[] objArr6 = new Object[1];
                        h(b5, (byte) (-bArr3[21]), bArr3[16], objArr6);
                        Class<?> cls = Class.forName((String) objArr6[0]);
                        Object[] objArr7 = new Object[1];
                        h((byte) 81, (byte) (bArr3[11] - 1), bArr3[16], objArr7);
                        Class<?> cls2 = Class.forName((String) objArr7[0]);
                        Object[] objArr8 = new Object[1];
                        h((byte) ($$b - 5), (byte) (-bArr3[6]), bArr3[16], objArr8);
                        Class<?> cls3 = Class.forName((String) objArr8[0]);
                        Object[] objArr9 = new Object[1];
                        h(bArr3[12], bArr3[9], (byte) (-bArr3[8]), objArr9);
                        Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                        Object[] objArr10 = new Object[1];
                        h((byte) 37, bArr3[41], bArr3[16], objArr10);
                        Class<?> cls4 = Class.forName((String) objArr10[0]);
                        Object[] objArr11 = new Object[1];
                        h((byte) (-bArr3[37]), (byte) (-bArr3[42]), (byte) (-bArr3[8]), objArr11);
                        Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(IdentificatorImpl.class, new Object[0]);
                        if (Build.VERSION.SDK_INT > 24) {
                            Object[] objArr12 = new Object[1];
                            h(b2, bArr3[14], b2, objArr12);
                            Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls2, cls3);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(objInvoke, objInvoke2, str);
                            return;
                        }
                        byte b6 = (byte) (-bArr3[6]);
                        byte b7 = (byte) (-bArr3[8]);
                        Object[] objArr13 = new Object[1];
                        h(b6, b7, (byte) (b7 - 5), objArr13);
                        Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls3, cls2);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(objInvoke, str, objInvoke2);
                    } catch (InvocationTargetException e) {
                        Throwable cause = e.getCause();
                        if (cause == null) {
                            throw e;
                        }
                        throw cause;
                    }
                } catch (Throwable th) {
                    Throwable cause2 = th.getCause();
                    if (cause2 == null) {
                        throw th;
                    }
                    throw cause2;
                }
            } catch (Throwable th2) {
                Throwable cause3 = th2.getCause();
                if (cause3 == null) {
                    throw th2;
                }
                throw cause3;
            }
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:033");
        }
    }

    @Override // br.com.topaz.i1.b
    public String d() {
        String strC = this.a.c();
        return strC == null ? e() : strC;
    }

    @Override // br.com.topaz.i1.b
    public String c() {
        String strD = this.a.d();
        return strD == null ? f() : strD;
    }

    @Override // br.com.topaz.i1.b
    public List<Map<String, String>> b() {
        try {
            return this.a.b();
        } catch (Exception unused) {
            g();
            return new ArrayList();
        }
    }

    @Override // br.com.topaz.i1.b
    public long a() {
        return this.a.a();
    }

    public static Context getContext() {
        return b;
    }

    private void g() {
        try {
            this.a.e();
        } catch (Exception unused) {
        }
    }

    private String f() {
        String strA = a(2);
        this.a.b(strA);
        return strA;
    }

    private String e() {
        String strA = a(1);
        this.a.a(strA);
        return strA;
    }

    public static String b(int i) {
        try {
            return function394(i);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:033");
            return "";
        }
    }

    private String a(int i) {
        synchronized (this) {
            try {
                if (i == 1) {
                    return getNativeDigest1();
                }
                return getNativeDigest2();
            } catch (UnsatisfiedLinkError unused) {
                System.err.println("OFDHB:033");
                return "";
            }
        }
    }

    public IdentificatorImpl(Context context, c cVar) {
        b = context;
        this.a = cVar;
    }
}
