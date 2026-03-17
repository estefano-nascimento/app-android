package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.rico.mobile.R;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.io.encoding.Base64;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes5.dex */
public class KeepAliveService extends Service {
    private static int FlutterError;
    private static int[] IsEnabledMessage;
    private static final Binder sBinder;
    private static final byte[] $$c = {122, Base64.padSymbol, 103, 127};
    private static final int $$d = 206;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {96, 16, 65, -32, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 83;
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, short r7, byte r8) {
        /*
            int r8 = r8 * 8
            int r8 = r8 + 103
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.KeepAliveService.$$c
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r6
            r8 = r7
            r4 = r2
            goto L2b
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r5
        L2b:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.KeepAliveService.$$e(byte, short, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r7, byte r8, byte r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 + 4
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.KeepAliveService.$$a
            int r9 = r9 + 10
            int r7 = r7 * 3
            int r7 = 73 - r7
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L2d
        L12:
            r3 = r2
        L13:
            r6 = r8
            r8 = r7
            r7 = r6
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            int r7 = r7 + 1
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r6
        L2d:
            int r7 = r7 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.KeepAliveService.a(byte, byte, byte, java.lang.Object[]):void");
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int[] iArr3;
        int length2;
        int[] iArr4;
        int i2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr5 = IsEnabledMessage;
        int i4 = 503835884;
        int i5 = 1;
        int i6 = 0;
        if (iArr5 != null) {
            int i7 = $10 + 81;
            $11 = i7 % 128;
            if (i7 % 2 == 0) {
                length2 = iArr5.length;
                iArr4 = new int[length2];
                i2 = 1;
            } else {
                length2 = iArr5.length;
                iArr4 = new int[length2];
                i2 = 0;
            }
            while (i2 < length2) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i6] = Integer.valueOf(iArr5[i2]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b = (byte) i6;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), TextUtils.getCapsMode("", i6, i6) + 2885, Process.getGidForName("") + 42, -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    iArr4[i2] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i2++;
                    i4 = 503835884;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr5 = iArr4;
        }
        int length3 = iArr5.length;
        int[] iArr6 = new int[length3];
        int[] iArr7 = IsEnabledMessage;
        if (iArr7 != null) {
            int i8 = $11 + 119;
            $10 = i8 % 128;
            if (i8 % 2 != 0) {
                length = iArr7.length;
                iArr2 = new int[length];
            } else {
                length = iArr7.length;
                iArr2 = new int[length];
            }
            int i9 = 0;
            while (i9 < length) {
                int i10 = $10 + 59;
                $11 = i10 % 128;
                int i11 = i10 % 2;
                try {
                    Object[] objArr3 = new Object[i5];
                    objArr3[0] = Integer.valueOf(iArr7[i9]);
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        iArr3 = iArr7;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myTid() >> 22), 2885 - ExpandableListView.getPackedPositionType(0L), 41 - KeyEvent.normalizeMetaState(0), -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                    } else {
                        iArr3 = iArr7;
                    }
                    iArr2[i9] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    i9++;
                    iArr7 = iArr3;
                    i5 = 1;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            iArr7 = iArr2;
        }
        System.arraycopy(iArr7, 0, iArr6, 0, length3);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        int i12 = $11 + 27;
        $10 = i12 % 128;
        int i13 = i12 % 2;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
            for (int i14 = 0; i14 < 16; i14++) {
                iCustomTabsCallback.FlutterError ^= iArr6[i14];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.red(0), 3547 - KeyEvent.normalizeMetaState(0), 21 - (Process.myPid() >> 22), -1900563236, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
            }
            int i15 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i15;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr6[16];
            iCustomTabsCallback.FlutterError ^= iArr6[17];
            int i16 = iCustomTabsCallback.FlutterError;
            int i17 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), View.resolveSizeAndState(0, 0, 0) + 132, Process.getGidForName("") + 25, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
            int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
            int i2 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            Object[] objArr2 = new Object[1];
            a(r2[15], r2[11], (byte) (-$$a[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, maxKeyCode, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new int[]{800315041, -1701431465, -380550932, 67275078, -1754872442, 165283226, 1334427240, -122955690, 845945164, 348309913, 212173935, -1173750240}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new int[]{1092252858, -47760115, 230832835, -995913926, -452264906, 476454790, 1456584320, -1780139716}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
            int i3 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[12]), bArr[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i3, maximumDrawingCacheSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
                int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[8], (byte) (-bArr2[3]), (byte) (-bArr2[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, capsMode, maximumFlingVelocity, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i6 = ~((-438065472) | iFreeMemory);
            int i7 = ~iFreeMemory;
            int i8 = (-635853312) + ((i6 | (~(987552127 | i7))) * (-406)) + ((~((-270027067) | i7)) * (-406)) + (((~(iFreeMemory | (-717525062))) | (~(438065471 | i7))) * WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED) + 1567066832;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, new int[]{-104702063, 663037723, -1354219134, -470062130, 1015601006, -1127420470, -1113052925, -908642202}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(16 - Color.red(0), new int[]{1766007285, -1196326684, -2101503579, -758894756, -89194239, 1513091021, 652166247, -113093175}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1113486196};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), 1236 - AndroidCharacter.getMirror('0'), 34 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1567066832, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    int i11 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[8], (byte) (-bArr3[3]), (byte) (-bArr3[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, i11, maximumDrawingCacheSize2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getCapsMode("", 0, 0), 1090 - TextUtils.indexOf("", "", 0, 0), 52 - (ViewConfiguration.getEdgeSlop() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int i12 = 873 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[8], (byte) (-bArr4[3]), (byte) (-bArr4[18]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), i12, iIndexOf, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(22 - (ViewConfiguration.getDoubleTapTimeout() >> 16), new int[]{800315041, -1701431465, -380550932, 67275078, -1754872442, 165283226, 1334427240, -122955690, 845945164, 348309913, 212173935, -1173750240}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 14, new int[]{1092252858, -47760115, 230832835, -995913926, -452264906, 476454790, 1456584320, -1780139716}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                        int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int deadChar2 = 35 - KeyEvent.getDeadChar(0, 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr5[18]), (byte) (-bArr5[12]), bArr5[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, minimumFlingVelocity, deadChar2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cMyPid = (char) (Process.myPid() >> 22);
                        int iIndexOf2 = 872 - TextUtils.indexOf("", "", 0, 0);
                        int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 35;
                        Object[] objArr17 = new Object[1];
                        a(r4[15], r4[11], (byte) (-$$a[23]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iIndexOf2, iCombineMeasuredStates, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    c = 3;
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            for (String str : strArr2) {
                int i13 = IsEnabledMessageCompanion + 107;
                ColorUtils = i13 % 128;
                int i14 = i13 % 2;
                arrayList.add(str);
            }
            throw null;
        }
        int i15 = ColorUtils + 103;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[2])[0];
        int i19 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_dialog_icon_description).substring(4, 5).length() + 399926944;
        int i20 = ~length;
        int i21 = i17 + 1190642870 + (((~(994759779 | i20)) | 9699584) * PaymentManager.ERROR_NOT_READY_PAYMENT) + (((~(i20 | 160830753)) | (~((-160830754) | length)) | 843628610) * 54) + ((length | 843628610) * 54);
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
    }

    @Override // android.app.Service
    public void onCreate() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
            int i4 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
            int iMyTid = (Process.myTid() >> 22) + 35;
            Object[] objArr2 = new Object[1];
            a(r1[15], r1[11], (byte) (-$$a[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, i4, iMyTid, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_suffix).substring(0, 4).codePointAt(1) - 27, new int[]{800315041, -1701431465, -380550932, 67275078, -1754872442, 165283226, 1334427240, -122955690, 845945164, 348309913, 212173935, -1173750240}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(16 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), new int[]{1092252858, -47760115, 230832835, -995913926, -452264906, 476454790, 1456584320, -1780139716}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char size = (char) View.MeasureSpec.getSize(0);
            int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[12]), bArr[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(size, packedPositionType, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                int keyRepeatDelay = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[8], (byte) (-bArr2[3]), (byte) (-bArr2[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, keyRepeatDelay, threadPriority, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i7 = (((945888136 + ((~(998014844 | iElapsedRealtime)) * (-301))) + (((~((-192184077) | iElapsedRealtime)) | (~((~iElapsedRealtime) | 963406456))) * (-301))) + (((~(iElapsedRealtime | (-963406457))) | (-192184077)) * 301)) - 2014610000;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_image_quiz_alt_text).substring(0, 10).codePointAt(6) - 21, new int[]{-104702063, 663037723, -1354219134, -470062130, 1015601006, -1127420470, -1113052925, -908642202}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_notification_channel_name).substring(0, 9).length() + 7, new int[]{1766007285, -1196326684, -2101503579, -758894756, -89194239, 1513091021, 652166247, -113093175}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1592538674};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 1188 - View.resolveSize(0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -2014610000, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    int gidForName = Process.getGidForName("") + 873;
                    int threadPriority2 = 35 - ((Process.getThreadPriority(0) + 20) >> 6);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[8], (byte) (-bArr3[3]), (byte) (-bArr3[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), gidForName, threadPriority2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (KeyEvent.getMaxKeyCode() >> 16), 1090 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 52 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                    int i10 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[8], (byte) (-bArr4[3]), (byte) (-bArr4[18]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iIndexOf2, i10, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) - 89, new int[]{800315041, -1701431465, -380550932, 67275078, -1754872442, 165283226, 1334427240, -122955690, 845945164, 348309913, 212173935, -1173750240}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(15 - (Process.myTid() >> 22), new int[]{1092252858, -47760115, 230832835, -995913926, -452264906, 476454790, 1456584320, -1780139716}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        int iRed = 872 - Color.red(0);
                        int i11 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr5[18]), (byte) (-bArr5[12]), bArr5[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, iRed, i11, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                        int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
                        int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        Object[] objArr17 = new Object[1];
                        a(r1[15], r1[11], (byte) (-$$a[23]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, iCombineMeasuredStates, windowTouchSlop, 573025130, false, (String) objArr17[0], null);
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
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 != i12) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i14 = IsEnabledMessageCompanion + 47;
                ColorUtils = i14 % 128;
                int i15 = i14 % 2 == 0 ? 0 : 1;
                while (i15 < strArr2.length) {
                    int i16 = ColorUtils + 47;
                    IsEnabledMessageCompanion = i16 % 128;
                    if (i16 % 2 == 0) {
                        arrayList.add(strArr2[i15]);
                        i15 += 125;
                    } else {
                        arrayList.add(strArr2[i15]);
                        i15++;
                    }
                }
            }
            throw new RuntimeException(String.valueOf(i13));
        }
        int i17 = ColorUtils + 125;
        IsEnabledMessageCompanion = i17 % 128;
        int i18 = i17 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i19 = ((int[]) objArr[0])[0];
        int i20 = ((int[]) objArr[2])[0];
        int i21 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i22 = ~iIdentityHashCode;
        int i23 = i19 + (((~(i22 | 370701168)) | (~((-784889365) | i22)) | 683672580) * (-397)) + 1544472484 + ((iIdentityHashCode | 953156964) * 397);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
        int i26 = IsEnabledMessageCompanion + 95;
        ColorUtils = i26 % 128;
        int i27 = i26 % 2;
        super.onCreate();
    }

    static void FlutterError() {
        IsEnabledMessage = new int[]{-1484609202, -1351600084, 676756456, 515554209, 32356552, 302548811, 1883935313, 1353782461, -964415045, -1998984265, -339524026, 52523523, -248870648, 319784435, 662635363, -1403084925, 667373923, 17630355};
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return sBinder;
        }
        throw null;
    }

    static {
        FlutterError = 0;
        FlutterError();
        sBinder = new Binder();
        int i = ColorUtilsCompanion + 23;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
