package br.com.topaz.heartbeat.crypto;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import br.com.topaz.f1.v;
import br.com.topaz.n.d;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes2.dex */
public class FileDecryption implements d {
    private static final byte[] $$a;
    private static final int $$b;
    private static final byte[] $$d;
    private static final int $$e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0023). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = 106 - r8
            int r6 = 108 - r6
            byte[] r0 = br.com.topaz.heartbeat.crypto.FileDecryption.$$a
            int r7 = 21 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L11
            r6 = r7
            r3 = r8
            r4 = r2
            goto L23
        L11:
            r3 = r2
        L12:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L21:
            r3 = r0[r8]
        L23:
            int r8 = r8 + 1
            int r6 = r6 + r3
            int r6 = r6 + (-5)
            r3 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.crypto.FileDecryption.b(int, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r0 = 10 - r8
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r6 = r6 * 2
            int r6 = r6 + 67
            byte[] r1 = br.com.topaz.heartbeat.crypto.FileDecryption.$$d
            byte[] r0 = new byte[r0]
            int r8 = 9 - r8
            r2 = 0
            if (r1 != 0) goto L19
            r3 = r7
            r6 = r8
            r4 = r2
            goto L31
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            r0[r3] = r4
            if (r3 != r8) goto L29
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L29:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L31:
            int r6 = r6 + r7
            int r6 = r6 + 7
            r7 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.crypto.FileDecryption.c(int, short, int, java.lang.Object[]):void");
    }

    private static native synchronized byte[] function46(byte[] bArr, byte[] bArr2, byte[] bArr3);

    static {
        byte[] bArr = {52, 62, 91, -7, 37, -10, -4, -4, -36, Ascii.CAN, -18, -4, 0};
        $$d = bArr;
        $$e = 219;
        $$a = new byte[]{88, ByteSourceJsonBootstrapper.UTF8_BOM_2, -118, -78, -44, 2, Ascii.VT, 48, -40, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 41, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 42, 38, 3, -4, 10, -2, 3, Ascii.DC4, -29, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, 3, Ascii.DC4, -44, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, PSSSigner.TRAILER_IMPLICIT};
        $$b = 12;
        byte b = (byte) (12 - 5);
        try {
            Object[] objArr = new Object[1];
            b(b, (byte) (b | 8), (byte) 102, objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = FileDecryption.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), ImageFormat.getBitsPerPixel(0) + 1393, 32 - ImageFormat.getBitsPerPixel(0), -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {str, classLoader, false, -2070806385, ((Constructor) objColorUtils).newInstance(objArr2), -2070806385};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                    if (objColorUtils2 == null) {
                        char cResolveSize = (char) (49854 - View.resolveSize(0, 0));
                        int windowTouchSlop = 1253 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        int doubleTapTimeout = 38 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        byte b2 = bArr[12];
                        byte b3 = b2;
                        Object[] objArr4 = new Object[1];
                        c(b2, b3, b3, objArr4);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, windowTouchSlop, doubleTapTimeout, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 454, Color.red(0) + 58), Integer.TYPE});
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
                        b(bArr2[5], (byte) (-bArr2[9]), (byte) 97, objArr6);
                        Class<?> cls = Class.forName((String) objArr6[0]);
                        byte b4 = bArr2[5];
                        byte b5 = (byte) (b4 - 2);
                        Object[] objArr7 = new Object[1];
                        b(b4, b5, (byte) (b5 | 81), objArr7);
                        Class<?> cls2 = Class.forName((String) objArr7[0]);
                        byte b6 = bArr2[5];
                        byte b7 = bArr2[38];
                        Object[] objArr8 = new Object[1];
                        b(b6, b7, (byte) (b7 | 56), objArr8);
                        Class<?> cls3 = Class.forName((String) objArr8[0]);
                        Object[] objArr9 = new Object[1];
                        b(bArr2[38], bArr2[6], bArr2[35], objArr9);
                        Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                        Object[] objArr10 = new Object[1];
                        b(bArr2[5], bArr2[43], (byte) (bArr2[55] - 1), objArr10);
                        Class<?> cls4 = Class.forName((String) objArr10[0]);
                        byte b8 = bArr2[38];
                        Object[] objArr11 = new Object[1];
                        b(b8, (byte) (b8 + 2), bArr2[37], objArr11);
                        Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(FileDecryption.class, new Object[0]);
                        if (Build.VERSION.SDK_INT <= 24) {
                            byte b9 = bArr2[58];
                            Object[] objArr12 = new Object[1];
                            b((byte) 0, b9, b9, objArr12);
                            Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(objInvoke, str, objInvoke2);
                            return;
                        }
                        byte b10 = (byte) 0;
                        Object[] objArr13 = new Object[1];
                        b(b10, bArr2[23], b10, objArr13);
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
            System.err.println("OFDHB:032");
        }
    }

    @Override // br.com.topaz.n.d
    public byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null) {
            return bArr2;
        }
        try {
            return function46(bArr, new byte[]{127, 78, 47, -41, 52, -122, -99, -61, 45, 71, -99, -97, Ascii.FF, -96, -118, -120}, new v().a(1).getBytes());
        } catch (UnsatisfiedLinkError unused) {
            System.err.println("OFDHB:032");
            return bArr2;
        }
    }
}
