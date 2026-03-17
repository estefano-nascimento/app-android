package br.com.topaz.heartbeat.crypto;

import android.graphics.ImageFormat;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes2.dex */
public class MidCryptImpl implements MidCrypt {
    private static final byte[] $$a;
    private static final int $$b;
    private static final byte[] $$d;
    private static final int $$e;

    private static native synchronized String function14(String str, String str2, String str3);

    private static native synchronized String function18(String str, String str2);

    private static native synchronized String function24(String str, String str2);

    private static native synchronized String function42(String str);

    private static native synchronized String function43(byte[] bArr);

    private static native synchronized byte[] function44(String str, String str2);

    private static native synchronized byte[] function45(byte[] bArr, String str);

    private static native synchronized String function47(String str);

    private static native synchronized boolean function48(String str);

    private static native boolean function49();

    private static native synchronized byte[] function50(byte[] bArr, String str);

    private static native synchronized String function51(String str, String str2);

    private static native synchronized String function52(String str, String str2);

    private static native synchronized byte[] function53(byte[] bArr, String str);

    private static native synchronized int function55(byte[] bArr, String str, byte[] bArr2);

    private static native synchronized byte[] function56(byte[] bArr, byte[] bArr2);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void h(short r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 + 4
            int r7 = r7 + 6
            byte[] r0 = br.com.topaz.heartbeat.crypto.MidCryptImpl.$$a
            int r9 = r9 + 101
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L10
            r3 = r8
            r4 = r2
            goto L2a
        L10:
            r3 = r2
            r6 = r9
            r9 = r8
            r8 = r6
        L14:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L23:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2a:
            int r9 = -r9
            int r8 = r8 + r9
            int r8 = r8 + (-5)
            r9 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.crypto.MidCryptImpl.h(short, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void i(byte r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 10
            int r5 = r5 * 3
            int r5 = r5 + 4
            byte[] r1 = br.com.topaz.heartbeat.crypto.MidCryptImpl.$$d
            int r6 = r6 * 4
            int r6 = r6 + 67
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L18
            r4 = r7
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r5]
        L2a:
            int r5 = r5 + 1
            int r4 = -r4
            int r6 = r6 + r4
            int r6 = r6 + 7
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.crypto.MidCryptImpl.i(byte, short, short, java.lang.Object[]):void");
    }

    static {
        byte[] bArr = {49, Ascii.NAK, Ascii.ETB, -6, -37, 10, 4, 4, 36, -24, Ascii.DC2, 4, 0};
        $$d = bArr;
        $$e = 63;
        $$a = new byte[]{82, Ascii.CAN, 71, -9, 44, -2, -11, -48, 40, 4, -26, 16, 46, -67, 6, -18, 2, 52, -41, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, 4, -26, 16, 46, -67, 6, -18, 2, 52, -42, -38, -3, 4, -10, 2, -3, -20, Ascii.GS, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, -3, -20, 44, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, 68};
        $$b = 162;
        byte b = (byte) 0;
        byte b2 = (byte) (b - 1);
        try {
            Object[] objArr = new Object[1];
            h(b, b2, (byte) (b2 + 1), objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = MidCryptImpl.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1391, 32 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {str, classLoader, false, 757416040, ((Constructor) objColorUtils).newInstance(objArr2), 757416040};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                    if (objColorUtils2 == null) {
                        char cMyPid = (char) (49854 - (Process.myPid() >> 22));
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1254;
                        int i = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 37;
                        byte b3 = bArr[12];
                        byte b4 = b3;
                        Object[] objArr4 = new Object[1];
                        i(b3, b4, b4, objArr4);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, bitsPerPixel, i, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), MotionEvent.axisFromString("") + 456, 57 - ((byte) KeyEvent.getModifierMetaStateMask())), Integer.TYPE});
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
                    try {
                        byte[] bArr2 = $$a;
                        Object[] objArr6 = new Object[1];
                        h((byte) (-bArr2[6]), bArr2[9], (byte) (-bArr2[38]), objArr6);
                        Class<?> cls = Class.forName((String) objArr6[0]);
                        Object[] objArr7 = new Object[1];
                        h((byte) (bArr2[11] - 1), (byte) (-bArr2[61]), (byte) (-bArr2[38]), objArr7);
                        Class<?> cls2 = Class.forName((String) objArr7[0]);
                        Object[] objArr8 = new Object[1];
                        h((byte) (-bArr2[58]), bArr2[8], (byte) (-bArr2[38]), objArr8);
                        Class<?> cls3 = Class.forName((String) objArr8[0]);
                        byte b5 = bArr2[9];
                        Object[] objArr9 = new Object[1];
                        h(b5, (byte) (b5 | 51), bArr2[16], objArr9);
                        Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                        Object[] objArr10 = new Object[1];
                        h(bArr2[41], (byte) 64, (byte) (-bArr2[38]), objArr10);
                        Class<?> cls4 = Class.forName((String) objArr10[0]);
                        byte b6 = (byte) (-bArr2[42]);
                        Object[] objArr11 = new Object[1];
                        h(b6, (byte) (b6 | 70), bArr2[16], objArr11);
                        Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(MidCryptImpl.class, new Object[0]);
                        if (Build.VERSION.SDK_INT <= 24) {
                            Object[] objArr12 = new Object[1];
                            h((byte) (-bArr2[38]), (byte) 91, (byte) (bArr2[14] + 1), objArr12);
                            Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(objInvoke, str, objInvoke2);
                            return;
                        }
                        byte b7 = bArr2[14];
                        Object[] objArr13 = new Object[1];
                        h(b7, (byte) 101, (byte) (b7 + 1), objArr13);
                        Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls2, cls3);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(objInvoke, objInvoke2, str);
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
            System.err.println("OFDHB:031");
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String g(String str) {
        try {
            return function42(str);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    public void function99() {
        d("11111111");
        c("22222222");
        String strF = f(d("11111111"));
        String strA = a(c("22222222"));
        g(strF);
        g(strA);
        a("function99".getBytes());
        b("function99function99function99function99function99function99function99function99function99function99");
        a();
        e("function99");
        byte[] bArrA = a("function99", "11111111|22222222");
        a("function99function99function99function99".getBytes(), "function99");
        c(bArrA, "11111111|22222222");
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String f(String str) {
        try {
            return function18(str, "mid1");
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public boolean e(String str) {
        try {
            return function48(str);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return false;
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String d(String str) {
        try {
            return function24(str, "mid1");
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public byte[] c(byte[] bArr, String str) {
        byte[] bArr2 = new byte[0];
        try {
            return function45(bArr, str);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return bArr2;
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String c(String str, String str2) {
        try {
            return function52(str, str2);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String c(String str) {
        try {
            return function24(str, "mid2");
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public byte[] b(byte[] bArr, String str) {
        try {
            return function53(bArr, str);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return new byte[0];
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String b(String str, String str2) {
        try {
            return function51(str, str2);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String b(String str) {
        try {
            return function47(str);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[0];
        try {
            return function56(bArr, bArr2);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return bArr3;
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public byte[] a(byte[] bArr, String str) {
        byte[] bArr2 = new byte[0];
        try {
            return function50(bArr, str);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return bArr2;
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public byte[] a(String str, String str2) {
        byte[] bArr = new byte[0];
        try {
            return function44(str, str2);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return bArr;
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public boolean a() {
        try {
            return function49();
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return false;
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String a(byte[] bArr) {
        try {
            return function43(bArr);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String a(String str, String str2, String str3) {
        try {
            return function14(str, str2, str3);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public String a(String str) {
        try {
            return function18(str, "mid2");
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return "";
        }
    }

    @Override // br.com.topaz.heartbeat.crypto.MidCrypt
    public int a(byte[] bArr, String str, byte[] bArr2) {
        try {
            return function55(bArr, str, bArr2);
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:031");
            return -1;
        }
    }
}
