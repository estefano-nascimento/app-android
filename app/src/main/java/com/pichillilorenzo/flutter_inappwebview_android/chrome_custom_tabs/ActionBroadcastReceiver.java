package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanion;

/* JADX INFO: loaded from: classes5.dex */
public class ActionBroadcastReceiver extends BroadcastReceiver {
    public static final String KEY_ACTION_ID = "com.pichillilorenzo.flutter_inappwebview.ChromeCustomTabs.ACTION_ID";
    public static final String KEY_ACTION_MANAGER_ID = "com.pichillilorenzo.flutter_inappwebview.ChromeCustomTabs.ACTION_MANAGER_ID";
    public static final String KEY_ACTION_VIEW_ID = "com.pichillilorenzo.flutter_inappwebview.ChromeCustomTabs.ACTION_VIEW_ID";
    public static final String KEY_URL_TITLE = "android.intent.extra.SUBJECT";
    protected static final String LOG_TAG = "ActionBroadcastReceiver";
    private static final byte[] $$c = {Ascii.GS, -114, -8, -79};
    private static final int $$d = 152;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.FF, -32, 38, -108, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 225;
    private static int IsEnabledMessage = 0;
    private static int ColorUtilsCompanion = 1;
    private static long IsEnabledMessageCompanion = -5625522020787970985L;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, byte r8, short r9) {
        /*
            int r9 = r9 * 2
            int r9 = 99 - r9
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver.$$c
            int r8 = r8 * 4
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L29
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r8]
            r6 = r3
            r3 = r9
            r9 = r6
        L29:
            int r9 = -r9
            int r9 = r9 + r3
            int r8 = r8 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver.$$e(byte, byte, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 + 4
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver.$$a
            int r6 = r6 + 10
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r6
            r4 = r2
            goto L26
        L12:
            r3 = r2
        L13:
            int r7 = r7 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r3 = r0[r7]
        L26:
            int r8 = r8 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver.a(short, short, byte, java.lang.Object[]):void");
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanion wakelockPlusApiCompanion = new WakelockPlusApiCompanion();
        char[] cArrIsEnabledMessage = WakelockPlusApiCompanion.IsEnabledMessage(IsEnabledMessageCompanion ^ (-1117065236237390306L), cArr, i);
        wakelockPlusApiCompanion.IsEnabledMessageCompanion = 4;
        while (wakelockPlusApiCompanion.IsEnabledMessageCompanion < cArrIsEnabledMessage.length) {
            int i3 = $11 + 49;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            wakelockPlusApiCompanion.FlutterError = wakelockPlusApiCompanion.IsEnabledMessageCompanion - 4;
            int i5 = wakelockPlusApiCompanion.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Long.valueOf(cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion] ^ cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion % 4]), Long.valueOf(wakelockPlusApiCompanion.FlutterError), Long.valueOf(IsEnabledMessageCompanion)};
                Object objColorUtils = ICustomTabsService.ColorUtils(557098457);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (54901 - TextUtils.getOffsetAfter("", 0)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 603, TextUtils.indexOf("", "", 0) + 36, -628672483, false, $$e(b, b2, b2), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrIsEnabledMessage[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {wakelockPlusApiCompanion, wakelockPlusApiCompanion};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1617390644);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.getTrimmedLength("") + 38272), View.MeasureSpec.makeMeasureSpec(0, 0) + 2762, 42 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -1680543248, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str = new String(cArrIsEnabledMessage, 4, cArrIsEnabledMessage.length - 4);
        int i6 = $11 + 23;
        $10 = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
        objArr[0] = str;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        Object[] objArr;
        char c;
        Object[] objArr2;
        ChromeSafariBrowserManager chromeSafariBrowserManager;
        ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int intExtra = intent.getIntExtra("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_CLICKED_ID", -1);
        String dataString = intent.getDataString();
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int i4 = 872 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int deadChar = 35 - KeyEvent.getDeadChar(0, 0);
            Object[] objArr3 = new Object[1];
            a((byte) (-$$a[23]), r5[11], r5[15], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, i4, deadChar, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(TextUtils.getTrimmedLength("") + 1, new char[]{1505, 1408, 38511, 58440, 60506, 5976, 2220, 52394, 57164, 16881, 42366, 24096, 38854, 57514, 32344, 43137, 24308, 10638, 14118, 62419, 8476, 29394, 482, 15093, 59446, 48094}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(1 - TextUtils.getOffsetAfter("", 0), new char[]{30492, 30585, 22036, 9265, 32298, 40508, 39641, 48715, 7993, 51351, 14091, 55098, 58673, 8385, 60527, 8640, 11289, 59881, 42306}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
            int iRed = 872 - Color.red(0);
            int trimmedLength = 35 - TextUtils.getTrimmedLength("");
            byte[] bArr = $$a;
            Object[] objArr6 = new Object[1];
            a(bArr[15], (byte) (-bArr[12]), (byte) (-bArr[18]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iRed, trimmedLength, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
                int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr7 = new Object[1];
                a((byte) (-bArr2[18]), (byte) (-bArr2[1]), bArr2[8], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), packedPositionGroup, minimumFlingVelocity, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = (((777783164 + (((-135139347) | iIdentityHashCode) * (-676))) + (((~(936488681 | i7)) | 135139346) * 676)) + (((~(iIdentityHashCode | 1071628027)) | ((~(i7 | (-219101852))) | 83962505)) * 676)) - 460083187;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            c = 3;
        } else {
            Object[] objArr9 = new Object[1];
            b(Gravity.getAbsoluteGravity(0, 0) + 1, new char[]{42843, 42801, 43862, 55678, 59639, 19204, 3091, 28241, 57983, 7614, 41412, 559, 13684, 56769, 31386, 62692, 64580, 5311, 13192, 44948}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(ExpandableListView.getPackedPositionType(0L) + 1, new char[]{54528, 54633, 19425, 14796, 2449, 15470, 60774, 7248, 712, 27355, 16548, 30045, 18176, 15676, 39887, 33680, 36399, 62486, 54012, 55545}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {-1258903948};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), ExpandableListView.getPackedPositionChild(0L) + 1189, TextUtils.lastIndexOf("", '0', 0) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -460083187, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int i11 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                    int i12 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr3[18]), (byte) (-bArr3[1]), bArr3[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, i11, i12, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 1090 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 53 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int iMakeMeasureSpec = 872 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int iRed2 = Color.red(0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr15 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (-bArr4[1]), bArr4[8], objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iMakeMeasureSpec, iRed2, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b(TextUtils.getOffsetAfter("", 0) + 1, new char[]{1505, 1408, 38511, 58440, 60506, 5976, 2220, 52394, 57164, 16881, 42366, 24096, 38854, 57514, 32344, 43137, 24308, 10638, 14118, 62419, 8476, 29394, 482, 15093, 59446, 48094}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b(-ImageFormat.getBitsPerPixel(0), new char[]{30492, 30585, 22036, 9265, 32298, 40508, 39641, 48715, 7993, 51351, 14091, 55098, 58673, 8385, 60527, 8640, 11289, 59881, 42306}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
                        int iMyTid = 872 - (Process.myTid() >> 22);
                        int tapTimeout = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr5[15], (byte) (-bArr5[12]), (byte) (-bArr5[18]), objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iMyTid, tapTimeout, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                        int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
                        int iRed3 = 35 - Color.red(0);
                        Object[] objArr19 = new Object[1];
                        a((byte) (-$$a[23]), r7[11], r7[15], objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iCombineMeasuredStates, iRed3, 573025130, false, (String) objArr19[0], null);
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
        }
        int i13 = ((int[]) objArr[c])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i18 = ~((-996773309) | iIdentityHashCode2);
            int i19 = ~iIdentityHashCode2;
            int i20 = i15 + (-1541320924) + ((i18 | (~(158817224 | i19))) * (-1808)) + (((~((-157354377) | iIdentityHashCode2)) | (~(i19 | 998236156))) * 904) + (((~(iIdentityHashCode2 | (-158817225))) | 839418932 | (~(996773308 | i19))) * 904);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr2[0])[0] = i22 ^ (i22 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                for (String str : strArr3) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i14];
            int i23 = i14 - 1;
            iArr[i23] = 1;
            Toast.makeText((Context) null, iArr[((i14 * i23) % 2) - 1], 1).show();
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i24 = ((int[]) objArr[0])[0];
            int i25 = ((int[]) objArr[2])[0];
            int i26 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iMyTid2 = Process.myTid();
            int i27 = ~iMyTid2;
            int i28 = i24 + 794254413 + (((~((-133363725) | i27)) | (~(iMyTid2 | 1022226808))) * 333) + (((~(iMyTid2 | (-133363725))) | (~(i27 | 1022226808))) * 333);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 ^ (i29 >>> 17);
            ((int[]) objArr2[0])[0] = i30 ^ (i30 << 5);
        }
        if (dataString != null) {
            int i31 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i31 % 128;
            int i32 = i31 % 2;
            Bundle extras = intent.getExtras();
            String string = extras.getString(KEY_ACTION_VIEW_ID);
            String string2 = extras.getString(KEY_ACTION_MANAGER_ID);
            if (string2 == null || (chromeSafariBrowserManager = ChromeSafariBrowserManager.shared.get(string2)) == null) {
                return;
            }
            int i33 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i33 % 128;
            int i34 = i33 % 2;
            int i35 = ((int[]) objArr2[0])[0];
            int i36 = ((((i35 * i35) - (~(-(1522695327 * i35)))) - 1) - (~(-(i35 * 700803705)))) - 1;
            int i37 = (i36 ^ (-1829038960)) + (((-1829038960) & i36) << 1);
            int i38 = i37 >> 20;
            int i39 = ((i38 & (-8191)) + (i38 | (-8191))) / 4096;
            int i40 = (i39 & 1) + (i39 | 1);
            int i41 = (i37 ^ i40) + ((i40 & i37) << 1);
            int i42 = i37 >> 15;
            int i43 = -(i41 ^ ((((((-262143) | i42) << 1) - (i42 ^ (-262143))) / 131072) - (-1)));
            int i44 = (i43 & 4) + (i43 | 4);
            int i45 = i44 >> 23;
            int i46 = (((i45 | (-1023)) << 1) - (i45 ^ (-1023))) / 512;
            if (intExtra == (-2636) / (((-((((i46 | 1) << 1) - (i46 ^ 1)) - (-1))) & i44) * 659)) {
                int i47 = extras.getInt(KEY_ACTION_ID);
                String string3 = extras.getString(KEY_URL_TITLE);
                ChromeCustomTabsActivity chromeCustomTabsActivity = chromeSafariBrowserManager.browsers.get(string);
                if (chromeCustomTabsActivity != null) {
                    int i48 = IsEnabledMessage + 111;
                    ColorUtilsCompanion = i48 % 128;
                    int i49 = i48 % 2;
                    ChromeCustomTabsChannelDelegate chromeCustomTabsChannelDelegate2 = chromeCustomTabsActivity.channelDelegate;
                    if (chromeCustomTabsChannelDelegate2 != null) {
                        chromeCustomTabsChannelDelegate2.onItemActionPerform(i47, dataString, string3);
                        return;
                    }
                    return;
                }
                return;
            }
            ChromeCustomTabsActivity chromeCustomTabsActivity2 = chromeSafariBrowserManager.browsers.get(string);
            if (chromeCustomTabsActivity2 != null) {
                int i50 = IsEnabledMessage + 3;
                ColorUtilsCompanion = i50 % 128;
                if (i50 % 2 == 0) {
                    chromeCustomTabsChannelDelegate = chromeCustomTabsActivity2.channelDelegate;
                    int i51 = 45 / 0;
                    if (chromeCustomTabsChannelDelegate == null) {
                        return;
                    }
                } else {
                    chromeCustomTabsChannelDelegate = chromeCustomTabsActivity2.channelDelegate;
                    if (chromeCustomTabsChannelDelegate == null) {
                        return;
                    }
                }
                int i52 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i52 % 128;
                int i53 = i52 % 2;
                chromeCustomTabsChannelDelegate.onSecondaryItemActionPerform(chromeCustomTabsActivity2.getResources().getResourceName(intExtra), dataString);
            }
        }
    }
}
