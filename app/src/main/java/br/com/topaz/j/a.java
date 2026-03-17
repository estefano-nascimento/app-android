package br.com.topaz.j;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.topaz.a.b;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.wrapper.DollyScannerWrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import o.ArtificialStackFrames;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Service {
    private static final byte[] $$a;
    private static final int $$b;
    private static final byte[] $$d;
    private static final int $$e;
    private static long ColorUtils;
    private static char[] ColorUtilsCompanion;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private static int ToggleMessage;
    private final b.a a = new BinderC0121a();
    private static final byte[] $$c = {96, 16, 65, -32};
    private static final int $$f = 188;
    private static int $10 = 0;
    private static int $11 = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(int r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 2
            int r6 = 3 - r6
            byte[] r0 = br.com.topaz.j.a.$$c
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r8 = r8 * 3
            int r8 = 101 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L2c
        L16:
            r3 = r2
        L17:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2c:
            int r8 = -r8
            int r8 = r8 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.j.a.$$g(int, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = br.com.topaz.j.a.$$a
            int r7 = r7 + 4
            int r1 = 21 - r6
            int r5 = r5 + 101
            byte[] r1 = new byte[r1]
            int r6 = 20 - r6
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r5
            r5 = r6
            r4 = r2
            goto L25
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L23:
            r3 = r0[r7]
        L25:
            int r7 = r7 + 1
            int r5 = r5 + r3
            int r5 = r5 + (-5)
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.j.a.b(short, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(int r7, int r8, byte r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 + 4
            int r9 = r9 * 3
            int r9 = r9 + 67
            int r8 = 25 - r8
            byte[] r0 = br.com.topaz.j.a.$$d
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r9 = r7
            r3 = r8
            r4 = r2
            goto L2a
        L13:
            r3 = r2
            r6 = r9
            r9 = r7
            r7 = r6
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            int r9 = r9 + 1
            if (r4 != r8) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r0[r9]
        L2a:
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.j.a.c(int, int, byte, java.lang.Object[]):void");
    }

    static {
        byte[] bArr = {7, -41, 6, -73, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
        $$d = bArr;
        $$e = 177;
        byte[] bArr2 = {69, -35, SignedBytes.MAX_POWER_OF_TWO, 1, -44, 2, Ascii.VT, 48, -40, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 41, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 42, 38, 3, -4, 10, -2, 3, Ascii.DC4, -29, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, 3, Ascii.DC4, -44, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, PSSSigner.TRAILER_IMPLICIT};
        $$a = bArr2;
        $$b = 220;
        IsEnabledMessage = 0;
        ToggleMessage = 1;
        FlutterError = 0;
        IsEnabledMessageCompanion = 1;
        IsEnabledMessage();
        try {
            byte b = bArr2[3];
            byte b2 = (byte) (b - 1);
            Object[] objArr = new Object[1];
            b(b2, (byte) (b2 | Ascii.SI), (byte) (b - 1), objArr);
            String str = (String) objArr[0];
            ClassLoader classLoader = a.class.getClassLoader();
            try {
                Object[] objArr2 = {-814379782};
                Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getTapTimeout() >> 16) + 1392, 33 - (ViewConfiguration.getPressedStateDuration() >> 16), -1455413996, false, null, new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {str, classLoader, false, 1746767369, ((Constructor) objColorUtils).newInstance(objArr2), 1746767369};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
                    if (objColorUtils2 == null) {
                        char mode = (char) (View.MeasureSpec.getMode(0) + 49854);
                        int iRgb = 16778469 + Color.rgb(0, 0, 0);
                        int pressedStateDuration = 38 - (ViewConfiguration.getPressedStateDuration() >> 16);
                        Object[] objArr4 = new Object[1];
                        c(bArr[20], (byte) (-bArr[32]), bArr[24], objArr4);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mode, iRgb, pressedStateDuration, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.getDefaultSize(0, 0), 455 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), KeyEvent.keyCodeFromString("") + 58), Integer.TYPE});
                    }
                    Object[] objArr5 = (Object[]) ((Method) objColorUtils2).invoke(null, objArr3);
                    if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
                        ArrayList arrayList = new ArrayList();
                        String[] strArr = (String[]) objArr5[2];
                        if (strArr != null) {
                            int i = IsEnabledMessageCompanion + 3;
                            FlutterError = i % 128;
                            if (i % 2 == 0) {
                                int i2 = 2 % 2;
                            }
                            int i3 = 0;
                            while (i3 < strArr.length) {
                                int i4 = FlutterError + 27;
                                IsEnabledMessageCompanion = i4 % 128;
                                if (i4 % 2 == 0) {
                                    arrayList.add(strArr[i3]);
                                    i3 += 27;
                                } else {
                                    arrayList.add(strArr[i3]);
                                    i3++;
                                }
                            }
                        }
                    }
                    try {
                        byte[] bArr3 = $$a;
                        byte b3 = bArr3[38];
                        Object[] objArr6 = new Object[1];
                        b(b3, (byte) (-bArr3[9]), b3, objArr6);
                        Class<?> cls = Class.forName((String) objArr6[0]);
                        byte b4 = bArr3[38];
                        Object[] objArr7 = new Object[1];
                        b(b4, (byte) (b4 - 5), bArr3[102], objArr7);
                        Class<?> cls2 = Class.forName((String) objArr7[0]);
                        byte b5 = bArr3[38];
                        Object[] objArr8 = new Object[1];
                        b(b5, b5, bArr3[18], objArr8);
                        Class<?> cls3 = Class.forName((String) objArr8[0]);
                        Object[] objArr9 = new Object[1];
                        b(bArr3[5], bArr3[6], (byte) 56, objArr9);
                        Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                        Object[] objArr10 = new Object[1];
                        b(bArr3[38], bArr3[43], (byte) (bArr3[2] + 1), objArr10);
                        Class<?> cls4 = Class.forName((String) objArr10[0]);
                        byte b6 = bArr3[5];
                        byte b7 = (byte) (b6 + 5);
                        Object[] objArr11 = new Object[1];
                        b(b6, b7, (byte) (b7 | 72), objArr11);
                        Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(a.class, new Object[0]);
                        if (Build.VERSION.SDK_INT <= 24) {
                            Object[] objArr12 = new Object[1];
                            b((byte) (bArr3[42] - 1), bArr3[58], (byte) ($$b & 383), objArr12);
                            Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(objInvoke, str, objInvoke2);
                        } else {
                            Object[] objArr13 = new Object[1];
                            b((byte) (bArr3[42] - 1), bArr3[23], (byte) 102, objArr13);
                            Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls2, cls3);
                            declaredMethod2.setAccessible(true);
                            declaredMethod2.invoke(objInvoke, objInvoke2, str);
                        }
                        int i5 = IsEnabledMessageCompanion + 111;
                        FlutterError = i5 % 128;
                        if (i5 % 2 != 0) {
                            int i6 = 93 / 0;
                        }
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

    private static void d(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i4 = $10 + 43;
        $11 = i4 % 128;
        int i5 = i4 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i6 = $10 + 59;
            $11 = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = artificialStackFrames.IsEnabledMessage;
                try {
                    Object[] objArr2 = {Integer.valueOf(ColorUtilsCompanion[i2 << i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (46918 - View.resolveSize(0, 0)), 1682 - (ViewConfiguration.getWindowTouchSlop() >> 8), 33 - (ViewConfiguration.getDoubleTapTimeout() >> 16), -686210087, false, $$g(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i7), Long.valueOf(ColorUtils), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2637, Color.red(0) + 42, -1974939032, false, $$g(b3, b4, (byte) (b4 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i7] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 5124, 78 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                int i8 = artificialStackFrames.IsEnabledMessage;
                Object[] objArr5 = {Integer.valueOf(ColorUtilsCompanion[i2 + i8])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.getDefaultSize(0, 0) + 46918), Drawable.resolveOpacity(0, 0) + 1682, KeyEvent.normalizeMetaState(0) + 33, -686210087, false, $$g(b5, b6, b6), new Class[]{Integer.TYPE});
                }
                Object[] objArr6 = {Long.valueOf(((Long) ((Method) objColorUtils4).invoke(null, objArr5)).longValue()), Long.valueOf(i8), Long.valueOf(ColorUtils), Integer.valueOf(c)};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils5 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getSize(0), 2637 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 42, -1974939032, false, $$g(b7, b8, (byte) (b8 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i8] = ((Long) ((Method) objColorUtils5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils6 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils6 == null) {
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 5125, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils6).invoke(null, objArr7);
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i9 = $10 + 91;
            $11 = i9 % 128;
            int i10 = i9 % 2;
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr8 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils7 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils7 == null) {
                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), ImageFormat.getBitsPerPixel(0) + 5126, 78 - ImageFormat.getBitsPerPixel(0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils7).invoke(null, objArr8);
        }
        objArr[0] = new String(cArr);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
            int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
            int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            c((byte) (bArr[38] - 1), bArr[24], (byte) (-bArr[27]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, maxKeyCode, offsetAfter, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(21 - MotionEvent.axisFromString(""), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, (char) (View.getDefaultSize(0, 0) + 22598), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d((ViewConfiguration.getTouchSlop() >> 8) + 15, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 92, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.template_percent).substring(0, 4).codePointAt(3) + 58370), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf2 = (char) (TextUtils.lastIndexOf("", '0') + 1);
            int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
            int i2 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            Object[] objArr5 = new Object[1];
            c(r17[20], (byte) (-$$d[32]), r17[24], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, iIndexOf, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char trimmedLength = (char) TextUtils.getTrimmedLength("");
                int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 872;
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
                byte b = (byte) ($$e & 104);
                byte[] bArr2 = $$d;
                byte b2 = bArr2[33];
                byte b3 = bArr2[17];
                Object[] objArr6 = new Object[1];
                c(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, windowTouchSlop, packedPositionType, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 1820490020;
            int i5 = ~length;
            int i6 = ((((~(i5 | 733215933)) | ((~((-422374600) | i5)) | 269221954)) * (-397)) - 1496268116) + ((length | 849285242) * 397) + 2027191696;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_app_name).substring(0, 15).length() + 1, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).length() + 36, (char) (Drawable.resolveOpacity(0, 0) + 9535), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d((ViewConfiguration.getKeyRepeatDelay() >> 16) + 16, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_today_description).substring(1, 2).length() + 52, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) + 29729), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {695665932};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0, 0), 1188 - (ViewConfiguration.getTouchSlop() >> 8), View.combineMeasuredStates(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 2027191696, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                    int defaultSize = View.getDefaultSize(0, 0) + 872;
                    int packedPositionType2 = 35 - ExpandableListView.getPackedPositionType(0L);
                    byte b4 = (byte) ($$e & 104);
                    byte[] bArr3 = $$d;
                    Object[] objArr12 = new Object[1];
                    c(b4, bArr3[33], bArr3[17], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, defaultSize, packedPositionType2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 1090, MotionEvent.axisFromString("") + 53), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                    int i9 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
                    int keyRepeatDelay = 35 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    byte b5 = (byte) ($$e & 104);
                    byte[] bArr4 = $$d;
                    Object[] objArr13 = new Object[1];
                    c(b5, bArr4[33], bArr4[17], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, i9, keyRepeatDelay, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.minutes_text).substring(0, 5).codePointAt(3) - 95, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_no_selection_description).substring(0, 1).codePointAt(0) + 22520), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    d((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 14, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) - 89, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 58452), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int i10 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                        int iAxisFromString = 34 - MotionEvent.axisFromString("");
                        Object[] objArr16 = new Object[1];
                        c(r11[20], (byte) (-$$d[32]), r11[24], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), i10, iAxisFromString, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char gidForName = (char) ((-1) - Process.getGidForName(""));
                        int trimmedLength2 = TextUtils.getTrimmedLength("") + 872;
                        int defaultSize2 = View.getDefaultSize(0, 0) + 35;
                        byte[] bArr5 = $$d;
                        Object[] objArr17 = new Object[1];
                        c((byte) (bArr5[38] - 1), bArr5[24], (byte) (-bArr5[27]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, trimmedLength2, defaultSize2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i11 = ((int[]) objArr[3])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            int i13 = IsEnabledMessage + 9;
            ToggleMessage = i13 % 128;
            int i14 = i13 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i18 = i15 + 658837036 + (((~iIdentityHashCode) | 83964050) * 1324) + (((~(iIdentityHashCode | 256848050)) | (~(898742482 | iIdentityHashCode))) * (-1324)) + 997500992;
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr18[0])[0] = i20 ^ (i20 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i21 = IsEnabledMessage + 119;
            int i22 = i21 % 128;
            ToggleMessage = i22;
            int i23 = 2;
            int i24 = i21 % 2;
            int i25 = i22 + 33;
            IsEnabledMessage = i25 % 128;
            int i26 = i25 % 2;
            int i27 = 0;
            while (i27 < strArr3.length) {
                int i28 = IsEnabledMessage + 29;
                ToggleMessage = i28 % 128;
                if (i28 % i23 == 0) {
                    arrayList.add(strArr3[i27]);
                    i27 += 46;
                } else {
                    arrayList.add(strArr3[i27]);
                    i27++;
                }
                i23 = 2;
            }
        }
        int[] iArr = new int[i12];
        int i29 = i12 - 1;
        iArr[i29] = 1;
        Toast.makeText((Context) null, iArr[((i12 * i29) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i30 = ((int[]) objArr[0])[0];
        int i31 = ((int[]) objArr[2])[0];
        int i32 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i33 = i30 + (-1192559412) + (((~((-151061649) | iIdentityHashCode2)) | (~((~iIdentityHashCode2) | 1004528884))) * (-318)) + (((~(156042452 | iIdentityHashCode2)) | 848486432) * (-318)) + (((~(iIdentityHashCode2 | (-156042453))) | (-999548081)) * 318);
        int i34 = (i33 << 13) ^ i33;
        int i35 = i34 ^ (i34 >>> 17);
        ((int[]) objArr19[0])[0] = i35 ^ (i35 << 5);
        int i36 = IsEnabledMessage + 7;
        ToggleMessage = i36 % 128;
        int i37 = i36 % 2;
    }

    @Override // android.app.Service
    public void onCreate() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.onCreate();
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
            int i2 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            int iGreen = Color.green(0) + 35;
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            c((byte) (bArr[38] - 1), bArr[24], (byte) (-bArr[27]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, i2, iGreen, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(22 - (ViewConfiguration.getEdgeSlop() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) + SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 22563), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d((ViewConfiguration.getTouchSlop() >> 8) + 15, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + 58356), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 1);
            int i3 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 36;
            Object[] objArr5 = new Object[1];
            c(r17[20], (byte) (-$$d[32]), r17[24], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i3, bitsPerPixel, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = IsEnabledMessage + 77;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char mode = (char) View.MeasureSpec.getMode(0);
                int i6 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                int bitsPerPixel2 = ImageFormat.getBitsPerPixel(0) + 36;
                byte b = (byte) ($$e & 104);
                byte[] bArr2 = $$d;
                byte b2 = bArr2[33];
                byte b3 = bArr2[17];
                Object[] objArr6 = new Object[1];
                c(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(mode, i6, bitsPerPixel2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iNextInt = new Random().nextInt(2144925851);
            int i9 = ~iNextInt;
            int i10 = (~((-881320197) | i9)) | 268500992;
            int i11 = ~(iNextInt | 887089540);
            int i12 = ((((i10 | i11) * (-252)) + 98363780) + ((i11 | (~(i9 | (-612819205)))) * 252)) - 1724680655;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr[0])[0] = i14 ^ (i14 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.face_prompt_message).substring(0, 4).codePointAt(1) - 78, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 9500), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).length() + 15, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) + 7, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.copy).substring(0, 3).length() + 29772), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {974451585};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 1188 - View.MeasureSpec.getSize(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1724680655, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                    int i15 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34;
                    byte b4 = (byte) ($$e & 104);
                    byte[] bArr3 = $$d;
                    Object[] objArr12 = new Object[1];
                    c(b4, bArr3[33], bArr3[17], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, offsetBefore, i15, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", ""), KeyEvent.keyCodeFromString("") + 1090, 52 - TextUtils.getCapsMode("", 0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int size = View.MeasureSpec.getSize(0) + 872;
                    int i16 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                    byte b5 = (byte) ($$e & 104);
                    byte[] bArr4 = $$d;
                    Object[] objArr14 = new Object[1];
                    c(b5, bArr4[33], bArr4[17], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, size, i16, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.default_error_message).substring(7, 8).length() - 1, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 22500), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_face_or_screen_lock_label).substring(0, 2).length() + 13, 22 - (Process.myPid() >> 22), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_copy_text).substring(4, 5).codePointAt(0) + 58438), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                        int iResolveOpacity = 35 - Drawable.resolveOpacity(0, 0);
                        Object[] objArr17 = new Object[1];
                        c(r8[20], (byte) (-$$d[32]), r8[24], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, scrollDefaultDelay, iResolveOpacity, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                        int mode2 = View.MeasureSpec.getMode(0) + 872;
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
                        byte[] bArr5 = $$d;
                        Object[] objArr18 = new Object[1];
                        c((byte) (bArr5[38] - 1), bArr5[24], (byte) (-bArr5[27]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, mode2, packedPositionChild, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i17 = ((int[]) objArr[3])[0];
        int i18 = ((int[]) objArr[2])[0];
        if (i18 == i17) {
            int i19 = IsEnabledMessage + 31;
            ToggleMessage = i19 % 128;
            int i20 = i19 % 2;
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i21 = ((int[]) objArr[0])[0];
            int i22 = ((int[]) objArr[2])[0];
            int i23 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i24 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
            int i25 = i21 + 1328381668 + (((~((-535188811) | i24)) | (-1073665403)) * AppToAppConstants.ERROR_INVALID_CARD) + ((~((~i24) | (-453263681))) * AppToAppConstants.ERROR_INVALID_CARD) + (((~(i24 | (-620401723))) | (-535188811)) * 502);
            int i26 = (i25 << 13) ^ i25;
            int i27 = i26 ^ (i26 >>> 17);
            ((int[]) objArr19[0])[0] = i27 ^ (i27 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i28 = ToggleMessage + 63;
            IsEnabledMessage = i28 % 128;
            int i29 = i28 % 2 == 0 ? 0 : 1;
            while (i29 < strArr3.length) {
                int i30 = ToggleMessage + 31;
                IsEnabledMessage = i30 % 128;
                if (i30 % 2 != 0) {
                    arrayList.add(strArr3[i29]);
                    i29 += 40;
                } else {
                    arrayList.add(strArr3[i29]);
                    i29++;
                }
            }
        }
        throw new RuntimeException(String.valueOf(i18));
    }

    /* JADX INFO: renamed from: br.com.topaz.j.a$a, reason: collision with other inner class name */
    class BinderC0121a extends b.a {
        @Override // br.com.topaz.a.b
        public boolean a() {
            v vVar = new v();
            return new DollyScannerWrapper().a(vVar.a(191), vVar.a(194), DollyScannerWrapper.a, 0, 0).a();
        }

        BinderC0121a() {
        }
    }

    static void IsEnabledMessage() {
        ColorUtilsCompanion = new char[]{27401, 60316, 27192, 60116, 26991, 59395, 26768, 61296, 28631, 61041, 27970, 60837, 27689, 60617, 25456, 57867, 25253, 57617, 25040, 57449, 26371, 59297, 55085, 22462, 54813, 22262, 54611, 21551, 54448, 21292, 54269, 21059, 53536, 20898, 53273, 20727, 57153, 5755, 38634, 5971, 38846, 5207, 38271, 5612, 37449, 4774, 37717, 4166, 37110, 4442, 37303, 7704, 40826, 18184, 51103, 17968, 50881, 17789, 50186, 17545, 49966, 17401, 49770, 16662, 49559, 16410, 49372, 20329, 52738};
        ColorUtils = -4956963600689220684L;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        b.a aVar = this.a;
        int i4 = i2 + 77;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return aVar;
        }
        throw null;
    }
}
