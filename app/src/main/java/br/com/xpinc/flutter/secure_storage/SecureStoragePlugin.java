package br.com.xpinc.flutter.secure_storage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import br.com.xpinc.flutter.secure_storage.SecureStoragePlugin;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0003'()B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0018\u0010\f\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\"R\u0018\u0010\b\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0018\u0010\u0013\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010&"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/SecureStoragePlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "<init>", "()V", "Lio/flutter/plugin/common/MethodCall;", "p0", "", "FlutterError", "(Lio/flutter/plugin/common/MethodCall;)Ljava/lang/String;", "", "Lbr/com/xpinc/flutter/secure_storage/OptionsEnum;", "ColorUtils", "(Lio/flutter/plugin/common/MethodCall;)Ljava/util/Map;", "ToggleMessage", "Lio/flutter/plugin/common/BinaryMessenger;", "Landroid/content/Context;", "p1", "", "IsEnabledMessage", "(Lio/flutter/plugin/common/BinaryMessenger;Landroid/content/Context;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodChannel$Result;", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtilsCompanion", "Landroid/content/Context;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/flutter/secure_storage/SecureStorage;", "Lbr/com/xpinc/flutter/secure_storage/SecureStorage;", "Landroid/os/HandlerThread;", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "Landroid/os/Handler;", "Companion", "MethodResultWrapper", "MethodRunner"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SecureStoragePlugin implements MethodChannel.MethodCallHandler, FlutterPlugin {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Handler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private HandlerThread FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Context IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SecureStorage ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i3);
        int i11 = ~i3;
        int i12 = i11 | i;
        int i13 = ~(i4 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i + i3 + i2 + ((-573665793) * i5) + ((-1595597844) * i6);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i) + 959184896 + (1033409659 * i3) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i2) + (1316749312 * i5) + (833617920 * i6) + (497221632 * i18);
        int i20 = ((i * 2143800573) - 1595758) + (i3 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i2 * 2143800411) + (i5 * 1405922725) + (i6 * (-1943733020)) + (i18 * 1827733504);
        if (i19 + (i20 * i20 * (-911933440)) == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        SecureStoragePlugin secureStoragePlugin = (SecureStoragePlugin) objArr[0];
        SecureStorage secureStorage = (SecureStorage) objArr[1];
        int i21 = 2 % 2;
        int i22 = WakelockPlusApi;
        int i23 = i22 + 13;
        ToggleMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        secureStoragePlugin.ColorUtils = secureStorage;
        int i25 = i22 + 57;
        ToggleMessageCompanion = i25 % 128;
        int i26 = i25 % 2;
        return null;
    }

    public static final /* synthetic */ Context ColorUtilsCompanion(SecureStoragePlugin secureStoragePlugin) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 23;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Context context = secureStoragePlugin.IsEnabledMessageCompanion;
        if (i4 != 0) {
            int i5 = 19 / 0;
        }
        int i6 = i2 + 83;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            return context;
        }
        throw null;
    }

    public static final /* synthetic */ String IsEnabledMessage(MethodCall methodCall) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(methodCall);
        int i4 = ToggleMessageCompanion + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ SecureStorage IsEnabledMessageCompanion(SecureStoragePlugin secureStoragePlugin) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SecureStorage secureStorage = secureStoragePlugin.ColorUtils;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return secureStorage;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MethodCall methodCall = (MethodCall) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(methodCall);
        }
        ToggleMessage(methodCall);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ Map IsEnabledMessageCompanion(MethodCall methodCall) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Map<OptionsEnum, String> mapColorUtils = ColorUtils(methodCall);
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        int i5 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return mapColorUtils;
    }

    private final void IsEnabledMessage(BinaryMessenger p0, Context p1) {
        int i = 2 % 2;
        try {
            this.IsEnabledMessageCompanion = p1;
            this.ColorUtils = new SecureStorageImpl(p1, new HashMap(), null, 4, null);
            HandlerThread handlerThread = new HandlerThread("br.com.xpinc.flutter.secure_storage.worker");
            this.FlutterError = handlerThread;
            handlerThread.start();
            this.IsEnabledMessage = new Handler(handlerThread.getLooper());
            MethodChannel methodChannel = new MethodChannel(p0, "secure_storage");
            this.ColorUtilsCompanion = methodChannel;
            methodChannel.setMethodCallHandler(this);
            int i2 = ToggleMessageCompanion + 103;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception e) {
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            BinaryMessenger binaryMessenger = p0.getBinaryMessenger();
            Intrinsics.checkNotNullExpressionValue(binaryMessenger, "");
            Context applicationContext = p0.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            IsEnabledMessage(binaryMessenger, applicationContext);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        BinaryMessenger binaryMessenger2 = p0.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "");
        Context applicationContext2 = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "");
        IsEnabledMessage(binaryMessenger2, applicationContext2);
        int i3 = WakelockPlusApi + 3;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        HandlerThread handlerThread = this.FlutterError;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            int i2 = WakelockPlusApi + 81;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        this.FlutterError = null;
        this.IsEnabledMessage = null;
        MethodChannel methodChannel = this.ColorUtilsCompanion;
        if (methodChannel != null) {
            int i4 = WakelockPlusApi + 51;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            methodChannel.setMethodCallHandler(null);
            if (i5 == 0) {
                int i6 = 58 / 0;
            }
        }
        this.ColorUtilsCompanion = null;
        this.ColorUtils = null;
        this.IsEnabledMessageCompanion = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        MethodResultWrapper methodResultWrapper = new MethodResultWrapper(p1);
        Handler handler = this.IsEnabledMessage;
        if (handler != null) {
            handler.post(new MethodRunner(this, p0, methodResultWrapper));
            int i2 = WakelockPlusApi + 29;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
    }

    private static String FlutterError(MethodCall p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = p0.arguments;
            Intrinsics.checkNotNull(obj, "");
            return (String) ((Map) obj).get(Constants.KEY);
        }
        Object obj2 = p0.arguments;
        Intrinsics.checkNotNull(obj2, "");
        throw null;
    }

    private static String ToggleMessage(MethodCall p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = p0.arguments;
        Intrinsics.checkNotNull(obj, "");
        String str = (String) ((Map) obj).get("value");
        int i4 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static Map<OptionsEnum, String> ColorUtils(MethodCall p0) {
        OptionsEnum optionsEnum;
        Pair pair;
        int i = 2 % 2;
        Object obj = p0.arguments;
        Intrinsics.checkNotNull(obj, "");
        Object obj2 = ((Map) obj).get("options");
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map == null) {
            return MapsKt.emptyMap();
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            for (Map.Entry entry : setEntrySet) {
                int i4 = ToggleMessageCompanion + 83;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                OptionsEnum[] optionsEnumArrValues = OptionsEnum.values();
                int length = optionsEnumArrValues.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        optionsEnum = null;
                        break;
                    }
                    optionsEnum = optionsEnumArrValues[i6];
                    if (!(!Intrinsics.areEqual(optionsEnum.FlutterError(), entry.getKey()))) {
                        break;
                    }
                    i6++;
                }
                pair = optionsEnum != null ? TuplesKt.to(optionsEnum, String.valueOf(entry.getValue())) : null;
                if (pair != null) {
                    break;
                }
            }
            return MapsKt.toMap(arrayList);
            int i7 = ToggleMessageCompanion + 33;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            arrayList.add(pair);
            i2 = WakelockPlusApi + 55;
            ToggleMessageCompanion = i2 % 128;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/SecureStoragePlugin$MethodResultWrapper;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p0", "<init>", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "p1", "", "p2", "", com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "notImplemented", "()V", FirebaseAnalytics.Param.SUCCESS, "(Ljava/lang/Object;)V", "Landroid/os/Handler;", "IsEnabledMessage", "Landroid/os/Handler;", "IsEnabledMessageCompanion", "", "ColorUtils", "Z", "ColorUtilsCompanion", "Lio/flutter/plugin/common/MethodChannel$Result;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class MethodResultWrapper implements MethodChannel.Result {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private volatile boolean IsEnabledMessage;
        private final MethodChannel.Result ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Handler IsEnabledMessageCompanion;

        public MethodResultWrapper(MethodChannel.Result result) {
            Intrinsics.checkNotNullParameter(result, "");
            this.ColorUtilsCompanion = result;
            this.IsEnabledMessageCompanion = new Handler(Looper.getMainLooper());
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void success(final Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 9;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 78 / 0;
                if (this.IsEnabledMessage) {
                    return;
                }
            } else if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.IsEnabledMessageCompanion.post(new Runnable() { // from class: br.com.xpinc.flutter.secure_storage.SecureStoragePlugin$MethodResultWrapper$$ExternalSyntheticLambda1
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 59;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        SecureStoragePlugin.MethodResultWrapper.ColorUtilsCompanion(this.ColorUtils, p0);
                        throw null;
                    }
                    SecureStoragePlugin.MethodResultWrapper.ColorUtilsCompanion(this.ColorUtils, p0);
                    int i6 = IsEnabledMessage + 107;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
            int i4 = IsEnabledMessageCompanion + 13;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final void IsEnabledMessageCompanion(MethodResultWrapper methodResultWrapper, Object obj) {
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(methodResultWrapper, "");
            try {
                methodResultWrapper.ColorUtilsCompanion.success(obj);
                int i4 = IsEnabledMessageCompanion + 101;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } catch (IllegalStateException e) {
            }
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void error(final String p0, final String p1, final Object p2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 41;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (!this.IsEnabledMessage) {
                this.IsEnabledMessage = true;
                this.IsEnabledMessageCompanion.post(new Runnable() { // from class: br.com.xpinc.flutter.secure_storage.SecureStoragePlugin$MethodResultWrapper$$ExternalSyntheticLambda0
                    private static int ColorUtils = 0;
                    private static int ToggleMessageCompanion = 1;

                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i3 = 2 % 2;
                        int i4 = ToggleMessageCompanion + 95;
                        ColorUtils = i4 % 128;
                        int i5 = i4 % 2;
                        SecureStoragePlugin.MethodResultWrapper methodResultWrapper = this.IsEnabledMessage;
                        if (i5 == 0) {
                            SecureStoragePlugin.MethodResultWrapper.IsEnabledMessage(methodResultWrapper, p0, p1, p2);
                            return;
                        }
                        SecureStoragePlugin.MethodResultWrapper.IsEnabledMessage(methodResultWrapper, p0, p1, p2);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
                return;
            }
            int i3 = IsEnabledMessageCompanion + 35;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        private static final void FlutterError(MethodResultWrapper methodResultWrapper, String str, String str2, Object obj) throws Exception {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            IsEnabledMessageCompanion = i2 % 128;
            try {
                if (i2 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(methodResultWrapper, "");
                    Intrinsics.checkNotNullParameter(str, "");
                    try {
                        methodResultWrapper.ColorUtilsCompanion.error(str, str2, obj);
                        return;
                    } catch (Exception e) {
                        throw e;
                    }
                }
                Intrinsics.checkNotNullParameter(methodResultWrapper, "");
                Intrinsics.checkNotNullParameter(str, "");
                methodResultWrapper.ColorUtilsCompanion.error(str, str2, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            } catch (IllegalStateException e2) {
            }
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void notImplemented() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!this.IsEnabledMessage) {
                this.IsEnabledMessage = true;
                this.IsEnabledMessageCompanion.post(new Runnable() { // from class: br.com.xpinc.flutter.secure_storage.SecureStoragePlugin$MethodResultWrapper$$ExternalSyntheticLambda2
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = 2 % 2;
                        int i5 = ColorUtilsCompanion + 37;
                        ColorUtils = i5 % 128;
                        int i6 = i5 % 2;
                        SecureStoragePlugin.MethodResultWrapper.ColorUtils(this.IsEnabledMessageCompanion);
                        int i7 = ColorUtils + 29;
                        ColorUtilsCompanion = i7 % 128;
                        int i8 = i7 % 2;
                    }
                });
                return;
            }
            int i4 = IsEnabledMessageCompanion + 17;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 61 / 0;
            }
        }

        private static final void IsEnabledMessage(MethodResultWrapper methodResultWrapper) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            try {
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(methodResultWrapper, "");
                    methodResultWrapper.ColorUtilsCompanion.notImplemented();
                } else {
                    Intrinsics.checkNotNullParameter(methodResultWrapper, "");
                    methodResultWrapper.ColorUtilsCompanion.notImplemented();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            } catch (IllegalStateException e) {
            }
        }

        public static /* synthetic */ void ColorUtils(MethodResultWrapper methodResultWrapper) {
            int i = 2 % 2;
            int i2 = FlutterError + 3;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(methodResultWrapper);
            int i4 = IsEnabledMessageCompanion + 109;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public static /* synthetic */ void IsEnabledMessage(MethodResultWrapper methodResultWrapper, String str, String str2, Object obj) throws Exception {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(methodResultWrapper, str, str2, obj);
            int i4 = FlutterError + 101;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public static /* synthetic */ void ColorUtilsCompanion(MethodResultWrapper methodResultWrapper, Object obj) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(methodResultWrapper, obj);
            if (i3 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\u0003\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/SecureStoragePlugin$MethodRunner;", "Ljava/lang/Runnable;", "Lio/flutter/plugin/common/MethodCall;", "p0", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "<init>", "(Lbr/com/xpinc/flutter/secure_storage/SecureStoragePlugin;Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "FlutterError", "(Ljava/lang/Exception;)V", "run", "()V", "ColorUtils", "Lio/flutter/plugin/common/MethodCall;", "IsEnabledMessage", "Lio/flutter/plugin/common/MethodChannel$Result;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class MethodRunner implements Runnable {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final MethodCall IsEnabledMessage;
        final /* synthetic */ SecureStoragePlugin FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final MethodChannel.Result ColorUtils;

        public MethodRunner(SecureStoragePlugin secureStoragePlugin, MethodCall methodCall, MethodChannel.Result result) {
            Intrinsics.checkNotNullParameter(methodCall, "");
            Intrinsics.checkNotNullParameter(result, "");
            this.FlutterError = secureStoragePlugin;
            this.IsEnabledMessage = methodCall;
            this.ColorUtils = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Boolean boolValueOf;
            int i = 2 % 2;
            try {
                try {
                    if (SecureStoragePlugin.IsEnabledMessageCompanion(this.FlutterError) == null) {
                        this.ColorUtils.error("SecureStorage: not initialized", this.IsEnabledMessage.method, null);
                        return;
                    }
                    Context contextColorUtilsCompanion = SecureStoragePlugin.ColorUtilsCompanion(this.FlutterError);
                    if (contextColorUtilsCompanion != null) {
                        try {
                            SecureStoragePlugin.IsEnabledMessageCompanion(-487517095, new Object[]{this.FlutterError, new SecureStorageImpl(contextColorUtilsCompanion, SecureStoragePlugin.IsEnabledMessageCompanion(this.IsEnabledMessage), null, 4, null)}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 487517095, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
                        } catch (Exception e) {
                            Exception exc = e;
                            this.ColorUtils.error("SecureStorage: initialization failed", e.getMessage(), null);
                            return;
                        }
                    }
                    String str = this.IsEnabledMessage.method;
                    if (str != null) {
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1335458389) {
                            if (iHashCode != 3496342) {
                                if (iHashCode == 113399775 && str.equals("write")) {
                                    String strIsEnabledMessage = SecureStoragePlugin.IsEnabledMessage(this.IsEnabledMessage);
                                    String str2 = (String) SecureStoragePlugin.IsEnabledMessageCompanion(-1937501382, new Object[]{this.IsEnabledMessage}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1937501383, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
                                    String str3 = strIsEnabledMessage;
                                    if (str3 != null) {
                                        int i2 = ColorUtilsCompanion + 5;
                                        IsEnabledMessageCompanion = i2 % 128;
                                        int i3 = i2 % 2;
                                        if (str3.length() != 0) {
                                            String str4 = str2;
                                            if (str4 != null && str4.length() != 0) {
                                                SecureStorage secureStorageIsEnabledMessageCompanion = SecureStoragePlugin.IsEnabledMessageCompanion(this.FlutterError);
                                                if (secureStorageIsEnabledMessageCompanion != null) {
                                                    int i4 = ColorUtilsCompanion + 73;
                                                    IsEnabledMessageCompanion = i4 % 128;
                                                    int i5 = i4 % 2;
                                                    boolValueOf = Boolean.valueOf(secureStorageIsEnabledMessageCompanion.IsEnabledMessage(strIsEnabledMessage, str2));
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                                    int i6 = IsEnabledMessageCompanion + 77;
                                                    ColorUtilsCompanion = i6 % 128;
                                                    int i7 = i6 % 2;
                                                    this.ColorUtils.success(boolValueOf);
                                                    return;
                                                }
                                                MethodChannel.Result result = this.ColorUtils;
                                                StringBuilder sb = new StringBuilder("SecureStorage: return with no success for key ");
                                                sb.append(strIsEnabledMessage);
                                                result.error(sb.toString(), this.IsEnabledMessage.method, null);
                                                return;
                                            }
                                            this.ColorUtils.error("Missing Parameter", "write requires value parameter", null);
                                            return;
                                        }
                                    }
                                    this.ColorUtils.error("Missing Parameter", "write requires key parameter", null);
                                    return;
                                }
                            } else if (str.equals("read")) {
                                String strIsEnabledMessage2 = SecureStoragePlugin.IsEnabledMessage(this.IsEnabledMessage);
                                String str5 = strIsEnabledMessage2;
                                if (str5 != null && str5.length() != 0) {
                                    SecureStorage secureStorageIsEnabledMessageCompanion2 = SecureStoragePlugin.IsEnabledMessageCompanion(this.FlutterError);
                                    if (secureStorageIsEnabledMessageCompanion2 == null || !secureStorageIsEnabledMessageCompanion2.ColorUtilsCompanion(strIsEnabledMessage2)) {
                                        this.ColorUtils.success(null);
                                        return;
                                    }
                                    int i8 = ColorUtilsCompanion + 49;
                                    IsEnabledMessageCompanion = i8 % 128;
                                    if (i8 % 2 == 0) {
                                        SecureStoragePlugin.IsEnabledMessageCompanion(this.FlutterError);
                                        throw null;
                                    }
                                    SecureStorage secureStorageIsEnabledMessageCompanion3 = SecureStoragePlugin.IsEnabledMessageCompanion(this.FlutterError);
                                    this.ColorUtils.success(secureStorageIsEnabledMessageCompanion3 != null ? secureStorageIsEnabledMessageCompanion3.ColorUtils(strIsEnabledMessage2) : null);
                                    return;
                                }
                                this.ColorUtils.error("Missing Parameter", "read requires key parameter", null);
                                return;
                            }
                        } else if (str.equals("delete")) {
                            String strIsEnabledMessage3 = SecureStoragePlugin.IsEnabledMessage(this.IsEnabledMessage);
                            String str6 = strIsEnabledMessage3;
                            if (str6 != null && str6.length() != 0) {
                                SecureStorage secureStorageIsEnabledMessageCompanion4 = SecureStoragePlugin.IsEnabledMessageCompanion(this.FlutterError);
                                if (secureStorageIsEnabledMessageCompanion4 == null || secureStorageIsEnabledMessageCompanion4.ColorUtilsCompanion(strIsEnabledMessage3)) {
                                    SecureStorage secureStorageIsEnabledMessageCompanion5 = SecureStoragePlugin.IsEnabledMessageCompanion(this.FlutterError);
                                    this.ColorUtils.success(secureStorageIsEnabledMessageCompanion5 != null ? Boolean.valueOf(secureStorageIsEnabledMessageCompanion5.FlutterError(strIsEnabledMessage3)) : null);
                                    return;
                                }
                                int i9 = IsEnabledMessageCompanion + 125;
                                ColorUtilsCompanion = i9 % 128;
                                if (i9 % 2 == 0) {
                                    this.ColorUtils.success(Boolean.TRUE);
                                    return;
                                } else {
                                    this.ColorUtils.success(Boolean.TRUE);
                                    throw null;
                                }
                            }
                            this.ColorUtils.error("Missing Parameter", "delete requires key parameter", null);
                            return;
                        }
                    }
                    this.ColorUtils.notImplemented();
                } catch (FileNotFoundException e2) {
                    FlutterError(e2);
                }
            } catch (Exception e3) {
                FlutterError(e3);
            }
        }

        private final void FlutterError(Exception p0) {
            int i = 2 % 2;
            StringWriter stringWriter = new StringWriter();
            p0.printStackTrace(new PrintWriter(stringWriter));
            this.ColorUtils.error("SecureStorage: Exception encountered", this.IsEnabledMessage.method, stringWriter.toString());
            int i2 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 87 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/SecureStoragePlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final /* synthetic */ String ColorUtilsCompanion(MethodCall methodCall) {
        return (String) IsEnabledMessageCompanion(-1937501382, new Object[]{methodCall}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1937501383, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    static {
        int i = ToggleMessage + 83;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }
}
