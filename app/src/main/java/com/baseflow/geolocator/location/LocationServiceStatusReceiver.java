package com.baseflow.geolocator.location;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.location.LocationManager;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.EventChannel;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes9.dex */
public class LocationServiceStatusReceiver extends BroadcastReceiver {
    private ServiceStatus FlutterError;
    private final EventChannel.EventSink IsEnabledMessageCompanion;
    private static final byte[] $$c = {54, Ascii.SYN, 97, -108};
    private static final int $$d = 201;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {45, -20, -81, 32, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 66;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private static char[] ColorUtilsCompanion = {36885, 36896, 36886, 36900, 36899, 36909, 36960, 36903, 36871, 36925, 36902, 36905, 36897, 36983, 36910, 36887, 36911, 36898, 36868, 36908, 36920, 36907, 36874, 36906};
    private static int ColorUtils = -1799253838;
    private static boolean IsEnabledMessage = true;
    private static boolean ToggleMessage = true;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, byte r6, byte r7) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = com.baseflow.geolocator.location.LocationServiceStatusReceiver.$$c
            int r6 = r6 * 3
            int r1 = r6 + 1
            int r5 = r5 * 4
            int r5 = r5 + 117
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            r3 = r0[r7]
        L26:
            int r5 = r5 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baseflow.geolocator.location.LocationServiceStatusReceiver.$$e(byte, byte, byte):java.lang.String");
    }

    private static void a(short s, short s2, byte b, Object[] objArr) {
        int i = 37 - (s * 3);
        byte[] bArr = $$a;
        int i2 = (b * 3) + 67;
        byte[] bArr2 = new byte[25 - s2];
        int i3 = 24 - s2;
        int i4 = -1;
        if (bArr == null) {
            i++;
            i2 = i + (-i2);
        }
        while (true) {
            int i5 = i2;
            int i6 = i;
            i4++;
            bArr2[i4] = (byte) i5;
            if (i4 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i = i6 + 1;
                i2 = i5 + (-bArr[i6]);
            }
        }
    }

    public LocationServiceStatusReceiver(EventChannel.EventSink eventSink) {
        this.IsEnabledMessageCompanion = eventSink;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = ColorUtilsCompanion;
        float f = 0.0f;
        if (cArr2 != null) {
            int i3 = $11 + 77;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), 2474 - TextUtils.getOffsetAfter("", 0), (PointF.length(f, f) > f ? 1 : (PointF.length(f, f) == f ? 0 : -1)) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i5++;
                    f = 0.0f;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(ColorUtils)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1428), 574 - TextUtils.getCapsMode("", 0, 0), 29 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (ToggleMessage) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "") + 46848), 74 - (ViewConfiguration.getFadingEdgeLength() >> 16), 29 - TextUtils.indexOf((CharSequence) "", '0', 0), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!IsEnabledMessage) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                int i6 = $10 + 53;
                $11 = i6 % 128;
                int i7 = i6 % 2;
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        int i8 = $11 + 37;
        $10 = i8 % 128;
        int i9 = i8 % 2;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i10 = $10 + 33;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46847 - TextUtils.lastIndexOf("", '0', 0, 0)), Color.argb(0, 0, 0, 0) + 74, Color.alpha(0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr6);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
            int windowTouchSlop = 872 - (ViewConfiguration.getWindowTouchSlop() >> 8);
            int i2 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[34], bArr[15], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, windowTouchSlop, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int keyRepeatTimeout = 872 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int modifierMetaStateMask = 34 - ((byte) KeyEvent.getModifierMetaStateMask());
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[29], bArr2[23], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), keyRepeatTimeout, modifierMetaStateMask, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                int iAxisFromString = 34 - MotionEvent.axisFromString("");
                byte[] bArr3 = $$a;
                byte b = bArr3[15];
                byte b2 = bArr3[7];
                byte b3 = bArr3[11];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, doubleTapTimeout, iAxisFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i5 = (-1982598164) + (((~((-687663593) | iIdentityHashCode)) | (-467926941)) * (-318));
            int i6 = ~((-467926941) | iIdentityHashCode);
            int i7 = ~iIdentityHashCode;
            int i8 = i5 + ((i6 | (~(1006632956 | i7))) * 318) + (((~(iIdentityHashCode | 1006632956)) | (~((-318969365) | i7))) * 318) + 1022887679;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, 127 - KeyEvent.keyCodeFromString(""), new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1782286522};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), 1188 - Color.green(0), 33 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1022887679, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int defaultSize = 872 - View.getDefaultSize(0, 0);
                    int gidForName = 34 - Process.getGidForName("");
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[7], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, defaultSize, gidForName, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", ""), 1091 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 52 - (ViewConfiguration.getEdgeSlop() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
                    int size = View.MeasureSpec.getSize(0) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[15], bArr5[7], bArr5[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, modifierMetaStateMask2, size, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(null, 128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(null, TextUtils.indexOf("", "", 0) + 127, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int iMyPid = 872 - (Process.myPid() >> 22);
                        int i11 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[29], bArr6[23], bArr6[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c4, iMyPid, i11, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf = (char) TextUtils.indexOf("", "");
                        int iIndexOf = 872 - TextUtils.indexOf("", "", 0, 0);
                        int iRed = Color.red(0) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[34], bArr7[15], bArr7[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iIndexOf, iRed, 573025130, false, (String) objArr17[0], null);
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
            int i12 = WakelockPlusApi + 71;
            Messages_gKt = i12 % 128;
            int i13 = i12 % 2;
            for (String str : strArr2) {
                arrayList.add(str);
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i14 = ((int[]) objArr[0])[0];
        int i15 = ((int[]) objArr[2])[0];
        int i16 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int i17 = ~iUptimeMillis;
        int i18 = i14 + 329320934 + (((~(i17 | 154037721)) | 1001552811) * (-1042)) + ((154037721 | iUptimeMillis) * 521) + (((~(iUptimeMillis | (-1001552812))) | 153250185 | (~(i17 | 1002340347))) * 521);
        int i19 = (i18 << 13) ^ i18;
        int i20 = i19 ^ (i19 >>> 17);
        Object obj = objArr18[0];
        ((int[]) obj)[0] = i20 ^ (i20 << 5);
        int i21 = WakelockPlusApi + 93;
        Messages_gKt = i21 % 128;
        int i22 = i21 % 2;
        int i23 = ((int[]) obj)[0];
        int i24 = i23 * i23;
        int i25 = -(1966814318 * i23);
        int i26 = (i24 & i25) + (i24 | i25);
        int i27 = -(i23 * (-533373484));
        int i28 = (i26 ^ i27) + ((i27 & i26) << 1);
        int i29 = ((i28 | 139712065) << 1) - (139712065 ^ i28);
        int i30 = i29 >> 22;
        int i31 = ((i30 ^ (-2047)) + ((i30 & (-2047)) << 1)) / 1024;
        int i32 = (i31 & 1) + (i31 | 1);
        int i33 = (i29 & i32) + (i32 | i29);
        int i34 = i29 >> 23;
        int i35 = (((i34 | (-1023)) << 1) - (i34 ^ (-1023))) / 512;
        int i36 = -(((i35 ^ 1) + ((i35 & 1) << 1)) ^ i33);
        int i37 = (i36 ^ 3) + ((i36 & 3) << 1);
        int i38 = i37 >> 27;
        int i39 = (((i38 & (-63)) + (i38 | (-63))) / 32) + 1;
        if ("21/18/17/android.location.PROVIDERS_CHANGED".substring(15147 / (((-(((i39 | 1) << 1) - (i39 ^ 1))) & i37) * 561)).equals(intent.getAction())) {
            int i40 = WakelockPlusApi + 57;
            Messages_gKt = i40 % 128;
            int i41 = i40 % 2;
            LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
            if (zIsProviderEnabled || zIsProviderEnabled2) {
                ServiceStatus serviceStatus = this.FlutterError;
                if (serviceStatus == null || serviceStatus == ServiceStatus.disabled) {
                    this.FlutterError = ServiceStatus.enabled;
                    this.IsEnabledMessageCompanion.success(Integer.valueOf(ServiceStatus.enabled.ordinal()));
                    return;
                }
                return;
            }
            ServiceStatus serviceStatus2 = this.FlutterError;
            if (serviceStatus2 != null) {
                int i42 = Messages_gKt + 7;
                WakelockPlusApi = i42 % 128;
                if (i42 % 2 == 0) {
                    ServiceStatus serviceStatus3 = ServiceStatus.enabled;
                    throw null;
                }
                if (serviceStatus2 != ServiceStatus.enabled) {
                    return;
                }
            }
            this.FlutterError = ServiceStatus.disabled;
            this.IsEnabledMessageCompanion.success(Integer.valueOf(ServiceStatus.disabled.ordinal()));
            int i43 = WakelockPlusApi + 111;
            Messages_gKt = i43 % 128;
            int i44 = i43 % 2;
        }
    }
}
