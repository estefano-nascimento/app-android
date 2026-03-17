package io.flutter.plugins.firebase.messaging;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Build;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.dynatrace.android.agent.Global;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RemoteMessage;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.messaging.FlutterFirebasePermissionManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterFirebaseMessagingPlugin extends BroadcastReceiver implements FlutterFirebasePlugin, MethodChannel.MethodCallHandler, PluginRegistry.NewIntentListener, FlutterPlugin, ActivityAware {
    private static short[] ColorUtilsCompanion;
    private MethodChannel channel;
    private final HashMap<String, Boolean> consumedInitialMessages = new HashMap<>();
    private RemoteMessage initialMessage;
    private Map<String, Object> initialMessageNotification;
    private Activity mainActivity;
    FlutterFirebasePermissionManager permissionManager;
    private static final byte[] $$c = {110, -60, -37, -73};
    private static final int $$d = 114;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {111, -96, -2, 115, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 40;
    private static int ToggleMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int IsEnabledMessageCompanion = 1493794846;
    private static int IsEnabledMessage = 486320584;
    private static int ColorUtils = -1078492743;
    private static byte[] FlutterError = {Ascii.RS, -80, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -111, 110, -80, 73, -71, 66, -98, -99, 3, PSSSigner.TRAILER_IMPLICIT, -7, 114, 67, 66, 69, -74, 78, -75, 39, SignedBytes.MAX_POWER_OF_TWO, PSSSigner.TRAILER_IMPLICIT, 77, -80, -77, 68, -85, 86, 71, 74, ByteSourceJsonBootstrapper.UTF8_BOM_2, -73, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, Ascii.CAN, -80, 73, -71, 66, -98, -99, 127, 65, -75, 77, -122, 117, 83, -83, 79, Ascii.CAN, -71, 77, -108, 99, 77, -86, -95, 119, -67, -77, 77, -66, -79, -71, 67};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, byte r8) {
        /*
            int r6 = r6 + 114
            byte[] r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.$$c
            int r7 = r7 * 3
            int r1 = r7 + 1
            int r8 = r8 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L27
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r8 = r8 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L27:
            int r8 = -r8
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.$$e(int, int, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 36 - r7
            byte[] r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.$$a
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r1 = 25 - r6
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r6
            r8 = r7
            r4 = r2
            goto L30
        L17:
            r3 = r2
        L18:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L30:
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.a(short, short, byte, java.lang.Object[]):void");
    }

    private void initInstance(BinaryMessenger binaryMessenger) {
        int i = 2 % 2;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.flutter.io/firebase_messaging");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.permissionManager = new FlutterFirebasePermissionManager();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("io.flutter.plugins.firebase.messaging.TOKEN");
        intentFilter.addAction("io.flutter.plugins.firebase.messaging.NOTIFICATION");
        LocalBroadcastManager.ColorUtilsCompanion(ContextHolder.getApplicationContext()).ColorUtils(this, intentFilter);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_messaging", this);
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        initInstance(flutterPluginBinding.getBinaryMessenger());
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LocalBroadcastManager localBroadcastManagerColorUtilsCompanion = LocalBroadcastManager.ColorUtilsCompanion(flutterPluginBinding.getApplicationContext());
        if (i3 != 0) {
            localBroadcastManagerColorUtilsCompanion.FlutterError(this);
            int i4 = 90 / 0;
        } else {
            localBroadcastManagerColorUtilsCompanion.FlutterError(this);
        }
        int i5 = ToggleMessageCompanion + 63;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        activityPluginBinding.addOnNewIntentListener(this);
        activityPluginBinding.addRequestPermissionsResultListener(this.permissionManager);
        Activity activity = activityPluginBinding.getActivity();
        this.mainActivity = activity;
        if (activity.getIntent() != null) {
            int i4 = ToggleMessage + 83;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 12 / 0;
                if (this.mainActivity.getIntent().getExtras() == null) {
                    return;
                }
            } else if (this.mainActivity.getIntent().getExtras() == null) {
                return;
            }
            if ((this.mainActivity.getIntent().getFlags() & 1048576) != 1048576) {
                onNewIntent(this.mainActivity.getIntent());
                int i6 = ToggleMessage + 93;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            activityPluginBinding.addOnNewIntentListener(this);
            this.mainActivity = activityPluginBinding.getActivity();
        } else {
            activityPluginBinding.addOnNewIntentListener(this);
            this.mainActivity = activityPluginBinding.getActivity();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        boolean z;
        int i4;
        int i5;
        int i6 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(IsEnabledMessage)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            if (objColorUtils == null) {
                char cMyTid = (char) ((Process.myTid() >> 22) + 35024);
                int offsetAfter = 944 - TextUtils.getOffsetAfter("", 0);
                int threadPriority = 37 - ((Process.getThreadPriority(0) + 20) >> 6);
                byte b2 = (byte) ($$d & 15);
                byte b3 = (byte) (b2 - 2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, offsetAfter, threadPriority, 132430113, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                int i7 = $10 + 67;
                $11 = i7 % 128;
                int i8 = i7 % 2;
                z = true;
            } else {
                z = false;
            }
            if (!(!z)) {
                byte[] bArr = FlutterError;
                if (bArr != null) {
                    int i9 = $10 + 115;
                    $11 = i9 % 128;
                    int i10 = i9 % 2;
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        try {
                            Object[] objArr3 = {Integer.valueOf(bArr[i11])};
                            Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                            if (objColorUtils2 == null) {
                                byte b4 = (byte) 1;
                                byte b5 = (byte) (b4 - 1);
                                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getCapsMode("", 0, 0), 3295 - Process.getGidForName(""), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 34, -1888589478, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{Integer.TYPE});
                            }
                            bArr2[i11] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    int i12 = $11 + 97;
                    $10 = i12 % 128;
                    if (i12 % 2 != 0) {
                        byte[] bArr3 = FlutterError;
                        Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(IsEnabledMessageCompanion)};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                        if (objColorUtils3 == null) {
                            char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 35024);
                            int scrollBarFadeDuration = 944 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int deadChar = 37 - KeyEvent.getDeadChar(0, 0);
                            byte b6 = (byte) ($$d & 15);
                            byte b7 = (byte) (b6 - 2);
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, scrollBarFadeDuration, deadChar, 132430113, false, $$e(b6, b7, (byte) (b7 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        i5 = ((byte) (((long) bArr3[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) & (-5252869659652478536L))) << ((int) (((long) IsEnabledMessage) ^ (-5252869659652478536L)));
                    } else {
                        byte[] bArr4 = FlutterError;
                        Object[] objArr5 = {Integer.valueOf(i3), Integer.valueOf(IsEnabledMessageCompanion)};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-61397787);
                        if (objColorUtils4 == null) {
                            char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35024);
                            int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 944;
                            int iRgb = Color.rgb(0, 0, 0) + 16777253;
                            byte b8 = (byte) ($$d & 15);
                            byte b9 = (byte) (b8 - 2);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, maximumFlingVelocity2, iRgb, 132430113, false, $$e(b8, b9, (byte) (b9 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        i5 = ((byte) (((long) bArr4[((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) IsEnabledMessage) ^ (-5252869659652478536L)));
                    }
                    iIntValue = (byte) i5;
                } else {
                    iIntValue = (short) (((short) (((long) ColorUtilsCompanion[i3 + ((int) (((long) IsEnabledMessageCompanion) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) IsEnabledMessage) ^ (-5252869659652478536L))));
                }
            }
            if (iIntValue > 0) {
                int i13 = $10;
                int i14 = i13 + 13;
                $11 = i14 % 128;
                int i15 = i14 % 2;
                int i16 = ((i3 + iIntValue) - 2) + ((int) (((long) IsEnabledMessageCompanion) ^ (-5252869659652478536L)));
                if (z) {
                    i4 = 1;
                } else {
                    int i17 = i13 + 17;
                    $11 = i17 % 128;
                    int i18 = i17 % 2;
                    i4 = 0;
                }
                wakelockPlusApiCodec.IsEnabledMessage = i16 + i4;
                Object[] objArr6 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(ColorUtils), sb};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils5 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getFadingEdgeLength() >> 16), TextUtils.getOffsetAfter("", 0) + 907, View.MeasureSpec.makeMeasureSpec(0, 0) + 37, -160806016, false, $$e(b10, b11, (byte) (b11 - 1)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils5).invoke(null, objArr6)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr5 = FlutterError;
                if (bArr5 != null) {
                    int i19 = $10 + 107;
                    $11 = i19 % 128;
                    int i20 = i19 % 2;
                    int length2 = bArr5.length;
                    byte[] bArr6 = new byte[length2];
                    for (int i21 = 0; i21 < length2; i21++) {
                        bArr6[i21] = (byte) (((long) bArr5[i21]) ^ (-5252869659652478536L));
                    }
                    int i22 = $10 + 47;
                    $11 = i22 % 128;
                    int i23 = i22 % 2;
                    bArr5 = bArr6;
                }
                boolean z2 = bArr5 != null;
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (z2) {
                        byte[] bArr7 = FlutterError;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr7[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    } else {
                        short[] sArr = ColorUtilsCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    }
                    sb.append(wakelockPlusApiCodec.FlutterError);
                    wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                    wakelockPlusApiCodec.ColorUtils++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
            int i2 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 871;
            int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr3 = new Object[1];
            a(b, (byte) (-bArr[34]), b, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i2, iIndexOf, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((short) (ViewConfiguration.getTouchSlop() >> 8), Color.green(0) + 1555355744, (byte) TextUtils.indexOf("", "", 0), (-113) - View.MeasureSpec.makeMeasureSpec(0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1173694886, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((short) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), (KeyEvent.getMaxKeyCode() >> 16) + 1555355748, (byte) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT, (-1173694864) - TextUtils.getCapsMode("", 0, 0), objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0);
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 873;
            int iArgb = Color.argb(0, 0, 0, 0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr6 = new Object[1];
            a((byte) (-bArr2[23]), bArr2[22], (byte) (-bArr2[2]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, packedPositionChild, iArgb, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = ToggleMessage + 59;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                int iArgb2 = 35 - Color.argb(0, 0, 0, 0);
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr3[24], bArr3[15], bArr3[8], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, maximumFlingVelocity, iArgb2, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = (((392860942 + (((~((-986989992) | i7)) | (-168600542)) * (-865))) + ((~(iIdentityHashCode | 986989991)) * 865)) + (((~((-168600542) | i7)) | (~(i7 | 986989991))) * 865)) - 366756386;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            b((short) Color.blue(0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1555355753, (byte) ((-1) - MotionEvent.axisFromString("")), (-113) - KeyEvent.normalizeMetaState(0), (ViewConfiguration.getJumpTapTimeout() >> 16) - 1173694849, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b((short) TextUtils.indexOf("", ""), 1555355751 - TextUtils.lastIndexOf("", '0'), (byte) ((-1) - MotionEvent.axisFromString("")), (-113) - View.getDefaultSize(0, 0), TextUtils.getCapsMode("", 0, 0) - 1173694833, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {985484427};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), 1188 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 33 - Color.alpha(0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -366756386, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int scrollDefaultDelay2 = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[24], bArr4[15], bArr4[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, scrollDefaultDelay2, offsetAfter, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 1090 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 51 - TextUtils.indexOf((CharSequence) "", '0')), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                    int i11 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[24], bArr5[15], bArr5[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i11, iIndexOf2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b((short) TextUtils.indexOf("", "", 0, 0), 55440 - AndroidCharacter.getMirror('0'), (byte) View.combineMeasuredStates(0, 0), TextUtils.lastIndexOf("", '0') + PaymentManager.ERROR_TRANSACTION_CLOSED, (-1173694886) - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((short) View.resolveSizeAndState(0, 0, 0), (Process.myPid() >> 22) + 1555355748, (byte) View.resolveSize(0, 0), (-113) - (ViewConfiguration.getScrollDefaultDelay() >> 16), (-1173694864) - TextUtils.getOffsetAfter("", 0), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int i12 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
                        int iAlpha = Color.alpha(0) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr6[23]), bArr6[22], (byte) (-bArr6[2]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, i12, iAlpha, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        int iResolveSize = View.resolveSize(0, 0) + 872;
                        int iRgb = Color.rgb(0, 0, 0) + 16777251;
                        byte[] bArr7 = $$a;
                        byte b2 = bArr7[15];
                        Object[] objArr18 = new Object[1];
                        a(b2, (byte) (-bArr7[34]), b2, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel2, iResolveSize, iRgb, 573025130, false, (String) objArr18[0], null);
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
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i18 = (-101436456) + ((iIdentityHashCode2 | 694074015) * (-50));
            int i19 = ~((-151136902) | iIdentityHashCode2);
            int i20 = ~iIdentityHashCode2;
            int i21 = i15 + i18 + ((i19 | (~((-310379617) | i20))) * 50) + (((~(i20 | 694074015)) | (~((-461516518) | i20)) | 310379616) * 50);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr2[0])[0] = i23 ^ (i23 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i24 = ToggleMessage + 53;
                ToggleMessageCompanion = i24 % 128;
                int i25 = i24 % 2;
                int i26 = 0;
                while (i26 < strArr3.length) {
                    arrayList.add(strArr3[i26]);
                    i26++;
                    int i27 = ToggleMessage + 59;
                    ToggleMessageCompanion = i27 % 128;
                    if (i27 % 2 != 0) {
                        int i28 = 4 / 3;
                    }
                }
            }
            Toast.makeText((Context) null, i14 / (((i14 - 1) * i14) % 2), 0).show();
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i29 = ((int[]) objArr[0])[0];
            int i30 = ((int[]) objArr[2])[0];
            int i31 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i32 = i29 + 289909476 + (((~((-808727580) | elapsedCpuTime)) | 270808073) * 336) + (((~(elapsedCpuTime | 346862953)) | (-884782460)) * (-168)) + (((~((~elapsedCpuTime) | 346862953)) | (-808727580)) * 168);
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr2[0])[0] = i34 ^ (i34 << 5);
        }
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if (action.equals("io.flutter.plugins.firebase.messaging.TOKEN")) {
            this.channel.invokeMethod("Messaging#onTokenRefresh", intent.getStringExtra("token"));
            return;
        }
        if (!action.equals("io.flutter.plugins.firebase.messaging.NOTIFICATION")) {
            return;
        }
        int i35 = ToggleMessage + 93;
        ToggleMessageCompanion = i35 % 128;
        int i36 = i35 % 2;
        RemoteMessage remoteMessage = (RemoteMessage) intent.getParcelableExtra("notification");
        if (remoteMessage == null) {
            return;
        }
        Map<String, Object> mapRemoteMessageToMap = FlutterFirebaseMessagingUtils.remoteMessageToMap(remoteMessage);
        MethodChannel methodChannel = this.channel;
        int i37 = ((int[]) objArr2[0])[0];
        int i38 = i37 * i37;
        int i39 = -(631892289 * i37);
        int i40 = ((i38 | i39) << 1) - (i38 ^ i39);
        int i41 = -(i37 * 799512173);
        int i42 = ((i40 | i41) << 1) - (i41 ^ i40);
        int i43 = ((i42 | (-437090671)) << 1) - ((-437090671) ^ i42);
        int i44 = i43 >> 17;
        int i45 = (((-65535) ^ i44) + ((i44 & (-65535)) << 1)) / 32768;
        int i46 = ((i45 | 1) << 1) - (i45 ^ 1);
        int i47 = (i43 ^ i46) + ((i46 & i43) << 1);
        int i48 = i43 >> 23;
        int i49 = (((i48 | (-1023)) << 1) - (i48 ^ (-1023))) / 512;
        int i50 = -((((i49 | 1) << 1) - (i49 ^ 1)) ^ i47);
        int i51 = ((i50 | 8) << 1) - (i50 ^ 8);
        int i52 = i51 >> 24;
        int i53 = ((((i52 | AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) << 1) - (i52 ^ AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT)) / 256) + 1;
        methodChannel.invokeMethod("26|8|22|Messaging#onMessage".substring(107840 / (((-(((i53 | 1) << 1) - (i53 ^ 1))) & i51) * 1685)), mapRemoteMessageToMap);
    }

    static /* synthetic */ void lambda$deleteToken$0(TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            Tasks.await(FirebaseMessaging.getInstance().deleteToken());
            taskCompletionSource.setResult(null);
            int i4 = ToggleMessageCompanion + 33;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 86 / 0;
            }
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Void> deleteToken() {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseMessagingPlugin.lambda$deleteToken$0(taskCompletionSource);
            }
        });
        Task<Void> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return task;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: lambda$getToken$1$io-flutter-plugins-firebase-messaging-FlutterFirebaseMessagingPlugin, reason: not valid java name */
    /* synthetic */ void m1387xcbb8b295(TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        try {
            taskCompletionSource.setResult(new HashMap<String, Object>((String) Tasks.await(FirebaseMessaging.getInstance().getToken())) { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.1
                final /* synthetic */ String val$token;

                {
                    this.val$token = str;
                    put("token", str);
                }
            });
            int i2 = ToggleMessage + 85;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 0 / 0;
            }
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Map<String, Object>> getToken() {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1387xcbb8b295(taskCompletionSource);
            }
        });
        Task<Map<String, Object>> task = taskCompletionSource.getTask();
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return task;
    }

    static /* synthetic */ void lambda$subscribeToTopic$2(Map map, TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            Tasks.await(FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).subscribeToTopic((String) Objects.requireNonNull(map.get("topic"))));
            taskCompletionSource.setResult(null);
            int i4 = ToggleMessageCompanion + 85;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Void> subscribeToTopic(final Map<String, Object> map) {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseMessagingPlugin.lambda$subscribeToTopic$2(map, taskCompletionSource);
            }
        });
        Task<Void> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return task;
    }

    static /* synthetic */ void lambda$unsubscribeFromTopic$3(Map map, TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ToggleMessage = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Tasks.await(FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).unsubscribeFromTopic((String) Objects.requireNonNull(map.get("topic"))));
                taskCompletionSource.setResult(null);
                int i3 = ToggleMessage + 37;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            Tasks.await(FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).unsubscribeFromTopic((String) Objects.requireNonNull(map.get("topic"))));
            taskCompletionSource.setResult(null);
            throw null;
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Void> unsubscribeFromTopic(final Map<String, Object> map) {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseMessagingPlugin.lambda$unsubscribeFromTopic$3(map, taskCompletionSource);
            }
        });
        Task<Void> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return task;
    }

    static /* synthetic */ void lambda$sendMessage$4(Map map, TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).send(FlutterFirebaseMessagingUtils.getRemoteMessageForArguments(map));
                taskCompletionSource.setResult(null);
            } else {
                FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).send(FlutterFirebaseMessagingUtils.getRemoteMessageForArguments(map));
                taskCompletionSource.setResult(null);
                throw null;
            }
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Void> sendMessage(final Map<String, Object> map) {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseMessagingPlugin.lambda$sendMessage$4(map, taskCompletionSource);
            }
        });
        Task<Void> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return task;
        }
        throw null;
    }

    /* JADX INFO: renamed from: lambda$setAutoInitEnabled$5$io-flutter-plugins-firebase-messaging-FlutterFirebaseMessagingPlugin, reason: not valid java name */
    /* synthetic */ void m1390xa2593cd4(Map map, TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        try {
            FirebaseMessaging firebaseMessagingForArguments = FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map);
            firebaseMessagingForArguments.setAutoInitEnabled(((Boolean) Objects.requireNonNull(map.get("enabled"))).booleanValue());
            taskCompletionSource.setResult(new HashMap<String, Object>(firebaseMessagingForArguments) { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.2
                final /* synthetic */ FirebaseMessaging val$firebaseMessaging;

                {
                    this.val$firebaseMessaging = firebaseMessagingForArguments;
                    put("isAutoInitEnabled", Boolean.valueOf(firebaseMessagingForArguments.isAutoInitEnabled()));
                }
            });
            int i2 = ToggleMessage + 109;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 29 / 0;
            }
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Map<String, Object>> setAutoInitEnabled(final Map<String, Object> map) {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1390xa2593cd4(map, taskCompletionSource);
            }
        });
        Task<Map<String, Object>> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return task;
        }
        throw null;
    }

    static /* synthetic */ void lambda$setDeliveryMetricsExportToBigQuery$6(Map map, TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).setDeliveryMetricsExportToBigQuery(((Boolean) Objects.requireNonNull(map.get("enabled"))).booleanValue());
                taskCompletionSource.setResult(null);
                int i3 = 76 / 0;
            } else {
                FlutterFirebaseMessagingUtils.getFirebaseMessagingForArguments(map).setDeliveryMetricsExportToBigQuery(((Boolean) Objects.requireNonNull(map.get("enabled"))).booleanValue());
                taskCompletionSource.setResult(null);
            }
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Void> setDeliveryMetricsExportToBigQuery(final Map<String, Object> map) {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseMessagingPlugin.lambda$setDeliveryMetricsExportToBigQuery$6(map, taskCompletionSource);
            }
        });
        Task<Void> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return task;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[PHI: r1
      0x008b: PHI (r1v14 com.google.firebase.messaging.RemoteMessage) = (r1v8 com.google.firebase.messaging.RemoteMessage), (r1v16 com.google.firebase.messaging.RemoteMessage) binds: [B:31:0x0078, B:33:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: lambda$getInitialMessage$7$io-flutter-plugins-firebase-messaging-FlutterFirebaseMessagingPlugin, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /* synthetic */ void m1385xf85e05d3(com.google.android.gms.tasks.TaskCompletionSource r8) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.m1385xf85e05d3(com.google.android.gms.tasks.TaskCompletionSource):void");
    }

    private Task<Map<String, Object>> getInitialMessage() {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1385xf85e05d3(taskCompletionSource);
            }
        });
        Task<Map<String, Object>> task = taskCompletionSource.getTask();
        int i2 = ToggleMessage + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return task;
    }

    static /* synthetic */ void lambda$requestPermissions$8(Map map, TaskCompletionSource taskCompletionSource, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 115;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            map.put("authorizationStatus", Integer.valueOf(i));
            taskCompletionSource.setResult(map);
        } else {
            map.put("authorizationStatus", Integer.valueOf(i));
            taskCompletionSource.setResult(map);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    static /* synthetic */ void lambda$requestPermissions$9(TaskCompletionSource taskCompletionSource, String str) {
        int i = 2 % 2;
        taskCompletionSource.setException(new Exception(str));
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: lambda$requestPermissions$10$io-flutter-plugins-firebase-messaging-FlutterFirebaseMessagingPlugin, reason: not valid java name */
    /* synthetic */ void m1389xff513c91(final TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        final HashMap map = new HashMap();
        try {
            if (!checkPermissions().booleanValue()) {
                this.permissionManager.requestPermissions(this.mainActivity, new FlutterFirebasePermissionManager.RequestPermissionsSuccessCallback() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda11
                    @Override // io.flutter.plugins.firebase.messaging.FlutterFirebasePermissionManager.RequestPermissionsSuccessCallback
                    public final void onSuccess(int i2) {
                        FlutterFirebaseMessagingPlugin.lambda$requestPermissions$8(map, taskCompletionSource, i2);
                    }
                }, new ErrorCallback() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda12
                    @Override // io.flutter.plugins.firebase.messaging.ErrorCallback
                    public final void onError(String str) {
                        FlutterFirebaseMessagingPlugin.lambda$requestPermissions$9(taskCompletionSource, str);
                    }
                });
                return;
            }
            map.put("authorizationStatus", 1);
            taskCompletionSource.setResult(map);
            int i2 = ToggleMessageCompanion + 55;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Map<String, Integer>> requestPermissions() {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1389xff513c91(taskCompletionSource);
            }
        });
        Task<Map<String, Integer>> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 89 / 0;
        }
        return task;
    }

    private Boolean checkPermissions() {
        boolean z;
        int i = 2 % 2;
        if (ContextHolder.getApplicationContext().checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            int i2 = ToggleMessageCompanion + 49;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            int i4 = ToggleMessageCompanion + 99;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: lambda$getPermissions$11$io-flutter-plugins-firebase-messaging-FlutterFirebaseMessagingPlugin, reason: not valid java name */
    /* synthetic */ void m1386xfd8ae389(TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        try {
            HashMap map = new HashMap();
            if (Build.VERSION.SDK_INT >= 33) {
                int i2 = ToggleMessageCompanion + 63;
                ToggleMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    map.put("authorizationStatus", Integer.valueOf(checkPermissions().booleanValue() ? 1 : 0));
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                map.put("authorizationStatus", Integer.valueOf(checkPermissions().booleanValue() ? 1 : 0));
            } else {
                map.put("authorizationStatus", Integer.valueOf(NotificationManagerCompat.FlutterError(this.mainActivity).ColorUtils() ? 1 : 0));
                int i3 = ToggleMessageCompanion + 57;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
            }
            taskCompletionSource.setResult(map);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private Task<Map<String, Integer>> getPermissions() {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1386xfd8ae389(taskCompletionSource);
            }
        });
        Task<Map<String, Integer>> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 38 / 0;
        }
        return task;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r6, final io.flutter.plugin.common.MethodChannel.Result r7) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    /* JADX INFO: renamed from: lambda$onMethodCall$12$io-flutter-plugins-firebase-messaging-FlutterFirebaseMessagingPlugin, reason: not valid java name */
    /* synthetic */ void m1388x49edba38(MethodChannel.Result result, Task task) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            if (task.isSuccessful()) {
                result.success(task.getResult());
                int i3 = ToggleMessage + 71;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                str.hashCode();
                throw null;
            }
            Exception exception = task.getException();
            result.error("firebase_messaging", exception != null ? exception.getMessage() : null, getExceptionDetails(exception));
            return;
        }
        task.isSuccessful();
        throw null;
    }

    private Map<String, Object> getExceptionDetails(Exception exc) {
        int i = 2 % 2;
        HashMap map = new HashMap();
        map.put("code", Global.UNKNOWN);
        if (exc != null) {
            int i2 = ToggleMessage + 97;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            map.put("message", exc.getMessage());
            int i4 = ToggleMessage + 5;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 4;
            }
        } else {
            map.put("message", "An unknown error has occurred.");
        }
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r7.getExtras() != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r2 = r7.getExtras().getString(com.google.firebase.messaging.Constants.MessagePayloadKeys.MSGID);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        if (r2 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r2 = r7.getExtras().getString(com.google.firebase.messaging.Constants.MessagePayloadKeys.MSGID_SERVER);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r2 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        r3 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.notifications.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (r3 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        r4 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.ToggleMessageCompanion + 5;
        io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.ToggleMessage = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if ((r4 % 2) != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingStore.getInstance().getFirebaseMessageMap(r2);
        r4 = 93 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingStore.getInstance().getFirebaseMessageMap(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        r3 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingUtils.getRemoteMessageForArguments(r0);
        r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingUtils.getRemoteMessageNotificationForArguments(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r3 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r6.initialMessage = r3;
        r6.initialMessageNotification = r0;
        io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.notifications.remove(r2);
        r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingUtils.remoteMessageToMap(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if (r3.getNotification() != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        r1 = r6.initialMessageNotification;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        r0.put("notification", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        r6.channel.invokeMethod("Messaging#onMessageOpenedApp", r0);
        r6.mainActivity.setIntent(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r7.getExtras() != null) goto L11;
     */
    @Override // io.flutter.plugin.common.PluginRegistry.NewIntentListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onNewIntent(android.content.Intent r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r7 == 0) goto L9e
            int r2 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.ToggleMessageCompanion
            int r2 = r2 + 47
            int r3 = r2 % 128
            io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.ToggleMessage = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L1b
            android.os.Bundle r2 = r7.getExtras()
            r3 = 16
            int r3 = r3 / r1
            if (r2 == 0) goto L9e
            goto L21
        L1b:
            android.os.Bundle r2 = r7.getExtras()
            if (r2 == 0) goto L9e
        L21:
            android.os.Bundle r2 = r7.getExtras()
            java.lang.String r3 = "google.message_id"
            java.lang.String r2 = r2.getString(r3)
            if (r2 != 0) goto L37
            android.os.Bundle r2 = r7.getExtras()
            java.lang.String r3 = "message_id"
            java.lang.String r2 = r2.getString(r3)
        L37:
            if (r2 != 0) goto L3a
            return r1
        L3a:
            java.util.HashMap<java.lang.String, com.google.firebase.messaging.RemoteMessage> r3 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.notifications
            java.lang.Object r3 = r3.get(r2)
            com.google.firebase.messaging.RemoteMessage r3 = (com.google.firebase.messaging.RemoteMessage) r3
            if (r3 != 0) goto L70
            int r4 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.ToggleMessageCompanion
            int r4 = r4 + 5
            int r5 = r4 % 128
            io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.ToggleMessage = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L5d
            io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingStore r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingStore.getInstance()
            java.util.Map r0 = r0.getFirebaseMessageMap(r2)
            r4 = 93
            int r4 = r4 / r1
            if (r0 == 0) goto L70
            goto L67
        L5d:
            io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingStore r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingStore.getInstance()
            java.util.Map r0 = r0.getFirebaseMessageMap(r2)
            if (r0 == 0) goto L70
        L67:
            com.google.firebase.messaging.RemoteMessage r3 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingUtils.getRemoteMessageForArguments(r0)
            java.util.Map r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingUtils.getRemoteMessageNotificationForArguments(r0)
            goto L71
        L70:
            r0 = 0
        L71:
            if (r3 != 0) goto L74
            return r1
        L74:
            r6.initialMessage = r3
            r6.initialMessageNotification = r0
            java.util.HashMap<java.lang.String, com.google.firebase.messaging.RemoteMessage> r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.notifications
            r0.remove(r2)
            java.util.Map r0 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingUtils.remoteMessageToMap(r3)
            com.google.firebase.messaging.RemoteMessage$Notification r1 = r3.getNotification()
            if (r1 != 0) goto L90
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.initialMessageNotification
            if (r1 == 0) goto L90
            java.lang.String r2 = "notification"
            r0.put(r2, r1)
        L90:
            io.flutter.plugin.common.MethodChannel r1 = r6.channel
            java.lang.String r2 = "Messaging#onMessageOpenedApp"
            r1.invokeMethod(r2, r0)
            android.app.Activity r0 = r6.mainActivity
            r0.setIntent(r7)
            r7 = 1
            return r7
        L9e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin.onNewIntent(android.content.Intent):boolean");
    }

    static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$13(FirebaseApp firebaseApp, TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        try {
            HashMap map = new HashMap();
            if (firebaseApp.getName().equals(FirebaseApp.DEFAULT_APP_NAME)) {
                int i2 = ToggleMessageCompanion + 43;
                ToggleMessage = i2 % 128;
                int i3 = i2 % 2;
                map.put("AUTO_INIT_ENABLED", Boolean.valueOf(FirebaseMessaging.getInstance().isAutoInitEnabled()));
            }
            taskCompletionSource.setResult(map);
            int i4 = ToggleMessage + 95;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(final FirebaseApp firebaseApp) {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseMessagingPlugin.lambda$getPluginConstantsForFirebaseApp$13(firebaseApp, taskCompletionSource);
            }
        });
        Task<Map<String, Object>> task = taskCompletionSource.getTask();
        int i2 = ToggleMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return task;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static /* synthetic */ void lambda$didReinitializeFirebaseCore$14(TaskCompletionSource taskCompletionSource) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        taskCompletionSource.setResult(null);
        if (i3 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Void> didReinitializeFirebaseCore() {
        int i = 2 % 2;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseMessagingPlugin.lambda$didReinitializeFirebaseCore$14(taskCompletionSource);
            }
        });
        Task<Void> task = taskCompletionSource.getTask();
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return task;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.mainActivity = null;
        int i5 = i3 + 55;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.mainActivity = null;
        int i5 = i3 + 81;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }
}
