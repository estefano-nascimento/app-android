package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.trusted.TrustedWebActivityDisplayMode;
import androidx.browser.trusted.TrustedWebActivityIntent;
import androidx.browser.trusted.TrustedWebActivityIntentBuilder;
import androidx.browser.trusted.sharing.ShareData;
import androidx.browser.trusted.sharing.ShareTarget;
import br.com.rico.mobile.R;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes5.dex */
public class TrustedWebActivity extends ChromeCustomTabsActivity {
    protected static final String LOG_TAG = "TrustedWebActivity";
    public TrustedWebActivityIntentBuilder builder;
    private static final byte[] $$j = {7, -41, 6, -73};
    private static final int $$k = 40;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {93, -70, -47, -67, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$e = 23;
    private static int FlutterError = 0;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = -1358414456;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$l(int r5, byte r6, byte r7) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            byte[] r1 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity.$$j
            int r5 = r5 * 4
            int r5 = 70 - r5
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r5 = r6
            r3 = r7
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L25:
            r3 = r1[r6]
        L27:
            int r3 = -r3
            int r6 = r6 + 1
            int r5 = r5 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity.$$l(int, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(byte r7, byte r8, byte r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 3
            int r7 = 37 - r7
            int r8 = r8 + 10
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity.$$d
            int r9 = r9 * 3
            int r9 = r9 + 67
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r9 = r7
            r3 = r8
            r5 = r2
            goto L2a
        L15:
            r3 = r2
            r6 = r9
            r9 = r7
            r7 = r6
        L19:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r0[r9]
        L2a:
            int r3 = -r3
            int r7 = r7 + r3
            int r9 = r9 + 1
            r3 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity.c(byte, byte, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(boolean r22, int r23, int r24, char[] r25, int r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.TrustedWebActivity.d(boolean, int, int, char[], int, java.lang.Object[]):void");
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int trimmedLength = 872 - TextUtils.getTrimmedLength("");
            int i4 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 34;
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            c(bArr[34], bArr[23], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, trimmedLength, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 260, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.default_error_message).substring(7, 8).length() + 1, new char[]{11, 65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_24h_suffix).substring(0, 7).length() + 15, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_user_canceled).substring(11, 12).length() + 298, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 29, new char[]{65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_notification_channel_name).substring(0, 9).codePointAt(8) - 100, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollDefaultDelay2 = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
            int offsetBefore = 35 - TextUtils.getOffsetBefore("", 0);
            byte[] bArr2 = $$d;
            byte b = bArr2[29];
            byte b2 = bArr2[15];
            Object[] objArr5 = new Object[1];
            c(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay2, threadPriority, offsetBefore, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ColorUtils + 109;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                int iNormalizeMetaState = 872 - KeyEvent.normalizeMetaState(0);
                int iMyPid = 35 - (Process.myPid() >> 22);
                byte[] bArr3 = $$d;
                byte b3 = bArr3[15];
                byte b4 = bArr3[18];
                byte b5 = bArr3[11];
                Object[] objArr6 = new Object[1];
                c(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iNormalizeMetaState, iMyPid, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboardHidden;
            int i10 = ~i9;
            int i11 = ((((-809503676) + (((~(i10 | 552536720)) | ((~((-603053813) | i10)) | 51434596)) * 464)) + (((-551619217) | i9) * (-464))) + (((~(i9 | 552536720)) | 51434596) * 464)) - 268360465;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            d(false, 294 - (ViewConfiguration.getScrollBarSize() >> 8), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) - 98, new char[]{65484, 65521, 23, 17, 18, 3, 11, '\b', 65535, 20, 65535, 65484, '\n', 65535, '\f', 5}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_biometric_label).substring(0, 2).codePointAt(0) - 69, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d(false, ExpandableListView.getPackedPositionGroup(0L) + 298, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 22, new char[]{'\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501, '\t', 65534, 65535, 3, 65534, 65535}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-709974519};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.alpha(0), 1188 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), ImageFormat.getBitsPerPixel(0) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -268360465, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                    int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0');
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                    byte[] bArr4 = $$d;
                    Object[] objArr12 = new Object[1];
                    c(bArr4[15], bArr4[18], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, iLastIndexOf, maxKeyCode, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.MeasureSpec.getMode(0), (ViewConfiguration.getEdgeSlop() >> 16) + 1090, 53 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char offsetBefore2 = (char) TextUtils.getOffsetBefore("", 0);
                    int i14 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iGreen = Color.green(0) + 35;
                    byte[] bArr5 = $$d;
                    Object[] objArr13 = new Object[1];
                    c(bArr5[15], bArr5[18], bArr5[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore2, i14, iGreen, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    d(true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_after_sngl_true).substring(0, 11).codePointAt(7) + 245, View.combineMeasuredStates(0, 0) + 2, new char[]{11, 65534, '\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_bar_home_description).substring(0, 3).codePointAt(1) - 75, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    d(false, 299 - Color.alpha(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 12, new char[]{65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_without_title).substring(2, 3).length() + 14, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int gidForName = Process.getGidForName("") + 873;
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 35;
                        byte[] bArr6 = $$d;
                        byte b6 = bArr6[29];
                        byte b7 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        c(b6, b7, b7, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, gidForName, absoluteGravity, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cMyPid = (char) (Process.myPid() >> 22);
                        int iRed = 872 - Color.red(0);
                        int iGreen2 = Color.green(0) + 35;
                        byte[] bArr7 = $$d;
                        Object[] objArr17 = new Object[1];
                        c(bArr7[34], bArr7[23], bArr7[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iRed, iGreen2, 573025130, false, (String) objArr17[0], null);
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
        int i15 = ((int[]) objArr[3])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i17 = FlutterError + 101;
                ColorUtils = i17 % 128;
                for (int i18 = i17 % 2 != 0 ? 0 : 1; i18 < strArr2.length; i18++) {
                    arrayList.add(strArr2[i18]);
                }
            }
            throw new RuntimeException(String.valueOf(i16));
        }
        int i19 = ColorUtils + 37;
        FlutterError = i19 % 128;
        int i20 = i19 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i21 = ((int[]) objArr[0])[0];
        int i22 = ((int[]) objArr[2])[0];
        int i23 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i24 = ~iMaxMemory;
        int i25 = i21 + 1621373578 + (((~((-540278315) | i24)) | 615312218) * MstManager.ERROR_SPAY_MST_NOT_PREPARED) + (((~(iMaxMemory | (-540278315))) | 539027978 | (~(616562554 | i24))) * (-301)) + ((~(i24 | 615312218)) * 301);
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr18[0])[0] = i27 ^ (i27 << 5);
    }

    private void prepareCustomTabs() {
        int i = 2 % 2;
        CustomTabColorSchemeParams.Builder builder = new CustomTabColorSchemeParams.Builder();
        String str = this.customSettings.toolbarBackgroundColor;
        if (str != null && !str.isEmpty()) {
            int i2 = FlutterError + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            builder.IsEnabledMessage = Integer.valueOf(Color.parseColor(this.customSettings.toolbarBackgroundColor) | (-16777216));
            int i4 = FlutterError + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.customSettings.navigationBarColor;
        if (str2 != null) {
            int i6 = ColorUtils + 27;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                str2.isEmpty();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!str2.isEmpty()) {
                builder.IsEnabledMessageCompanion = Integer.valueOf(Color.parseColor(this.customSettings.navigationBarColor) | (-16777216));
            }
        }
        String str3 = this.customSettings.navigationBarDividerColor;
        if (str3 != null && !str3.isEmpty()) {
            builder.ColorUtilsCompanion = Integer.valueOf(Color.parseColor(this.customSettings.navigationBarDividerColor));
        }
        String str4 = this.customSettings.secondaryToolbarColor;
        if (str4 != null) {
            int i7 = ColorUtils + 105;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            if (!str4.isEmpty()) {
                builder.ColorUtils = Integer.valueOf(Color.parseColor(this.customSettings.secondaryToolbarColor));
            }
        }
        TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder = this.builder;
        CustomTabColorSchemeParams customTabColorSchemeParams = new CustomTabColorSchemeParams(builder.IsEnabledMessage, builder.ColorUtils, builder.IsEnabledMessageCompanion, builder.ColorUtilsCompanion);
        trustedWebActivityIntentBuilder.IsEnabledMessageCompanion.IsEnabledMessageCompanion = customTabColorSchemeParams.FlutterError();
        List<String> list = this.customSettings.additionalTrustedOrigins;
        if (list != null && !list.isEmpty()) {
            this.builder.IsEnabledMessage = this.customSettings.additionalTrustedOrigins;
        }
        TrustedWebActivityDisplayMode trustedWebActivityDisplayMode = this.customSettings.displayMode;
        if (trustedWebActivityDisplayMode != null) {
            this.builder.FlutterError = trustedWebActivityDisplayMode;
        }
        this.builder.ColorUtilsCompanion = this.customSettings.screenOrientation.intValue();
    }

    private void prepareCustomTabsIntent(TrustedWebActivityIntent trustedWebActivityIntent) {
        int i = 2 % 2;
        Intent intent = trustedWebActivityIntent.IsEnabledMessageCompanion;
        String packageNameToUse = this.customSettings.packageName;
        if (packageNameToUse == null) {
            int i2 = ColorUtils + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            packageNameToUse = CustomTabsHelper.getPackageNameToUse(this);
        }
        intent.setPackage(packageNameToUse);
        if (!(!this.customSettings.keepAliveEnabled.booleanValue())) {
            CustomTabsHelper.addKeepAliveExtra(this, intent);
        }
        if (this.customSettings.alwaysUseBrowserUI.booleanValue()) {
            int i4 = ColorUtils + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            CustomTabsIntent.IsEnabledMessage(intent);
            if (i5 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i6 = FlutterError + 83;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 30 / 0;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity
    public void launchUrl(String str, Map<String, String> map, String str2, List<String> list) {
        int i = 2 % 2;
        if (this.customTabsSession == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        mayLaunchUrl(str, list);
        this.builder = new TrustedWebActivityIntentBuilder(uri);
        prepareCustomTabs();
        TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder = this.builder;
        CustomTabsSession customTabsSession = this.customTabsSession;
        if (customTabsSession == null) {
            throw new NullPointerException("CustomTabsSession is required for launching a TWA");
        }
        CustomTabsIntent.Builder builder = trustedWebActivityIntentBuilder.IsEnabledMessageCompanion;
        builder.FlutterError.setPackage(customTabsSession.IsEnabledMessageCompanion.getPackageName());
        builder.ColorUtils(customTabsSession.ColorUtils.asBinder(), customTabsSession.ColorUtilsCompanion);
        Intent intent = trustedWebActivityIntentBuilder.IsEnabledMessageCompanion.ColorUtilsCompanion().IsEnabledMessage;
        intent.setData(trustedWebActivityIntentBuilder.ToggleMessage);
        intent.putExtra("android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY", true);
        if (trustedWebActivityIntentBuilder.IsEnabledMessage != null) {
            intent.putExtra("android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS", new ArrayList(trustedWebActivityIntentBuilder.IsEnabledMessage));
        }
        Bundle bundle = trustedWebActivityIntentBuilder.WakelockPlusApi;
        if (bundle != null) {
            int i2 = FlutterError + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            intent.putExtra("androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS", bundle);
            int i4 = ColorUtils + 41;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        List<Uri> listEmptyList = Collections.emptyList();
        ShareTarget shareTarget = trustedWebActivityIntentBuilder.Messages_gKt;
        if (shareTarget != null && trustedWebActivityIntentBuilder.ColorUtils != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("androidx.browser.trusted.sharing.KEY_ACTION", shareTarget.IsEnabledMessage);
            bundle2.putString("androidx.browser.trusted.sharing.KEY_METHOD", shareTarget.ColorUtils);
            bundle2.putString("androidx.browser.trusted.sharing.KEY_ENCTYPE", shareTarget.IsEnabledMessageCompanion);
            ShareTarget.Params params = shareTarget.FlutterError;
            Bundle bundle3 = new Bundle();
            bundle3.putString("androidx.browser.trusted.sharing.KEY_TITLE", params.ColorUtils);
            bundle3.putString("androidx.browser.trusted.sharing.KEY_TEXT", params.ColorUtilsCompanion);
            if (params.FlutterError != null) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (ShareTarget.FileFormField fileFormField : params.FlutterError) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("androidx.browser.trusted.sharing.KEY_FILE_NAME", fileFormField.FlutterError);
                    bundle4.putStringArrayList("androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES", new ArrayList<>(fileFormField.IsEnabledMessage));
                    arrayList.add(bundle4);
                }
                bundle3.putParcelableArrayList("androidx.browser.trusted.sharing.KEY_FILES", arrayList);
            }
            bundle2.putBundle("androidx.browser.trusted.sharing.KEY_PARAMS", bundle3);
            intent.putExtra("androidx.browser.trusted.extra.SHARE_TARGET", bundle2);
            ShareData shareData = trustedWebActivityIntentBuilder.ColorUtils;
            Bundle bundle5 = new Bundle();
            bundle5.putString("androidx.browser.trusted.sharing.KEY_TITLE", shareData.IsEnabledMessage);
            bundle5.putString("androidx.browser.trusted.sharing.KEY_TEXT", shareData.ColorUtils);
            if (shareData.FlutterError != null) {
                bundle5.putParcelableArrayList("androidx.browser.trusted.sharing.KEY_URIS", new ArrayList<>(shareData.FlutterError));
            }
            intent.putExtra("androidx.browser.trusted.extra.SHARE_DATA", bundle5);
            if (trustedWebActivityIntentBuilder.ColorUtils.FlutterError != null) {
                listEmptyList = trustedWebActivityIntentBuilder.ColorUtils.FlutterError;
            }
        }
        intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", trustedWebActivityIntentBuilder.FlutterError.IsEnabledMessageCompanion());
        intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", trustedWebActivityIntentBuilder.ColorUtilsCompanion);
        TrustedWebActivityIntent trustedWebActivityIntent = new TrustedWebActivityIntent(intent, listEmptyList);
        prepareCustomTabsIntent(trustedWebActivityIntent);
        CustomTabActivityHelper.openTrustedWebActivity(this, trustedWebActivityIntent, uri, map, str2 != null ? Uri.parse(str2) : null, 100);
        int i6 = FlutterError + 33;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        int i5 = FlutterError + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        int i5 = ColorUtils + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }
}
