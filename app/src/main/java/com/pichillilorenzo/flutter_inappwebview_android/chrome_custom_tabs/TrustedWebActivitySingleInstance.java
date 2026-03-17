package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.content.Context;
import android.media.AudioTrack;
import android.os.Bundle;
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
import br.com.rico.mobile.R;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.text.Typography;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes5.dex */
public class TrustedWebActivitySingleInstance extends TrustedWebActivity {
    protected static final String LOG_TAG = "TrustedWebActivitySingleInstance";
    private static final byte[] $$m = {56, -5, -109, 120};
    private static final int $$n = 241;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$g = {32, -88, 118, -84, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$h = 9;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static long FlutterError = 4626249980785337113L;
    private static int IsEnabledMessage = -1159847143;
    private static char ColorUtils = 1930;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$o(byte r6, int r7, short r8) {
        /*
            int r8 = r8 + 4
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivitySingleInstance.$$m
            int r6 = r6 * 3
            int r1 = 1 - r6
            int r7 = r7 + 65
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2a
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2a:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivitySingleInstance.$$o(byte, int, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r0 = r7 + 10
            byte[] r1 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivitySingleInstance.$$g
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r6 = r6 * 3
            int r6 = r6 + 67
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r7
            r6 = r8
            r3 = r2
            goto L2c
        L17:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L1b:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2c:
            int r4 = -r4
            int r8 = r8 + r4
            int r6 = r6 + 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivitySingleInstance.e(int, short, int, java.lang.Object[]):void");
    }

    private static void f(char[] cArr, char c, char[] cArr2, int i, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr.length;
        char[] cArr4 = new char[length];
        int length2 = cArr3.length;
        char[] cArr5 = new char[length2];
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr3, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i4 = $11 + 89;
            $10 = i4 % 128;
            int i5 = i4 % i2;
            try {
                Object[] objArr2 = {iCustomTabsCallbackDefault};
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 2);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myTid() >> 22), Process.getGidForName("") + 808, KeyEvent.normalizeMetaState(0) + 35, -1047576528, false, $$o(b, b2, (byte) (b2 - 3)), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {iCustomTabsCallbackDefault};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 46052), 3121 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0') + 64, -1368802314, false, $$o(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {iCustomTabsCallbackDefault, Integer.valueOf(cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = (byte) (b5 + 3);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 27399), MotionEvent.axisFromString("") + 1248, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 5, 2069268111, false, $$o(b5, b6, (byte) (b6 - 4)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (64824 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), ((byte) KeyEvent.getModifierMetaStateMask()) + 1222, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 25, -1308901185, false, $$o(b7, b8, (byte) (-b8)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr2[iCustomTabsCallbackDefault.FlutterError])) ^ (FlutterError ^ 4626249980785337113L)) ^ ((long) ((int) (((long) IsEnabledMessage) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) ColorUtils) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                int i6 = $11 + 47;
                $10 = i6 % 128;
                int i7 = i6 % 2;
                i2 = 2;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str = new String(cArr6);
        int i8 = $10 + 107;
        $11 = i8 % 128;
        int i9 = i8 % 2;
        objArr[0] = str;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity, com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
            byte[] bArr = $$g;
            Object[] objArr2 = new Object[1];
            e(bArr[18], bArr[23], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, keyRepeatDelay, scrollDefaultDelay, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        f(new char[]{57471, 61818, 7508, 42759}, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), new char[]{13236, 34528, 57511, 56417, 4373, 13050, 26376, 20951, 8176, 20974, 29272, 37844, 48312, 62657, 63241, 37790, 47138, 30093, 54743, 12762, 1269, 34845}, ViewConfiguration.getTapTimeout() >> 16, new char[]{0, 0, 0, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        f(new char[]{12630, 7832, 2510, 48933}, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 9446), new char[]{825, 20987, Typography.amp, 63572, 16488, 53295, 10281, 34498, 45821, 37298, 33398, 42953, 24613, 46004, 55304}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 836855794, new char[]{0, 0, 0, 0}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
            byte b = $$g[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            e(b, b2, (byte) (b2 | 8), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, tapTimeout, maximumDrawingCacheSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c3 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                int i5 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte[] bArr2 = $$g;
                Object[] objArr6 = new Object[1];
                e(bArr2[11], bArr2[18], bArr2[34], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, jumpTapTimeout, i5, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i8 = ((~((~iFreeMemory) | (-1115684979))) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS) + 1593649056 + (((~(iFreeMemory | (-1115684979))) | 4244480) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS) + 408738323;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            f(new char[]{40897, 53586, 28032, 62305}, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 24923), new char[]{58741, 56079, 30261, 57147, 5043, 31143, 29901, 41189, 21993, 13187, 34588, 60468, 59280, 44457, 4208, 41854}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{0, 0, 0, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            f(new char[]{42765, 16380, 25151, 49713}, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_menu_overflow_description).substring(4, 7).codePointAt(1) + 12531), new char[]{19862, 9563, 61230, 39303, 64174, 61135, 31102, 52881, 57834, 61731, 43293, 43361, 47149, 18711, 11690, 20271}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) + PaymentManager.ERROR_INTERNAL_ADDRESS_UPDATED, new char[]{0, 0, 0, 0}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1586583184};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSize(0, 0), TextUtils.indexOf("", "", 0) + 1188, 33 - TextUtils.getTrimmedLength(""), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 408738323, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c4 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int i11 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
                    byte[] bArr3 = $$g;
                    Object[] objArr12 = new Object[1];
                    e(bArr3[11], bArr3[18], bArr3[34], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c4, i11, packedPositionType, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1091, 52 - (ViewConfiguration.getTapTimeout() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMakeMeasureSpec2 = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
                    int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
                    byte[] bArr4 = $$g;
                    Object[] objArr13 = new Object[1];
                    e(bArr4[11], bArr4[18], bArr4[34], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec2, threadPriority, offsetAfter, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    f(new char[]{57471, 61818, 7508, 42759}, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_story_index).substring(0, 11).codePointAt(1) + PaymentManager.ERROR_SPAY_RESET), new char[]{13236, 34528, 57511, 56417, 4373, 13050, 26376, 20951, 8176, 20974, 29272, 37844, 48312, 62657, 63241, 37790, 47138, 30093, 54743, 12762, 1269, 34845}, ViewConfiguration.getLongPressTimeout() >> 16, new char[]{0, 0, 0, 0}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    f(new char[]{12630, 7832, 2510, 48933}, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fallback_menu_item_open_in_browser).substring(6, 7).codePointAt(0) + 9371), new char[]{825, 20987, Typography.amp, 63572, 16488, 53295, 10281, 34498, 45821, 37298, 33398, 42953, 24613, 46004, 55304}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 836855777, new char[]{0, 0, 0, 0}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                        int trimmedLength = 35 - TextUtils.getTrimmedLength("");
                        byte b3 = $$g[15];
                        byte b4 = b3;
                        Object[] objArr16 = new Object[1];
                        e(b3, b4, (byte) (b4 | 8), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, scrollBarSize, trimmedLength, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char threadPriority2 = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
                        byte[] bArr5 = $$g;
                        Object[] objArr17 = new Object[1];
                        e(bArr5[18], bArr5[23], bArr5[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority2, maxKeyCode, offsetBefore, 573025130, false, (String) objArr17[0], null);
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
        int i12 = ((int[]) objArr[c])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 != i12) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                while (i2 < strArr2.length) {
                    int i14 = ColorUtilsCompanion + 109;
                    IsEnabledMessageCompanion = i14 % 128;
                    if (i14 % 2 == 0) {
                        arrayList.add(strArr2[i2]);
                        i2 += 116;
                    } else {
                        arrayList.add(strArr2[i2]);
                        i2++;
                    }
                }
            }
            throw new RuntimeException(String.valueOf(i13));
        }
        int i15 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i15 % 128;
        int i16 = i15 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[2])[0];
        int i19 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i20 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().orientation;
        int i21 = i17 + (-1500011592) + (((~(167267123 | i20)) | 838898752) * (-140)) + ((~(1006165875 | i20)) * 70) + (((~(i20 | 988323409)) | 856741218) * 70);
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity, com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity, com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity, com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity, com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        if (i3 != 0) {
            throw null;
        }
    }
}
