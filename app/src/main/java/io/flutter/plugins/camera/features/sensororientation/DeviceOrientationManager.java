package io.flutter.plugins.camera.features.sensororientation;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Display;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import io.flutter.plugins.camera.DartMessenger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class DeviceOrientationManager {
    private static final IntentFilter orientationIntentFilter = new IntentFilter("android.intent.action.CONFIGURATION_CHANGED");
    private final Activity activity;
    private BroadcastReceiver broadcastReceiver;
    private final boolean isFrontFacing;
    private PlatformChannel.DeviceOrientation lastOrientation;
    private final DartMessenger messenger;
    private final int sensorOrientation;

    public static DeviceOrientationManager create(Activity activity, DartMessenger dartMessenger, boolean z, int i) {
        return new DeviceOrientationManager(activity, dartMessenger, z, i);
    }

    private DeviceOrientationManager(Activity activity, DartMessenger dartMessenger, boolean z, int i) {
        this.activity = activity;
        this.messenger = dartMessenger;
        this.isFrontFacing = z;
        this.sensorOrientation = i;
    }

    public void start() {
        if (this.broadcastReceiver != null) {
            return;
        }
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: io.flutter.plugins.camera.features.sensororientation.DeviceOrientationManager.1
            private static short[] ColorUtils;
            private static final byte[] $$c = {97, Ascii.DC4, Ascii.DC2, -95};
            private static final int $$d = 154;
            private static int $10 = 0;
            private static int $11 = 1;
            private static final byte[] $$a = {38, 54, 127, 4, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
            private static final int $$b = 30;
            private static int ToggleMessageCompanion = 0;
            private static int WakelockPlusApiCompanion = 1;
            private static int IsEnabledMessageCompanion = 1961650168;
            private static int ColorUtilsCompanion = 486320617;
            private static int IsEnabledMessage = 1926384266;
            private static byte[] FlutterError = {-123, -111, -128, -26, -77, -123, -98, -114, -105, -29, -30, 72, -127, -50, 71, -120, -105, -118, -5, -109, -6, -73, -93, -76, -89, -102, -85, -110, -67, -82, -79, -94, -98, -76, -90, -37, -12, -28, -19, 57, 56, -102, -20, -48, -24, 33, -112, -2, -56, -22, 69, 73, -112, 111, 73, -74, -83, 115, -71, ByteSourceJsonBootstrapper.UTF8_BOM_3, 73, -70, -67, 69, 79, -72, -72, -72, -72};

            /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(byte r6, byte r7, short r8) {
                /*
                    int r8 = r8 * 4
                    int r8 = 1 - r8
                    int r6 = r6 + 4
                    int r7 = r7 + 114
                    byte[] r0 = io.flutter.plugins.camera.features.sensororientation.DeviceOrientationManager.AnonymousClass1.$$c
                    byte[] r1 = new byte[r8]
                    r2 = 0
                    if (r0 != 0) goto L12
                    r3 = r8
                    r4 = r2
                    goto L24
                L12:
                    r3 = r2
                L13:
                    int r4 = r3 + 1
                    byte r5 = (byte) r7
                    int r6 = r6 + 1
                    r1[r3] = r5
                    if (r4 != r8) goto L22
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L22:
                    r3 = r0[r6]
                L24:
                    int r7 = r7 + r3
                    r3 = r4
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.camera.features.sensororientation.DeviceOrientationManager.AnonymousClass1.$$e(byte, byte, short):java.lang.String");
            }

            private static void a(short s, byte b, byte b2, Object[] objArr) {
                int i = 73 - (b2 * 3);
                int i2 = (s * 3) + 4;
                byte[] bArr = $$a;
                byte[] bArr2 = new byte[b + 10];
                int i3 = b + 9;
                int i4 = -1;
                if (bArr == null) {
                    i2++;
                    i += -i3;
                }
                while (true) {
                    i4++;
                    bArr2[i4] = (byte) i;
                    if (i4 == i3) {
                        objArr[0] = new String(bArr2, 0);
                        return;
                    } else {
                        byte b3 = bArr[i2];
                        i2++;
                        i += -b3;
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x01b4 A[PHI: r0
              0x01b4: PHI (r0v9 int) = (r0v8 int), (r0v35 int) binds: [B:38:0x01b2, B:35:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x01b6 A[PHI: r0
              0x01b6: PHI (r0v32 int) = (r0v8 int), (r0v35 int) binds: [B:38:0x01b2, B:35:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void b(short r27, int r28, byte r29, int r30, int r31, java.lang.Object[] r32) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 721
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.camera.features.sensororientation.DeviceOrientationManager.AnonymousClass1.b(short, int, byte, int, int, java.lang.Object[]):void");
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) throws Throwable {
                Object[] objArr;
                int i = 2 % 2;
                DeviceOrientationManager deviceOrientationManager = DeviceOrientationManager.this;
                Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
                if (objColorUtils == null) {
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                    int iMyTid = (Process.myTid() >> 22) + 35;
                    byte b = $$a[15];
                    Object[] objArr2 = new Object[1];
                    a(b, r3[23], b, objArr2);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, absoluteGravity, iMyTid, 573025130, false, (String) objArr2[0], null);
                }
                long j = ((Field) objColorUtils).getLong(null);
                Object[] objArr3 = new Object[1];
                b((short) ((-52) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), KeyEvent.normalizeMetaState(0) - 1848566481, (byte) (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.green(0) - 59, (-1745931839) - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr3);
                Class<?> cls = Class.forName((String) objArr3[0]);
                Object[] objArr4 = new Object[1];
                b((short) ((-23) - (ViewConfiguration.getFadingEdgeLength() >> 16)), (-1848566477) - View.getDefaultSize(0, 0), (byte) View.combineMeasuredStates(0, 0), View.resolveSizeAndState(0, 0, 0) - 66, (-1745931819) - View.combineMeasuredStates(0, 0), objArr4);
                long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
                if (objColorUtils2 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int gidForName = Process.getGidForName("") + 36;
                    byte b2 = (byte) ($$b & 40);
                    byte[] bArr = $$a;
                    Object[] objArr5 = new Object[1];
                    a(b2, bArr[15], bArr[18], objArr5);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, jumpTapTimeout, gidForName, -1719256914, false, (String) objArr5[0], null);
                }
                if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils3 == null) {
                        char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        int i2 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        int absoluteGravity2 = 35 - Gravity.getAbsoluteGravity(0, 0);
                        byte[] bArr2 = $$a;
                        byte b3 = bArr2[34];
                        byte b4 = bArr2[18];
                        byte b5 = bArr2[11];
                        Object[] objArr6 = new Object[1];
                        a(b3, b4, b5, objArr6);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, i2, absoluteGravity2, 1224434860, false, (String) objArr6[0], null);
                    }
                    Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                    objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i3 = ((int[]) objArr7[2])[0];
                    int i4 = ((int[]) objArr7[3])[0];
                    String[] strArr = (String[]) objArr7[1];
                    int iMyUid = Process.myUid();
                    int i5 = ~iMyUid;
                    int i6 = (-1177146100) + (((~(1052687739 | i5)) | 102902793) * 220) + (((~(i5 | 1051638827)) | 103951705) * (-440)) + ((iMyUid | 1052687739) * 220) + 1255786401;
                    int i7 = (i6 << 13) ^ i6;
                    int i8 = i7 ^ (i7 >>> 17);
                    ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
                } else {
                    Object[] objArr8 = new Object[1];
                    b((short) (Color.green(0) - 91), (ViewConfiguration.getDoubleTapTimeout() >> 16) - 1848566472, (byte) View.MeasureSpec.getMode(0), (-65) - (ViewConfiguration.getEdgeSlop() >> 16), Color.red(0) - 1745931805, objArr8);
                    Class<?> cls2 = Class.forName((String) objArr8[0]);
                    Object[] objArr9 = new Object[1];
                    b((short) (Color.red(0) + 4), (-1848566473) - (ViewConfiguration.getKeyRepeatDelay() >> 16), (byte) Color.blue(0), View.MeasureSpec.makeMeasureSpec(0, 0) - 65, (KeyEvent.getMaxKeyCode() >> 16) - 1745931790, objArr9);
                    int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                    try {
                        Object[] objArr10 = {-769211864};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                        if (objColorUtils4 == null) {
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0), Process.getGidForName("") + 1189, (KeyEvent.getMaxKeyCode() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                        }
                        Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1255786401, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                        if (objColorUtils5 == null) {
                            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
                            int defaultSize = View.getDefaultSize(0, 0) + 35;
                            byte[] bArr3 = $$a;
                            Object[] objArr12 = new Object[1];
                            a(bArr3[34], bArr3[18], bArr3[11], objArr12);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iLastIndexOf, defaultSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), TextUtils.indexOf("", "", 0, 0) + 1090, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 51), Boolean.TYPE});
                        }
                        objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                        if (objColorUtils6 == null) {
                            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 872;
                            int iCombineMeasuredStates = 35 - View.combineMeasuredStates(0, 0);
                            byte[] bArr4 = $$a;
                            Object[] objArr13 = new Object[1];
                            a(bArr4[34], bArr4[18], bArr4[11], objArr13);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, packedPositionGroup, iCombineMeasuredStates, 1224434860, false, (String) objArr13[0], null);
                        }
                        ((Field) objColorUtils6).set(null, objArr);
                        try {
                            Object[] objArr14 = new Object[1];
                            b((short) ((-54) - ImageFormat.getBitsPerPixel(0)), View.MeasureSpec.getMode(0) - 1848566481, (byte) ExpandableListView.getPackedPositionGroup(0L), Gravity.getAbsoluteGravity(0, 0) - 59, (-1745931840) - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr14);
                            Class<?> cls3 = Class.forName((String) objArr14[0]);
                            Object[] objArr15 = new Object[1];
                            b((short) (MotionEvent.axisFromString("") - 22), TextUtils.indexOf((CharSequence) "", '0', 0) - 1848566476, (byte) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (-66) - View.combineMeasuredStates(0, 0), AndroidCharacter.getMirror('0') - 52827, objArr15);
                            long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                            Long lValueOf = Long.valueOf(jLongValue2);
                            Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                            if (objColorUtils7 == null) {
                                char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                                int iCombineMeasuredStates2 = 872 - View.combineMeasuredStates(0, 0);
                                int pressedStateDuration2 = 35 - (ViewConfiguration.getPressedStateDuration() >> 16);
                                byte b6 = (byte) ($$b & 40);
                                byte[] bArr5 = $$a;
                                Object[] objArr16 = new Object[1];
                                a(b6, bArr5[15], bArr5[18], objArr16);
                                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iCombineMeasuredStates2, pressedStateDuration2, -1719256914, false, (String) objArr16[0], null);
                            }
                            ((Field) objColorUtils7).set(null, lValueOf);
                            Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                            Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                            if (objColorUtils8 == null) {
                                char cRed = (char) Color.red(0);
                                int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                                int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
                                byte b7 = $$a[15];
                                Object[] objArr17 = new Object[1];
                                a(b7, r4[23], b7, objArr17);
                                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cRed, capsMode, maximumDrawingCacheSize, 573025130, false, (String) objArr17[0], null);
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
                int i9 = ((int[]) objArr[3])[0];
                int i10 = ((int[]) objArr[2])[0];
                if (i10 == i9) {
                    int i11 = WakelockPlusApiCompanion + 105;
                    ToggleMessageCompanion = i11 % 128;
                    int i12 = i11 % 2;
                    Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i13 = ((int[]) objArr[0])[0];
                    int i14 = ((int[]) objArr[2])[0];
                    int i15 = ((int[]) objArr[3])[0];
                    String[] strArr2 = (String[]) objArr[1];
                    int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                    int i16 = i13 + (-1816643338) + ((~((-1083181155) | elapsedCpuTime)) * 623) + (((~elapsedCpuTime) | 71885072) * (-623)) + (((~(elapsedCpuTime | 72147225)) | (~((-1083443308) | elapsedCpuTime)) | 1083181154) * 623);
                    int i17 = (i16 << 13) ^ i16;
                    int i18 = i17 ^ (i17 >>> 17);
                    ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String[] strArr3 = (String[]) objArr[1];
                    if (strArr3 != null) {
                        int i19 = 0;
                        while (i19 < strArr3.length) {
                            int i20 = WakelockPlusApiCompanion + 21;
                            ToggleMessageCompanion = i20 % 128;
                            if (i20 % 2 != 0) {
                                arrayList.add(strArr3[i19]);
                                i19 += 23;
                            } else {
                                arrayList.add(strArr3[i19]);
                                i19++;
                            }
                        }
                    }
                    Toast.makeText((Context) null, i10 / (((i10 - 1) * i10) % 2), 0).show();
                    Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
                    int i21 = ((int[]) objArr[0])[0];
                    int i22 = ((int[]) objArr[2])[0];
                    int i23 = ((int[]) objArr[3])[0];
                    String[] strArr4 = (String[]) objArr[1];
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i24 = ~iIdentityHashCode;
                    int i25 = i21 + (-577120704) + (((~((-263747471) | i24)) | 891843062) * 226) + (((~(i24 | (-177210889))) | (~((-891843063) | iIdentityHashCode)) | 805306480) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) + ((~(iIdentityHashCode | (-263747471))) * 113);
                    int i26 = (i25 << 13) ^ i25;
                    int i27 = i26 ^ (i26 >>> 17);
                    ((int[]) objArr19[0])[0] = i27 ^ (i27 << 5);
                }
                deviceOrientationManager.handleUIOrientationChange();
                int i28 = WakelockPlusApiCompanion + 9;
                ToggleMessageCompanion = i28 % 128;
                int i29 = i28 % 2;
            }
        };
        this.broadcastReceiver = broadcastReceiver;
        this.activity.registerReceiver(broadcastReceiver, orientationIntentFilter);
        this.broadcastReceiver.onReceive(this.activity, null);
    }

    public void stop() {
        BroadcastReceiver broadcastReceiver = this.broadcastReceiver;
        if (broadcastReceiver == null) {
            return;
        }
        this.activity.unregisterReceiver(broadcastReceiver);
        this.broadcastReceiver = null;
    }

    public int getPhotoOrientation() {
        return getPhotoOrientation(this.lastOrientation);
    }

    public int getPhotoOrientation(PlatformChannel.DeviceOrientation deviceOrientation) {
        int i;
        if (deviceOrientation == null) {
            deviceOrientation = getUIOrientation();
        }
        int i2 = AnonymousClass2.$SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$DeviceOrientation[deviceOrientation.ordinal()];
        if (i2 == 1) {
            i = 90;
        } else if (i2 != 2) {
            i = 0;
            if (i2 == 3 ? this.isFrontFacing : i2 == 4 && !this.isFrontFacing) {
                i = 180;
            }
        } else {
            i = 270;
        }
        return ((i + this.sensorOrientation) + 270) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
    }

    /* JADX INFO: renamed from: io.flutter.plugins.camera.features.sensororientation.DeviceOrientationManager$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$DeviceOrientation;

        static {
            int[] iArr = new int[PlatformChannel.DeviceOrientation.values().length];
            $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$DeviceOrientation = iArr;
            try {
                iArr[PlatformChannel.DeviceOrientation.PORTRAIT_UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$DeviceOrientation[PlatformChannel.DeviceOrientation.PORTRAIT_DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$DeviceOrientation[PlatformChannel.DeviceOrientation.LANDSCAPE_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$DeviceOrientation[PlatformChannel.DeviceOrientation.LANDSCAPE_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public int getVideoOrientation() {
        return getVideoOrientation(this.lastOrientation);
    }

    public int getVideoOrientation(PlatformChannel.DeviceOrientation deviceOrientation) {
        if (deviceOrientation == null) {
            deviceOrientation = getUIOrientation();
        }
        int i = AnonymousClass2.$SwitchMap$io$flutter$embedding$engine$systemchannels$PlatformChannel$DeviceOrientation[deviceOrientation.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i == 2) {
                i2 = 180;
            } else if (i == 3) {
                i2 = 270;
            } else if (i == 4) {
                i2 = 90;
            }
        }
        if (this.isFrontFacing) {
            i2 *= -1;
        }
        return ((i2 + this.sensorOrientation) + SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
    }

    void handleUIOrientationChange() {
        PlatformChannel.DeviceOrientation uIOrientation = getUIOrientation();
        handleOrientationChange(uIOrientation, this.lastOrientation, this.messenger);
        this.lastOrientation = uIOrientation;
    }

    static void handleOrientationChange(PlatformChannel.DeviceOrientation deviceOrientation, PlatformChannel.DeviceOrientation deviceOrientation2, DartMessenger dartMessenger) {
        if (deviceOrientation.equals(deviceOrientation2)) {
            return;
        }
        dartMessenger.sendDeviceOrientationChangeEvent(deviceOrientation);
    }

    PlatformChannel.DeviceOrientation getUIOrientation() {
        int rotation = getDisplay().getRotation();
        int i = this.activity.getResources().getConfiguration().orientation;
        if (i == 1) {
            if (rotation == 0 || rotation == 1) {
                return PlatformChannel.DeviceOrientation.PORTRAIT_UP;
            }
            return PlatformChannel.DeviceOrientation.PORTRAIT_DOWN;
        }
        if (i != 2) {
            return PlatformChannel.DeviceOrientation.PORTRAIT_UP;
        }
        if (rotation == 0 || rotation == 1) {
            return PlatformChannel.DeviceOrientation.LANDSCAPE_LEFT;
        }
        return PlatformChannel.DeviceOrientation.LANDSCAPE_RIGHT;
    }

    PlatformChannel.DeviceOrientation calculateSensorOrientation(int i) {
        int i2 = i + 45;
        if (getDeviceDefaultOrientation() == 2) {
            i2 = i + TsExtractor.TS_STREAM_TYPE_E_AC3;
        }
        return new PlatformChannel.DeviceOrientation[]{PlatformChannel.DeviceOrientation.PORTRAIT_UP, PlatformChannel.DeviceOrientation.LANDSCAPE_LEFT, PlatformChannel.DeviceOrientation.PORTRAIT_DOWN, PlatformChannel.DeviceOrientation.LANDSCAPE_RIGHT}[(i2 % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) / 90];
    }

    int getDeviceDefaultOrientation() {
        Configuration configuration = this.activity.getResources().getConfiguration();
        int rotation = getDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    Display getDisplay() {
        return ((WindowManager) this.activity.getSystemService("window")).getDefaultDisplay();
    }

    public PlatformChannel.DeviceOrientation getLastUIOrientation() {
        return this.lastOrientation;
    }
}
