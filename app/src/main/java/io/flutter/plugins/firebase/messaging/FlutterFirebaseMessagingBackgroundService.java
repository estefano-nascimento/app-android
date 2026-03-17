package io.flutter.plugins.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.flutter.embedding.engine.FlutterShellArgs;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterFirebaseMessagingBackgroundService extends JobIntentService {
    private static int ColorUtils = 0;
    private static long FlutterError = 0;
    private static char IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static final String TAG = "FLTFireMsgService";
    private static FlutterFirebaseMessagingBackgroundExecutor flutterBackgroundExecutor;
    private static final List<Intent> messagingQueue;
    private static final byte[] $$c = {65, -97, -66, -108};
    private static final int $$f = 213;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.FS, 65, -1, Ascii.ESC, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 187;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(short r5, short r6, int r7) {
        /*
            byte[] r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.$$c
            int r6 = r6 + 65
            int r7 = r7 * 2
            int r1 = 1 - r7
            int r5 = r5 * 2
            int r5 = 4 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L17
            r3 = r6
            r6 = r7
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r3 = r0[r5]
        L27:
            int r6 = r6 + r3
            int r5 = r5 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.$$g(short, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r6 = 25 - r6
            byte[] r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.$$a
            int r7 = r7 * 3
            int r7 = 36 - r7
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2e
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            int r7 = r7 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.a(byte, int, int, java.lang.Object[]):void");
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService
    public /* bridge */ /* synthetic */ boolean isStopped() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            super.isStopped();
            throw null;
        }
        boolean zIsStopped = super.isStopped();
        int i3 = Messages_gKt + 75;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return zIsStopped;
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService, android.app.Service
    public /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            super.onBind(intent);
            throw null;
        }
        IBinder iBinderOnBind = super.onBind(intent);
        int i3 = WakelockPlusApi + 121;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 85 / 0;
        }
        return iBinderOnBind;
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService, android.app.Service
    public /* bridge */ /* synthetic */ void onDestroy() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        int i4 = Messages_gKt + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService, android.app.Service
    public /* bridge */ /* synthetic */ int onStartCommand(Intent intent, int i, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 41;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        int i6 = Messages_gKt + 69;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            return iOnStartCommand;
        }
        throw null;
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService
    public /* bridge */ /* synthetic */ boolean onStopCurrentWork() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean zOnStopCurrentWork = super.onStopCurrentWork();
        int i4 = Messages_gKt + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return zOnStopCurrentWork;
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService
    public /* bridge */ /* synthetic */ void setInterruptIfStopped(boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.setInterruptIfStopped(z);
        if (i3 == 0) {
            throw null;
        }
    }

    static {
        IsEnabledMessageCompanion = 0;
        ColorUtils();
        messagingQueue = Collections.synchronizedList(new LinkedList());
        int i = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void enqueueMessageProcessing(android.content.Context r5, android.content.Intent r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.WakelockPlusApi
            int r1 = r1 + 117
            int r2 = r1 % 128
            io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = "notification"
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L23
            android.os.Bundle r1 = r6.getExtras()
            java.lang.Object r1 = r1.get(r2)
            com.google.firebase.messaging.RemoteMessage r1 = (com.google.firebase.messaging.RemoteMessage) r1
            int r1 = r1.getOriginalPriority()
            if (r1 == r4) goto L3e
            goto L33
        L23:
            android.os.Bundle r1 = r6.getExtras()
            java.lang.Object r1 = r1.get(r2)
            com.google.firebase.messaging.RemoteMessage r1 = (com.google.firebase.messaging.RemoteMessage) r1
            int r1 = r1.getOriginalPriority()
            if (r1 == r4) goto L3d
        L33:
            int r1 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.Messages_gKt
            int r1 = r1 + 91
            int r2 = r1 % 128
            io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.WakelockPlusApi = r2
            int r1 = r1 % r0
            goto L3e
        L3d:
            r3 = r4
        L3e:
            java.lang.Class<io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService> r1 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.class
            r2 = 2020(0x7e4, float:2.83E-42)
            enqueueWork(r5, r1, r2, r6, r3)
            int r5 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.Messages_gKt
            int r5 = r5 + 71
            int r6 = r5 % 128
            io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.WakelockPlusApi = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L51
            return
        L51:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService.enqueueMessageProcessing(android.content.Context, android.content.Intent):void");
    }

    public static void startBackgroundIsolate(long j, FlutterShellArgs flutterShellArgs) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (flutterBackgroundExecutor != null) {
            return;
        }
        FlutterFirebaseMessagingBackgroundExecutor flutterFirebaseMessagingBackgroundExecutor = new FlutterFirebaseMessagingBackgroundExecutor();
        flutterBackgroundExecutor = flutterFirebaseMessagingBackgroundExecutor;
        flutterFirebaseMessagingBackgroundExecutor.startBackgroundIsolate(j, flutterShellArgs);
        int i3 = WakelockPlusApi + 9;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    static void onInitialized() {
        List<Intent> list = messagingQueue;
        synchronized (list) {
            Iterator<Intent> it = list.iterator();
            while (it.hasNext()) {
                flutterBackgroundExecutor.executeDartCallbackInBackgroundIsolate(it.next(), null);
            }
            messagingQueue.clear();
        }
    }

    public static void setCallbackDispatcher(long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterFirebaseMessagingBackgroundExecutor.setCallbackDispatcher(j);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void setUserCallbackHandle(long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterFirebaseMessagingBackgroundExecutor.setUserCallbackHandle(j);
        int i4 = WakelockPlusApi + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        int i3 = 0;
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i4 = $11 + 61;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 807;
                    int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
                    byte b = (byte) i3;
                    byte b2 = (byte) (b + 2);
                    String str$$g = $$g(b, b2, (byte) (b2 - 2));
                    Class[] clsArr = new Class[1];
                    clsArr[i3] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, keyRepeatTimeout, iIndexOf, -1047576528, false, str$$g, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    char c2 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 46052);
                    int gidForName = 3119 - Process.getGidForName("");
                    int i6 = 64 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    byte b3 = (byte) i3;
                    byte b4 = b3;
                    String str$$g2 = $$g(b3, b4, b4);
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i3] = Object.class;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, gidForName, i6, -1368802314, false, str$$g2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                int i7 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i7);
                objArr4[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) i3;
                    byte b6 = (byte) (b5 + 3);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "", i3) + 27399), 1247 - View.MeasureSpec.makeMeasureSpec(i3, i3), (ViewConfiguration.getTapTimeout() >> 16) + 6, 2069268111, false, $$g(b5, b6, (byte) (b6 - 3)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - (Process.myPid() >> 22)), 1220 - TextUtils.indexOf((CharSequence) "", '0'), TextUtils.indexOf("", "", 0) + 26, -1308901185, false, $$g(b7, b8, (byte) (b8 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (FlutterError ^ 4626249980785337113L)) ^ ((long) ((int) (((long) ColorUtils) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) IsEnabledMessage) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                int i8 = $10 + 97;
                $11 = i8 % 128;
                int i9 = i8 % 2;
                i3 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService, android.app.Service
    public void onCreate() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            if (flutterBackgroundExecutor == null) {
                flutterBackgroundExecutor = new FlutterFirebaseMessagingBackgroundExecutor();
            }
            FlutterFirebaseMessagingBackgroundExecutor flutterFirebaseMessagingBackgroundExecutor = flutterBackgroundExecutor;
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                int doubleTapTimeout = 35 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                byte b = $$a[15];
                Object[] objArr2 = new Object[1];
                a(b, r4[34], b, objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, fadingEdgeLength, doubleTapTimeout, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_screening_text).substring(9, 10).length() - 1), new char[]{0, 0, 0, 0}, View.MeasureSpec.getMode(0), new char[]{57350, 60985, 16649, 38427}, new char[]{19818, 22898, 48969, 54126, 59189, 4628, 4882, 54354, 12326, 37695, 18468, 7542, 42482, 56216, 25251, 42899, 65355, 31119, 1703, 24444, 42461, 53803}, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            b((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 52059), new char[]{0, 0, 0, 0}, TextUtils.indexOf("", "", 0, 0) - 683037653, new char[]{11205, 18860, 23767, 38347}, new char[]{23983, 59445, 8125, 45300, 48738, 28448, 4535, 947, 35034, 11931, 35414, 41379, 22831, 10706, 61363}, objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
                int iIndexOf = TextUtils.indexOf("", "", 0, 0) + 872;
                int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                byte[] bArr = $$a;
                Object[] objArr5 = new Object[1];
                a(bArr[23], bArr[29], bArr[18], objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iIndexOf, iRgb, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int size = 872 - View.MeasureSpec.getSize(0);
                    int bitsPerPixel = 34 - ImageFormat.getBitsPerPixel(0);
                    byte[] bArr2 = $$a;
                    byte b2 = bArr2[7];
                    byte b3 = bArr2[15];
                    byte b4 = bArr2[11];
                    Object[] objArr6 = new Object[1];
                    a(b2, b3, b4, objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, size, bitsPerPixel, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i3 = ((int[]) objArr7[2])[0];
                int i4 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i5 = ~iElapsedRealtime;
                int i6 = 190360868 + (((~(436699502 | i5)) | 718891030) * (-328)) + ((iElapsedRealtime | 718891030) * 164) + (((~(iElapsedRealtime | (-436699503))) | 167837702 | (~(i5 | 987752830))) * 164) + 1118010348;
                int i7 = (i6 << 13) ^ i6;
                int i8 = i7 ^ (i7 >>> 17);
                ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            } else {
                Object[] objArr8 = new Object[1];
                b((char) (ImageFormat.getBitsPerPixel(0) + 16344), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) + PaymentManager.ERROR_INTERNAL_ADDRESS_UPDATED, new char[]{34108, 6881, 55157, 64063}, new char[]{47265, 10665, 55262, 1001, 43971, 64962, 61159, 31942, 17386, 31410, 44325, 28260, 19966, 62035, 34716, 6731}, objArr8);
                Class<?> cls2 = Class.forName((String) objArr8[0]);
                Object[] objArr9 = new Object[1];
                b((char) (ImageFormat.getBitsPerPixel(0) + 54696), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_copy_text).substring(4, 5).codePointAt(0) - 32, new char[]{52406, 52069, 42873, 15829}, new char[]{17656, 43371, 51640, 29375, 33123, 32653, 26119, 40217, 62128, 13088, 10265, 2959, 47230, 17214, 7588, 52500}, objArr9);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr10 = {-99962907};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), TextUtils.getCapsMode("", 0, 0) + 1188, View.combineMeasuredStates(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1118010348, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        int edgeSlop = 872 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int i9 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 34;
                        byte[] bArr3 = $$a;
                        Object[] objArr12 = new Object[1];
                        a(bArr3[7], bArr3[15], bArr3[11], objArr12);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, edgeSlop, i9, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), 1090 - Color.argb(0, 0, 0, 0), Drawable.resolveOpacity(0, 0) + 52), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char defaultSize = (char) View.getDefaultSize(0, 0);
                        int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 872;
                        int minimumFlingVelocity = 35 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        byte[] bArr4 = $$a;
                        Object[] objArr13 = new Object[1];
                        a(bArr4[7], bArr4[15], bArr4[11], objArr13);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, fadingEdgeLength2, minimumFlingVelocity, 1224434860, false, (String) objArr13[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr14 = new Object[1];
                        b((char) (ViewConfiguration.getTapTimeout() >> 16), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{57350, 60985, 16649, 38427}, new char[]{19818, 22898, 48969, 54126, 59189, 4628, 4882, 54354, 12326, 37695, 18468, 7542, 42482, 56216, 25251, 42899, 65355, 31119, 1703, 24444, 42461, 53803}, objArr14);
                        Class<?> cls3 = Class.forName((String) objArr14[0]);
                        Object[] objArr15 = new Object[1];
                        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_poll_after_selection).substring(0, 6).length() + 52054), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 683037688, new char[]{11205, 18860, 23767, 38347}, new char[]{23983, 59445, 8125, 45300, 48738, 28448, 4535, 947, 35034, 11931, 35414, 41379, 22831, 10706, 61363}, objArr15);
                        long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char c = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                            int i10 = 873 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                            int i11 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            byte[] bArr5 = $$a;
                            Object[] objArr16 = new Object[1];
                            a(bArr5[23], bArr5[29], bArr5[18], objArr16);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, i10, i11, -1719256914, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int i12 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 36;
                            byte b5 = $$a[15];
                            Object[] objArr17 = new Object[1];
                            a(b5, r6[34], b5, objArr17);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, i12, modifierMetaStateMask, 573025130, false, (String) objArr17[0], null);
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
                int i13 = ((int[]) objArr[0])[0];
                int i14 = ((int[]) objArr[2])[0];
                int i15 = ((int[]) objArr[3])[0];
                String[] strArr2 = (String[]) objArr[1];
                int iIdentityHashCode = System.identityHashCode(this);
                int i16 = i13 + 1423385130 + (((~(iIdentityHashCode | 608147344)) | (-616552437)) * 305) + (((~((~iIdentityHashCode) | 608147344)) | (-547443189)) * 305);
                int i17 = (i16 << 13) ^ i16;
                int i18 = i17 ^ (i17 >>> 17);
                ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
                int i19 = Messages_gKt + 101;
                WakelockPlusApi = i19 % 128;
                int i20 = i19 % 2;
                flutterFirebaseMessagingBackgroundExecutor.startBackgroundIsolate();
                if (i20 == 0) {
                    throw null;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i21 = Messages_gKt + 69;
                WakelockPlusApi = i21 % 128;
                int i22 = i21 % 2 != 0 ? 0 : 1;
                while (i22 < strArr3.length) {
                    int i23 = WakelockPlusApi + 111;
                    Messages_gKt = i23 % 128;
                    if (i23 % 2 != 0) {
                        arrayList.add(strArr3[i22]);
                        i22 += 23;
                    } else {
                        arrayList.add(strArr3[i22]);
                        i22++;
                    }
                }
            }
            throw null;
        }
        super.onCreate();
        throw null;
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService
    protected void onHandleWork(final Intent intent) {
        if (flutterBackgroundExecutor.isDartBackgroundHandlerRegistered()) {
            List<Intent> list = messagingQueue;
            synchronized (list) {
                if (flutterBackgroundExecutor.isNotRunning()) {
                    list.add(intent);
                    return;
                }
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                new Handler(getMainLooper()).post(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlutterFirebaseMessagingBackgroundService.lambda$onHandleWork$0(intent, countDownLatch);
                    }
                });
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static /* synthetic */ void lambda$onHandleWork$0(Intent intent, CountDownLatch countDownLatch) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            flutterBackgroundExecutor.executeDartCallbackInBackgroundIsolate(intent, countDownLatch);
            throw null;
        }
        flutterBackgroundExecutor.executeDartCallbackInBackgroundIsolate(intent, countDownLatch);
        int i3 = Messages_gKt + 109;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.plugins.firebase.messaging.JobIntentService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
            int capsMode = 35 - TextUtils.getCapsMode("", 0, 0);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r1[34], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, scrollDefaultDelay, capsMode, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{57350, 60985, 16649, 38427}, new char[]{19818, 22898, 48969, 54126, 59189, 4628, 4882, 54354, 12326, 37695, 18468, 7542, 42482, 56216, 25251, 42899, 65355, 31119, 1703, 24444, 42461, 53803}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_snackbar_dismiss).substring(0, 3).codePointAt(2) + 51945), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 683037688, new char[]{11205, 18860, 23767, 38347}, new char[]{23983, 59445, 8125, 45300, 48738, 28448, 4535, 947, 35034, 11931, 35414, 41379, 22831, 10706, 61363}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int i2 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
            int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[23], bArr[29], bArr[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, i2, minimumFlingVelocity2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                int defaultSize = 872 - View.getDefaultSize(0, 0);
                int i3 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                byte[] bArr2 = $$a;
                byte b2 = bArr2[7];
                byte b3 = bArr2[15];
                byte b4 = bArr2[11];
                Object[] objArr6 = new Object[1];
                a(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, defaultSize, i3, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) + 773395337;
            int i6 = ~iCodePointAt;
            int i7 = (~((-757886002) | i6)) | 86273041;
            int i8 = ~(iCodePointAt | 1069317491);
            int i9 = ((((i7 | i8) * (-252)) + 1421560384) + ((i8 | (~(i6 | (-671612961)))) * 252)) - 529819386;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            int i12 = WakelockPlusApi + 7;
            Messages_gKt = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 5 / 5;
            }
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 16308), new char[]{0, 0, 0, 0}, MotionEvent.axisFromString("") + 1, new char[]{34108, 6881, 55157, 64063}, new char[]{47265, 10665, 55262, 1001, 43971, 64962, 61159, 31942, 17386, 31410, 44325, 28260, 19966, 62035, 34716, 6731}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (54695 - TextUtils.getCapsMode("", 0, 0)), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 46, new char[]{52406, 52069, 42873, 15829}, new char[]{17656, 43371, 51640, 29375, 33123, 32653, 26119, 40217, 62128, 13088, 10265, 2959, 47230, 17214, 7588, 52500}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {262613944};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Gravity.getAbsoluteGravity(0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1187, 33 - Color.red(0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -529819386, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cGreen = (char) Color.green(0);
                    int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
                    int iMyTid = 35 - (Process.myTid() >> 22);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[7], bArr3[15], bArr3[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cGreen, offsetBefore, iMyTid, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 1090 - (Process.myTid() >> 22), ((byte) KeyEvent.getModifierMetaStateMask()) + 53), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char tapTimeout2 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int i14 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[7], bArr4[15], bArr4[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout2, fadingEdgeLength, i14, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) TextUtils.getCapsMode("", 0, 0), new char[]{0, 0, 0, 0}, View.resolveSize(0, 0), new char[]{57350, 60985, 16649, 38427}, new char[]{19818, 22898, 48969, 54126, 59189, 4628, 4882, 54354, 12326, 37695, 18468, 7542, 42482, 56216, 25251, 42899, 65355, 31119, 1703, 24444, 42461, 53803}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_lockout).substring(16, 19).codePointAt(2) + 52028), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_function_shortcut_label).substring(0, 9).length() - 683037662, new char[]{11205, 18860, 23767, 38347}, new char[]{23983, 59445, 8125, 45300, 48738, 28448, 4535, 947, 35034, 11931, 35414, 41379, 22831, 10706, 61363}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        int defaultSize2 = 872 - View.getDefaultSize(0, 0);
                        int i15 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[23], bArr5[29], bArr5[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, defaultSize2, i15, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                        int size = View.MeasureSpec.getSize(0) + 872;
                        int gidForName = 34 - Process.getGidForName("");
                        byte b5 = $$a[15];
                        byte b6 = b5;
                        Object[] objArr18 = new Object[1];
                        a(b5, r2[34], b6, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, size, gidForName, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i16 = ((int[]) objArr[3])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 != i16) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i18 = 0;
                while (i18 < strArr2.length) {
                    int i19 = WakelockPlusApi + 47;
                    Messages_gKt = i19 % 128;
                    if (i19 % 2 != 0) {
                        arrayList.add(strArr2[i18]);
                        i18 += 53;
                    } else {
                        arrayList.add(strArr2[i18]);
                        i18++;
                    }
                }
            }
            Toast.makeText((Context) null, i17 / (((i17 - 1) * i17) % 2), 0).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[2])[0];
            int i22 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i23 = i20 + (((~((-169349121) | iIdentityHashCode)) | 817890882) * 501) + 469588570 + ((~((~iIdentityHashCode) | (-169349121))) * 501);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr19[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        int i26 = Messages_gKt + 3;
        WakelockPlusApi = i26 % 128;
        int i27 = i26 % 2;
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr[0])[0];
        int i29 = ((int[]) objArr[2])[0];
        int i30 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i31 = ~System.identityHashCode(this);
        int i32 = i28 + 1157741220 + (((-810961233) | i31) * 184) + (((~(i31 | 210341935)) | (-887015803)) * 184);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr20[0])[0] = i34 ^ (i34 << 5);
    }

    static void ColorUtils() {
        FlutterError = 4626249980785337113L;
        ColorUtils = -1159847143;
        IsEnabledMessage = (char) 49337;
    }
}
