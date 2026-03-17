package br.com.xpinc.plugin.xpcipher;

import br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/XpcipherPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessageCompanion", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtils", "Lbr/com/xpinc/plugin/xpcipher/XPCipherValidator;", "IsEnabledMessage", "Lbr/com/xpinc/plugin/xpcipher/XPCipherValidator;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XpcipherPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XPCipherValidator IsEnabledMessageCompanion = new XPCipherValidatorImpl();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MethodChannel ColorUtils;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "xpcipher");
        this.ColorUtils = methodChannel;
        methodChannel.setMethodCallHandler(this);
        int i2 = ColorUtilsCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Boolean boolValueOf = Boolean.valueOf(this.IsEnabledMessageCompanion.IsEnabledMessage(p0));
        Object obj = null;
        if (!boolValueOf.booleanValue()) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            p1.error("INVALID_ARGS", "You must provide args: {algorithm, key, value}", null);
            int i4 = WakelockPlusApi + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        try {
            String str2 = (String) p0.argument("algorithm");
            if (str2 == null) {
                str2 = "";
            }
            XPCipher xPCipherColorUtils = XPCipherFactoryExtensionsKt.ColorUtils(str2);
            String str3 = (String) p0.argument(Constants.KEY);
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) p0.argument("value");
            if (str4 != null) {
                int i6 = WakelockPlusApi + 57;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                str = str4;
            }
            Pair pair = new Pair(str3, str);
            String str5 = (String) pair.component1();
            String str6 = (String) pair.component2();
            String str7 = p0.method;
            if (!Intrinsics.areEqual(str7, "encrypt")) {
                if (Intrinsics.areEqual(str7, "decrypt")) {
                    p1.success(xPCipherColorUtils.IsEnabledMessage(str5, str6));
                    return;
                } else {
                    p1.notImplemented();
                    return;
                }
            }
            p1.success(xPCipherColorUtils.ColorUtils(str5, str6));
            int i8 = WakelockPlusApi + 99;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } catch (Exception e) {
            String str8 = p0.method;
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder("Error running ");
            sb.append(str8);
            sb.append(": ");
            sb.append(message);
            p1.error("INVALID_METHOD_CALL", sb.toString(), null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.ColorUtils;
        if (methodChannel == null) {
            int i4 = WakelockPlusApi + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 30 / 0;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/XpcipherPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 117;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
