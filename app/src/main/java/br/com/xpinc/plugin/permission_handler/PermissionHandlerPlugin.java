package br.com.xpinc.plugin.permission_handler;

import android.app.Activity;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0006\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\u0016\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0018\u0010\u0006\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$"}, d2 = {"Lbr/com/xpinc/plugin/permission_handler/PermissionHandlerPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "", "FlutterError", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "p0", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "onReattachedToActivityForConfigChanges", "ColorUtilsCompanion", "Landroid/content/Context;", "Lio/flutter/plugin/common/BinaryMessenger;", "p1", "IsEnabledMessageCompanion", "(Landroid/content/Context;Lio/flutter/plugin/common/BinaryMessenger;)V", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/plugin/permission_handler/MethodCallHandlerImpl;", "Lbr/com/xpinc/plugin/permission_handler/MethodCallHandlerImpl;", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "Lbr/com/xpinc/plugin/permission_handler/PermissionManager;", "Lbr/com/xpinc/plugin/permission_handler/PermissionManager;", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "Lio/flutter/plugin/common/PluginRegistry$Registrar;", "Lio/flutter/plugin/common/PluginRegistry$Registrar;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PermissionHandlerPlugin implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PermissionManager IsEnabledMessageCompanion = new PermissionManager();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private PluginRegistry.Registrar FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel ColorUtils;
    private MethodCallHandlerImpl IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityPluginBinding ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = ~i5;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i3 | i5);
        int i12 = (~(i5 | i3)) | (~(i7 | i9)) | i8;
        int i13 = i2 + i3 + i6 + (62936680 * i) + ((-2032430997) * i4);
        int i14 = i13 * i13;
        int i15 = ((-476632153) * i2) + 797966336 + (1756943451 * i3) + (i10 * (-1030695846)) + ((-1030695846) * i11) + (1030695846 * i12) + ((-1507328000) * i6) + ((-264241152) * i) + ((-222822400) * i4) + (2040594432 * i14);
        int i16 = ((i2 * 1175661207) - 43826732) + (i3 * 1175659659) + (i10 * (-774)) + (i11 * (-774)) + (i12 * 774) + (i6 * 1175660433) + (i * 1188219112) + (i4 * (-816965221)) + (i14 * 1798373376);
        return i15 + ((i16 * i16) * 914292736) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        BinaryMessenger binaryMessenger = p0.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "");
        IsEnabledMessageCompanion(applicationContext, binaryMessenger);
        int i4 = ToggleMessage + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FlutterError(new Object[]{this}, ErrorTypeConstructor.ColorUtils(), 1501827417, -1501827417, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
            int i3 = 83 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            FlutterError(new Object[]{this}, ErrorTypeConstructor.ColorUtils(), 1501827417, -1501827417, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        }
        int i4 = Messages_gKt + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError(p0.getActivity());
        this.ColorUtilsCompanion = p0;
        ColorUtilsCompanion();
        int i4 = Messages_gKt + 113;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            onAttachedToActivity(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            onAttachedToActivity(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        FlutterError();
        int i4 = Messages_gKt + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PermissionHandlerPlugin permissionHandlerPlugin = (PermissionHandlerPlugin) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        permissionHandlerPlugin.onDetachedFromActivity();
        int i4 = ToggleMessage + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void IsEnabledMessageCompanion(Context p0, BinaryMessenger p1) {
        int i = 2 % 2;
        this.ColorUtils = new MethodChannel(p1, "flutter.baseflow.com/permissions/methods");
        MethodCallHandlerImpl methodCallHandlerImpl = new MethodCallHandlerImpl(p0, new AppSettingsManager(), this.IsEnabledMessageCompanion, new ServiceManager());
        this.IsEnabledMessage = methodCallHandlerImpl;
        MethodChannel methodChannel = this.ColorUtils;
        if (methodChannel != null) {
            int i2 = ToggleMessage + 33;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            methodChannel.setMethodCallHandler(methodCallHandlerImpl);
            int i4 = ToggleMessage + 3;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PermissionHandlerPlugin permissionHandlerPlugin = (PermissionHandlerPlugin) objArr[0];
        int i = 2 % 2;
        MethodChannel methodChannel = permissionHandlerPlugin.ColorUtils;
        if (methodChannel != null) {
            int i2 = Messages_gKt + 15;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            methodChannel.setMethodCallHandler(null);
        }
        permissionHandlerPlugin.ColorUtils = null;
        permissionHandlerPlugin.IsEnabledMessage = null;
        int i4 = ToggleMessage + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return null;
    }

    private final void FlutterError(Activity p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MethodCallHandlerImpl methodCallHandlerImpl = this.IsEnabledMessage;
        if (methodCallHandlerImpl != null) {
            methodCallHandlerImpl.ColorUtilsCompanion(p0);
        }
        int i3 = Messages_gKt + 89;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        MethodCallHandlerImpl methodCallHandlerImpl = this.IsEnabledMessage;
        if (methodCallHandlerImpl != null) {
            methodCallHandlerImpl.ColorUtilsCompanion(null);
            int i4 = Messages_gKt + 117;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        PluginRegistry.Registrar registrar = this.FlutterError;
        if (registrar == null) {
            ActivityPluginBinding activityPluginBinding = this.ColorUtilsCompanion;
            if (activityPluginBinding != null) {
                if (activityPluginBinding != null) {
                    activityPluginBinding.addActivityResultListener(this.IsEnabledMessageCompanion);
                }
                ActivityPluginBinding activityPluginBinding2 = this.ColorUtilsCompanion;
                if (activityPluginBinding2 != null) {
                    activityPluginBinding2.addRequestPermissionsResultListener(this.IsEnabledMessageCompanion);
                    return;
                }
                return;
            }
            return;
        }
        if (registrar != null) {
            registrar.addActivityResultListener(this.IsEnabledMessageCompanion);
            int i3 = Messages_gKt + 53;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        PluginRegistry.Registrar registrar2 = this.FlutterError;
        if (registrar2 != null) {
            int i5 = ToggleMessage + 15;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                registrar2.addRequestPermissionsResultListener(this.IsEnabledMessageCompanion);
                int i6 = 60 / 0;
            } else {
                registrar2.addRequestPermissionsResultListener(this.IsEnabledMessageCompanion);
            }
            int i7 = Messages_gKt + 109;
            ToggleMessage = i7 % 128;
            if (i7 % 2 == 0) {
                throw null;
            }
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActivityPluginBinding activityPluginBinding = this.ColorUtilsCompanion;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this.IsEnabledMessageCompanion);
        }
        ActivityPluginBinding activityPluginBinding2 = this.ColorUtilsCompanion;
        if (activityPluginBinding2 != null) {
            activityPluginBinding2.removeRequestPermissionsResultListener(this.IsEnabledMessageCompanion);
        }
        int i3 = Messages_gKt + 111;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/permission_handler/PermissionHandlerPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        FlutterError(new Object[]{this}, ErrorTypeConstructor.ColorUtils(), -1377236613, 1377236614, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private final void IsEnabledMessage() {
        FlutterError(new Object[]{this}, ErrorTypeConstructor.ColorUtils(), 1501827417, -1501827417, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    static {
        int i = WakelockPlusApiCompanion + 43;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
