package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes5.dex */
public class ChromeCustomTabsActivitySingleInstance extends ChromeCustomTabsActivity {
    protected static final String LOG_TAG = "ChromeCustomTabsActivitySingleInstance";
    private static final byte[] $$g = {Ascii.GS, 121, 75, Ascii.SUB};
    private static final int $$h = 46;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {109, -106, -80, -79, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 237;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static char[] ColorUtils = {7708, 7901, 7680, 7685, 7720, 7718, 7714, 7719, 7717, 7723, 7720, 7723, 7717, 7713, 7739, 7738, 7717, 7718, 7903, 7896, 7720, 7698, 7781, 7733, 7739, 7733, 7736, 7732, 7734, 7731, 7725, 7739, 7742, 7686, 7686, 7737, 7729, 7700, 7921, 7821, 7821, 7831, 7821, 7827, 7820, 7813, 7814, 7830, 7928, 7922, 7826, 7825, 7830, 7696, 7875, 7931, 7934, 7934, 7926, 7880, 7892, 7874, 7935, 7895, 7891, 7875, 7876, 7873, 7878};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$j(byte r7, short r8, int r9) {
        /*
            int r9 = r9 * 4
            int r9 = 1 - r9
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivitySingleInstance.$$g
            int r7 = 106 - r7
            int r8 = r8 * 3
            int r8 = 4 - r8
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L27
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L22
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L22:
            r3 = r0[r8]
            r6 = r3
            r3 = r7
            r7 = r6
        L27:
            int r7 = -r7
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivitySingleInstance.$$j(byte, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r0 = r7 + 10
            byte[] r1 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivitySingleInstance.$$d
            int r8 = r8 * 3
            int r8 = r8 + 67
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2c:
            int r6 = r6 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivitySingleInstance.c(byte, short, byte, java.lang.Object[]):void");
    }

    private static void d(byte[] bArr, int[] iArr, boolean z, Object[] objArr) throws Throwable {
        int i;
        int i2;
        int i3 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i4 = 0;
        int i5 = iArr[0];
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        char[] cArr = ColorUtils;
        int i9 = 65428;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i4] = Integer.valueOf(cArr[i10]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        char cCombineMeasuredStates = (char) (View.combineMeasuredStates(i4, i4) + i9);
                        int size = View.MeasureSpec.getSize(i4) + 3080;
                        int i11 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 39;
                        byte b = (byte) ($$h & 3);
                        byte b2 = (byte) (b - 2);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, size, i11, -452356506, false, $$j(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i10] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i10++;
                    i4 = 0;
                    i9 = 65428;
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
        char[] cArr3 = new char[i6];
        System.arraycopy(cArr, i5, cArr3, 0, i6);
        if (bArr != null) {
            char[] cArr4 = new char[i6];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i6) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i12 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 1;
                        byte b4 = (byte) (b3 - 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 981 - TextUtils.indexOf("", "", 0), 48 - (ViewConfiguration.getPressedStateDuration() >> 16), 1245306614, false, $$j(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i12] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i2 = 2;
                } else {
                    int i13 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), View.MeasureSpec.getSize(0) + 220, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 28, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i13] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                    int i14 = $11 + 117;
                    $10 = i14 % 128;
                    i2 = 2;
                    int i15 = i14 % 2;
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr5 = new Object[i2];
                objArr5[0] = _creation;
                objArr5[1] = _creation;
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (65428 - (ViewConfiguration.getPressedStateDuration() >> 16)), ExpandableListView.getPackedPositionGroup(0L) + 3080, Process.getGidForName("") + 41, 1584975169, false, $$j(b5, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            int i16 = $10 + 1;
            $11 = i16 % 128;
            int i17 = i16 % 2;
            cArr3 = cArr4;
        }
        if (i8 > 0) {
            char[] cArr5 = new char[i6];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i6);
            int i18 = i6 - i8;
            System.arraycopy(cArr5, 0, cArr3, i18, i8);
            System.arraycopy(cArr5, i8, cArr3, 0, i18);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i6];
            _creation.FlutterError = i;
            int i19 = $10 + 105;
            $11 = i19 % 128;
            int i20 = i19 % 2;
            while (_creation.FlutterError < i6) {
                cArr6[_creation.FlutterError] = cArr3[(i6 - _creation.FlutterError) - 1];
                _creation.FlutterError++;
            }
            cArr3 = cArr6;
        }
        if (i7 > 0) {
            int i21 = 0;
            while (true) {
                _creation.FlutterError = i21;
                if (_creation.FlutterError >= i6) {
                    break;
                }
                int i22 = $11 + 39;
                $10 = i22 % 128;
                int i23 = i22 % 2;
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                i21 = _creation.FlutterError + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char mode = (char) View.MeasureSpec.getMode(0);
            int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            int iResolveOpacity = 35 - Drawable.resolveOpacity(0, 0);
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            c(bArr[15], (byte) (-bArr[23]), (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(mode, jumpTapTimeout, iResolveOpacity, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(new byte[]{0, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1}, new int[]{0, 22, 15, 10}, true, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(new byte[]{0, 1, 1, 1, 0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0}, new int[]{22, 15, 0, 4}, true, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
            int i2 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte b = (byte) ($$e & 26);
            byte b2 = $$d[15];
            Object[] objArr5 = new Object[1];
            c(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, scrollBarFadeDuration, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            d(new byte[]{1, 1, 1, 1, 1, 1, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1}, new int[]{37, 16, 101, 5}, true, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            d(new byte[]{0, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1}, new int[]{53, 16, 53, 14}, false, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {-1623954166};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetAfter("", 0), 1187 - TextUtils.indexOf((CharSequence) "", '0'), 32 - ExpandableListView.getPackedPositionChild(0L), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, -1590474846, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int iResolveSize = 872 - View.resolveSize(0, 0);
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
                    byte[] bArr2 = $$d;
                    Object[] objArr10 = new Object[1];
                    c((byte) (-bArr2[34]), (byte) (-bArr2[18]), bArr2[8], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, iResolveSize, longPressTimeout, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1090, TextUtils.getOffsetAfter("", 0) + 52), Boolean.TYPE});
                }
                Object[] objArr11 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char trimmedLength = (char) TextUtils.getTrimmedLength("");
                    int i3 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iIndexOf = 35 - TextUtils.indexOf("", "", 0);
                    byte[] bArr3 = $$d;
                    Object[] objArr12 = new Object[1];
                    c((byte) (-bArr3[34]), (byte) (-bArr3[18]), bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, i3, iIndexOf, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr11);
                try {
                    Object[] objArr13 = new Object[1];
                    d(new byte[]{0, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1}, new int[]{0, 22, 15, 10}, true, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    d(new byte[]{0, 1, 1, 1, 0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0}, new int[]{22, 15, 0, 4}, true, objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        int i4 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int i5 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        byte b3 = (byte) ($$e & 26);
                        byte b4 = $$d[15];
                        Object[] objArr15 = new Object[1];
                        c(b3, b4, b4, objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, i4, i5, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int offsetAfter = 872 - TextUtils.getOffsetAfter("", 0);
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 35;
                        byte[] bArr4 = $$d;
                        byte b5 = bArr4[15];
                        byte b6 = (byte) (-bArr4[23]);
                        byte b7 = (byte) (-bArr4[18]);
                        Object[] objArr16 = new Object[1];
                        c(b5, b6, b7, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, offsetAfter, doubleTapTimeout, 573025130, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr = objArr11;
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
        } else {
            int i6 = IsEnabledMessage + 23;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char defaultSize = (char) View.getDefaultSize(0, 0);
                int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                int iIndexOf3 = 35 - TextUtils.indexOf("", "", 0);
                byte[] bArr5 = $$d;
                Object[] objArr17 = new Object[1];
                c((byte) (-bArr5[34]), (byte) (-bArr5[18]), bArr5[8], objArr17);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, iIndexOf2, iIndexOf3, 1224434860, false, (String) objArr17[0], null);
            }
            Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr18[2])[0];
            int i9 = ((int[]) objArr18[3])[0];
            String[] strArr = (String[]) objArr18[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i10 = (((((~((-1626401) | iUptimeMillis)) | 616955970) * 449) + 449657056) + (((~((~iUptimeMillis) | (-1626401))) | 616955970) * 449)) - 1590474846;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
        }
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
            int i18 = ~iUptimeMillis2;
            int i19 = i15 + 1617556920 + (((~((-887718810) | i18)) | 267871723) * (-90)) + (((~((-887718810) | iUptimeMillis2)) | (-1073735676)) * (-45)) + (((~(iUptimeMillis2 | (-267871724))) | (-887718810) | (~(i18 | 267871723))) * 45);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
            int i22 = FlutterError + 81;
            IsEnabledMessage = i22 % 128;
            int i23 = i22 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i14];
        int i24 = i14 - 1;
        iArr[i24] = 1;
        Toast.makeText((Context) null, iArr[((i14 * i24) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i28 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboardHidden;
        int i29 = i25 + 135552228 + (((~((~i28) | (-572276769))) | (~(1002432506 | i28))) * (-302)) + ((~((-572276769) | i28)) * SpaySdk.ERROR_SPAY_FMM_LOCK) + (((~(i28 | 430155738)) | 276997712) * 302);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr20[0])[0] = i31 ^ (i31 << 5);
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onResume() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = FlutterError + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onCreate(bundle);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
