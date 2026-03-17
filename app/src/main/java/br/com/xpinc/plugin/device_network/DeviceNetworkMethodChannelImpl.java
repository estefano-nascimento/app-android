package br.com.xpinc.plugin.device_network;

import android.content.Context;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/plugin/device_network/DeviceNetworkMethodChannelImpl;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "ColorUtilsCompanion", "Landroid/content/Context;", "ColorUtils", "Lbr/com/xpinc/plugin/device_network/DeviceConnections;", "FlutterError", "Lbr/com/xpinc/plugin/device_network/DeviceConnections;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceNetworkMethodChannelImpl implements MethodChannel.MethodCallHandler {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;
    private final DeviceConnections FlutterError;

    public DeviceNetworkMethodChannelImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = context;
        this.FlutterError = new DeviceConnections(context);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!Intrinsics.areEqual(p0.method, "getNetworkType")) {
            p1.notImplemented();
            return;
        }
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        p1.success(this.FlutterError.ColorUtilsCompanion());
    }
}
