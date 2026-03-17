package com.adobe.marketing.mobile;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes9.dex */
public class ExtensionDiscoveryService extends Service {
    private static final byte[] $$c = {Ascii.US, 107, -109, -41};
    private static final int $$d = 163;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {69, -35, SignedBytes.MAX_POWER_OF_TWO, 1, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 78;
    private static int IsEnabledMessageCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static char[] ColorUtilsCompanion = {7740, 7836, 7833, 7913, 7891, 7875, 7906, 7873, 7882, 7913, 7911, 7907, 7908, 7914, 7912, 7913, 7912, 7914, 7910, 7928, 7931, 7914, 7785, 7734, 7732, 7736, 7733, 7739, 7733, 7724, 7729, 7737, 7686, 7686, 7742, 7739, 7725, 7880, 7901, 7892, 7889, 7897, 7886, 7887, 7877, 7727, 7696, 7899, 7888, 7901, 7894, 7696, 7901, 7690, 7926, 7924, 7923, 7915, 7918, 7918, 7910, 7928, 7876, 7922, 7919, 7879, 7875, 7923, 7924};

    private static String $$e(int i, int i2, int i3) {
        byte[] bArr = $$c;
        int i4 = i2 * 4;
        int i5 = 106 - i;
        int i6 = (i3 * 3) + 4;
        byte[] bArr2 = new byte[1 - i4];
        int i7 = 0 - i4;
        int i8 = -1;
        if (bArr == null) {
            i5 = i7 + i6;
            i6++;
            i8 = -1;
        }
        while (true) {
            int i9 = i8 + 1;
            bArr2[i9] = (byte) i5;
            if (i9 == i7) {
                return new String(bArr2, 0);
            }
            int i10 = i6;
            i5 += bArr[i6];
            i6 = i10 + 1;
            i8 = i9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = com.adobe.marketing.mobile.ExtensionDiscoveryService.$$a
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r1 = r5 + 10
            byte[] r1 = new byte[r1]
            int r5 = r5 + 9
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r6
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r6]
        L29:
            int r6 = r6 + 1
            int r4 = -r4
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.ExtensionDiscoveryService.a(int, byte, short, java.lang.Object[]):void");
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            int i2 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[23], bArr[15], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, i2, maximumDrawingCacheSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 78, 15}, new byte[]{0, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{22, 15, 0, 3}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
            int i3 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 871;
            int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0);
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b2, (byte) (b2 | 8), b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i3, iLastIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char gidForName = (char) ((-1) - Process.getGidForName(""));
                int iArgb = 872 - Color.argb(0, 0, 0, 0);
                int iArgb2 = 35 - Color.argb(0, 0, 0, 0);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[34], bArr2[3], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, iArgb, iArgb2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i8 = (-1169005602) + (((~((-107088518) | (~iElapsedRealtime))) | (-1048502016)) * (-591)) + ((iElapsedRealtime | (-107088518)) * 591) + 195597377;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(true, new int[]{37, 16, 31, 3}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 69, 0}, new byte[]{0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1463838774};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1188, 33 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 195597377, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                    int i11 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                    int i12 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[18], bArr3[34], bArr3[3], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i11, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetAfter("", 0), 1091 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 52 - Color.alpha(0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
                    int i13 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[18], bArr4[34], bArr4[3], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, packedPositionType, i13, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{0, 22, 78, 15}, new byte[]{0, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(false, new int[]{22, 15, 0, 3}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        int gidForName2 = Process.getGidForName("") + 873;
                        int gidForName3 = Process.getGidForName("") + 36;
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr17 = new Object[1];
                        a(b4, (byte) (b4 | 8), b3, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, gidForName2, gidForName3, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 35;
                        byte[] bArr5 = $$a;
                        byte b5 = bArr5[23];
                        byte b6 = bArr5[15];
                        byte b7 = bArr5[18];
                        Object[] objArr18 = new Object[1];
                        a(b5, b6, b7, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, jumpTapTimeout, keyRepeatTimeout, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = IsEnabledMessage + 113;
                    IsEnabledMessageCompanion = i14 % 128;
                    int i15 = i14 % 2;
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            for (String str : strArr2) {
                int i16 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i16 % 128;
                int i17 = i16 % 2;
                arrayList.add(str);
            }
            throw null;
        }
        int i18 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i20 = ((int[]) objArr[0])[0];
        int i21 = ((int[]) objArr[2])[0];
        int i22 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i23 = i20 + (((538887288 | r0) * (-658)) - 1343319388) + (((~((((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1606516682) | 846320278)) | 918632) * 658);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr19[0])[0] = i25 ^ (i25 << 5);
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr = ColorUtilsCompanion;
        float f = 0.0f;
        int i8 = 65428;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i9 = $11 + 63;
            $10 = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 2 / 5;
            }
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i3] = Integer.valueOf(cArr[i11]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        char defaultSize = (char) (i8 - View.getDefaultSize(i3, i3));
                        int i12 = (ViewConfiguration.getScrollFriction() > f ? 1 : (ViewConfiguration.getScrollFriction() == f ? 0 : -1)) + 3079;
                        int iMyTid = 40 - (Process.myTid() >> 22);
                        byte b = (byte) ($$d & 14);
                        byte b2 = (byte) (b - 2);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, i12, iMyTid, -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i11] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i11++;
                    i3 = 0;
                    f = 0.0f;
                    i8 = 65428;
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
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr != null) {
            char[] cArr4 = new char[i5];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i5) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i13 = $11 + 51;
                    $10 = i13 % 128;
                    int i14 = i13 % 2;
                    int i15 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int i16 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 981;
                        int doubleTapTimeout = 48 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        byte b3 = (byte) ($$d & 5);
                        byte b4 = (byte) (b3 - 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, i16, doubleTapTimeout, 1245306614, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i15] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i17 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), Color.alpha(0) + 220, 27 - Drawable.resolveOpacity(0, 0), -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i17] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (65428 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 3080 - (ViewConfiguration.getEdgeSlop() >> 16), 40 - View.getDefaultSize(0, 0), 1584975169, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i7 > 0) {
            int i18 = $10 + 87;
            $11 = i18 % 128;
            if (i18 % 2 == 0) {
                char[] cArr5 = new char[i5];
                i = 0;
                System.arraycopy(cArr3, 1, cArr5, 0, i5);
                System.arraycopy(cArr5, 1, cArr3, i5 + i7, i7);
                System.arraycopy(cArr5, i7, cArr3, 1, i5 >> i7);
            } else {
                i = 0;
                char[] cArr6 = new char[i5];
                System.arraycopy(cArr3, 0, cArr6, 0, i5);
                int i19 = i5 - i7;
                System.arraycopy(cArr6, 0, cArr3, i19, i7);
                System.arraycopy(cArr6, i7, cArr3, 0, i19);
            }
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr7 = new char[i5];
            while (true) {
                _creation.FlutterError = i;
                if (_creation.FlutterError >= i5) {
                    break;
                }
                int i20 = $10 + 103;
                $11 = i20 % 128;
                if (i20 % 2 == 0) {
                    cArr7[_creation.FlutterError] = cArr3[_creation.FlutterError * i5];
                    i = _creation.FlutterError % 1;
                } else {
                    cArr7[_creation.FlutterError] = cArr3[(i5 - _creation.FlutterError) - 1];
                    i = _creation.FlutterError + 1;
                }
            }
            cArr3 = cArr7;
        }
        if (i6 > 0) {
            int i21 = $10 + 11;
            $11 = i21 % 128;
            int i22 = i21 % 2;
            _creation.FlutterError = 0;
            int i23 = $11 + 93;
            $10 = i23 % 128;
            int i24 = i23 % 2;
            while (_creation.FlutterError < i5) {
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                _creation.FlutterError++;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // android.app.Service
    public void onCreate() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
            int gidForName = Process.getGidForName("") + 873;
            int i2 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[23], bArr[15], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, gidForName, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 78, 15}, new byte[]{0, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{22, 15, 0, 3}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int i3 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
            int minimumFlingVelocity = 35 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b2, (byte) (b2 | 8), b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, i3, minimumFlingVelocity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
                int i6 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[34], bArr2[3], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, longPressTimeout, i6, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenWidthDp;
            int i10 = ~i9;
            int i11 = 609683580 + (((~(540176379 | i10)) | 615414153) * (-328)) + ((i9 | 615414153) * 164) + (((~(i9 | (-540176380))) | 539126153 | (~(i10 | 616464379))) * 164) + 1458808115;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(true, new int[]{37, 16, 31, 3}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 69, 0}, new byte[]{0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1397377449};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), 1187 - TextUtils.indexOf((CharSequence) "", '0', 0), 33 - Color.argb(0, 0, 0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1458808115, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                    int i14 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[18], bArr3[34], bArr3[3], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, iResolveSizeAndState, i14, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.resolveSizeAndState(0, 0, 0), 1090 - View.getDefaultSize(0, 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 872;
                    int trimmedLength = TextUtils.getTrimmedLength("") + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[18], bArr4[34], bArr4[3], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, windowTouchSlop, trimmedLength, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{0, 22, 78, 15}, new byte[]{0, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(false, new int[]{22, 15, 0, 3}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c2 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                        int i15 = 872 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr17 = new Object[1];
                        a(b4, (byte) (b4 | 8), b3, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c2, i15, keyRepeatDelay, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf2 = (char) TextUtils.indexOf("", "");
                        int iMyPid = 872 - (Process.myPid() >> 22);
                        int longPressTimeout2 = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr5[23], bArr5[15], bArr5[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iMyPid, longPressTimeout2, 573025130, false, (String) objArr18[0], null);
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
        int i16 = ((int[]) objArr[3])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 != i16) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i18 = IsEnabledMessage + 77;
                IsEnabledMessageCompanion = i18 % 128;
                int i19 = i18 % 2 == 0 ? 0 : 1;
                while (i19 < strArr2.length) {
                    arrayList.add(strArr2[i19]);
                    i19++;
                    int i20 = IsEnabledMessage + 85;
                    IsEnabledMessageCompanion = i20 % 128;
                    int i21 = i20 % 2;
                }
            }
            throw new RuntimeException(String.valueOf(i17));
        }
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i22 = ((int[]) objArr[0])[0];
        int i23 = ((int[]) objArr[2])[0];
        int i24 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i25 = i22 + 251074996 + ((~((~iMaxMemory) | 601677566)) * PaymentManager.ERROR_SPAY_RESET) + ((568118918 | iMaxMemory) * 116) + (((~(iMaxMemory | (-587471615))) | 553912966) * 116);
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr19[0])[0] = i27 ^ (i27 << 5);
        int i28 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i28 % 128;
        int i29 = i28 % 2;
        super.onCreate();
        int i30 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i30 % 128;
        int i31 = i30 % 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            int i4 = 50 / 0;
        }
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }
}
