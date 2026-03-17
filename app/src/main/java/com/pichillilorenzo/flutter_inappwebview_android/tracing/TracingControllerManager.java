package com.pichillilorenzo.flutter_inappwebview_android.tracing;

import androidx.webkit.TracingConfig;
import androidx.webkit.TracingController;
import androidx.webkit.WebViewFeature;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.types.Disposable;
import io.flutter.plugin.common.MethodChannel;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class TracingControllerManager implements Disposable {
    protected static final String LOG_TAG = "TracingControllerMan";
    public static final String METHOD_CHANNEL_NAME = "com.pichillilorenzo/flutter_inappwebview_tracingcontroller";
    public static TracingController tracingController;
    public TracingControllerChannelDelegate channelDelegate;
    public InAppWebViewFlutterPlugin plugin;

    public static TracingConfig buildTracingConfig(TracingSettings tracingSettings) {
        TracingConfig.Builder builder = new TracingConfig.Builder();
        for (Object obj : tracingSettings.categories) {
            if (obj instanceof String) {
                builder.IsEnabledMessage.addAll(Arrays.asList((String) obj));
            }
            if (obj instanceof Integer) {
                int[] iArr = {((Integer) obj).intValue()};
                for (int i = 0; i <= 0; i++) {
                    builder.IsEnabledMessageCompanion = iArr[0] | builder.IsEnabledMessageCompanion;
                }
            }
        }
        Integer num = tracingSettings.tracingMode;
        if (num != null) {
            builder.ColorUtils = num.intValue();
        }
        return new TracingConfig(builder.IsEnabledMessageCompanion, builder.IsEnabledMessage, builder.ColorUtils);
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        TracingControllerChannelDelegate tracingControllerChannelDelegate = this.channelDelegate;
        if (tracingControllerChannelDelegate != null) {
            tracingControllerChannelDelegate.dispose();
            this.channelDelegate = null;
        }
        this.plugin = null;
    }

    public static void init() {
        if (tracingController == null && WebViewFeature.FlutterError("TRACING_CONTROLLER_BASIC_USAGE")) {
            tracingController = TracingController.IsEnabledMessageCompanion();
        }
    }

    public TracingControllerManager(InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin) {
        this.plugin = inAppWebViewFlutterPlugin;
        this.channelDelegate = new TracingControllerChannelDelegate(this, new MethodChannel(inAppWebViewFlutterPlugin.messenger, METHOD_CHANNEL_NAME));
    }
}
