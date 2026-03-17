package io.flutter.plugins.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.google.firebase.messaging.RemoteMessage;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterFirebaseMessagingReceiver extends BroadcastReceiver {
    private static int FlutterError = 0;
    private static char[] IsEnabledMessage = null;
    private static final String TAG = "FLTFireMsgReceiver";
    static HashMap<String, RemoteMessage> notifications;
    private static final byte[] $$c = {33, -84, -12, Ascii.SI};
    private static final int $$d = 52;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {46, -25, -75, 77, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 155;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, byte r7, short r8) {
        /*
            int r8 = r8 + 104
            int r7 = r7 * 4
            int r0 = 1 - r7
            byte[] r1 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.$$c
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r4 = -r4
            int r6 = r6 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.$$e(byte, byte, short):java.lang.String");
    }

    private static void a(int i, int i2, short s, Object[] objArr) {
        int i3 = 73 - (s * 3);
        int i4 = 36 - (i2 * 3);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i + 10];
        int i5 = i + 9;
        int i6 = -1;
        if (bArr == null) {
            i3 = i4 + (-i5);
            i4 = i4;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i3;
            if (i6 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i7 = i4 + 1;
            i3 += -bArr[i7];
            i4 = i7;
        }
    }

    static {
        FlutterError = 1;
        ColorUtils();
        notifications = new HashMap<>();
        int i = IsEnabledMessageCompanion + 29;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:11:0x0034, B:13:0x0045, B:14:0x007a, B:36:0x00e0, B:38:0x00f8, B:40:0x0137, B:49:0x01b3, B:51:0x01c4, B:52:0x0202, B:43:0x0150, B:45:0x0169, B:46:0x019f), top: B:78:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0169 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:11:0x0034, B:13:0x0045, B:14:0x007a, B:36:0x00e0, B:38:0x00f8, B:40:0x0137, B:49:0x01b3, B:51:0x01c4, B:52:0x0202, B:43:0x0150, B:45:0x0169, B:46:0x019f), top: B:78:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(boolean r24, int[] r25, byte[] r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.b(boolean, int[], byte[], java.lang.Object[]):void");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
            int mirror = AndroidCharacter.getMirror('0') + 824;
            int iMyPid = (Process.myPid() >> 22) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[23], bArr[34], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, mirror, iMyPid, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char mode = (char) View.MeasureSpec.getMode(0);
            int i2 = 873 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
            int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[15], bArr2[29], bArr2[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mode, i2, maximumDrawingCacheSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = ColorUtils + 11;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                int iMyPid2 = 35 - (Process.myPid() >> 22);
                byte[] bArr3 = $$a;
                byte b = bArr3[18];
                byte b2 = bArr3[15];
                byte b3 = bArr3[11];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iIndexOf, iMyPid2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i7 = ~elapsedCpuTime;
            int i8 = (-577120704) + (((~((-1125564769) | i7)) | 30025764) * 226) + (((~(i7 | (-1108656449))) | (~((-30025765) | elapsedCpuTime)) | 13117444) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) + ((~(elapsedCpuTime | (-1125564769))) * 113) + 823444418;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(true, new int[]{37, 16, 9, 7}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(true, new int[]{53, 16, 0, 1}, new byte[]{1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {521860457};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.lastIndexOf("", '0', 0) + 1189, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 823444418, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                    int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 872;
                    int i11 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[18], bArr4[15], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, maximumDrawingCacheSize2, i11, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 1090 - (ViewConfiguration.getLongPressTimeout() >> 16), TextUtils.indexOf("", "") + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    int i12 = 873 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0);
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[18], bArr5[15], bArr5[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i12, iIndexOf2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int iIndexOf3 = 872 - TextUtils.indexOf("", "");
                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[15], bArr6[29], bArr6[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf3, keyRepeatTimeout, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int mirror2 = AndroidCharacter.getMirror('0') + 824;
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[23], bArr7[34], bArr7[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, mirror2, minimumFlingVelocity, 573025130, false, (String) objArr18[0], null);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw null;
        }
        int i13 = ColorUtilsCompanion + 111;
        ColorUtils = i13 % 128;
        int i14 = i13 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i15 = ((int[]) objArr[0])[0];
        int i16 = ((int[]) objArr[2])[0];
        int i17 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iNextInt = new Random().nextInt();
        int i18 = ~iNextInt;
        int i19 = i15 + 200732612 + ((~(214342556 | i18)) * (-560)) + ((~(iNextInt | (-806896737))) * (-560)) + (((~(941247976 | i18)) | 79991316) * 560);
        int i20 = (i19 << 13) ^ i19;
        int i21 = i20 ^ (i20 >>> 17);
        ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
        int i22 = ColorUtils + 25;
        ColorUtilsCompanion = i22 % 128;
        int i23 = i22 % 2;
        if (ContextHolder.getApplicationContext() == null) {
            ContextHolder.setApplicationContext(context.getApplicationContext());
        }
        if (intent.getExtras() == null) {
            int i24 = ((int[]) objArr19[0])[0];
            int i25 = i24 * i24;
            int i26 = -(308524628 * i24);
            int i27 = (i25 ^ i26) + ((i25 & i26) << 1);
            int i28 = -(i24 * 695418596);
            int i29 = ((i27 & i28) + (i28 | i27)) - 1390342384;
            int i30 = i29 >> 23;
            int i31 = (((i30 | (-1023)) << 1) - (i30 ^ (-1023))) / 512;
            int i32 = ((i31 | 1) << 1) - (i31 ^ 1);
            int i33 = (i29 ^ i32) + ((i32 & i29) << 1);
            int i34 = i29 >> 16;
            int i35 = ((((-131071) | i34) << 1) - (i34 ^ (-131071))) / C.DEFAULT_BUFFER_SEGMENT_SIZE;
            int i36 = (-(((i35 & 1) + (i35 | 1)) ^ i33)) + 5;
            int i37 = i36 >> 25;
            int i38 = ((i37 & (-255)) + (i37 | (-255))) / 128;
            int i39 = (i38 & 1) + (i38 | 1);
            int i40 = 28140 / ((i36 & (-((i39 ^ 1) + ((i39 & 1) << 1)))) * WalletConstants.ERROR_CODE_SERVICE_UNAVAILABLE);
            return;
        }
        RemoteMessage remoteMessage = new RemoteMessage(intent.getExtras());
        if (remoteMessage.getNotification() != null) {
            int i41 = ColorUtils + 55;
            ColorUtilsCompanion = i41 % 128;
            if (i41 % 2 == 0) {
                notifications.put(remoteMessage.getMessageId(), remoteMessage);
                FlutterFirebaseMessagingStore.getInstance().storeFirebaseMessage(remoteMessage);
                throw null;
            }
            notifications.put(remoteMessage.getMessageId(), remoteMessage);
            FlutterFirebaseMessagingStore.getInstance().storeFirebaseMessage(remoteMessage);
        }
        if (FlutterFirebaseMessagingUtils.isApplicationForeground(context)) {
            Intent intent2 = new Intent("io.flutter.plugins.firebase.messaging.NOTIFICATION");
            intent2.putExtra("notification", remoteMessage);
            LocalBroadcastManager.ColorUtilsCompanion(context).ColorUtils(intent2);
        } else {
            Intent intent3 = new Intent(context, (Class<?>) FlutterFirebaseMessagingBackgroundService.class);
            intent3.putExtra("notification", remoteMessage);
            FlutterFirebaseMessagingBackgroundService.enqueueMessageProcessing(context, intent3);
        }
    }

    static void ColorUtils() {
        IsEnabledMessage = new char[]{7784, 7738, 7732, 7728, 7690, 7685, 7732, 7729, 7726, 7723, 7739, 7709, 7693, 7724, 7699, 7700, 7739, 7729, 7725, 7734, 7732, 7738, 7791, 7732, 7734, 7731, 7725, 7739, 7742, 7686, 7686, 7737, 7729, 7724, 7733, 7739, 7733, 7735, 7720, 7786, 7735, 7714, 7735, 7726, 7723, 7731, 7712, 7713, 7903, 7681, 7786, 7725, 7722, 7785, 7738, 7737, 7732, 7684, 7688, 7728, 7735, 7689, 7741, 7723, 7731, 7731, 7724, 7732, 7737};
    }
}
