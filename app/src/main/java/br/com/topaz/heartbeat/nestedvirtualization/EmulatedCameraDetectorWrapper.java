package br.com.topaz.heartbeat.nestedvirtualization;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes2.dex */
public class EmulatedCameraDetectorWrapper {
    private static final byte[] $$a;
    private static final int $$b;
    private static final byte[] $$d;
    private static final int $$e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = 21 - r8
            byte[] r0 = br.com.topaz.heartbeat.nestedvirtualization.EmulatedCameraDetectorWrapper.$$a
            int r6 = 106 - r6
            int r7 = 108 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L11
            r7 = r6
            r3 = r8
            r4 = r2
            goto L28
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L21:
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L28:
            int r3 = r3 + r6
            int r6 = r3 + (-5)
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.nestedvirtualization.EmulatedCameraDetectorWrapper.b(int, int, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 67
            int r8 = r8 * 2
            int r8 = 10 - r8
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r0 = br.com.topaz.heartbeat.nestedvirtualization.EmulatedCameraDetectorWrapper.$$d
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r4 = r2
            r7 = r6
            goto L29
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r0[r6]
        L29:
            int r6 = r6 + 1
            int r3 = -r3
            int r7 = r7 + r3
            int r7 = r7 + 7
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.nestedvirtualization.EmulatedCameraDetectorWrapper.c(short, byte, short, java.lang.Object[]):void");
    }

    private static native int function1932();

    static {
        byte[] bArr = {88, ByteSourceJsonBootstrapper.UTF8_BOM_2, -118, -78, -37, 10, 4, 4, 36, -24, Ascii.DC2, 4, 0};
        $$d = bArr;
        $$e = 153;
        byte[] bArr2 = {63, 82, Ascii.DC2, 66, -44, 2, Ascii.VT, 48, -40, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 41, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 42, 38, 3, -4, 10, -2, 3, Ascii.DC4, -29, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, 3, Ascii.DC4, -44, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, PSSSigner.TRAILER_IMPLICIT};
        $$a = bArr2;
        $$b = 101;
        byte b = (byte) (101 + 1);
        try {
            byte b2 = (byte) (bArr2[42] - 1);
            Object[] objArr = new Object[1];
            b(b, b2, (byte) (b2 | 8), objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = EmulatedCameraDetectorWrapper.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (ViewConfiguration.getEdgeSlop() >> 16) + 1392, View.resolveSize(0, 0) + 33, -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {str, classLoader, false, 152131693, ((Constructor) objColorUtils).newInstance(objArr2), 152131693};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                    if (objColorUtils2 == null) {
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + ByteSourceJsonBootstrapper.UTF8_BOM_3);
                        int iIndexOf = 1253 - TextUtils.indexOf("", "");
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 38;
                        byte b3 = bArr[12];
                        byte b4 = b3;
                        Object[] objArr4 = new Object[1];
                        c(b3, b4, b4, objArr4);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, iIndexOf, minimumFlingVelocity, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 455, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 57), Integer.TYPE});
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
                        int i = $$b;
                        byte[] bArr3 = $$a;
                        Object[] objArr6 = new Object[1];
                        b((byte) (i - 4), bArr3[5], (byte) (-bArr3[9]), objArr6);
                        Class<?> cls = Class.forName((String) objArr6[0]);
                        byte b5 = (byte) (bArr3[1] - 1);
                        byte b6 = bArr3[5];
                        Object[] objArr7 = new Object[1];
                        b(b5, b6, (byte) (b6 - 2), objArr7);
                        Class<?> cls2 = Class.forName((String) objArr7[0]);
                        Object[] objArr8 = new Object[1];
                        b((byte) 61, bArr3[5], bArr3[38], objArr8);
                        Class<?> cls3 = Class.forName((String) objArr8[0]);
                        Object[] objArr9 = new Object[1];
                        b(bArr3[35], bArr3[38], bArr3[6], objArr9);
                        Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                        Object[] objArr10 = new Object[1];
                        b((byte) (i & 191), bArr3[5], bArr3[43], objArr10);
                        Class<?> cls4 = Class.forName((String) objArr10[0]);
                        byte b7 = bArr3[37];
                        byte b8 = bArr3[38];
                        Object[] objArr11 = new Object[1];
                        b(b7, b8, (byte) (b8 + 2), objArr11);
                        Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(EmulatedCameraDetectorWrapper.class, new Object[0]);
                        if (Build.VERSION.SDK_INT <= 24) {
                            byte b9 = bArr3[58];
                            Object[] objArr12 = new Object[1];
                            b(b9, (byte) 0, b9, objArr12);
                            Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(objInvoke, str, objInvoke2);
                            return;
                        }
                        byte b10 = (byte) 0;
                        Object[] objArr13 = new Object[1];
                        b(b10, b10, bArr3[23], objArr13);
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
        }
    }

    int a() {
        return function1932();
    }
}
