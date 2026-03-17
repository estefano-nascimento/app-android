package br.com.xpi.xpscreenshot_block;

import android.app.Activity;
import android.media.AudioManager;
import android.view.Window;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001#B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\fR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010\t\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010\""}, d2 = {"Lbr/com/xpi/xpscreenshot_block/XPScreenshotBlockPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "", "p0", "", "IsEnabledMessage", "(I)Z", "ColorUtilsCompanion", "()Z", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "onReattachedToActivityForConfigChanges", "IsEnabledMessageCompanion", "Landroid/app/Activity;", "Landroid/app/Activity;", "ColorUtils", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "SecurityLevel"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPScreenshotBlockPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private MethodChannel IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Activity ColorUtils;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpi/xpscreenshot_block/XPScreenshotBlockPlugin$SecurityLevel;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "ColorUtils", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SecurityLevel {
        UNBLOCKED,
        BLOCKED,
        BLOCKED_IN_CALL
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "xpscreenshot_block");
        this.IsEnabledMessage = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Object obj = p0.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        if (Intrinsics.areEqual(p0.method, "blockScreenshot")) {
            Object obj2 = map != null ? map.get("securityLevel") : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            p1.success(Boolean.valueOf(IsEnabledMessage(num != null ? num.intValue() : 0)));
        } else if (Intrinsics.areEqual(p0.method, "unblockScreenshot")) {
            p1.success(Boolean.valueOf(IsEnabledMessageCompanion()));
        } else {
            p1.notImplemented();
        }
    }

    private final boolean IsEnabledMessageCompanion() {
        Window window;
        try {
            Activity activity = this.ColorUtils;
            if (activity != null && (window = activity.getWindow()) != null) {
                window.clearFlags(8192);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.IsEnabledMessage;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0.getActivity();
    }

    private final boolean ColorUtilsCompanion() {
        try {
            Activity activity = this.ColorUtils;
            Object systemService = activity != null ? activity.getSystemService(MimeTypes.BASE_TYPE_AUDIO) : null;
            Intrinsics.checkNotNull(systemService, "");
            return !(((AudioManager) systemService).getMode() == 0);
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean IsEnabledMessage(int p0) {
        Window window;
        try {
            if (p0 == SecurityLevel.BLOCKED_IN_CALL.ordinal()) {
                if (!ColorUtilsCompanion()) {
                    return false;
                }
            } else if (p0 != SecurityLevel.BLOCKED.ordinal()) {
                return false;
            }
            Activity activity = this.ColorUtils;
            if (activity != null && (window = activity.getWindow()) != null) {
                window.addFlags(8192);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
