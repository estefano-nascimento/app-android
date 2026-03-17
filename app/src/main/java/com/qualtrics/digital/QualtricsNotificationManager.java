package com.qualtrics.digital;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.UUID;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes10.dex */
public class QualtricsNotificationManager extends BroadcastReceiver {
    private static final byte[] $$c = {Ascii.GS, -114, -8, -79};
    private static final int $$d = 252;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {36, -45, -118, 119, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 143;
    private static int IsEnabledMessageCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static char[] ColorUtilsCompanion = {7791, 7732, 7685, 7690, 7728, 7732, 7738, 7739, 7738, 7732, 7734, 7725, 7729, 7739, 7700, 7699, 7724, 7693, 7709, 7739, 7723, 7726, 7699, 7933, 7875, 7933, 7924, 7929, 7873, 7886, 7886, 7878, 7875, 7925, 7931, 7934, 7932, 7741, 7808, 7840, 7847, 7844, 7869, 7815, 7843, 7843, 7845, 7843, 7841, 7842, 8027, 8020, 7844, 7877, 8055, 8055, 8047, 8001, 8013, 8059, 8052, 8012, 8008, 8056, 8061, 8062, 8063, 8061, 8056};

    public final class IntentKeys {
        public IntentKeys() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r5, int r6, short r7) {
        /*
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r5 = r5 + 104
            byte[] r0 = com.qualtrics.digital.QualtricsNotificationManager.$$c
            int r7 = r7 * 2
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L16
            r4 = r7
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r0[r6]
        L26:
            int r4 = -r4
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsNotificationManager.$$e(short, int, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(byte r5, int r6, byte r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r5 = r5 + 67
            int r6 = r6 * 3
            int r6 = 36 - r6
            int r0 = r7 + 10
            byte[] r1 = com.qualtrics.digital.QualtricsNotificationManager.$$a
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r5
            r5 = r7
            r3 = r2
            goto L2b
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L25:
            int r6 = r6 + 1
            r4 = r1[r6]
            int r3 = r3 + 1
        L2b:
            int r5 = r5 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsNotificationManager.b(byte, int, byte, java.lang.Object[]):void");
    }

    private static void c(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = 1;
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        char[] cArr = ColorUtilsCompanion;
        int i9 = 65428;
        if (cArr != null) {
            int i10 = $10 + 63;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                int i13 = $11 + 75;
                $10 = i13 % 128;
                if (i13 % 2 != 0) {
                    try {
                        Object[] objArr2 = new Object[i5];
                        objArr2[i3] = Integer.valueOf(cArr[i12]);
                        Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                        if (objColorUtils == null) {
                            char c = (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + i9);
                            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 3081;
                            int i14 = 40 - (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                            byte b = (byte) i3;
                            byte b2 = b;
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iLastIndexOf, i14, -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                        }
                        cArr2[i12] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                        i12--;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr[i12])};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (65428 - TextUtils.getTrimmedLength("")), 3080 - TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 40, -452356506, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                    }
                    cArr2[i12] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i12++;
                }
                i3 = 0;
                i5 = 1;
                i9 = 65428;
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i6];
        System.arraycopy(cArr, i4, cArr3, 0, i6);
        if (bArr != null) {
            char[] cArr4 = new char[i6];
            _creation.FlutterError = 0;
            char c2 = 0;
            while (_creation.FlutterError < i6) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i15 = $11 + 3;
                    $10 = i15 % 128;
                    if (i15 % 2 != 0) {
                        int i16 = _creation.FlutterError;
                        Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-1316338894);
                        if (objColorUtils3 == null) {
                            byte b5 = (byte) 1;
                            byte b6 = (byte) (b5 - 1);
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), TextUtils.lastIndexOf("", '0') + 982, 47 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 1245306614, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i16] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                        int i17 = 53 / 0;
                    } else {
                        int i18 = _creation.FlutterError;
                        Object[] objArr5 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-1316338894);
                        if (objColorUtils4 == null) {
                            byte b7 = (byte) 1;
                            byte b8 = (byte) (b7 - 1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), 980 - ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 48, 1245306614, false, $$e(b7, b8, b8), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i18] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                    }
                } else {
                    int i19 = _creation.FlutterError;
                    try {
                        Object[] objArr6 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c2)};
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(1757979146);
                        if (objColorUtils5 == null) {
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0), TextUtils.getTrimmedLength("") + 220, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 27, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i19] = ((Character) ((Method) objColorUtils5).invoke(null, objArr6)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                }
                c2 = cArr4[_creation.FlutterError];
                Object[] objArr7 = {_creation, _creation};
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils6 == null) {
                    byte b9 = (byte) 2;
                    byte b10 = (byte) (b9 - 2);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 65428), Color.alpha(0) + 3080, View.MeasureSpec.getMode(0) + 40, 1584975169, false, $$e(b9, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils6).invoke(null, objArr7);
            }
            cArr3 = cArr4;
        }
        if (i8 > 0) {
            char[] cArr5 = new char[i6];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i6);
            int i20 = i6 - i8;
            System.arraycopy(cArr5, 0, cArr3, i20, i8);
            System.arraycopy(cArr5, i8, cArr3, 0, i20);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i6];
            while (true) {
                _creation.FlutterError = i;
                if (_creation.FlutterError >= i6) {
                    break;
                }
                cArr6[_creation.FlutterError] = cArr3[(i6 - _creation.FlutterError) - 1];
                i = _creation.FlutterError + 1;
            }
            cArr3 = cArr6;
        }
        if (i7 > 0) {
            int i21 = $11 + 11;
            $10 = i21 % 128;
            _creation.FlutterError = i21 % 2 != 0 ? 1 : 0;
            while (_creation.FlutterError < i6) {
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                _creation.FlutterError++;
                int i22 = $10 + 85;
                $11 = i22 % 128;
                if (i22 % 2 == 0) {
                    int i23 = 2 / 3;
                }
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Object[] objArr;
        char c;
        Object[] objArr2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            Bundle extras = intent.getExtras();
            String string = extras.getString("title");
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                int size = 872 - View.MeasureSpec.getSize(0);
                int maxKeyCode2 = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                byte[] bArr = $$a;
                Object[] objArr3 = new Object[1];
                b((byte) (-bArr[18]), (byte) (-bArr[34]), (byte) (-bArr[23]), objArr3);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, size, maxKeyCode2, 573025130, false, (String) objArr3[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr4 = new Object[1];
            c(false, new int[]{0, 22, 0, 7}, new byte[]{1, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1}, objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            c(false, new int[]{22, 15, 56, 0}, new byte[]{1, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr5);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char mode = (char) View.MeasureSpec.getMode(0);
                int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                int i4 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                byte b = $$a[15];
                Object[] objArr6 = new Object[1];
                b(b, r18[22], b, objArr6);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mode, iIndexOf, i4, -1719256914, false, (String) objArr6[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int mirror = 920 - AndroidCharacter.getMirror('0');
                    int i5 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    Object[] objArr7 = new Object[1];
                    b(r5[8], r5[15], (byte) (-$$a[18]), objArr7);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, mirror, i5, 1224434860, false, (String) objArr7[0], null);
                }
                Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i6 = ((int[]) objArr8[2])[0];
                int i7 = ((int[]) objArr8[3])[0];
                String[] strArr = (String[]) objArr8[1];
                int iIdentityHashCode = System.identityHashCode(this);
                int i8 = ~iIdentityHashCode;
                int i9 = 401016420 + (((~((-435931569) | i8)) | 148965776 | (~((-719658965) | i8))) * (-1136)) + (((~((-435931569) | iIdentityHashCode)) | (~((-719658965) | iIdentityHashCode)) | (~(1006624756 | i8))) * (-568)) + (((~(iIdentityHashCode | (-148965777))) | (~(i8 | 719658964)) | (~(435931568 | i8))) * 568) + 506715809;
                int i10 = (i9 << 13) ^ i9;
                int i11 = i10 ^ (i10 >>> 17);
                ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
                c = 3;
            } else {
                Object[] objArr9 = new Object[1];
                c(true, new int[]{37, 16, 147, 10}, new byte[]{1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 0}, objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Object[] objArr10 = new Object[1];
                c(false, new int[]{53, 16, 188, 12}, new byte[]{0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1}, objArr10);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr11 = {1899226161};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1187, Process.getGidForName("") + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    try {
                        Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 506715809, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                        if (objColorUtils5 == null) {
                            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                            int i12 = 872 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                            int mode2 = View.MeasureSpec.getMode(0) + 35;
                            Object[] objArr13 = new Object[1];
                            b(r15[8], r15[15], (byte) (-$$a[18]), objArr13);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i12, mode2, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ('0' - AndroidCharacter.getMirror('0')), 1090 - (ViewConfiguration.getWindowTouchSlop() >> 8), 53 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), Boolean.TYPE});
                        }
                        Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                        if (objColorUtils6 == null) {
                            char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
                            int gidForName = 34 - Process.getGidForName("");
                            Object[] objArr15 = new Object[1];
                            b(r9[8], r9[15], (byte) (-$$a[18]), objArr15);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, keyRepeatTimeout, gidForName, 1224434860, false, (String) objArr15[0], null);
                        }
                        ((Field) objColorUtils6).set(null, objArr14);
                        try {
                            Object[] objArr16 = new Object[1];
                            c(false, new int[]{0, 22, 0, 7}, new byte[]{1, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1}, objArr16);
                            Class<?> cls3 = Class.forName((String) objArr16[0]);
                            Object[] objArr17 = new Object[1];
                            c(false, new int[]{22, 15, 56, 0}, new byte[]{1, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr17);
                            long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                            Long lValueOf = Long.valueOf(jLongValue2);
                            Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                            if (objColorUtils7 == null) {
                                char c2 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                                int iIndexOf2 = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                                int i13 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                                byte b2 = $$a[15];
                                Object[] objArr18 = new Object[1];
                                b(b2, r12[22], b2, objArr18);
                                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c2, iIndexOf2, i13, -1719256914, false, (String) objArr18[0], null);
                            }
                            ((Field) objColorUtils7).set(null, lValueOf);
                            Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                            Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                            if (objColorUtils8 == null) {
                                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                                int i14 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 871;
                                int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                byte[] bArr2 = $$a;
                                Object[] objArr19 = new Object[1];
                                b((byte) (-bArr2[18]), (byte) (-bArr2[34]), (byte) (-bArr2[23]), objArr19);
                                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i14, scrollBarFadeDuration, 573025130, false, (String) objArr19[0], null);
                            }
                            ((Field) objColorUtils8).set(null, lValueOf2);
                            objArr = objArr14;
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
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            int i15 = ((int[]) objArr[c])[0];
            int i16 = ((int[]) objArr[2])[0];
            if (i16 == i15) {
                int i17 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i17 % 128;
                int i18 = i17 % 2;
                objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i19 = ((int[]) objArr[0])[0];
                int i20 = ((int[]) objArr[2])[0];
                int i21 = ((int[]) objArr[3])[0];
                String[] strArr2 = (String[]) objArr[1];
                int i22 = ~((int) Runtime.getRuntime().maxMemory());
                int i23 = i19 + ((((-772642228) + (((~((-334845153) | i22)) | (~((-820745381) | r0))) * (-370))) + ((((~(r0 | (-334845153))) | (~(i22 | (-820745381)))) | (-872404197)) * (-370))) - 667005690);
                int i24 = (i23 << 13) ^ i23;
                int i25 = i24 ^ (i24 >>> 17);
                ((int[]) objArr2[0])[0] = i25 ^ (i25 << 5);
            } else {
                ArrayList arrayList = new ArrayList();
                String[] strArr3 = (String[]) objArr[1];
                if (strArr3 != null) {
                    int i26 = 0;
                    while (i26 < strArr3.length) {
                        int i27 = IsEnabledMessage + 11;
                        IsEnabledMessageCompanion = i27 % 128;
                        if (i27 % 2 != 0) {
                            arrayList.add(strArr3[i26]);
                            i26 += 94;
                        } else {
                            arrayList.add(strArr3[i26]);
                            i26++;
                        }
                    }
                }
                Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
                objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i28 = ((int[]) objArr[0])[0];
                int i29 = ((int[]) objArr[2])[0];
                int i30 = ((int[]) objArr[3])[0];
                String[] strArr4 = (String[]) objArr[1];
                int iIdentityHashCode2 = System.identityHashCode(this);
                int i31 = 168009540 + (((~((-296152196) | iIdentityHashCode2)) | 287370241 | (~((-859438338) | iIdentityHashCode2))) * (-880));
                int i32 = (~((-296152196) | (~iIdentityHashCode2))) | 859438337;
                int i33 = ~(iIdentityHashCode2 | 296152195);
                int i34 = i28 + i31 + ((i32 | i33) * (-880)) + (i33 * 880);
                int i35 = (i34 << 13) ^ i34;
                int i36 = i35 ^ (i35 >>> 17);
                ((int[]) objArr2[0])[0] = i36 ^ (i36 << 5);
                int i37 = IsEnabledMessageCompanion + 81;
                IsEnabledMessage = i37 % 128;
                int i38 = i37 % 2;
            }
            String string2 = extras.getString("description");
            String string3 = extras.getString("targetURL");
            String string4 = extras.getString("interceptID");
            String string5 = extras.getString("creativeID");
            String string6 = extras.getString("actionSetID");
            int i39 = ((int[]) objArr2[0])[0];
            int i40 = i39 * i39;
            int i41 = -(805820996 * i39);
            int i42 = (((i40 ^ i41) + ((i40 & i41) << 1)) - (~(-(i39 * (-1022054514))))) - 955737072;
            int i43 = i42 >> 18;
            int i44 = ((i43 & (-32767)) + (i43 | (-32767))) / 16384;
            int i45 = (i42 - (~((i44 ^ 1) + ((i44 & 1) << 1)))) - 1;
            int i46 = i42 >> 26;
            int i47 = ((i46 ^ (-127)) + ((i46 & (-127)) << 1)) / 64;
            int i48 = (-(i45 ^ ((i47 & 1) + (i47 | 1)))) + 2;
            int i49 = ((i48 >> 20) - 8191) / 4096;
            int i50 = (i49 ^ 1) + ((i49 & 1) << 1);
            a(context, string, string2, string3, string4, string5, string6, extras.getBoolean("24;29;autoCloseAtEndOfSurvey".substring(6840 / ((i48 & (-(((i50 | 1) << 1) - (1 ^ i50)))) * 570))));
        } catch (Throwable th3) {
            AbstractC0374c.a(th3);
        }
    }

    static boolean a(Context context, NotificationOptions notificationOptions, String str, String str2, String str3, String str4, boolean z) {
        int i = 2 % 2;
        if (Build.VERSION.SDK_INT >= 26 && !((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled()) {
            B.a("Could not schedule notification - notifications are disabled");
            return false;
        }
        NotificationDisplayOptions notificationDisplayOptions = notificationOptions.Notification;
        if (notificationDisplayOptions.Delay == 0) {
            int i2 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            a(context, notificationDisplayOptions.Title, notificationDisplayOptions.Description, str, str2, str3, str4, z);
            int i4 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String string = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("targetURL", str);
        bundle.putString("description", notificationOptions.Notification.Description);
        bundle.putString("title", notificationOptions.Notification.Title);
        bundle.putString("interceptID", str2);
        bundle.putString("creativeID", str3);
        bundle.putString("actionSetID", str4);
        bundle.putBoolean("autoCloseAtEndOfSurvey", z);
        ((AlarmManager) context.getSystemService("alarm")).set(2, SystemClock.elapsedRealtime() + ((long) (notificationOptions.Notification.Delay * 1000)), PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) QualtricsNotificationManager.class).putExtras(bundle).setFlags(874512384).setData(Uri.parse(string)), 67108864));
        return true;
    }

    private static void a(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = UUID.randomUUID().toString();
        int i4 = R.drawable.default_notification_icon;
        int notificationIconAsset = Properties.instance(context).getNotificationIconAsset();
        if (notificationIconAsset != 0) {
            int i5 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i4 = notificationIconAsset;
        }
        Intent flags = new Intent(context, (Class<?>) QualtricsSurveyActivity.class).putExtra("targetURL", str3).putExtra("interceptID", str4).putExtra("creativeID", str5).putExtra("actionSetID", str6).setData(Uri.parse(string)).setFlags(874512384);
        flags.putExtra("autoCloseAtEndOfSurvey", z);
        PendingIntent activity = PendingIntent.getActivity(context, 0, flags, 67108864);
        NotificationCompat.Builder builderFlutterError = new NotificationCompat.Builder(context, "qualtrics_notification_channel").ColorUtils(i4).ColorUtils((CharSequence) str).FlutterError((CharSequence) str2).FlutterError(0).IsEnabledMessageCompanion(string).FlutterError(true);
        if (str3 != null) {
            builderFlutterError.ColorUtilsCompanion(activity);
        }
        NotificationManagerCompat.FlutterError(context).ColorUtilsCompanion(string, 0, builderFlutterError.FlutterError());
    }

    static void a(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            if (Build.VERSION.SDK_INT < 83) {
                return;
            }
        } else if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        String string = context.getResources().getString(R.string.qualtrics_channel_name);
        String string2 = context.getResources().getString(R.string.qualtrics_channel_description);
        NotificationChannel notificationChannelAp_ = ComponentDialog$$ExternalSyntheticApiModelOutline0.ap_("qualtrics_notification_channel", string, 3);
        notificationChannelAp_.setDescription(string2);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannelAp_);
        int i3 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }
}
