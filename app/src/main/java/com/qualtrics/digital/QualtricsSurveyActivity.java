package com.qualtrics.digital;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.qualtrics.digital.ui.EdgeToEdge;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes10.dex */
public class QualtricsSurveyActivity extends AppCompatActivity {
    protected ViewGroup a;
    private static final byte[] $$c = {1, -54, 37, 114};
    private static final int $$d = 9;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {116, Ascii.DC2, 116, 68, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 180;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private static char[] FlutterError = {37285, 37296, 37286, 37300, 37299, 37309, 37360, 37303, 37271, 37197, 37302, 37305, 37297, 37255, 37310, 37287, 37311, 37298, 37268, 37308, 37192, 37307, 37274, 37306};
    private static int ColorUtils = -1799253566;
    private static boolean ColorUtilsCompanion = true;
    private static boolean IsEnabledMessage = true;

    public final class IntentKeys {
        public IntentKeys() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r5, short r6, int r7) {
        /*
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = com.qualtrics.digital.QualtricsSurveyActivity.$$c
            int r5 = r5 * 4
            int r5 = r5 + 117
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r7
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
            int r7 = r7 + 1
            int r5 = r5 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsSurveyActivity.$$e(short, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r5 = 36 - r5
            byte[] r0 = com.qualtrics.digital.QualtricsSurveyActivity.$$a
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r1 = 25 - r6
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2b
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            int r5 = r5 + 1
            r4 = r0[r5]
        L2b:
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsSurveyActivity.b(byte, short, byte, java.lang.Object[]):void");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 47;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        super.onActivityResult(i, i2, intent);
        if (i5 == 0) {
            int i6 = 57 / 0;
        }
        int i7 = IsEnabledMessageCompanion + 1;
        ToggleMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 68 / 0;
        }
    }

    @Override // android.app.Activity
    public void finish() {
        int i = 2 % 2;
        if (!isTaskRoot()) {
            super.finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            return;
        }
        int i2 = ToggleMessageCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        getApplicationContext().startActivity(getApplicationContext().getPackageManager().getLaunchIntentForPackage(getApplicationContext().getPackageName()));
        int i4 = IsEnabledMessageCompanion + 85;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int i = 2 % 2;
        if (!isTaskRoot()) {
            super.onBackPressed();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            return;
        }
        int i2 = ToggleMessageCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        getApplicationContext().startActivity(getApplicationContext().getPackageManager().getLaunchIntentForPackage(getApplicationContext().getPackageName()));
        int i4 = ToggleMessageCompanion + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void a() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawable = ContextCompat.getDrawable(this, R.drawable.bottom_border);
        ((GradientDrawable) ((LayerDrawable) drawable).getDrawable(0)).setColor(Qualtrics.instance().getWebviewTheme().getActionBarColor());
        getSupportActionBar().IsEnabledMessageCompanion(drawable);
        getSupportActionBar().IsEnabledMessageCompanion(0.0f);
        int i4 = ToggleMessageCompanion + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
    }

    private static void c(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int length;
        char[] cArr2;
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr3 = FlutterError;
        char c = '0';
        if (cArr3 != null) {
            int i3 = $10 + 109;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
            }
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i4])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - View.MeasureSpec.getMode(0)), TextUtils.indexOf("", c, 0, 0) + 2475, 42 - TextUtils.indexOf("", ""), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr2[i4] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i4++;
                    c = '0';
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        }
        try {
            Object[] objArr3 = {Integer.valueOf(ColorUtils)};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
            if (objColorUtils2 == null) {
                char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 1429);
                int i5 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 573;
                int iMakeMeasureSpec = 29 - View.MeasureSpec.makeMeasureSpec(0, 0);
                byte b = (byte) ($$c[0] - 1);
                byte b2 = b;
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, i5, iMakeMeasureSpec, 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
            if (IsEnabledMessage) {
                int i6 = $11 + 1;
                $10 = i6 % 128;
                int i7 = i6 % 2;
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
                char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                    cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                    Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getTapTimeout() >> 16) + 46848), 74 - View.getDefaultSize(0, 0), 29 - ((byte) KeyEvent.getModifierMetaStateMask()), -349796487, false, "y", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                }
                String str = new String(cArr4);
                int i8 = $11 + 115;
                $10 = i8 % 128;
                if (i8 % 2 == 0) {
                    objArr[0] = str;
                    return;
                } else {
                    int i9 = 78 / 0;
                    objArr[0] = str;
                    return;
                }
            }
            if (ColorUtilsCompanion) {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
                char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                    cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                    Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - TextUtils.getCapsMode("", 0, 0)), 74 - TextUtils.getCapsMode("", 0, 0), TextUtils.lastIndexOf("", '0', 0) + 31, -349796487, false, "y", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils4).invoke(null, objArr5);
                }
                objArr[0] = new String(cArr5);
                return;
            }
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            String str2 = new String(cArr6);
            int i10 = $10 + 85;
            $11 = i10 % 128;
            if (i10 % 2 != 0) {
                objArr[0] = str2;
            } else {
                int i11 = 64 / 0;
                objArr[0] = str2;
            }
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        finish();
        int i4 = ToggleMessageCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
            int maximumDrawingCacheSize = 872 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            int defaultSize = View.getDefaultSize(0, 0) + 35;
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[34]);
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            b(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, maximumDrawingCacheSize, defaultSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_delete_shortcut_label).substring(0, 6).codePointAt(2) + 19, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
            int i3 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 872;
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            b(bArr2[22], (byte) (-bArr2[23]), (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, i3, offsetAfter, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int i4 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                b(bArr3[15], bArr3[24], bArr3[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, i4, absoluteGravity, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int layoutDirection = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().getLayoutDirection();
            int i7 = 251074996 + ((~((~layoutDirection) | 868018046)) * PaymentManager.ERROR_SPAY_RESET) + ((858572614 | layoutDirection) * 116) + (((~(layoutDirection | (-297017919))) | 287572486) * 116) + 1412815097;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.generic_error_no_keyguard).substring(4, 6).codePointAt(0) + 95, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.loading_text).substring(0, 5).codePointAt(2) + 13, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-31281938};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.argb(0, 0, 0, 0), (KeyEvent.getMaxKeyCode() >> 16) + 1188, View.resolveSizeAndState(0, 0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1412815097, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int iResolveSize = 872 - View.resolveSize(0, 0);
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    b(bArr4[15], bArr4[24], bArr4[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iResolveSize, jumpTapTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 1090 - KeyEvent.keyCodeFromString(""), 52 - View.resolveSizeAndState(0, 0, 0)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int scrollDefaultDelay2 = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    b(bArr5[15], bArr5[24], bArr5[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, scrollDefaultDelay, scrollDefaultDelay2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    c(null, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 126, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_video_backward_forward_info).substring(0, 7).codePointAt(2) + 91, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 1);
                        int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                        int i10 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        b(bArr6[22], (byte) (-bArr6[23]), (byte) (-bArr6[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iResolveSizeAndState, i10, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                        int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                        byte[] bArr7 = $$a;
                        byte b3 = (byte) (-bArr7[34]);
                        byte b4 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        b(b3, b4, b4, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, scrollBarFadeDuration, iIndexOf, 573025130, false, (String) objArr17[0], null);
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
            if (strArr2 != null) {
                while (i2 < strArr2.length) {
                    int i11 = ToggleMessageCompanion + 107;
                    IsEnabledMessageCompanion = i11 % 128;
                    if (i11 % 2 != 0) {
                        arrayList.add(strArr2[i2]);
                        i2 += 45;
                    } else {
                        arrayList.add(strArr2[i2]);
                        i2++;
                    }
                    int i12 = IsEnabledMessageCompanion + 57;
                    ToggleMessageCompanion = i12 % 128;
                    int i13 = i12 % 2;
                }
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i14 = ((int[]) objArr[0])[0];
        int i15 = ((int[]) objArr[2])[0];
        int i16 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iNextInt = new Random().nextInt();
        int i17 = (-826165204) + ((887022948 | iNextInt) * 614);
        int i18 = ~iNextInt;
        int i19 = i14 + i17 + (((~((-478250609) | i18)) | 343966816 | (~(677339924 | i18))) * (-1228)) + (((~(i18 | 1021306740)) | (~((-134283793) | i18))) * 614);
        int i20 = (i19 << 13) ^ i19;
        int i21 = i20 ^ (i20 >>> 17);
        ((int[]) objArr18[0])[0] = i21 ^ (i21 << 5);
        int i22 = IsEnabledMessageCompanion + 123;
        ToggleMessageCompanion = i22 % 128;
        int i23 = i22 % 2;
        super.onCreate(bundle);
        try {
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            String stringExtra = getIntent().getStringExtra("targetURL");
            String stringExtra2 = getIntent().getStringExtra("interceptID");
            String stringExtra3 = getIntent().getStringExtra("creativeID");
            String stringExtra4 = getIntent().getStringExtra("actionSetID");
            boolean booleanExtra = getIntent().getBooleanExtra("autoCloseAtEndOfSurvey", false);
            setTheme(R.style.Theme_AppCompat_Light);
            EdgeToEdge.enableWhenSupportedFor(this);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                int i24 = IsEnabledMessageCompanion + 103;
                ToggleMessageCompanion = i24 % 128;
                if (i24 % 2 == 0) {
                    supportActionBar.ColorUtilsCompanion(Qualtrics.instance().getWebviewTheme().getCloseButtonId());
                    a();
                    supportActionBar.ColorUtilsCompanion(true);
                } else {
                    supportActionBar.ColorUtilsCompanion(Qualtrics.instance().getWebviewTheme().getCloseButtonId());
                    a();
                    supportActionBar.ColorUtilsCompanion(true);
                }
                supportActionBar.FlutterError(false);
            } else {
                B.a("Support action bar is null");
            }
            getWindow().setSoftInputMode(16);
            Window window = getWindow();
            Intent intent = getIntent();
            int i25 = ((int[]) objArr18[0])[0];
            int i26 = i25 * i25;
            int i27 = -(1669123574 * i25);
            int i28 = (i26 ^ i27) + ((i26 & i27) << 1);
            int i29 = -(i25 * (-1248852160));
            int i30 = (((i28 | i29) << 1) - (i29 ^ i28)) - (-1319680473);
            int i31 = i30 >> 23;
            int i32 = ((i31 & (-1023)) + (i31 | (-1023))) / 512;
            int i33 = ((i32 | 1) << 1) - (i32 ^ 1);
            int i34 = ((i30 | i33) << 1) - (i33 ^ i30);
            int i35 = i30 >> 28;
            int i36 = ((i35 ^ (-31)) + ((i35 & (-31)) << 1)) / 16;
            int i37 = -((((i36 | 1) << 1) - (i36 ^ 1)) ^ i34);
            int i38 = (i37 & 7) + (i37 | 7);
            int i39 = i38 >> 16;
            int i40 = ((((-131071) | i39) << 1) - (i39 ^ (-131071))) / com.appsamurai.storyly.exoplayer2.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            int i41 = ((i40 | 1) << 1) - (i40 ^ 1);
            window.addFlags(intent.getIntExtra("20\\12\\17\\30\\layoutFlags".substring(140196 / (((-((i41 ^ 1) + ((i41 & 1) << 1))) & i38) * 1669)), 0));
            this.a = new LinearLayout(this);
            this.a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ((LinearLayout) this.a).setOrientation(1);
            this.a.setFitsSystemWindows(true);
            this.a.setBackgroundColor(-1);
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setId(View.generateViewId());
            this.a.addView(frameLayout);
            QualtricsSurveyFragment qualtricsSurveyFragmentNewInstance = QualtricsSurveyFragment.newInstance(stringExtra, stringExtra2, stringExtra3, stringExtra4, getPackageName(), booleanExtra);
            getFragmentManager().beginTransaction().add(frameLayout.getId(), qualtricsSurveyFragmentNewInstance).commit();
            qualtricsSurveyFragmentNewInstance.setWebViewShown(true);
            setContentView(this.a);
        } catch (Throwable th2) {
            AbstractC0374c.a(th2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
            int i4 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
            int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[34]);
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            b(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, i4, absoluteGravity, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        c(null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
            int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
            int i5 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            b(bArr2[22], (byte) (-bArr2[23]), (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, scrollBarSize, i5, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i6 = ToggleMessageCompanion + 103;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int i8 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iAxisFromString = 34 - MotionEvent.axisFromString("");
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                b(bArr3[15], bArr3[24], bArr3[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), i8, iAxisFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr7[2])[0];
            int i10 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMyPid = Process.myPid();
            int i11 = ~iMyPid;
            int i12 = (-1595441432) + (((~((-525158734) | i11)) | 630431799) * 519) + (((~(i11 | (-441207113))) | (~(1071638911 | iMyPid))) * AppToAppConstants.ERROR_AUTH_CODE_MAX_TRY_REACHED) + (((~(iMyPid | 630431799)) | 525158733) * 519) + 1511753153;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr[0])[0] = i14 ^ (i14 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            c(null, KeyEvent.normalizeMetaState(0) + 127, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            c(null, 127 - KeyEvent.getDeadChar(0, 0), new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-585072575};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), 1187 - TextUtils.lastIndexOf("", '0', 0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1511753153, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    int mirror = AndroidCharacter.getMirror('0') + 824;
                    int i15 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    b(bArr4[15], bArr4[24], bArr4[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, mirror, i15, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.indexOf("", "") + 1090, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cAlpha = (char) Color.alpha(0);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    b(bArr5[15], bArr5[24], bArr5[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iIndexOf, maxKeyCode, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).length() + 125, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    c(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        int i16 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 871;
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        b(bArr6[22], (byte) (-bArr6[23]), (byte) (-bArr6[18]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i16, windowTouchSlop, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c3 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
                        int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        byte[] bArr7 = $$a;
                        byte b3 = (byte) (-bArr7[34]);
                        byte b4 = bArr7[15];
                        Object[] objArr18 = new Object[1];
                        b(b3, b4, b4, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c3, iResolveSizeAndState, iMakeMeasureSpec, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i17 = ((int[]) objArr[c])[0];
        int i18 = ((int[]) objArr[2])[0];
        if (i18 != i17) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i18));
        }
        int i19 = IsEnabledMessageCompanion + 35;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i21 = ((int[]) objArr[0])[0];
        int i22 = ((int[]) objArr[2])[0];
        int i23 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i24 = (-1045794964) + (((~((~iMaxMemory) | (-976503655))) | 806371680) * (-245));
        int i25 = ~(iMaxMemory | (-976503655));
        int i26 = i21 + i24 + (i25 * (-245)) + ((i25 | 179086878) * 245);
        int i27 = (i26 << 13) ^ i26;
        int i28 = i27 ^ (i27 >>> 17);
        ((int[]) objArr19[0])[0] = i28 ^ (i28 << 5);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
