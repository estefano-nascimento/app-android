package io.flutter.plugins.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.common.base.Ascii;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterFirebaseMessagingService extends FirebaseMessagingService {
    private static final byte[] $$c = {91, -58, Ascii.SI, 116};
    private static final int $$d = 154;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {36, -45, -118, 119, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 99;
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private static char IsEnabledMessageCompanion = 48031;
    private static char ColorUtils = 2109;
    private static char IsEnabledMessage = 38936;
    private static char ColorUtilsCompanion = 40039;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r5, byte r6, int r7) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 1
            int r6 = r6 * 2
            int r6 = 107 - r6
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService.$$c
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            r4 = r0[r7]
        L26:
            int r7 = r7 + 1
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService.$$e(short, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r0 = 25 - r8
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r7 = r7 + 4
            byte[] r1 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService.$$a
            byte[] r0 = new byte[r0]
            int r8 = 24 - r8
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L2c
        L14:
            r3 = r2
        L15:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L24:
            r4 = r1[r7]
            int r3 = r3 + 1
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2c:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService.a(byte, byte, short, java.lang.Object[]):void");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        int i = 2 % 2;
        Intent intent = new Intent("io.flutter.plugins.firebase.messaging.TOKEN");
        intent.putExtra("token", str);
        LocalBroadcastManager.ColorUtilsCompanion(getApplicationContext()).ColorUtils(intent);
        int i2 = ToggleMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            cArr3[i3] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i4 = $11 + 101;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 58224;
            int i7 = i3;
            while (i7 < 16) {
                int i8 = $10 + 123;
                $11 = i8 % 128;
                int i9 = i8 % 2;
                char c = cArr3[1];
                char c2 = cArr3[i3];
                int i10 = (c2 + i6) ^ ((c2 << 4) + ((char) (((long) IsEnabledMessage) ^ 4302155562274205189L)));
                int i11 = c2 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(ColorUtilsCompanion);
                    objArr2[2] = Integer.valueOf(i11);
                    objArr2[1] = Integer.valueOf(i10);
                    objArr2[i3] = Integer.valueOf(c);
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        char c3 = (char) ((ExpandableListView.getPackedPositionForChild(i3, i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i3, i3) == 0L ? 0 : -1)) + 1);
                        int jumpTapTimeout = 907 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 38;
                        byte b = (byte) i3;
                        byte b2 = b;
                        String str$$e = $$e(b, b2, b2);
                        Class[] clsArr = new Class[4];
                        clsArr[i3] = Integer.TYPE;
                        clsArr[1] = Integer.TYPE;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c3, jumpTapTimeout, packedPositionChild, 418503545, false, str$$e, clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    char[] cArr4 = cArr3;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i3]), Integer.valueOf((cCharValue + i6) ^ ((cCharValue << 4) + ((char) (((long) IsEnabledMessageCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(ColorUtils)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 907 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 36 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i6 -= 40503;
                    i7++;
                    cArr3 = cArr4;
                    i3 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), ExpandableListView.getPackedPositionGroup(0L) + 47, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 27, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            cArr3 = cArr5;
            i3 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 872;
            int i2 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r1[8], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, fadingEdgeLength, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(22 - (Process.myPid() >> 22), new char[]{38473, 39822, 37409, 58822, 14847, 38035, 44279, 47780, 39817, 11148, 51213, 59725, 29005, 34170, 16295, 35621, 4222, 16660, 54969, 4258, 56935, 26295}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(15 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), new char[]{49510, 56119, 57197, 18125, 9443, 41394, 56797, 5954, 19168, 63137, 27576, 15631, 362, 62575, 13829, 63266}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
            int i3 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[18], bArr[12], bArr[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, doubleTapTimeout, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
                int capsMode = TextUtils.getCapsMode("", 0, 0) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[11], (byte) ($$b & 184), bArr2[7], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, threadPriority, capsMode, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().touchscreen;
            int i7 = ((436571796 + (((~((-100755851) | i6)) | (~(1054834682 | i6))) * 69)) + (((~(i6 | 1049849818)) | ((~((-105740715) | i6)) | 4984864)) * (-69))) - 880757968;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_text_field).substring(1, 9).length() + 8, new char[]{16486, 54329, 2884, 33375, 62999, 50738, 38473, 39822, 19611, 15351, 25065, 28335, 4014, 30032, 11016, 56323}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(View.MeasureSpec.makeMeasureSpec(0, 0) + 16, new char[]{2560, 37863, 41544, 48949, 34864, 19701, 43040, 31060, 35314, 2660, 9028, 36748, 1524, 57742, 11489, 33412}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1115392400};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), 1188 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0') + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1943732320, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char keyRepeatTimeout2 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[11], (byte) ($$b & 184), bArr3[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout2, maximumFlingVelocity, iResolveSizeAndState, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), TextUtils.lastIndexOf("", '0') + 1091, ExpandableListView.getPackedPositionGroup(0L) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
                    int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[11], (byte) ($$b & 184), bArr4[7], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, bitsPerPixel, packedPositionGroup, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 22, new char[]{38473, 39822, 37409, 58822, 14847, 38035, 44279, 47780, 39817, 11148, 51213, 59725, 29005, 34170, 16295, 35621, 4222, 16660, 54969, 4258, 56935, 26295}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(15 - View.MeasureSpec.getMode(0), new char[]{49510, 56119, 57197, 18125, 9443, 41394, 56797, 5954, 19168, 63137, 27576, 15631, 362, 62575, 13829, 63266}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int iRed = Color.red(0) + 872;
                        int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr5[18], bArr5[12], bArr5[23], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), iRed, iIndexOf, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int iRed2 = 872 - Color.red(0);
                        int packedPositionGroup2 = 35 - ExpandableListView.getPackedPositionGroup(0L);
                        byte[] bArr6 = $$a;
                        byte b2 = bArr6[15];
                        byte b3 = b2;
                        byte b4 = bArr6[8];
                        byte b5 = b2;
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b5, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, iRed2, packedPositionGroup2, 573025130, false, (String) objArr17[0], null);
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
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 != i10) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    int i12 = FlutterError + 37;
                    ToggleMessage = i12 % 128;
                    int i13 = i12 % 2;
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i11));
        }
        int i14 = FlutterError + 45;
        ToggleMessage = i14 % 128;
        int i15 = i14 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[2])[0];
        int i18 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(12) - 1624062127;
        int i19 = i16 + (-966359638) + (((~((-866410430) | iCodePointAt)) | 289180103) * (-366)) + (((~(iCodePointAt | (-578836025))) | 1605698) * 366);
        int i20 = (i19 << 13) ^ i19;
        int i21 = i20 ^ (i20 >>> 17);
        ((int[]) objArr18[0])[0] = i21 ^ (i21 << 5);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public void onCreate() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        int i4 = ToggleMessage + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 91 / 0;
        }
    }
}
