package br.com.xpinc.plugin.device_network;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/plugin/device_network/DeviceNetworkPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/BinaryMessenger;", "Landroid/content/Context;", "p1", "IsEnabledMessage", "(Lio/flutter/plugin/common/BinaryMessenger;Landroid/content/Context;)V", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtils", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceNetworkPlugin implements FlutterPlugin {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel ColorUtils;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            BinaryMessenger binaryMessenger = p0.getBinaryMessenger();
            Intrinsics.checkNotNullExpressionValue(binaryMessenger, "");
            Context applicationContext = p0.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            IsEnabledMessage(binaryMessenger, applicationContext);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        BinaryMessenger binaryMessenger2 = p0.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "");
        Context applicationContext2 = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "");
        IsEnabledMessage(binaryMessenger2, applicationContext2);
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.ColorUtils;
        if (methodChannel == null) {
            int i4 = ColorUtilsCompanion + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    private final void IsEnabledMessage(BinaryMessenger p0, Context p1) {
        int i = 2 % 2;
        MethodChannel methodChannel = new MethodChannel(p0, "device_network");
        this.ColorUtils = methodChannel;
        methodChannel.setMethodCallHandler(new DeviceNetworkMethodChannelImpl(p1));
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/device_network/DeviceNetworkPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 75;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
