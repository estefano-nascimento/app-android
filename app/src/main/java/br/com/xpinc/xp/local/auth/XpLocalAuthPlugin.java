package br.com.xpinc.xp.local.auth;

import android.app.Activity;
import android.content.Context;
import br.com.xpinc.xp.local.auth.domain.LocalAuthManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001#B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nR\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\""}, d2 = {"Lbr/com/xpinc/xp/local/auth/XpLocalAuthPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "p0", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "onReattachedToActivityForConfigChanges", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "FlutterError", "Ljava/lang/ref/WeakReference;", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessageCompanion", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessage", "Lbr/com/xpinc/xp/local/auth/domain/LocalAuthManager;", "ColorUtils", "Lbr/com/xpinc/xp/local/auth/domain/LocalAuthManager;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XpLocalAuthPlugin implements FlutterPlugin, ActivityAware, MethodChannel.MethodCallHandler {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    private LocalAuthManager ColorUtils;
    private WeakReference<Activity> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FlutterPlugin.FlutterPluginBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MethodChannel IsEnabledMessage;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "xp_local_auth");
        this.IsEnabledMessage = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        this.ColorUtils = new LocalAuthManager(applicationContext);
        int i2 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r19, io.flutter.plugin.common.MethodChannel.Result r20) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xp.local.auth.XpLocalAuthPlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.IsEnabledMessage;
        if (methodChannel == null) {
            int i2 = WakelockPlusApiCompanion + 13;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 115;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = new WeakReference<>(p0.getActivity());
        int i2 = ToggleMessage + 27;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WeakReference<Activity> weakReference = this.FlutterError;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 91;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 5;
            }
            weakReference = null;
        }
        weakReference.clear();
        int i6 = WakelockPlusApiCompanion + 7;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = new WeakReference<>(p0.getActivity());
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WeakReference<Activity> weakReference = this.FlutterError;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 83;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            weakReference = null;
        }
        weakReference.clear();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/xp/local/auth/XpLocalAuthPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 73;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 49 / 0;
        }
    }
}
