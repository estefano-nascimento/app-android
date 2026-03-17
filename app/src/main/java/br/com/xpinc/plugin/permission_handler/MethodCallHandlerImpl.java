package br.com.xpinc.plugin.permission_handler;

import android.app.Activity;
import android.content.Context;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes8.dex */
final class MethodCallHandlerImpl implements MethodChannel.MethodCallHandler {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final ServiceManager ColorUtils;
    private Activity ColorUtilsCompanion;
    private final Context FlutterError;
    private final PermissionManager IsEnabledMessage;
    private final AppSettingsManager IsEnabledMessageCompanion;

    MethodCallHandlerImpl(Context context, AppSettingsManager appSettingsManager, PermissionManager permissionManager, ServiceManager serviceManager) {
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = appSettingsManager;
        this.IsEnabledMessage = permissionManager;
        this.ColorUtils = serviceManager;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r7, final io.flutter.plugin.common.MethodChannel.Result r8) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.permission_handler.MethodCallHandlerImpl.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    static /* synthetic */ void IsEnabledMessageCompanion(MethodChannel.Result result, String str, String str2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        result.error(str, str2, null);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 109;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    static /* synthetic */ void ColorUtilsCompanion(MethodChannel.Result result, String str, String str2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        result.error(str, str2, null);
        if (i3 != 0) {
            throw null;
        }
    }

    static /* synthetic */ void FlutterError(MethodChannel.Result result, String str, String str2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        result.error(str, str2, null);
        int i4 = ToggleMessage + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    static /* synthetic */ void IsEnabledMessage(MethodChannel.Result result, String str, String str2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        result.error(str, str2, null);
        int i4 = ToggleMessage + 57;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(Activity activity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = activity;
        if (i3 != 0) {
            throw null;
        }
    }
}
