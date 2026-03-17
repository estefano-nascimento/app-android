package com.tencent.could.huiyansdk.activitys;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.tencent.could.huiyansdk.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes10.dex */
public class LandMainAuthActivity extends BaseActivity {
    private static final byte[] $$h = {1, -54, 37, 114};
    private static final int $$i = 193;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {71, -7, -53, 78, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 246;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private static char[] FlutterError = {36877, 36888, 36878, 36892, 36891, 36869, 36952, 36895, 36991, 36885, 36894, 36865, 36889, 36975, 36870, 36879, 36871, 36890, 36988, 36868, 36880, 36867, 36962, 36866};
    private static int ColorUtils = -1799253846;
    private static boolean IsEnabledMessageCompanion = true;
    private static boolean ColorUtilsCompanion = true;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$j(short r5, byte r6, int r7) {
        /*
            int r5 = r5 * 4
            int r0 = r5 + 1
            int r6 = r6 * 2
            int r6 = r6 + 117
            byte[] r1 = com.tencent.could.huiyansdk.activitys.LandMainAuthActivity.$$h
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r1[r7]
        L26:
            int r4 = -r4
            int r6 = r6 + r4
            int r7 = r7 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.LandMainAuthActivity.$$j(short, byte, int):java.lang.String");
    }

    private static void h(byte b, int i, short s, Object[] objArr) {
        byte[] bArr = $$d;
        int i2 = 36 - (b * 3);
        int i3 = (s * 3) + 67;
        byte[] bArr2 = new byte[i + 10];
        int i4 = i + 9;
        int i5 = -1;
        if (bArr == null) {
            i3 = i4 + i3;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i3;
            i2++;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i3 += bArr[i2];
        }
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity
    public void d() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        setContentView(R.layout.txy_huiyan_activity_main_auth);
        int i4 = IsEnabledMessage + 107;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r4) throws java.lang.Throwable {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.tencent.could.huiyansdk.activitys.LandMainAuthActivity.IsEnabledMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            com.tencent.could.huiyansdk.activitys.LandMainAuthActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L18
            super.onCreate(r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r1 = 80
            if (r4 != r1) goto L2c
            goto L21
        L18:
            super.onCreate(r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r4 != r1) goto L2c
        L21:
            boolean r4 = r3.e()
            if (r4 == 0) goto L2c
            r4 = -1
            r3.setRequestedOrientation(r4)
            return
        L2c:
            r4 = 0
            r3.setRequestedOrientation(r4)
            int r4 = com.tencent.could.huiyansdk.activitys.LandMainAuthActivity.WakelockPlusApi
            int r4 = r4 + 37
            int r1 = r4 % 128
            com.tencent.could.huiyansdk.activitys.LandMainAuthActivity.IsEnabledMessage = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.LandMainAuthActivity.onCreate(android.os.Bundle):void");
    }

    private static void i(byte[] bArr, int[] iArr, int i, char[] cArr, Object[] objArr) throws Throwable {
        char[] cArr2;
        int i2 = 2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr3 = FlutterError;
        char c = '0';
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            int i4 = $11 + 75;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 0;
            while (i6 < length) {
                int i7 = $10 + 89;
                $11 = i7 % 128;
                if (i7 % i2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i6])};
                        Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                        if (objColorUtils == null) {
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 37382), 2475 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 41 - TextUtils.lastIndexOf("", c), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                        }
                        cArr4[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i6])};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils2 == null) {
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.green(0) + 37382), ((byte) KeyEvent.getModifierMetaStateMask()) + 2475, Color.alpha(0) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr4[i6] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                }
                i6++;
                i2 = 2;
                c = '0';
            }
            int i8 = $10 + 121;
            $11 = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 3 % 5;
            }
            cArr3 = cArr4;
        }
        Object[] objArr4 = {Integer.valueOf(ColorUtils)};
        Object objColorUtils3 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils3 == null) {
            char maximumDrawingCacheSize = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1429);
            int iCombineMeasuredStates = 574 - View.combineMeasuredStates(0, 0);
            int mirror = AndroidCharacter.getMirror('0') - 19;
            byte b = (byte) ($$h[0] - 1);
            byte b2 = b;
            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iCombineMeasuredStates, mirror, 682327705, false, $$j(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
        if (ColorUtilsCompanion) {
            int i10 = $10 + 111;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
                cArr2 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 1;
            } else {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
                cArr2 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            }
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr2[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 46848), 73 - ExpandableListView.getPackedPositionChild(0L), 29 - TextUtils.indexOf((CharSequence) "", '0'), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            objArr[0] = new String(cArr2);
            return;
        }
        if (!IsEnabledMessageCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                int i11 = $11 + 101;
                $10 = i11 % 128;
                int i12 = i11 % 2;
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            String str = new String(cArr5);
            int i13 = $10 + 25;
            $11 = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            objArr[0] = str;
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i14 = $11 + 87;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[cArr[wakelockPlusApiCompanioncodec2.IsEnabledMessage >>> wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] >>> i] << iIntValue);
                Object[] objArr6 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils5 == null) {
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (46847 - TextUtils.lastIndexOf("", '0', 0, 0)), 74 - View.MeasureSpec.getMode(0), Drawable.resolveOpacity(0, 0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            } else {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                Object[] objArr7 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils6 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils6 == null) {
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) (46849 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 73, TextUtils.getCapsMode("", 0, 0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils6).invoke(null, objArr7);
            }
        }
        objArr[0] = new String(cArr6);
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
            int scrollBarSize = 35 - (ViewConfiguration.getScrollBarSize() >> 8);
            byte[] bArr = $$d;
            Object[] objArr2 = new Object[1];
            h((byte) (-bArr[34]), (byte) (-bArr[23]), (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, packedPositionType, scrollBarSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        i(new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 18, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        i(new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 18, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
            int iIndexOf = 872 - TextUtils.indexOf("", "");
            int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0);
            byte[] bArr2 = $$d;
            byte b = bArr2[22];
            byte b2 = bArr2[15];
            Object[] objArr5 = new Object[1];
            h(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, iIndexOf, iIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            i(new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, (KeyEvent.getMaxKeyCode() >> 16) + 127, null, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            i(new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).codePointAt(1) + 11, null, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {809827263};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), Color.alpha(0) + 1188, 32 - TextUtils.indexOf((CharSequence) "", '0'), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, 1982449626, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int mode = View.MeasureSpec.getMode(0) + 872;
                    int i2 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    Object[] objArr10 = new Object[1];
                    h(r7[15], (byte) (-$$d[18]), r7[8], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, mode, i2, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1090, (Process.myPid() >> 22) + 52), Boolean.TYPE});
                }
                Object[] objArr11 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                    int i3 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                    int i4 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    Object[] objArr12 = new Object[1];
                    h(r6[15], (byte) (-$$d[18]), r6[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i3, i4, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr11);
                try {
                    Object[] objArr13 = new Object[1];
                    i(new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, null, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    i(new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.expand_button_title).substring(0, 1).length() + 126, null, objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        int i5 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                        int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                        byte[] bArr3 = $$d;
                        byte b3 = bArr3[22];
                        byte b4 = bArr3[15];
                        Object[] objArr15 = new Object[1];
                        h(b3, b4, b4, objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i5, scrollBarSize2, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        int scrollBarSize3 = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                        byte[] bArr4 = $$d;
                        Object[] objArr16 = new Object[1];
                        h((byte) (-bArr4[34]), (byte) (-bArr4[23]), (byte) (-bArr4[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), scrollBarSize3, jumpTapTimeout, 573025130, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr = objArr11;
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
        } else {
            int i6 = WakelockPlusApi + 37;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char scrollDefaultDelay2 = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
                int i8 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                Object[] objArr17 = new Object[1];
                h(r0[15], (byte) (-$$d[18]), r0[8], objArr17);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay2, iResolveOpacity, i8, 1224434860, false, (String) objArr17[0], null);
            }
            Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr18[2])[0];
            int i10 = ((int[]) objArr18[3])[0];
            String[] strArr = (String[]) objArr18[1];
            int iMyUid = Process.myUid();
            int i11 = 1697800844 + (((~((~iMyUid) | (-269648961))) | (~(1052761844 | iMyUid))) * (-302)) + ((~((-269648961) | iMyUid)) * SpaySdk.ERROR_SPAY_FMM_LOCK) + (((~(iMyUid | 783112884)) | 680284196) * 302) + 1982449626;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            c = 3;
        }
        int i14 = ((int[]) objArr[c])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_title).substring(0, 5).codePointAt(1) - 1583943899;
            int i19 = ~iCodePointAt;
            int i20 = i16 + 1725423188 + (((-811094065) | iCodePointAt) * (-676)) + (((~(260541644 | i19)) | 811094064) * 676) + (((~(iCodePointAt | 1071635708)) | (~(i19 | (-895048889))) | 83954824) * 676);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i23 = WakelockPlusApi + 109;
            IsEnabledMessage = i23 % 128;
            for (int i24 = i23 % 2 != 0 ? 1 : 0; i24 < strArr3.length; i24++) {
                arrayList.add(strArr3[i24]);
            }
        }
        Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i28 = i25 + (((~((~r1) | (-9979963))) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS) - 1270932592) + (((~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigationHidden | (-9979963))) | 537296960) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr20[0])[0] = i30 ^ (i30 << 5);
        int i31 = IsEnabledMessage + 49;
        WakelockPlusApi = i31 % 128;
        int i32 = i31 % 2;
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApi + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = IsEnabledMessage + 9;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
