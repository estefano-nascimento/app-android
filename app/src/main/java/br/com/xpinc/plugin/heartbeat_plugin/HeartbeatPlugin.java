package br.com.xpinc.plugin.heartbeat_plugin;

import android.app.Activity;
import android.content.Context;
import br.com.topaz.heartbeat.Event;
import br.com.topaz.heartbeat.Heartbeat;
import br.com.topaz.heartbeat.StartCallback;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u001e\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\""}, d2 = {"Lbr/com/xpinc/plugin/heartbeat_plugin/HeartbeatPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Lio/flutter/plugin/common/MethodCall;", "p0", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "", "ColorUtils", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "onReattachedToActivityForConfigChanges", "IsEnabledMessage", "Landroid/app/Activity;", "ColorUtilsCompanion", "Landroid/app/Activity;", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroid/content/Context;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HeartbeatPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Context FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Activity IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = i | i7 | (~i6);
        int i9 = ~i;
        int i10 = (~(i6 | i7)) | (~(i7 | i9));
        int i11 = i5 + i + i3 + ((-92689393) * i4) + (1942122663 * i2);
        int i12 = i11 * i11;
        int i13 = (((-665130586) * i5) - 357761024) + ((-674687396) * i) + (4778405 * i8) + (i9 * (-4778405)) + ((-4778405) * i10) + ((-669908992) * i3) + ((-1056047104) * i4) + ((-742522880) * i2) + ((-592117760) * i12);
        int i14 = (i5 * 1048061654) + 1366922925 + (i * 1048062268) + (i8 * (-307)) + (i9 * StatusLine.HTTP_TEMP_REDIRECT) + (i10 * StatusLine.HTTP_TEMP_REDIRECT) + (i3 * 1048061961) + (i4 * 439444615) + (i2 * (-1279783457)) + (i12 * 173867008);
        if (i13 + (i14 * i14 * (-1898250240)) == 1) {
            int i15 = 2 % 2;
            int i16 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i16 % 128;
            int i17 = i16 % 2;
            return null;
        }
        HeartbeatPlugin heartbeatPlugin = (HeartbeatPlugin) objArr[0];
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding = (FlutterPlugin.FlutterPluginBinding) objArr[1];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "heartbeat_plugin");
        heartbeatPlugin.IsEnabledMessageCompanion = methodChannel;
        methodChannel.setMethodCallHandler(heartbeatPlugin);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        heartbeatPlugin.FlutterError = applicationContext;
        int i19 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            String str = p0.method;
            if (str != null) {
                int i4 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int iHashCode = str.hashCode();
                if (iHashCode != 2762738) {
                    int i6 = IsEnabledMessage;
                    int i7 = i6 + 47;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    if (iHashCode != 109757538) {
                        int i9 = i6 + 47;
                        IsEnabledMessageCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        if (iHashCode == 808520684 && str.equals("getSyncID")) {
                            ColorUtils(p1);
                            int i11 = IsEnabledMessageCompanion + 1;
                            IsEnabledMessage = i11 % 128;
                            int i12 = i11 % 2;
                            return;
                        }
                    } else if (str.equals("start")) {
                        ColorUtils(p0, p1);
                        return;
                    }
                } else if (str.equals("sendEvent")) {
                    IsEnabledMessage(p0, p1);
                    return;
                }
            }
            p1.notImplemented();
        } catch (Exception e) {
            String str2 = p0.method;
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder("Error running ");
            sb.append(str2);
            sb.append(": ");
            sb.append(message);
            p1.error("INVALID_METHOD_CALL", sb.toString(), null);
        }
    }

    private final void ColorUtils(MethodCall p0, final MethodChannel.Result p1) {
        int i = 2 % 2;
        String str = (String) p0.argument("clientId");
        StartCallback startCallback = new StartCallback() { // from class: br.com.xpinc.plugin.heartbeat_plugin.HeartbeatPlugin$start$startCallback$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.topaz.heartbeat.StartCallback
            public final void onSuccess(int p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                p1.success(Integer.valueOf(p02));
                int i5 = IsEnabledMessage + 97;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // br.com.topaz.heartbeat.StartCallback
            public final void onFailure(int p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                p1.error(String.valueOf(p02), "Failed to start Heartbeat", null);
                int i5 = ColorUtils + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        Context context = this.FlutterError;
        if (context == null) {
            int i2 = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                int i4 = 97 / 0;
            }
            context = null;
        }
        Heartbeat.start(context, str, startCallback);
        int i5 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Context context = this.FlutterError;
        if (context == null) {
            int i4 = i2 + 9;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            context = null;
        }
        Event event = new Event(context);
        String str = (String) p0.argument("userParam1");
        if (str != null) {
            event.addParameter("USER_PARAM1", str);
        }
        String str2 = (String) p0.argument("userParam2");
        if (str2 != null) {
            event.addParameter("USER_PARAM2", str2);
        }
        String str3 = (String) p0.argument("userParam3");
        if (str3 != null) {
            event.addParameter("USER_PARAM3", str3);
            int i5 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 % 3;
            }
        }
        String str4 = (String) p0.argument("userParam4");
        if (str4 != null) {
            int i7 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            event.addParameter("USER_PARAM4", str4);
        }
        String str5 = (String) p0.argument("sessionID");
        if (str5 != null) {
            int i9 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                event.addParameter(MigrationConstants.V5.Target.SESSION_ID, str5);
                throw null;
            }
            event.addParameter(MigrationConstants.V5.Target.SESSION_ID, str5);
        }
        event.sendEvent();
        p1.success(Boolean.TRUE);
        int i10 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
    }

    private final void ColorUtils(MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Context context = this.FlutterError;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            context = null;
        }
        String syncID = Heartbeat.getSyncID(context);
        Intrinsics.checkNotNullExpressionValue(syncID, "");
        result.success(syncID);
        int i5 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.IsEnabledMessageCompanion;
        if (methodChannel == null) {
            int i2 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Activity activity = p0.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "");
        this.IsEnabledMessage = activity;
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        IsEnabledMessageCompanion(1291090643, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1291090642, iIsEnabledMessage, new Object[]{this});
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int iIsEnabledMessage = CrashlyticsController.AnonymousClass5.IsEnabledMessage();
        IsEnabledMessageCompanion(-1882655660, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1882655660, iIsEnabledMessage, new Object[]{this, p0});
    }
}
