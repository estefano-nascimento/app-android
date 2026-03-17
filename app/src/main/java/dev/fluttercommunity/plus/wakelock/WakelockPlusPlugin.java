package dev.fluttercommunity.plus.wakelock;

import android.app.Activity;
import defpackage.IsEnabledMessage;
import defpackage.ToggleMessage;
import defpackage.WakelockPlusApi;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019"}, d2 = {"Ldev/fluttercommunity/plus/wakelock/WakelockPlusPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "LWakelockPlusApi;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "LIsEnabledMessage;", "ColorUtilsCompanion", "()LIsEnabledMessage;", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "p0", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "onReattachedToActivityForConfigChanges", "LToggleMessage;", "FlutterError", "(LToggleMessage;)V", "Ldev/fluttercommunity/plus/wakelock/Wakelock;", "Ldev/fluttercommunity/plus/wakelock/Wakelock;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WakelockPlusPlugin implements FlutterPlugin, WakelockPlusApi, ActivityAware {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Wakelock IsEnabledMessageCompanion;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        WakelockPlusApi.Companion companion = WakelockPlusApi.INSTANCE;
        BinaryMessenger binaryMessenger = p0.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "");
        companion.FlutterError(binaryMessenger, this);
        this.IsEnabledMessageCompanion = new Wakelock();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        WakelockPlusApi.Companion companion = WakelockPlusApi.INSTANCE;
        BinaryMessenger binaryMessenger = p0.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "");
        companion.FlutterError(binaryMessenger, (WakelockPlusApi) null);
        this.IsEnabledMessageCompanion = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Wakelock wakelock = this.IsEnabledMessageCompanion;
        if (wakelock != null) {
            wakelock.ColorUtils = p0.getActivity();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        onAttachedToActivity(p0);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // defpackage.WakelockPlusApi
    public final void FlutterError(ToggleMessage p0) throws NoActivityException {
        Intrinsics.checkNotNullParameter(p0, "");
        Wakelock wakelock = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(wakelock);
        Intrinsics.checkNotNullParameter(p0, "");
        Activity activity = wakelock.ColorUtils;
        if (activity == null) {
            throw new NoActivityException();
        }
        Intrinsics.checkNotNull(activity);
        boolean zIsEnabledMessageCompanion = wakelock.IsEnabledMessageCompanion();
        Boolean bool = p0.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            if (zIsEnabledMessageCompanion) {
                return;
            }
            activity.getWindow().addFlags(128);
        } else if (zIsEnabledMessageCompanion) {
            activity.getWindow().clearFlags(128);
        }
    }

    @Override // defpackage.WakelockPlusApi
    public final IsEnabledMessage ColorUtilsCompanion() throws NoActivityException {
        Wakelock wakelock = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(wakelock);
        if (wakelock.ColorUtils == null) {
            throw new NoActivityException();
        }
        return new IsEnabledMessage(Boolean.valueOf(wakelock.IsEnabledMessageCompanion()));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        Wakelock wakelock = this.IsEnabledMessageCompanion;
        if (wakelock != null) {
            wakelock.ColorUtils = null;
        }
    }
}
