package com.tencent.could.huiyansdk.activitys;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.tencent.could.huiyansdk.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes10.dex */
public class MainAuthActivity extends BaseActivity {
    private static final byte[] $$h = {53, -18, 68, -110};
    private static final int $$i = 98;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {1, -118, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.DC4, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 107;
    private static int IsEnabledMessage = 0;
    private static int ColorUtils = 1;
    private static char[] IsEnabledMessageCompanion = {20808, 20803, 20840, 20809, 20851, 20812, 20835, 20818, 20805, 20807, 20810, 20820, 20801, 20811, 20813, 20804, 20816, 20815, 20822, 20819, 20802, 20814, 20750, 20825, 20850};
    private static char FlutterError = 25791;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$j(short r7, int r8, short r9) {
        /*
            byte[] r0 = com.tencent.could.huiyansdk.activitys.MainAuthActivity.$$h
            int r7 = 120 - r7
            int r9 = r9 * 2
            int r9 = 3 - r9
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r9
            r5 = r2
            goto L29
        L14:
            r3 = r2
        L15:
            int r9 = r9 + 1
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L29:
            int r9 = -r9
            int r7 = r7 + r9
            r9 = r3
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.MainAuthActivity.$$j(short, int, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void h(int r7, int r8, int r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 + 10
            int r9 = r9 * 3
            int r9 = r9 + 4
            byte[] r0 = com.tencent.could.huiyansdk.activitys.MainAuthActivity.$$d
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r8 = r9
            r5 = r2
            goto L2d
        L15:
            r3 = r2
        L16:
            r6 = r9
            r9 = r8
            r8 = r6
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r6
        L2d:
            int r9 = r9 + 1
            int r8 = r8 + r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.activitys.MainAuthActivity.h(int, int, int, java.lang.Object[]):void");
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity
    public void d() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        setContentView(R.layout.txy_huiyan_activity_main_auth);
        int i4 = IsEnabledMessage + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        int i = 2 % 2;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26 || !e()) {
            setRequestedOrientation(1);
            return;
        }
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        setRequestedOrientation(-1);
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
            int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            byte[] bArr = $$d;
            byte b = (byte) (-bArr[23]);
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            h(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iResolveSizeAndState, fadingEdgeLength, 573025130, false, (String) objArr2[0], null);
        }
        Object obj = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        i(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) - 87, new char[]{11, 22, 17, 5, 18, 2, 17, 20, 18, 15, 24, 2, 24, 18, '\r', 6, 11, '\t', 7, 15, 3, 11}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_headline_description).substring(7, 8).length() + 31), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        i(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) - 96, new char[]{'\t', 6, 11, 17, 18, '\t', 19, 20, 7, '\r', 6, '\n', 4, '\r', 13929}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_network).substring(0, 10).codePointAt(5) - 5), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
            int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 872;
            int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
            byte[] bArr2 = $$d;
            byte b3 = bArr2[15];
            byte b4 = (byte) (-bArr2[18]);
            Object[] objArr5 = new Object[1];
            h(b3, b4, (byte) (b4 << 2), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, fadingEdgeLength2, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                int defaultSize = 872 - View.getDefaultSize(0, 0);
                int i2 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 34;
                byte[] bArr3 = $$d;
                Object[] objArr6 = new Object[1];
                h((byte) (-bArr3[18]), bArr3[0], (byte) (-bArr3[34]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, defaultSize, i2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i5 = ~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().getLayoutDirection();
            int i6 = ((1665775308 + (((-412270705) | i5) * 494)) + (((~(i5 | 657266959)) | (-983484795)) * 494)) - 956589355;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            i(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_selection).substring(0, 5).length() + 11, new char[]{11, '\r', 17, '\r', 20, 7, 11, 22, 7, 24, 3, 24, 16, 14, '\t', '\r'}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 48), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            i((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 16, new char[]{0, 18, 6, 23, '\r', 1, '\r', 21, 7, 17, 15, 4, 7, 16, 18, 5}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).length() + 58), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-23575032};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 1188 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 33 - (ViewConfiguration.getJumpTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -956589355, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                    int i9 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 871;
                    int fadingEdgeLength3 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                    byte[] bArr4 = $$d;
                    Object[] objArr12 = new Object[1];
                    h((byte) (-bArr4[18]), bArr4[0], (byte) (-bArr4[34]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, i9, fadingEdgeLength3, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (KeyEvent.getMaxKeyCode() >> 16) + 1090, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
                    int defaultSize2 = View.getDefaultSize(0, 0) + 35;
                    byte[] bArr5 = $$d;
                    Object[] objArr13 = new Object[1];
                    h((byte) (-bArr5[18]), bArr5[0], (byte) (-bArr5[34]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, packedPositionType, defaultSize2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    i(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_prompt_message).substring(0, 4).length() + 18, new char[]{11, 22, 17, 5, 18, 2, 17, 20, 18, 15, 24, 2, 24, 18, '\r', 6, 11, '\t', 7, 15, 3, 11}, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 76), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    i(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.search_menu_title).substring(1, 2).codePointAt(0) - 86, new char[]{'\t', 6, 11, 17, 18, '\t', 19, 20, 7, '\r', 6, '\n', 4, '\r', 13929}, (byte) (105 - ((byte) KeyEvent.getModifierMetaStateMask())), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char gidForName = (char) ((-1) - Process.getGidForName(""));
                        int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int iMyPid = (Process.myPid() >> 22) + 35;
                        byte[] bArr6 = $$d;
                        byte b5 = bArr6[15];
                        byte b6 = (byte) (-bArr6[18]);
                        Object[] objArr16 = new Object[1];
                        h(b5, b6, (byte) (b6 << 2), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, scrollBarSize, iMyPid, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int i10 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
                        int iResolveOpacity = 35 - Drawable.resolveOpacity(0, 0);
                        byte[] bArr7 = $$d;
                        byte b7 = (byte) (-bArr7[23]);
                        byte b8 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        h(b7, b8, b8, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, i10, iResolveOpacity, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i11 = ((int[]) objArr[0])[0];
            int i12 = ((int[]) objArr[2])[0];
            int i13 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i14 = ~iElapsedRealtime;
            int i15 = i11 + (-309326716) + ((538444896 | i14) * (-192)) + (((~((-315089567) | i14)) | 302056070) * (-384)) + (((~(iElapsedRealtime | 853534462)) | (~(i14 | (-13033497))) | (~((-302056071) | iElapsedRealtime))) * 192);
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr18[0])[0] = i17 ^ (i17 << 5);
            int i18 = ColorUtils + 97;
            IsEnabledMessage = i18 % 128;
            if (i18 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i19 = ColorUtils + 107;
            IsEnabledMessage = i19 % 128;
            for (int i20 = i19 % 2 == 0 ? 0 : 1; i20 < strArr3.length; i20++) {
                arrayList.add(strArr3[i20]);
            }
            throw null;
        }
        throw null;
    }

    private static void i(int i, char[] cArr, byte b, Object[] objArr) throws Throwable {
        int i2;
        Object obj;
        int length;
        char[] cArr2;
        int i3;
        int i4 = 2;
        int i5 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr3 = IsEnabledMessageCompanion;
        int i6 = 64823;
        Object obj2 = null;
        int i7 = 8;
        if (cArr3 != null) {
            int i8 = $10 + 111;
            $11 = i8 % 128;
            if (i8 % 2 == 0) {
                length = cArr3.length;
                cArr2 = new char[length];
                i3 = 1;
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                int i9 = $10 + 39;
                $11 = i9 % 128;
                int i10 = i9 % i4;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(115803413);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 1;
                        byte b3 = (byte) (b2 - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getTouchSlop() >> i7) + i6), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1221, (ViewConfiguration.getLongPressTimeout() >> 16) + 26, -44787503, false, $$j(b2, b3, b3), new Class[]{Integer.TYPE});
                    }
                    cArr2[i3] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i3++;
                    i4 = 2;
                    i6 = 64823;
                    i7 = 8;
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
            Object[] objArr3 = {Integer.valueOf(FlutterError)};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
            if (objColorUtils2 == null) {
                byte b4 = (byte) 1;
                byte b5 = (byte) (b4 - 1);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 64823), 1221 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 26 - Color.green(0), -44787503, false, $$j(b4, b5, b5), new Class[]{Integer.TYPE});
            }
            char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                int i11 = $10 + 103;
                $11 = i11 % 128;
                int i12 = i11 % 2;
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                    wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                    if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                        obj = obj2;
                    } else {
                        Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 133 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 25 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                        }
                        if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                            try {
                                Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                                Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                                if (objColorUtils4 == null) {
                                    byte b6 = (byte) 0;
                                    byte b7 = b6;
                                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (19931 - ExpandableListView.getPackedPositionType(0L)), (-16776816) - Color.rgb(0, 0, 0), 30 - TextUtils.getOffsetBefore("", 0), 821614087, false, $$j(b6, b7, b7), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                                }
                                obj = null;
                                int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                                int i13 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[iIntValue];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i13];
                            } catch (Throwable th2) {
                                Throwable cause2 = th2.getCause();
                                if (cause2 == null) {
                                    throw th2;
                                }
                                throw cause2;
                            }
                        } else {
                            obj = null;
                            if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                                int i14 = $10 + 3;
                                $11 = i14 % 128;
                                int i15 = i14 % 2;
                                wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                                wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                                int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                int i17 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i16];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i17];
                            } else {
                                int i18 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                int i19 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i18];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i19];
                            }
                        }
                    }
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                    obj2 = obj;
                }
            }
            for (int i20 = 0; i20 < i; i20++) {
                cArr4[i20] = (char) (cArr4[i20] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        } catch (Throwable th3) {
            Throwable cause3 = th3.getCause();
            if (cause3 == null) {
                throw th3;
            }
            throw cause3;
        }
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessage + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
    }

    @Override // com.tencent.could.huiyansdk.activitys.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessage + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
