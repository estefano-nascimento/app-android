package br.com.xpinc.device_info;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/device_info/DeviceInfoPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/BinaryMessenger;", "Landroid/content/Context;", "p1", "ColorUtils", "(Lio/flutter/plugin/common/BinaryMessenger;Landroid/content/Context;)V", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceInfoPlugin implements FlutterPlugin {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel ColorUtilsCompanion;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BinaryMessenger binaryMessenger = p0.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "");
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        ColorUtils(binaryMessenger, applicationContext);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.ColorUtilsCompanion;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessageCompanion + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    private final void ColorUtils(BinaryMessenger p0, Context p1) {
        int i = 2 % 2;
        this.ColorUtilsCompanion = new MethodChannel(p0, "device_info");
        PackageManager packageManager = p1.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "");
        ContentResolver contentResolver = p1.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "");
        DeviceInfoMethodChannelImpl deviceInfoMethodChannelImpl = new DeviceInfoMethodChannelImpl(packageManager, contentResolver);
        MethodChannel methodChannel = this.ColorUtilsCompanion;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(deviceInfoMethodChannelImpl);
        int i4 = ColorUtils + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
