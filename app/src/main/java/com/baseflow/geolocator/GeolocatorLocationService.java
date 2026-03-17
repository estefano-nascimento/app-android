package com.baseflow.geolocator;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.location.Location;
import android.media.AudioTrack;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.BackgroundNotification;
import com.baseflow.geolocator.location.ForegroundNotificationOptions;
import com.baseflow.geolocator.location.GeolocationManager;
import com.baseflow.geolocator.location.LocationClient;
import com.baseflow.geolocator.location.LocationMapper;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.flutter.plugin.common.EventChannel;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
public class GeolocatorLocationService extends Service {
    LocationClient ToggleMessageCompanion;
    private static final byte[] $$c = {48, 66, -28, -40};
    private static final int $$d = 225;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {72, -117, -77, 118, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 84;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;
    private static char ArtificialStackFrames = 61803;
    private static char WakelockPlusApiCompanioncodec2 = 48806;
    private static char WakelockPlusApiCompanionExternalSyntheticLambda1 = 44944;
    private static char ICustomTabsCallbackDefault = 6663;
    private final String Messages_gKt = "GeolocatorLocationService:Wakelock";
    private final String WakelockPlusApi = "GeolocatorLocationService:WifiLock";
    private final LocalBinder ToggleMessage = new LocalBinder(this);
    boolean ColorUtilsCompanion = false;
    int IsEnabledMessageCompanion = 0;
    int WakelockPlusApiCompanion = 0;
    Activity ColorUtils = null;
    GeolocationManager FlutterError = null;
    private PowerManager.WakeLock WakelockPlusApiCodec = null;
    private WifiManager.WifiLock WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    BackgroundNotification IsEnabledMessage = null;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r5, byte r6, int r7) {
        /*
            int r5 = r5 * 4
            int r5 = r5 + 4
            int r7 = r7 * 2
            int r7 = r7 + 107
            int r6 = r6 * 4
            int r0 = 1 - r6
            byte[] r1 = com.baseflow.geolocator.GeolocatorLocationService.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L18
            r4 = r6
            r3 = r2
            goto L28
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            r4 = r1[r5]
            int r3 = r3 + 1
        L28:
            int r5 = r5 + 1
            int r7 = r7 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baseflow.geolocator.GeolocatorLocationService.$$e(int, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.baseflow.geolocator.GeolocatorLocationService.$$a
            int r1 = r7 + 10
            int r8 = r8 + 4
            int r6 = r6 * 3
            int r6 = r6 + 67
            byte[] r1 = new byte[r1]
            int r7 = r7 + 9
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2c
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r4 = r0[r8]
            int r3 = r3 + 1
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2c:
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baseflow.geolocator.GeolocatorLocationService.a(byte, short, int, java.lang.Object[]):void");
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i4 = $10 + 83;
            $11 = i4 % 128;
            int i5 = 58224;
            if (i4 % 2 == 0) {
                cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                int i6 = wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion;
                cArr3[0] = cArr[0];
                i2 = 1;
            } else {
                cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
                i2 = 0;
            }
            while (i2 < 16) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i5) ^ ((c2 << 4) + ((char) (((long) WakelockPlusApiCompanionExternalSyntheticLambda1) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(ICustomTabsCallbackDefault)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (KeyEvent.getMaxKeyCode() >> 16) + 907, 38 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) ArtificialStackFrames) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(WakelockPlusApiCompanioncodec2)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 907 - Color.argb(0, 0, 0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 36, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i2++;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr3[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr3[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), 47 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionChild(0L) + 28, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
        }
        String str = new String(cArr2, 0, i);
        int i7 = $11 + 121;
        $10 = i7 % 128;
        int i8 = i7 % 2;
        objArr[0] = str;
    }

    /* JADX INFO: loaded from: classes9.dex */
    class LocalBinder extends Binder {
        final GeolocatorLocationService IsEnabledMessage;

        LocalBinder(GeolocatorLocationService geolocatorLocationService) {
            this.IsEnabledMessage = geolocatorLocationService;
        }
    }

    @Override // android.app.Service
    public void onCreate() throws Throwable {
        Object[] objArr;
        char c;
        Object[] objArr2;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 7;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
            int iRgb = (-16776344) - Color.rgb(0, 0, 0);
            int mirror = AndroidCharacter.getMirror('0') - '\r';
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[23]), bArr[11], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iRgb, mirror, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(View.MeasureSpec.makeMeasureSpec(0, 0) + 22, new char[]{35617, 1884, 5757, 28864, 37310, 10287, 42080, 50582, 35951, 63965, 26867, 52100, 39550, 45917, 24925, 42384, 476, 25358, 24112, 39850, 36084, 23035}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_no_input_description).substring(0, 1).length() + 14, new char[]{27337, 35949, 42037, 21106, 5568, 59505, 44540, 42654, 31815, 47176, 5999, 43833, 22644, 52385, 56340, 32706}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int i4 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
            int i5 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            byte[] bArr2 = $$a;
            byte b = bArr2[15];
            Object[] objArr6 = new Object[1];
            a(b, b, (byte) (-bArr2[12]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, i4, i5, -1719256914, false, (String) objArr6[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr7 = new Object[1];
            b(TextUtils.getTrimmedLength("") + 16, new char[]{17278, 1901, 62157, 27116, 9055, 46446, 35617, 1884, 10025, 62493, 7007, 26363, 37367, 57278, 60542, 13439}, objArr7);
            Class<?> cls2 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_pane_title).substring(6, 7).codePointAt(0) - 16, new char[]{64910, 14410, 32167, 41632, 25120, 36644, 59386, 15534, 2354, 41911, 14422, 19718, 8021, 2911, 2273, 32861}, objArr8);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr8[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr9 = {884285146};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), (ViewConfiguration.getScrollBarSize() >> 8) + 1188, (ViewConfiguration.getScrollBarSize() >> 8) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr10 = {Integer.valueOf(iIntValue), 0, 543291095, ((Constructor) objColorUtils3).newInstance(objArr9), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char gidForName = (char) ((-1) - Process.getGidForName(""));
                    int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                    int iMyTid = (Process.myTid() >> 22) + 35;
                    byte[] bArr3 = $$a;
                    byte b2 = bArr3[8];
                    byte b3 = (byte) (-bArr3[18]);
                    byte b4 = (byte) (bArr3[33] + 1);
                    Object[] objArr11 = new Object[1];
                    a(b2, b3, b4, objArr11);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, scrollBarSize, iMyTid, -905420359, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.red(0), 1090 - (ViewConfiguration.getPressedStateDuration() >> 16), 52 - Color.red(0)), Boolean.TYPE});
                }
                Object[] objArr12 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr10);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char c2 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    byte b5 = bArr4[8];
                    byte b6 = (byte) (-bArr4[18]);
                    byte b7 = (byte) (bArr4[33] + 1);
                    Object[] objArr13 = new Object[1];
                    a(b5, b6, b7, objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollBarFadeDuration, minimumFlingVelocity, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr12);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 24, new char[]{35617, 1884, 5757, 28864, 37310, 10287, 42080, 50582, 35951, 63965, 26867, 52100, 39550, 45917, 24925, 42384, 476, 25358, 24112, 39850, 36084, 23035}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(14 - ExpandableListView.getPackedPositionChild(0L), new char[]{27337, 35949, 42037, 21106, 5568, 59505, 44540, 42654, 31815, 47176, 5999, 43833, 22644, 52385, 56340, 32706}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 873;
                        int iIndexOf2 = 35 - TextUtils.indexOf("", "");
                        byte[] bArr5 = $$a;
                        byte b8 = bArr5[15];
                        Object[] objArr16 = new Object[1];
                        a(b8, b8, (byte) (-bArr5[12]), objArr16);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, iIndexOf, iIndexOf2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char c3 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        int i6 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
                        int mirror2 = AndroidCharacter.getMirror('0') - '\r';
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr6[18]), (byte) (-bArr6[23]), bArr6[11], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c3, i6, mirror2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr = objArr12;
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
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char size = (char) View.MeasureSpec.getSize(0);
                int iIndexOf3 = 872 - TextUtils.indexOf("", "", 0, 0);
                int iArgb = 35 - Color.argb(0, 0, 0, 0);
                byte[] bArr7 = $$a;
                Object[] objArr18 = new Object[1];
                a(bArr7[8], (byte) (-bArr7[18]), (byte) (bArr7[33] + 1), objArr18);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(size, iIndexOf3, iArgb, 1224434860, false, (String) objArr18[0], null);
            }
            Object[] objArr19 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr19[2])[0];
            int i8 = ((int[]) objArr19[3])[0];
            String[] strArr = (String[]) objArr19[1];
            int iNextInt = new Random().nextInt();
            int i9 = ~iNextInt;
            int i10 = (-2040416430) + ((1032414637 | i9) * (-757)) + ((~((-39223891) | iNextInt)) * 1514) + (((~(iNextInt | 1071638527)) | (~(i9 | (-123175896))) | 83952005) * 757) + 543291095;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            c = 3;
        }
        int i13 = ((int[]) objArr[c])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iNextInt2 = new Random().nextInt(884447285);
            int i18 = ~((-720983651) | iNextInt2);
            int i19 = ~iNextInt2;
            int i20 = i18 | (~(434606882 | i19));
            int i21 = ~(720983650 | i19);
            int i22 = i15 + (-1397852540) + ((i20 | i21) * AppToAppConstants.ERROR_WALLET_ID_MISMATCH) + (((~(iNextInt2 | (-148967971))) | (~((-285638913) | i19))) * 516) + ((285638912 | i21) * 516);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr2[0])[0] = i24 ^ (i24 << 5);
            int i25 = _BOUNDARY + 113;
            _CREATION = i25 % 128;
            int i26 = i25 % 2;
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                for (String str : strArr3) {
                    arrayList.add(str);
                }
            }
            Toast.makeText((Context) null, i14 / (((i14 - 1) * i14) % 2), 0).show();
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i27 = ((int[]) objArr[0])[0];
            int i28 = ((int[]) objArr[2])[0];
            int i29 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i30 = i27 + 658837036 + (((~iIdentityHashCode) | 167915913) * 1324) + (((~(iIdentityHashCode | 710030843)) | (~(445559689 | iIdentityHashCode))) * (-1324)) + 1514384076;
            int i31 = (i30 << 13) ^ i30;
            int i32 = i31 ^ (i31 >>> 17);
            ((int[]) objArr2[0])[0] = i32 ^ (i32 << 5);
        }
        super.onCreate();
        int i33 = ((int[]) objArr2[0])[0];
        int i34 = i33 * i33;
        int i35 = -(1164286938 * i33);
        int i36 = (i34 ^ i35) + ((i34 & i35) << 1);
        int i37 = -(i33 * (-589724498));
        int i38 = (i36 ^ i37) + ((i37 & i36) << 1);
        int i39 = (i38 ^ 1237619216) + ((1237619216 & i38) << 1);
        int i40 = i39 >> 20;
        int i41 = ((i40 ^ (-8191)) + ((i40 & (-8191)) << 1)) / 4096;
        int i42 = (i39 - (~((i41 ^ 1) + ((i41 & 1) << 1)))) - 1;
        int i43 = i39 >> 29;
        int i44 = ((i43 & (-15)) + (i43 | (-15))) / 8;
        int i45 = (-(i42 ^ ((i44 ^ 1) + ((i44 & 1) << 1)))) + 9;
        int i46 = i45 >> 16;
        int i47 = ((((-131071) | i46) << 1) - (i46 ^ (-131071))) / C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i48 = (i47 & 1) + (i47 | 1);
        int i49 = 4752 / ((i45 & (-((i48 ^ 1) + ((i48 & 1) << 1)))) * 88);
        this.FlutterError = new GeolocationManager();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LocalBinder localBinder;
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 53;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            localBinder = this.ToggleMessage;
            int i4 = 67 / 0;
        } else {
            localBinder = this.ToggleMessage;
        }
        int i5 = i2 + 71;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return localBinder;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        int i = 2 % 2;
        int i2 = _CREATION + 35;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        boolean zOnUnbind = super.onUnbind(intent);
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        int i5 = _BOUNDARY + 75;
        _CREATION = i5 % 128;
        if (i5 % 2 != 0) {
            return zOnUnbind;
        }
        throw null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 29;
        _CREATION = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            ColorUtilsCompanion();
            this.FlutterError = null;
            this.IsEnabledMessage = null;
            super.onDestroy();
            return;
        }
        FlutterError();
        ColorUtilsCompanion();
        this.FlutterError = null;
        this.IsEnabledMessage = null;
        super.onDestroy();
        obj.hashCode();
        throw null;
    }

    static /* synthetic */ void IsEnabledMessageCompanion(EventChannel.EventSink eventSink, Location location) {
        int i = 2 % 2;
        int i2 = _CREATION + 109;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        eventSink.success(LocationMapper.ColorUtils(location));
        int i4 = _BOUNDARY + 19;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    static /* synthetic */ void FlutterError(EventChannel.EventSink eventSink, ErrorCodes errorCodes) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        eventSink.error(errorCodes.toString(), errorCodes.FlutterError(), null);
        int i4 = _BOUNDARY + 77;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1
      0x0024: PHI (r1v7 com.baseflow.geolocator.location.LocationClient) = (r1v6 com.baseflow.geolocator.location.LocationClient), (r1v13 com.baseflow.geolocator.location.LocationClient) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.baseflow.geolocator.GeolocatorLocationService._CREATION
            int r1 = r1 + 39
            int r2 = r1 % 128
            com.baseflow.geolocator.GeolocatorLocationService._BOUNDARY = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L1a
            int r1 = r6.WakelockPlusApiCompanion
            int r1 = r1 + 1
            r6.WakelockPlusApiCompanion = r1
            com.baseflow.geolocator.location.LocationClient r1 = r6.ToggleMessageCompanion
            if (r1 == 0) goto L46
            goto L24
        L1a:
            int r1 = r6.WakelockPlusApiCompanion
            int r1 = r1 + (-1)
            r6.WakelockPlusApiCompanion = r1
            com.baseflow.geolocator.location.LocationClient r1 = r6.ToggleMessageCompanion
            if (r1 == 0) goto L46
        L24:
            com.baseflow.geolocator.location.GeolocationManager r4 = r6.FlutterError
            if (r4 == 0) goto L46
            int r2 = r2 + 7
            int r5 = r2 % 128
            com.baseflow.geolocator.GeolocatorLocationService._CREATION = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L3a
            java.util.List<com.baseflow.geolocator.location.LocationClient> r2 = r4.FlutterError
            r2.remove(r1)
            r1.FlutterError()
            goto L46
        L3a:
            java.util.List<com.baseflow.geolocator.location.LocationClient> r0 = r4.FlutterError
            r0.remove(r1)
            r1.FlutterError()
            r3.hashCode()
            throw r3
        L46:
            int r1 = com.baseflow.geolocator.GeolocatorLocationService._CREATION
            int r1 = r1 + 35
            int r2 = r1 % 128
            com.baseflow.geolocator.GeolocatorLocationService._BOUNDARY = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L52
            return
        L52:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baseflow.geolocator.GeolocatorLocationService.FlutterError():void");
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 119;
        int i3 = i2 % 128;
        _CREATION = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (!this.ColorUtilsCompanion) {
            return;
        }
        int i4 = i3 + 41;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0 ? Build.VERSION.SDK_INT < 24 : Build.VERSION.SDK_INT < 85) {
            stopForeground(true);
        } else {
            stopForeground(1);
        }
        IsEnabledMessageCompanion();
        this.ColorUtilsCompanion = false;
        this.IsEnabledMessage = null;
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PowerManager.WakeLock wakeLock = this.WakelockPlusApiCodec;
        Object obj = null;
        if (wakeLock != null) {
            int i2 = _CREATION + 37;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            if (wakeLock.isHeld()) {
                this.WakelockPlusApiCodec.release();
                this.WakelockPlusApiCodec = null;
            }
        }
        WifiManager.WifiLock wifiLock = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (wifiLock != null) {
            int i4 = _BOUNDARY + 3;
            _CREATION = i4 % 128;
            if (i4 % 2 == 0) {
                wifiLock.isHeld();
                obj.hashCode();
                throw null;
            }
            if (wifiLock.isHeld()) {
                int i5 = _BOUNDARY + 95;
                _CREATION = i5 % 128;
                if (i5 % 2 != 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.release();
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                } else {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.release();
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                    int i6 = 88 / 0;
                }
            }
        }
    }

    void IsEnabledMessageCompanion(ForegroundNotificationOptions foregroundNotificationOptions) {
        int i = 2 % 2;
        IsEnabledMessageCompanion();
        Object obj = null;
        if (foregroundNotificationOptions.IsEnabledMessage) {
            int i2 = _BOUNDARY + 39;
            _CREATION = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            PowerManager powerManager = (PowerManager) getApplicationContext().getSystemService("power");
            if (powerManager != null) {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
                this.WakelockPlusApiCodec = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
                this.WakelockPlusApiCodec.acquire();
                int i3 = _BOUNDARY + 85;
                _CREATION = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        if (foregroundNotificationOptions.ColorUtilsCompanion) {
            int i5 = _BOUNDARY + 39;
            _CREATION = i5 % 128;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
            if (wifiManager != null) {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "GeolocatorLocationService:WifiLock");
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.acquire();
                int i6 = _CREATION + 17;
                _BOUNDARY = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = _CREATION + 5;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i4 = 0;
        if (objColorUtils == null) {
            char c2 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int trimmedLength = TextUtils.getTrimmedLength("") + 872;
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[23]), bArr[11], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, trimmedLength, offsetAfter, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) - 89, new char[]{35617, 1884, 5757, 28864, 37310, 10287, 42080, 50582, 35951, 63965, 26867, 52100, 39550, 45917, 24925, 42384, 476, 25358, 24112, 39850, 36084, 23035}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_removing).substring(0, 5).length() + 10, new char[]{27337, 35949, 42037, 21106, 5568, 59505, 44540, 42654, 31815, 47176, 5999, 43833, 22644, 52385, 56340, 32706}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 872;
            int size = View.MeasureSpec.getSize(0) + 35;
            byte[] bArr2 = $$a;
            byte b = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, b, (byte) (-bArr2[12]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, windowTouchSlop, size, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = _CREATION + 67;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
                int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[8], (byte) (-bArr3[18]), (byte) (bArr3[33] + 1), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), iIndexOf, pressedStateDuration, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i9 = (((-821571068) + (((~((-261878803) | iIdentityHashCode)) | (-893711731)) * (-948))) + ((~((~iIdentityHashCode) | (-83948563))) * (-948))) - 1084627960;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(17 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), new char[]{17278, 1901, 62157, 27116, 9055, 46446, 35617, 1884, 10025, 62493, 7007, 26363, 37367, 57278, 60542, 13439}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(TextUtils.indexOf("", "", 0, 0) + 16, new char[]{64910, 14410, 32167, 41632, 25120, 36644, 59386, 15534, 2354, 41911, 14422, 19718, 8021, 2911, 2273, 32861}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {748067263};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetBefore("", 0) + 1188, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 89515964, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int mode = View.MeasureSpec.getMode(0) + 872;
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[8], (byte) (-bArr4[18]), (byte) (bArr4[33] + 1), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, mode, iKeyCodeFromString, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", "", 0, 0), ((byte) KeyEvent.getModifierMetaStateMask()) + 1091, 52 - ExpandableListView.getPackedPositionType(0L)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int i12 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 35;
                    byte[] bArr5 = $$a;
                    byte b2 = bArr5[8];
                    byte b3 = (byte) (-bArr5[18]);
                    byte b4 = (byte) (bArr5[33] + 1);
                    Object[] objArr14 = new Object[1];
                    a(b2, b3, b4, objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, i12, iCombineMeasuredStates, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_shareactionprovider_share_with_application).substring(7, 8).length() + 21, new char[]{35617, 1884, 5757, 28864, 37310, 10287, 42080, 50582, 35951, 63965, 26867, 52100, 39550, 45917, 24925, 42384, 476, 25358, 24112, 39850, 36084, 23035}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b('?' - AndroidCharacter.getMirror('0'), new char[]{27337, 35949, 42037, 21106, 5568, 59505, 44540, 42654, 31815, 47176, 5999, 43833, 22644, 52385, 56340, 32706}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int mode2 = 872 - View.MeasureSpec.getMode(0);
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                        byte[] bArr6 = $$a;
                        byte b5 = bArr6[15];
                        Object[] objArr17 = new Object[1];
                        a(b5, b5, (byte) (-bArr6[12]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, mode2, maxKeyCode, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char size2 = (char) View.MeasureSpec.getSize(0);
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr7[18]), (byte) (-bArr7[23]), bArr7[11], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(size2, absoluteGravity, longPressTimeout, 573025130, false, (String) objArr18[0], null);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            while (i4 < strArr2.length) {
                int i13 = _BOUNDARY + 115;
                _CREATION = i13 % 128;
                if (i13 % 2 == 0) {
                    arrayList.add(strArr2[i4]);
                    i4 += 43;
                } else {
                    arrayList.add(strArr2[i4]);
                    i4++;
                }
            }
            throw null;
        }
        int i14 = _BOUNDARY + 97;
        _CREATION = i14 % 128;
        int i15 = i14 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[2])[0];
        int i18 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i19 = ~((-157430290) | iIdentityHashCode2);
        int i20 = ~iIdentityHashCode2;
        int i21 = i16 + (-1130776796) + ((i19 | (~((-805569539) | i20))) * 920) + (((~((-192590706) | i20)) | 157430289) * 920) + (((~(iIdentityHashCode2 | (-805569539))) | (~((-157430290) | i20)) | (~((-35160417) | iIdentityHashCode2))) * 920);
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr19[0])[0] = i23 ^ (i23 << 5);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int i3 = 2 % 2;
        int i4 = _BOUNDARY;
        int i5 = i4 + 57;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 73;
        _CREATION = i7 % 128;
        if (i7 % 2 != 0) {
            return 1;
        }
        throw null;
    }
}
