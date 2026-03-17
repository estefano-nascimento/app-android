package br.com.xpinc.plugin.digital_wallet;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import br.com.xp.components.XPValueSelectorView;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 22\u00020\u00012\u00020\u00022\u00020\u0003:\u00012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u0014R\u0016\u0010\b\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u001f\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\"\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0018\u0010%\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010*R\u0016\u0010\u001d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0018\u0010,\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00101"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/DigitalWalletPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "<init>", "()V", "", "p0", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)Z", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "IsEnabledMessageCompanion", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "FlutterError", "onReattachedToActivityForConfigChanges", "Landroid/app/Activity;", "ColorUtilsCompanion", "Landroid/app/Activity;", "Landroid/content/Context;", "IsEnabledMessage", "Landroid/content/Context;", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "Lbr/com/xpinc/plugin/digital_wallet/GooglePayWalletHandler;", "Lbr/com/xpinc/plugin/digital_wallet/GooglePayWalletHandler;", "Z", "WakelockPlusApi", "Lio/flutter/plugin/common/MethodChannel$Result;", "Messages_gKt", "ToggleMessageCompanion", "Lbr/com/xpinc/plugin/digital_wallet/SamsungPayWalletHandler;", "Lbr/com/xpinc/plugin/digital_wallet/SamsungPayWalletHandler;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DigitalWalletPlugin implements FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private GooglePayWalletHandler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Activity ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Context FlutterError;
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private MethodChannel ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private SamsungPayWalletHandler WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private MethodChannel.Result Messages_gKt;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~i2;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i2 | i8 | i5)) | (~(i7 | i)) | (~(i10 | i7));
        int i14 = i5 + i + i4 + ((-1336646162) * i3) + (1706069763 * i6);
        int i15 = i14 * i14;
        int i16 = ((i5 * (-1709230891)) - 203685888) + ((-1709230891) * i) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i4) + ((-602931200) * i3) + ((-1331167232) * i6) + ((-1604583424) * i15);
        int i17 = ((i5 * 112646815) - 831444653) + (i * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i4 * 112647075) + (i3 * (-2078048118)) + (i6 * (-2015059991)) + (i15 * (-829161472));
        return i16 + ((i17 * i17) * (-1266417664)) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    private static final void ColorUtils(DigitalWalletPlugin digitalWalletPlugin, MethodCall methodCall, MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalWalletPlugin, "");
        Intrinsics.checkNotNullParameter(methodCall, "");
        Intrinsics.checkNotNullParameter(result, "");
        digitalWalletPlugin.Messages_gKt = result;
        digitalWalletPlugin.IsEnabledMessageCompanion = false;
        digitalWalletPlugin.IsEnabledMessageCompanion(methodCall, result);
        int i4 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        this.FlutterError = applicationContext;
        this.ColorUtilsCompanion = new MethodChannel(p0.getBinaryMessenger(), "google_pay_wallet");
        this.ToggleMessageCompanion = new MethodChannel(p0.getBinaryMessenger(), "samsung_pay_wallet");
        MethodChannel methodChannel = this.ColorUtilsCompanion;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 103;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    DigitalWalletPlugin.IsEnabledMessage(this.ColorUtils, methodCall, result);
                    int i5 = IsEnabledMessageCompanion + 65;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
        }
        MethodChannel methodChannel2 = this.ToggleMessageCompanion;
        if (methodChannel2 != null) {
            methodChannel2.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 21;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    DigitalWalletPlugin.FlutterError(this.ColorUtilsCompanion, methodCall, result);
                    if (i4 == 0) {
                        throw null;
                    }
                }
            });
        }
        int i2 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalWalletPlugin digitalWalletPlugin = (DigitalWalletPlugin) objArr[0];
        MethodCall methodCall = (MethodCall) objArr[1];
        MethodChannel.Result result = (MethodChannel.Result) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalWalletPlugin, "");
            Intrinsics.checkNotNullParameter(methodCall, "");
            Intrinsics.checkNotNullParameter(result, "");
            digitalWalletPlugin.Messages_gKt = result;
        } else {
            Intrinsics.checkNotNullParameter(digitalWalletPlugin, "");
            Intrinsics.checkNotNullParameter(methodCall, "");
            Intrinsics.checkNotNullParameter(result, "");
            digitalWalletPlugin.Messages_gKt = result;
        }
        digitalWalletPlugin.IsEnabledMessageCompanion = false;
        digitalWalletPlugin.FlutterError(methodCall, result);
        int i3 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 36 / 0;
        }
        return null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.ColorUtilsCompanion;
        Object obj = null;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        MethodChannel methodChannel2 = this.ToggleMessageCompanion;
        if (methodChannel2 != null) {
            int i2 = WakelockPlusApiCompanion + 7;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            methodChannel2.setMethodCallHandler(null);
        }
        int i4 = ToggleMessage + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Activity activity = p0.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "");
        this.ColorUtils = activity;
        p0.addActivityResultListener(this);
        int i4 = ToggleMessage + 43;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        GooglePayWalletHandler googlePayWalletHandler = this.IsEnabledMessage;
        if (googlePayWalletHandler != null) {
            googlePayWalletHandler.IsEnabledMessage();
        }
        SamsungPayWalletHandler samsungPayWalletHandler = this.WakelockPlusApi;
        if (samsungPayWalletHandler != null) {
            int i3 = ToggleMessage + 55;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            SamsungPayWalletHandler.IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 15719897, -15719892, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
            int i5 = ToggleMessage + 87;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalWalletPlugin digitalWalletPlugin = (DigitalWalletPlugin) objArr[0];
        ActivityPluginBinding activityPluginBinding = (ActivityPluginBinding) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(activityPluginBinding, "");
            Activity activity = activityPluginBinding.getActivity();
            Intrinsics.checkNotNullExpressionValue(activity, "");
            digitalWalletPlugin.ColorUtils = activity;
            activityPluginBinding.addActivityResultListener(digitalWalletPlugin);
            return null;
        }
        Intrinsics.checkNotNullParameter(activityPluginBinding, "");
        Activity activity2 = activityPluginBinding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity2, "");
        digitalWalletPlugin.ColorUtils = activity2;
        activityPluginBinding.addActivityResultListener(digitalWalletPlugin);
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int i = 2 % 2;
        GooglePayWalletHandler googlePayWalletHandler = this.IsEnabledMessage;
        if (googlePayWalletHandler != null) {
            int i2 = WakelockPlusApiCompanion + 35;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            googlePayWalletHandler.IsEnabledMessage();
        }
        SamsungPayWalletHandler samsungPayWalletHandler = this.WakelockPlusApi;
        if (samsungPayWalletHandler != null) {
            SamsungPayWalletHandler.IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 15719897, -15719892, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
        }
        int i4 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int p0, int p1, Intent p2) {
        MethodChannel.Result result;
        if (p0 != 1123 && p0 != 1323 && p0 != 1345 && p0 != 1350) {
            return false;
        }
        synchronized (this) {
            if (this.IsEnabledMessageCompanion || (result = this.Messages_gKt) == null) {
                Unit unit = Unit.INSTANCE;
            } else {
                try {
                    if (p1 == -1) {
                        result.success(Boolean.TRUE);
                    } else {
                        result.success(Boolean.FALSE);
                    }
                    this.IsEnabledMessageCompanion = true;
                } catch (IllegalStateException unused) {
                    this.IsEnabledMessageCompanion = true;
                }
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return true;
    }

    private final void IsEnabledMessageCompanion(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        GooglePayWalletHandler googlePayWalletHandler = this.IsEnabledMessage;
        Object obj = null;
        if (googlePayWalletHandler != null) {
            int i2 = WakelockPlusApiCompanion + 73;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                googlePayWalletHandler.IsEnabledMessage();
                throw null;
            }
            googlePayWalletHandler.IsEnabledMessage();
        }
        Context context = this.FlutterError;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            context = null;
        }
        Activity activity = this.ColorUtils;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activity = null;
        }
        this.IsEnabledMessage = new GooglePayWalletHandler(context, activity);
        String str = p0.method;
        if (str != null) {
            int i3 = WakelockPlusApiCompanion + 57;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            switch (str.hashCode()) {
                case -1223994536:
                    if (str.equals("removeCardChangeListener")) {
                        int i5 = ToggleMessage;
                        int i6 = i5 + 11;
                        WakelockPlusApiCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        GooglePayWalletHandler googlePayWalletHandler2 = this.IsEnabledMessage;
                        if (googlePayWalletHandler2 != null) {
                            int i8 = i5 + 125;
                            WakelockPlusApiCompanion = i8 % 128;
                            int i9 = i8 % 2;
                            GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), -1647879859, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{googlePayWalletHandler2}, LocalStorageInjector.ColorUtilsCompanion(), 1647879866);
                            return;
                        }
                        return;
                    }
                    break;
                case -1149096111:
                    if (str.equals("addCard")) {
                        int i10 = ToggleMessage + 59;
                        WakelockPlusApiCompanion = i10 % 128;
                        int i11 = i10 % 2;
                        GooglePayWalletHandler googlePayWalletHandler3 = this.IsEnabledMessage;
                        if (googlePayWalletHandler3 != null) {
                            GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 192763964, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{googlePayWalletHandler3, p0, p1}, LocalStorageInjector.ColorUtilsCompanion(), -192763961);
                            return;
                        }
                        return;
                    }
                    break;
                case -1146936274:
                    if (str.equals("activateApp")) {
                        GooglePayWalletHandler googlePayWalletHandler4 = this.IsEnabledMessage;
                        if (googlePayWalletHandler4 != null) {
                            googlePayWalletHandler4.ColorUtils();
                            return;
                        }
                        return;
                    }
                    break;
                case -1132128498:
                    if (str.equals("deleteToken")) {
                        GooglePayWalletHandler googlePayWalletHandler5 = this.IsEnabledMessage;
                        if (googlePayWalletHandler5 != null) {
                            googlePayWalletHandler5.IsEnabledMessage(p0);
                            return;
                        }
                        return;
                    }
                    break;
                case -1113183417:
                    if (str.equals("finishPreviousAddCard")) {
                        GooglePayWalletHandler googlePayWalletHandler6 = this.IsEnabledMessage;
                        if (googlePayWalletHandler6 != null) {
                            googlePayWalletHandler6.IsEnabledMessageCompanion(p0);
                            return;
                        }
                        return;
                    }
                    break;
                case -832098791:
                    if (str.equals("getWalletSdkInfo")) {
                        GooglePayWalletHandler googlePayWalletHandler7 = this.IsEnabledMessage;
                        if (googlePayWalletHandler7 != null) {
                            int i12 = WakelockPlusApiCompanion + 9;
                            ToggleMessage = i12 % 128;
                            int i13 = i12 % 2;
                            GooglePayWalletHandler.IsEnabledMessage(LocalStorageInjector.ColorUtilsCompanion(), 1302934773, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{googlePayWalletHandler7, p0, p1}, LocalStorageInjector.ColorUtilsCompanion(), -1302934772);
                            return;
                        }
                        return;
                    }
                    break;
                case -814212170:
                    if (str.equals("setCardChangeListener")) {
                        GooglePayWalletHandler googlePayWalletHandler8 = this.IsEnabledMessage;
                        if (googlePayWalletHandler8 != null) {
                            googlePayWalletHandler8.FlutterError();
                            return;
                        }
                        return;
                    }
                    break;
                case 1029101134:
                    if (str.equals("setManualProvisionResponse")) {
                        GooglePayWalletHandler googlePayWalletHandler9 = this.IsEnabledMessage;
                        if (googlePayWalletHandler9 != null) {
                            GooglePayWalletHandler.IsEnabledMessageCompanion(googlePayWalletHandler9);
                            return;
                        }
                        return;
                    }
                    break;
                case 1082974013:
                    if (str.equals("setCardAsDefault")) {
                        int i14 = ToggleMessage + 27;
                        int i15 = i14 % 128;
                        WakelockPlusApiCompanion = i15;
                        if (i14 % 2 == 0) {
                            obj.hashCode();
                            throw null;
                        }
                        GooglePayWalletHandler googlePayWalletHandler10 = this.IsEnabledMessage;
                        if (googlePayWalletHandler10 != null) {
                            int i16 = i15 + 29;
                            ToggleMessage = i16 % 128;
                            if (i16 % 2 == 0) {
                                googlePayWalletHandler10.ColorUtils(p0);
                                return;
                            } else {
                                googlePayWalletHandler10.ColorUtils(p0);
                                throw null;
                            }
                        }
                        return;
                    }
                    break;
                case 1897565291:
                    if (str.equals("checkActiveToken")) {
                        int i17 = ToggleMessage + 21;
                        int i18 = i17 % 128;
                        WakelockPlusApiCompanion = i18;
                        int i19 = i17 % 2;
                        GooglePayWalletHandler googlePayWalletHandler11 = this.IsEnabledMessage;
                        if (googlePayWalletHandler11 != null) {
                            int i20 = i18 + 47;
                            ToggleMessage = i20 % 128;
                            if (i20 % 2 == 0) {
                                googlePayWalletHandler11.ColorUtilsCompanion(p0);
                                return;
                            } else {
                                googlePayWalletHandler11.ColorUtilsCompanion(p0);
                                throw null;
                            }
                        }
                        return;
                    }
                    break;
            }
        }
        p1.notImplemented();
    }

    private final void FlutterError(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        SamsungPayWalletHandler samsungPayWalletHandler = this.WakelockPlusApi;
        if (samsungPayWalletHandler != null) {
            SamsungPayWalletHandler.IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 15719897, -15719892, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
        }
        String str = (String) p0.argument("brand");
        Object obj = null;
        if (str == null) {
            int i2 = ToggleMessage + 93;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str = "xp";
        }
        Context context = this.FlutterError;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            context = null;
        }
        Activity activity = this.ColorUtils;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activity = null;
        }
        this.WakelockPlusApi = new SamsungPayWalletHandler(context, activity, str);
        String str2 = p0.method;
        if (str2 != null) {
            int i3 = ToggleMessage + 19;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            switch (str2.hashCode()) {
                case -1949226856:
                    if (str2.equals("updateApp")) {
                        SamsungPayWalletHandler samsungPayWalletHandler2 = this.WakelockPlusApi;
                        if (samsungPayWalletHandler2 != null) {
                            int i5 = ToggleMessage + 21;
                            WakelockPlusApiCompanion = i5 % 128;
                            if (i5 % 2 != 0) {
                                samsungPayWalletHandler2.IsEnabledMessageCompanion();
                                return;
                            } else {
                                samsungPayWalletHandler2.IsEnabledMessageCompanion();
                                int i6 = 46 / 0;
                                return;
                            }
                        }
                        return;
                    }
                    break;
                case -1149096111:
                    if (str2.equals("addCard")) {
                        int i7 = WakelockPlusApiCompanion + 3;
                        ToggleMessage = i7 % 128;
                        if (i7 % 2 != 0) {
                            obj.hashCode();
                            throw null;
                        }
                        SamsungPayWalletHandler samsungPayWalletHandler3 = this.WakelockPlusApi;
                        if (samsungPayWalletHandler3 != null) {
                            SamsungPayWalletHandler.IsEnabledMessageCompanion(BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{samsungPayWalletHandler3, p0, p1}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1020671097, -1020671095, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
                            return;
                        }
                        return;
                    }
                    break;
                case -1146936274:
                    if (!(!str2.equals("activateApp"))) {
                        SamsungPayWalletHandler samsungPayWalletHandler4 = this.WakelockPlusApi;
                        if (samsungPayWalletHandler4 != null) {
                            samsungPayWalletHandler4.ColorUtils();
                            return;
                        }
                        return;
                    }
                    break;
                case -832098791:
                    if (str2.equals("getWalletSdkInfo")) {
                        SamsungPayWalletHandler samsungPayWalletHandler5 = this.WakelockPlusApi;
                        if (samsungPayWalletHandler5 != null) {
                            samsungPayWalletHandler5.IsEnabledMessageCompanion(p0, p1);
                            return;
                        }
                        return;
                    }
                    break;
                case -203790342:
                    if (str2.equals("getServiceId")) {
                        p1.success(ColorUtils(str));
                        return;
                    }
                    break;
                case 1029101134:
                    if (str2.equals("setManualProvisionResponse")) {
                        int i8 = ToggleMessage;
                        int i9 = i8 + 125;
                        WakelockPlusApiCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        SamsungPayWalletHandler samsungPayWalletHandler6 = this.WakelockPlusApi;
                        if (samsungPayWalletHandler6 != null) {
                            int i11 = i8 + 59;
                            WakelockPlusApiCompanion = i11 % 128;
                            if (i11 % 2 != 0) {
                                samsungPayWalletHandler6.IsEnabledMessage();
                                return;
                            } else {
                                samsungPayWalletHandler6.IsEnabledMessage();
                                obj.hashCode();
                                throw null;
                            }
                        }
                        return;
                    }
                    break;
                case 1897565291:
                    if (str2.equals("checkActiveToken")) {
                        SamsungPayWalletHandler samsungPayWalletHandler7 = this.WakelockPlusApi;
                        if (samsungPayWalletHandler7 != null) {
                            samsungPayWalletHandler7.ColorUtilsCompanion();
                            int i12 = WakelockPlusApiCompanion + 7;
                            ToggleMessage = i12 % 128;
                            if (i12 % 2 != 0) {
                                int i13 = 17 / 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        p1.notImplemented();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String ColorUtils(java.lang.String r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = r3.hashCode()
            r2 = 1
            switch(r1) {
                case -1711722451: goto L5f;
                case -1479514110: goto L43;
                case -1402033540: goto L36;
                case 3832: goto L30;
                case 117686: goto L1b;
                case 3500259: goto L18;
                case 94746189: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L6b
        Lc:
            java.lang.String r1 = "clear"
            boolean r3 = r3.equals(r1)
            r3 = r3 ^ r2
            if (r3 == r2) goto L6b
            java.lang.String r3 = "29f05373be274242bb59d9"
            goto L6d
        L18:
            java.lang.String r1 = "rico"
            goto L32
        L1b:
            java.lang.String r1 = "whg"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L2d
            int r3 = br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin.WakelockPlusApiCompanion
            int r3 = r3 + 125
            int r1 = r3 % 128
            br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin.ToggleMessage = r1
            int r3 = r3 % r0
            goto L6b
        L2d:
            java.lang.String r3 = "7e69164476cc4a5bbda534"
            goto L6d
        L30:
            java.lang.String r1 = "xp"
        L32:
            r3.equals(r1)
            goto L6b
        L36:
            java.lang.String r1 = "azimut"
            boolean r3 = r3.equals(r1)
            r3 = r3 ^ r2
            if (r3 == 0) goto L40
            goto L6b
        L40:
            java.lang.String r3 = "5eac4c8b9ee04fe3acf043"
            goto L6d
        L43:
            java.lang.String r1 = "xpempresas"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L5c
            int r3 = br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin.WakelockPlusApiCompanion
            int r3 = r3 + 123
            int r1 = r3 % 128
            br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin.ToggleMessage = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L57
            goto L6b
        L57:
            r3 = 0
            r3.hashCode()
            throw r3
        L5c:
            java.lang.String r3 = "87f98fce040e4140b0a34b"
            goto L6d
        L5f:
            java.lang.String r1 = "montebravo"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L68
            goto L6b
        L68:
            java.lang.String r3 = "4c04567b731948d59c951f"
            goto L6d
        L6b:
            java.lang.String r3 = "c49d484108ea465cbf66e8"
        L6d:
            int r1 = br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin.WakelockPlusApiCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin.ToggleMessage = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.digital_wallet.DigitalWalletPlugin.ColorUtils(java.lang.String):java.lang.String");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/DigitalWalletPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        ColorUtils(-754750580, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 754750581, new Object[]{this, p0}, XPValueSelectorView.FlutterError());
    }

    private static final void IsEnabledMessageCompanion(DigitalWalletPlugin digitalWalletPlugin, MethodCall methodCall, MethodChannel.Result result) {
        ColorUtils(848463219, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -848463219, new Object[]{digitalWalletPlugin, methodCall, result}, XPValueSelectorView.FlutterError());
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(DigitalWalletPlugin digitalWalletPlugin, MethodCall methodCall, MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(digitalWalletPlugin, methodCall, result);
        int i4 = WakelockPlusApiCompanion + 99;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(DigitalWalletPlugin digitalWalletPlugin, MethodCall methodCall, MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(848463219, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -848463219, new Object[]{digitalWalletPlugin, methodCall, result}, XPValueSelectorView.FlutterError());
        } else {
            ColorUtils(848463219, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -848463219, new Object[]{digitalWalletPlugin, methodCall, result}, XPValueSelectorView.FlutterError());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
