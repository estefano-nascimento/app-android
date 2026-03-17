package com.adobe.marketing.mobile.messaging;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.MessagingPushPayload;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.io.encoding.Base64;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes4.dex */
public class MessagingService extends FirebaseMessagingService {
    private static final String SELF_TAG = "MessagingService";
    private static final String XDM_KEY = "_xdm";
    private static final byte[] $$c = {118, -33, -96, 7};
    private static final int $$f = 70;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {99, -27, 72, -83, 8, -63, 70, -11, -2, 4, 19, -9, Ascii.SI, -15, Ascii.NAK, -72, Base64.padSymbol, 7, 8, -13, Ascii.SI, -2, -11, Ascii.CR, -60, 71, 4, ByteSourceJsonBootstrapper.UTF8_BOM_1, 19, -14, 17, -7, -5, 5, Ascii.SI, 3, -67, Ascii.SYN, 44, 5, -10, 10, 0, 7, -5, -31, 37, Ascii.VT, 3, 3, -31, 36, ByteSourceJsonBootstrapper.UTF8_BOM_1, 19, -14, 17, -7, -5, 5, Ascii.SI, 44, -44, 43, -11, 3, Ascii.FF, -5, 1, -21, Ascii.SUB, 16, 2, -16, 8, 0, -32, 46, 0, 5, -13, Ascii.SI, -3, 8, 1};
    private static final int $$e = 82;
    private static final byte[] $$a = {124, 80, -92, 124, -43, 45, -42, Ascii.FF, -2, -11, 6, 0, Ascii.SYN, -25, -15, -1, 17, -7, 1, 33, -45, 1, -4, Ascii.SO, -14, 4, -7, 0, -45, 2, -4, -4, Ascii.FS, -32, 10, -4, -8, -39, -10, 0, -1, Ascii.SO, -14, 44, -46, -1, 2, -4, -43, 45, -42, Ascii.FF, -2, -11, 6, 0, Ascii.SYN, -25, -15, -1, 17, -7, 1, -45, 2, -4, -4, Ascii.FS, -32, 10, -4, -8, 47, -45, 1, -4, Ascii.SO, -14, 4, -7, 0};
    private static final int $$b = 30;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static long ColorUtilsCompanion = -4168665155893893756L;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(byte r6, short r7, int r8) {
        /*
            byte[] r0 = com.adobe.marketing.mobile.messaging.MessagingService.$$c
            int r8 = r8 * 4
            int r8 = r8 + 109
            int r6 = r6 + 4
            int r7 = r7 * 3
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r6
            r3 = r7
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingService.$$g(byte, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.adobe.marketing.mobile.messaging.MessagingService.$$a
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r7 = 25 - r7
            int r6 = r6 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r4 = r8
            r3 = r2
            r8 = r6
            goto L28
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L28:
            int r4 = -r4
            int r6 = r6 + r4
            int r6 = r6 + (-1)
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingService.a(byte, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(int r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 32
            int r0 = 57 - r5
            int r6 = r6 * 56
            int r6 = 60 - r6
            int r7 = r7 * 32
            int r7 = 105 - r7
            byte[] r1 = com.adobe.marketing.mobile.messaging.MessagingService.$$d
            byte[] r0 = new byte[r0]
            int r5 = 56 - r5
            r2 = 0
            if (r1 != 0) goto L18
            r4 = r5
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2a:
            int r6 = r6 + 1
            int r7 = r7 + r4
            int r7 = r7 + (-2)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingService.c(int, short, short, java.lang.Object[]):void");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            super.onNewToken(str);
            MobileCore.setPushIdentifier(str);
            int i3 = 11 / 0;
        } else {
            super.onNewToken(str);
            MobileCore.setPushIdentifier(str);
        }
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onMessageReceived(remoteMessage);
        handleRemoteMessage(this, remoteMessage);
        int i4 = IsEnabledMessage + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i3 = $10 + 125;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = toggleMessage.IsEnabledMessageCompanion;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                    if (objColorUtils == null) {
                        byte b = (byte) (-1);
                        byte b2 = (byte) (b + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (56295 - (KeyEvent.getMaxKeyCode() >> 16)), 1481 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), TextUtils.getCapsMode("", 0, 0) + 36, -1078681797, false, $$g(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i4] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() / (ColorUtilsCompanion - 6171705376137800136L);
                    Object[] objArr3 = {toggleMessage, toggleMessage};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) (-1);
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0') + 1), 751 - AndroidCharacter.getMirror('0'), 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 15601263, false, $$g(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils2).invoke(null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                int i5 = toggleMessage.IsEnabledMessageCompanion;
                Object[] objArr4 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) (-1);
                    byte b6 = (byte) (b5 + 1);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (56294 - TextUtils.lastIndexOf("", '0')), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1479, 36 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), -1078681797, false, $$g(b5, b6, b6), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objColorUtils3).invoke(null, objArr4)).longValue() ^ (ColorUtilsCompanion ^ (-6171705376137800136L));
                Object[] objArr5 = {toggleMessage, toggleMessage};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) (-1);
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0') + 1), 703 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 'S' - AndroidCharacter.getMirror('0'), 15601263, false, $$g(b7, b8, (byte) (b8 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            try {
                Object[] objArr6 = {toggleMessage, toggleMessage};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils5 == null) {
                    byte b9 = (byte) (-1);
                    byte b10 = (byte) (b9 + 1);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 703 - (ViewConfiguration.getJumpTapTimeout() >> 16), 'S' - AndroidCharacter.getMirror('0'), 15601263, false, $$g(b9, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
                int i6 = $11 + 97;
                $10 = i6 % 128;
                int i7 = i6 % 2;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        objArr[0] = new String(cArr2);
    }

    public static boolean handleRemoteMessage(Context context, RemoteMessage remoteMessage) throws Throwable {
        Object[] objArr;
        char c;
        Context applicationContext;
        Object[] objArr2;
        Object[] objArr3;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i4 = 0;
        if (objColorUtils == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int trimmedLength = 872 - TextUtils.getTrimmedLength("");
            int iIndexOf = 35 - TextUtils.indexOf("", "");
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr4 = new Object[1];
            a(b, b2, b2, objArr4);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cArgb, trimmedLength, iIndexOf, 573025130, false, (String) objArr4[0], null);
        }
        Object obj = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr5 = new Object[1];
        b(Color.alpha(0) + 20063, new char[]{29661, 15757, 61286, 39123, 19119, 62478, 42466, 22283, 299, 45720, 31780, 11770, 57265, 35100, 15098, 58440, 38433, 18352, 61822, 41694, 27827, 7708}, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        Object[] objArr6 = new Object[1];
        b(ExpandableListView.getPackedPositionChild(0L) + 56858, new char[]{29657, 44489, 53231, 59783, 2987, 9636, 18254, 24897, 33553, 48444, 57130, 63707, 6905, 13460, 22151}, objArr6);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
            int iIndexOf2 = 871 - TextUtils.indexOf((CharSequence) "", '0');
            int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
            Object[] objArr7 = new Object[1];
            a((byte) ($$b & 120), (byte) (-$$a[14]), r16[29], objArr7);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iIndexOf2, edgeSlop, -1719256914, false, (String) objArr7[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int gidForName = 871 - Process.getGidForName("");
                int i5 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                Object[] objArr8 = new Object[1];
                a(r11[19], (byte) ($$a[23] - 1), r11[18], objArr8);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), gidForName, i5, 1224434860, false, (String) objArr8[0], null);
            }
            Object[] objArr9 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr9[2])[0];
            int i7 = ((int[]) objArr9[3])[0];
            String[] strArr = (String[]) objArr9[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i8 = ((495795216 + (((-546890117) | iUptimeMillis) * (-381))) + (((~((~iUptimeMillis) | 340198912)) | (-618587525)) * 381)) - 1629269989;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            c = 3;
        } else {
            try {
                Object[] objArr10 = {-361459686};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1189, 33 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {0, 0, 458993319, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int keyRepeatDelay = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int i11 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    Object[] objArr12 = new Object[1];
                    a(r12[19], (byte) ($$a[23] - 1), r12[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, keyRepeatDelay, i11, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1089, 52 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                    int iGreen = 872 - Color.green(0);
                    int iRgb = Color.rgb(0, 0, 0) + 16777251;
                    Object[] objArr13 = new Object[1];
                    a(r12[19], (byte) ($$a[23] - 1), r12[18], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, iGreen, iRgb, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((ViewConfiguration.getWindowTouchSlop() >> 8) + 20063, new char[]{29661, 15757, 61286, 39123, 19119, 62478, 42466, 22283, 299, 45720, 31780, 11770, 57265, 35100, 15098, 58440, 38433, 18352, 61822, 41694, 27827, 7708}, objArr14);
                    Class<?> cls2 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 56857, new char[]{29657, 44489, 53231, 59783, 2987, 9636, 18254, 24897, 33553, 48444, 57130, 63707, 6905, 13460, 22151}, objArr15);
                    long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        int iGreen2 = 872 - Color.green(0);
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                        Object[] objArr16 = new Object[1];
                        a((byte) ($$b & 120), (byte) (-$$a[14]), r16[29], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, iGreen2, scrollBarSize, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char mode = (char) View.MeasureSpec.getMode(0);
                        int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
                        int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        byte b3 = $$a[11];
                        byte b4 = b3;
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(mode, pressedStateDuration, scrollDefaultDelay, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            while (i4 < strArr2.length) {
                arrayList.add(strArr2[i4]);
                i4++;
                int i12 = FlutterError + 123;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i14 = ((int[]) objArr[0])[0];
        int i15 = ((int[]) objArr[2])[0];
        int i16 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iMyTid = Process.myTid();
        int i17 = ~iMyTid;
        int i18 = i14 + 1551062262 + (((~((-69082652) | i17)) | (-1086507882)) * (-865)) + ((~(iMyTid | 69082651)) * 865) + (((~((-1086507882) | i17)) | (~(i17 | 69082651))) * 865);
        int i19 = (i18 << 13) ^ i18;
        int i20 = i19 ^ (i19 >>> 17);
        ((int[]) objArr18[0])[0] = i20 ^ (i20 << 5);
        Object objColorUtils9 = ICustomTabsService.ColorUtils(-679443867);
        if (objColorUtils9 == null) {
            char tapTimeout = (char) (54901 - (ViewConfiguration.getTapTimeout() >> 16));
            int doubleTapTimeout = 603 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int keyRepeatTimeout = 36 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            Object[] objArr19 = new Object[1];
            a(r1[43], (byte) ($$a[34] - 1), r1[11], objArr19);
            objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, doubleTapTimeout, keyRepeatTimeout, 741547937, false, (String) objArr19[0], null);
        }
        long j2 = ((Field) objColorUtils9).getLong(null);
        Object[] objArr20 = new Object[1];
        b(Color.red(0) + 20063, new char[]{29661, 15757, 61286, 39123, 19119, 62478, 42466, 22283, 299, 45720, 31780, 11770, 57265, 35100, 15098, 58440, 38433, 18352, 61822, 41694, 27827, 7708}, objArr20);
        Class<?> cls3 = Class.forName((String) objArr20[0]);
        Object[] objArr21 = new Object[1];
        b((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 56856, new char[]{29657, 44489, 53231, 59783, 2987, 9636, 18254, 24897, 33553, 48444, 57130, 63707, 6905, 13460, 22151}, objArr21);
        long jLongValue3 = ((Long) cls3.getDeclaredMethod((String) objArr21[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils10 = ICustomTabsService.ColorUtils(321074083);
        if (objColorUtils10 == null) {
            char deadChar2 = (char) (KeyEvent.getDeadChar(0, 0) + 54901);
            int doubleTapTimeout2 = 603 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int maximumDrawingCacheSize = 36 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            Object[] objArr22 = new Object[1];
            a((byte) ($$b & 120), (byte) (-$$a[14]), r14[29], objArr22);
            objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion(deadChar2, doubleTapTimeout2, maximumDrawingCacheSize, -393171353, false, (String) objArr22[0], null);
        }
        if (j2 == ((jLongValue3 - ((((Field) objColorUtils10).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils11 = ICustomTabsService.ColorUtils(1597055959);
            if (objColorUtils11 == null) {
                char cIndexOf2 = (char) (TextUtils.indexOf("", "", 0) + 54901);
                int i21 = 603 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int iResolveOpacity = 36 - Drawable.resolveOpacity(0, 0);
                byte[] bArr = $$a;
                Object[] objArr23 = new Object[1];
                a((byte) 59, bArr[10], bArr[29], objArr23);
                objColorUtils11 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, i21, iResolveOpacity, -1534935533, false, (String) objArr23[0], null);
            }
            Object[] objArr24 = (Object[]) ((Field) objColorUtils11).get(null);
            int i22 = ((int[]) objArr24[0])[0];
            int i23 = ((int[]) objArr24[2])[0];
            String[] strArr4 = (String[]) objArr24[3];
            int[] iArr = {i23};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i24 = ((1671492376 + (((~((-136596580) | iMaxMemory)) | (-878915838)) * (-948))) + ((~((~iMaxMemory) | (-2097250))) * (-948))) - 920078413;
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr2[1])[0] = i26 ^ (i26 << 5);
            objArr2 = new Object[]{new int[]{i22}, new int[1], iArr, strArr4};
        } else {
            if (context != null) {
                int i27 = FlutterError + 111;
                IsEnabledMessage = i27 % 128;
                if (i27 % 2 == 0) {
                    boolean z = context instanceof ContextWrapper;
                    obj.hashCode();
                    throw null;
                }
                applicationContext = ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == null) ? null : context.getApplicationContext();
            } else {
                applicationContext = context;
            }
            Object[] objArr25 = new Object[1];
            b(View.resolveSize(0, 0) + 55733, new char[]{29662, 43629, 49380, 65174, 5389, 13058, 27067, 32810, 48677, 54402, 62105, 10569, 18341, 32185, 37986, 45587, 59533, 1675, 15719, 23477, 29180, 43014, 50772, 64712, 6949, 12661, 28605, 34248, 48197, 55820, 61676, 12086, 17791, 25565, 39298, 45158, 61098, 1270, 8963, 22808, 30668, 44581, 50234, 58040, 6337, 14174, 27918, 35760, 41594, 55339, 63189, 11399, 19226, 25078, 40868, 46701, 60480, 2760, 8415, 24377, 30184, 37802, 51807, 57358}, objArr25);
            String str = (String) objArr25[0];
            Object[] objArr26 = new Object[1];
            b(TextUtils.indexOf((CharSequence) "", '0', 0) + 13902, new char[]{29573, 17857, 7957, 53602, 43755, 31754, 13890, 3998, 49586, 39738, 27790, 9879, 63557, 45619, 35771, 23898, 5973, 59544, 41653, 29746, 19848, 1929, 55617, 37681, 25783, 15886, 61448, 51604, 33716, 21811, 11914, 57564, 47653, 35895, 17893, 8030, 53594, 43775, 31978, 13925, 3974, 49628, 39725, 28003, 9905, 63492, 45651, 35838, 23983, 5943, 59522, 41693, 29737, 20092, 1972, 55558, 37714, 25772, 16126, 61542, 51593, 33748, 21884, 12075}, objArr26);
            String str2 = (String) objArr26[0];
            Object[] objArr27 = new Object[1];
            b(61211 - View.resolveSize(0, 0), new char[]{29577, 40129, 44473, 48861, 53217, 55305, 59690, 64051, 2908, 5243, 9354, 13811, 18074, 22481, 24817, 28944, 33384, 37650, 48191, 52361, 56723, 61167, 65502, 2278, 6400, 10874, 15158, 17500, 21887, 25989, 30382, 34763, 37099, 41379, 45643, 49973, 60480, 64830, 3549, 7829, 12258, 14476, 18870, 23126, 27438, 29797, 34131, 38523, 42645, 47011, 49353, 53694, 58104, 62227, 7224, 11585, 15927, 20103, 24469, 26855, 31116, 35558, 39686, 42024}, objArr27);
            try {
                Object[] objArr28 = {applicationContext, new String[]{str, str2, (String) objArr27[0]}, 0, 17, 2031235791};
                byte[] bArr2 = $$d;
                byte b5 = bArr2[42];
                Object[] objArr29 = new Object[1];
                c(b5, bArr2[67], b5, objArr29);
                Class<?> cls4 = Class.forName((String) objArr29[0]);
                byte b6 = bArr2[67];
                Object[] objArr30 = new Object[1];
                c(b6, bArr2[42], b6, objArr30);
                objArr2 = (Object[]) cls4.getMethod((String) objArr30[0], Context.class, String[].class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, objArr28);
                int i28 = ((int[]) objArr2[2])[0];
                int i29 = ((int[]) objArr2[0])[0];
                if (applicationContext != null) {
                    int i30 = IsEnabledMessage + 123;
                    FlutterError = i30 % 128;
                    int i31 = i30 % 2;
                    Object objColorUtils12 = ICustomTabsService.ColorUtils(1597055959);
                    if (objColorUtils12 == null) {
                        char c4 = (char) (54901 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                        int deadChar3 = KeyEvent.getDeadChar(0, 0) + 603;
                        int iArgb = 36 - Color.argb(0, 0, 0, 0);
                        byte[] bArr3 = $$a;
                        Object[] objArr31 = new Object[1];
                        a((byte) 59, bArr3[10], bArr3[29], objArr31);
                        objColorUtils12 = ICustomTabsService.IsEnabledMessageCompanion(c4, deadChar3, iArgb, -1534935533, false, (String) objArr31[0], null);
                    }
                    ((Field) objColorUtils12).set(null, objArr2);
                    try {
                        Object[] objArr32 = new Object[1];
                        b(20063 - View.combineMeasuredStates(0, 0), new char[]{29661, 15757, 61286, 39123, 19119, 62478, 42466, 22283, 299, 45720, 31780, 11770, 57265, 35100, 15098, 58440, 38433, 18352, 61822, 41694, 27827, 7708}, objArr32);
                        Class<?> cls5 = Class.forName((String) objArr32[0]);
                        Object[] objArr33 = new Object[1];
                        b(56857 - View.resolveSize(0, 0), new char[]{29657, 44489, 53231, 59783, 2987, 9636, 18254, 24897, 33553, 48444, 57130, 63707, 6905, 13460, 22151}, objArr33);
                        long jLongValue4 = ((Long) cls5.getDeclaredMethod((String) objArr33[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf3 = Long.valueOf(jLongValue4);
                        Object objColorUtils13 = ICustomTabsService.ColorUtils(321074083);
                        if (objColorUtils13 == null) {
                            char cIndexOf3 = (char) (54901 - TextUtils.indexOf("", ""));
                            int pressedStateDuration2 = 603 - (ViewConfiguration.getPressedStateDuration() >> 16);
                            int iAlpha = 36 - Color.alpha(0);
                            Object[] objArr34 = new Object[1];
                            a((byte) ($$b & 120), (byte) (-$$a[14]), r13[29], objArr34);
                            objColorUtils13 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf3, pressedStateDuration2, iAlpha, -393171353, false, (String) objArr34[0], null);
                        }
                        ((Field) objColorUtils13).set(null, lValueOf3);
                        Long lValueOf4 = Long.valueOf(jLongValue4 >> 11);
                        Object objColorUtils14 = ICustomTabsService.ColorUtils(-679443867);
                        if (objColorUtils14 == null) {
                            char scrollBarFadeDuration = (char) (54901 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                            int iMyPid = 603 - (Process.myPid() >> 22);
                            int iIndexOf3 = 36 - TextUtils.indexOf("", "", 0);
                            Object[] objArr35 = new Object[1];
                            a(r2[43], (byte) ($$a[34] - 1), r2[11], objArr35);
                            objColorUtils14 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iMyPid, iIndexOf3, 741547937, false, (String) objArr35[0], null);
                        }
                        ((Field) objColorUtils14).set(null, lValueOf4);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th2;
            }
        }
        int i32 = ((int[]) objArr2[2])[0];
        int i33 = ((int[]) objArr2[0])[0];
        if (i33 == i32) {
            int i34 = IsEnabledMessage + 115;
            FlutterError = i34 % 128;
            int i35 = i34 % 2;
            int i36 = ((int[]) objArr2[1])[0];
            int i37 = ((int[]) objArr2[0])[0];
            int i38 = ((int[]) objArr2[2])[0];
            String[] strArr5 = (String[]) objArr2[3];
            int[] iArr2 = {i38};
            int i39 = (int) Runtime.getRuntime().totalMemory();
            int i40 = ~i39;
            int i41 = i36 + 2077439168 + ((1006598079 | i40) * (-369)) + (((~((-162473890) | i40)) | 853038527) * (-369)) + (((~(i39 | 162473889)) | 844124190 | (~(i40 | (-153559553)))) * 369);
            int i42 = (i41 << 13) ^ i41;
            int i43 = i42 ^ (i42 >>> 17);
            ((int[]) objArr3[1])[0] = i43 ^ (i43 << 5);
            objArr3 = new Object[]{new int[]{i37}, new int[1], iArr2, strArr5};
            int i44 = IsEnabledMessage + 51;
            FlutterError = i44 % 128;
            int i45 = i44 % 2;
        } else {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr6 = (String[]) objArr2[3];
            if (strArr6 != null) {
                for (String str3 : strArr6) {
                    arrayList2.add(str3);
                }
            }
            Toast.makeText((Context) null, i33 / (((i33 - 1) * i33) % 2), 0).show();
            int i46 = ((int[]) objArr2[1])[0];
            int i47 = ((int[]) objArr2[0])[0];
            int i48 = ((int[]) objArr2[2])[0];
            String[] strArr7 = (String[]) objArr2[3];
            int i49 = ~((int) Runtime.getRuntime().maxMemory());
            int i50 = i46 + (((46202848 + (((~(778501340 | i49)) | 237011076) * (-828))) + ((i49 | 778501340) * (-828))) - 354015948);
            int i51 = (i50 << 13) ^ i50;
            int i52 = i51 ^ (i51 >>> 17);
            ((int[]) objArr3[1])[0] = i52 ^ (i52 << 5);
            objArr3 = new Object[]{new int[]{i47}, new int[1], new int[]{i48}, strArr7};
        }
        if (isAJONotification(remoteMessage)) {
            NotificationManagerCompat.FlutterError(context).FlutterError(remoteMessage.getMessageId().hashCode(), MessagingPushBuilder.build(new MessagingPushPayload(remoteMessage), context));
            MobileCore.dispatchEvent(new Event.Builder("Push Notification Displayed", EventType.MESSAGING, EventSource.RESPONSE_CONTENT).setEventData(new HashMap(remoteMessage.getData())).build());
            return true;
        }
        int i53 = ((int[]) objArr3[1])[0];
        int i54 = i53 * i53;
        int i55 = -(523795778 * i53);
        int i56 = (i54 ^ i55) + ((i54 & i55) << 1);
        int i57 = -(i53 * 616170112);
        int i58 = (i56 ^ i57) + ((i57 & i56) << 1);
        int i59 = (i58 ^ 1436713921) + ((1436713921 & i58) << 1);
        int i60 = i59 >> 19;
        int i61 = i60 | (-16383);
        int i62 = ((i61 << 1) - (i60 ^ (-16383))) / 8192;
        int i63 = (i62 ^ 1) + ((i62 & 1) << 1);
        int i64 = -(((((i60 & (-16383)) + i61) / 8192) + 1) ^ ((i59 ^ i63) + ((i59 & i63) << 1)));
        int i65 = ((i64 | 6) << 1) - (i64 ^ 6);
        int i66 = i65 >> 27;
        int i67 = ((((i66 | (-63)) << 1) - (i66 ^ (-63))) / 32) + 1;
        String strSubstring = "28|Messaging".substring(3996 / (((-((i67 ^ 1) + ((i67 & 1) << 1))) & i65) * 222));
        int i68 = ((int[]) objArr18[0])[0];
        int i69 = i68 * i68;
        int i70 = -(775462823 * i68);
        int i71 = ((((i69 | i70) << 1) - (i69 ^ i70)) - (~(-(i68 * (-146143777))))) - 1;
        int i72 = ((i71 | 1355251849) << 1) - (1355251849 ^ i71);
        int i73 = ((i72 >> 24) + AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) / 256;
        int i74 = ((i73 | 1) << 1) - (i73 ^ 1);
        int i75 = ((i72 | i74) << 1) - (i74 ^ i72);
        int i76 = i72 >> 28;
        int i77 = ((i76 ^ (-31)) + ((i76 & (-31)) << 1)) / 16;
        int i78 = (-(i75 ^ ((i77 & 1) + (i77 | 1)))) + 8;
        int i79 = i78 >> 15;
        int i80 = (((((-262143) | i79) << 1) - (i79 ^ (-262143))) / 131072) + 1;
        Log.debug(strSubstring, "29;23;31;21;22;MessagingService".substring(181440 / ((i78 & (-(((i80 | 1) << 1) - (i80 ^ 1)))) * 1512)), "The received push message is not generated from Adobe Journey Optimizer. Messaging extension is ignoring to display the push notification.", new Object[0]);
        return false;
    }

    private static boolean isAJONotification(RemoteMessage remoteMessage) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            if (remoteMessage.getData().containsKey(XDM_KEY) || remoteMessage.getData().containsKey(MessagingConstants.Push.PayloadKeys.TITLE)) {
                return true;
            }
            int i3 = IsEnabledMessage + 107;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        remoteMessage.getData().containsKey(XDM_KEY);
        throw null;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 873;
            int i4 = 36 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iLastIndexOf, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_text_field).substring(1, 9).codePointAt(3) + 19954, new char[]{29661, 15757, 61286, 39123, 19119, 62478, 42466, 22283, 299, 45720, 31780, 11770, 57265, 35100, 15098, 58440, 38433, 18352, 61822, 41694, 27827, 7708}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_button_ok).substring(0, 2).codePointAt(1) + 56782, new char[]{29657, 44489, 53231, 59783, 2987, 9636, 18254, 24897, 33553, 48444, 57130, 63707, 6905, 13460, 22151}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int i5 = 872 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 36;
            Object[] objArr5 = new Object[1];
            a((byte) ($$b & 120), (byte) (-$$a[14]), r16[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), i5, bitsPerPixel, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i6 = FlutterError + 51;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                int i8 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 871;
                int iAxisFromString = 34 - MotionEvent.axisFromString("");
                Object[] objArr6 = new Object[1];
                a(r6[19], (byte) ($$a[23] - 1), r6[18], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i8, iAxisFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr7[2])[0];
            int i10 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i11 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().densityDpi;
            int i12 = ~i11;
            int i13 = ~(416399308 | i12);
            int i14 = (-944799260) + ((604897328 | i13) * (-712)) + (((~(i11 | 1021296636)) | (~(i12 | (-604897329)))) * (-712)) + (((-739191225) | i13) * 712) + 295597294;
            int i15 = (i14 << 13) ^ i14;
            int i16 = i15 ^ (i15 >>> 17);
            ((int[]) objArr[0])[0] = i16 ^ (i16 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((ViewConfiguration.getLongPressTimeout() >> 16) + 52489, new char[]{29654, 48852, 59864, 5318, 18358, 29437, 48619, 59629, 7059, 18115, 29109, 48294, 61347, 6845, 17831, 28758}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 65384, new char[]{29653, 35923, 36047, 36211, 36324, 36450, 36490, 36616, 36780, 34878, 34977, 35117, 35195, 35292, 35394, 35580}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1741130590};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1187, 33 - (ViewConfiguration.getEdgeSlop() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 295597294, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cBlue = (char) Color.blue(0);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                    int i17 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    Object[] objArr12 = new Object[1];
                    a(r12[19], (byte) ($$a[23] - 1), r12[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iIndexOf, i17, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.argb(0, 0, 0, 0), TextUtils.indexOf("", "", 0, 0) + 1090, 51 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                    int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                    int i18 = 36 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    Object[] objArr14 = new Object[1];
                    a(r10[19], (byte) ($$a[23] - 1), r10[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, deadChar, i18, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 20045, new char[]{29661, 15757, 61286, 39123, 19119, 62478, 42466, 22283, 299, 45720, 31780, 11770, 57265, 35100, 15098, 58440, 38433, 18352, 61822, 41694, 27827, 7708}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 56857, new char[]{29657, 44489, 53231, 59783, 2987, 9636, 18254, 24897, 33553, 48444, 57130, 63707, 6905, 13460, 22151}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        int iIndexOf2 = 872 - TextUtils.indexOf("", "");
                        int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                        Object[] objArr17 = new Object[1];
                        a((byte) ($$b & 120), (byte) (-$$a[14]), r12[29], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, iIndexOf2, fadingEdgeLength, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
                        int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', 0, 0) + 873;
                        int iIndexOf3 = 35 - TextUtils.indexOf("", "", 0, 0);
                        byte b3 = $$a[11];
                        byte b4 = b3;
                        Object[] objArr18 = new Object[1];
                        a(b3, b4, b4, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf2, iIndexOf3, 573025130, false, (String) objArr18[0], null);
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
        int i19 = ((int[]) objArr[3])[0];
        int i20 = ((int[]) objArr[2])[0];
        if (i20 == i19) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i21 = ((int[]) objArr[0])[0];
            int i22 = ((int[]) objArr[2])[0];
            int i23 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i24 = ~Process.myTid();
            int i25 = ~(194606343 | i24);
            int i26 = i21 + 5955664 + ((i25 | 960984189) * 764) + (((~(i24 | 960984189)) | 43516162) * (-1528)) + ((853410170 | i25) * 764);
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr19[0])[0] = i28 ^ (i28 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i29 = 0;
            while (i29 < strArr3.length) {
                int i30 = IsEnabledMessage + 67;
                FlutterError = i30 % 128;
                int i31 = i30 % 2;
                arrayList.add(strArr3[i29]);
                i29++;
                int i32 = IsEnabledMessage + 121;
                FlutterError = i32 % 128;
                int i33 = i32 % 2;
            }
        }
        Toast.makeText((Context) null, i20 / (((i20 - 1) * i20) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i34 = ((int[]) objArr[0])[0];
        int i35 = ((int[]) objArr[2])[0];
        int i36 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i37 = ~iIdentityHashCode;
        int i38 = i34 + (-772642228) + (((~((-988733048) | i37)) | (~((-166857486) | iIdentityHashCode))) * (-370)) + (((~(iIdentityHashCode | (-988733048))) | (~(i37 | (-166857486))) | (-1006559104)) * (-370)) + 1235286272;
        int i39 = (i38 << 13) ^ i38;
        int i40 = i39 ^ (i39 >>> 17);
        ((int[]) objArr20[0])[0] = i40 ^ (i40 << 5);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public void onCreate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
