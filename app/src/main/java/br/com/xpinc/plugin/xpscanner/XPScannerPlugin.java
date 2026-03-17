package br.com.xpinc.plugin.xpscanner;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import br.com.xpinc.plugin.xpscanner.XPScannerResult;
import com.google.zxing.client.android.Intents;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001-B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0006J)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u0019\u0010\u001f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0006J\u0019\u0010\"\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010 J\u0019\u0010\u001f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b\u001f\u0010$J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b\n\u0010$R\u0018\u0010!\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010%R\u0016\u0010\"\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010'R\u0018\u0010\n\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010(R\u001d\u0010\u001f\u001a\u0004\u0018\u00010)8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001f\u0010,"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "p0", "", "ColorUtilsCompanion", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)Z", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "onReattachedToActivityForConfigChanges", "FlutterError", "(Landroid/content/Intent;)V", "IsEnabledMessageCompanion", "IsEnabledMessage", "", "(Ljava/lang/String;)V", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel$Result;", "Landroid/content/res/Resources;", "ColorUtils", "Lkotlin/Lazy;", "()Landroid/content/res/Resources;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPScannerPlugin implements FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0<Resources>() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerPlugin$resources$2
        private static int $ColorUtilsCompanion = 1;
        private static int $FlutterError;

        public final Resources IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = $FlutterError + 107;
            $ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ActivityPluginBinding activityPluginBindingFlutterError = XPScannerPlugin.FlutterError(this.IsEnabledMessage);
            if (activityPluginBindingFlutterError != null) {
                int i4 = $ColorUtilsCompanion + 31;
                $FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Activity activity = activityPluginBindingFlutterError.getActivity();
                if (activity != null) {
                    return activity.getResources();
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Resources invoke() {
            int i = 2 % 2;
            int i2 = $FlutterError + 117;
            $ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Resources resourcesIsEnabledMessage = IsEnabledMessage();
            int i4 = $FlutterError + 41;
            $ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 50 / 0;
            }
            return resourcesIsEnabledMessage;
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityPluginBinding IsEnabledMessageCompanion;
    private MethodChannel IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MethodChannel.Result ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i3) | i8)) | i9;
        int i11 = i4 | i;
        int i12 = (~(i3 | i8)) | i9;
        int i13 = i4 + i + i2 + (1258674323 * i5) + ((-126594725) * i6);
        int i14 = i13 * i13;
        int i15 = ((-1449289074) * i4) + 1954676736 + ((-212912869) * i) + (i10 * (-1236376205)) + (i11 * (-1236376205)) + ((-1236376205) * i12) + (1609302016 * i2) + (881065984 * i5) + ((-991690752) * i6) + ((-541982720) * i14);
        int i16 = ((i4 * (-1656160718)) - 817430035) + (i * (-1656161339)) + (i10 * 621) + (i11 * 621) + (i12 * 621) + (i2 * (-1656160097)) + (i5 * (-2121497779)) + (i6 * 1378977669) + (i14 * (-275906560));
        int i17 = i15 + (i16 * i16 * (-372375552));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public static final /* synthetic */ ActivityPluginBinding FlutterError(XPScannerPlugin xPScannerPlugin) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 69;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ActivityPluginBinding activityPluginBinding = xPScannerPlugin.IsEnabledMessageCompanion;
        int i5 = i2 + 91;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return activityPluginBinding;
    }

    private final Resources FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (Resources) this.FlutterError.getValue();
        }
        int i3 = 78 / 0;
        return (Resources) this.FlutterError.getValue();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPScannerPlugin xPScannerPlugin = (XPScannerPlugin) objArr[0];
        ActivityPluginBinding activityPluginBinding = (ActivityPluginBinding) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(activityPluginBinding, "");
            IsEnabledMessage(-1493816796, new Object[]{xPScannerPlugin, activityPluginBinding}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1493816796, ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
            return null;
        }
        Intrinsics.checkNotNullParameter(activityPluginBinding, "");
        IsEnabledMessage(-1493816796, new Object[]{xPScannerPlugin, activityPluginBinding}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1493816796, ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(-1493816796, new Object[]{this, p0}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1493816796, ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
        int i4 = Messages_gKt + 87;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion();
        if (i3 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPScannerPlugin xPScannerPlugin = (XPScannerPlugin) objArr[0];
        ActivityPluginBinding activityPluginBinding = (ActivityPluginBinding) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        xPScannerPlugin.IsEnabledMessageCompanion = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(xPScannerPlugin);
        int i4 = Messages_gKt + 91;
        WakelockPlusApi = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityPluginBinding activityPluginBinding = this.IsEnabledMessageCompanion;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this);
        }
        this.IsEnabledMessageCompanion = null;
        int i4 = Messages_gKt + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        if (p0 != 49374) {
            int i2 = Messages_gKt + 49;
            WakelockPlusApi = i2 % 128;
            return i2 % 2 == 0;
        }
        if (p1 != -1) {
            int i3 = WakelockPlusApi + 75;
            int i4 = i3 % 128;
            Messages_gKt = i4;
            int i5 = i3 % 2;
            if (p1 == 0) {
                FlutterError(p2);
            } else {
                int i6 = i4 + 85;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                IsEnabledMessageCompanion();
                int i8 = Messages_gKt + 25;
                WakelockPlusApi = i8 % 128;
                int i9 = i8 % 2;
            }
        } else {
            IsEnabledMessage(p2);
        }
        return true;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "xpscanner");
        this.IsEnabledMessage = methodChannel;
        methodChannel.setMethodCallHandler(this);
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPScannerPlugin xPScannerPlugin = (XPScannerPlugin) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter((FlutterPlugin.FlutterPluginBinding) objArr[1], "");
        MethodChannel methodChannel = xPScannerPlugin.IsEnabledMessage;
        Object obj = null;
        if (methodChannel == null) {
            int i2 = WakelockPlusApi + 3;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        int i4 = Messages_gKt + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion = p1;
        String str = (String) p0.argument("actionDeeplink");
        if (p0.method.equals("scanBarcode")) {
            FlutterError(str);
            return;
        }
        if (!p0.method.equals("scanQRCode")) {
            p1.notImplemented();
            return;
        }
        int i4 = Messages_gKt + 43;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            ColorUtilsCompanion(str);
        } else {
            ColorUtilsCompanion(str);
            int i5 = 54 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding r1 = r4.IsEnabledMessageCompanion
            if (r1 == 0) goto L28
            int r2 = br.com.xpinc.plugin.xpscanner.XPScannerPlugin.WakelockPlusApi
            int r2 = r2 + 53
            int r3 = r2 % 128
            br.com.xpinc.plugin.xpscanner.XPScannerPlugin.Messages_gKt = r3
            int r2 = r2 % r0
            android.app.Activity r1 = r1.getActivity()
            if (r1 == 0) goto L28
            br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$Companion_ r2 = br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity.INSTANCE
            r2 = r1
            android.content.Context r2 = (android.content.Context) r2
            android.content.Intent r5 = br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity.Companion.ColorUtils(r2, r5)
            r2 = 49374(0xc0de, float:6.9188E-41)
            r1.startActivityForResult(r5, r2)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            goto L32
        L28:
            int r5 = br.com.xpinc.plugin.xpscanner.XPScannerPlugin.Messages_gKt
            int r5 = r5 + 97
            int r1 = r5 % 128
            br.com.xpinc.plugin.xpscanner.XPScannerPlugin.WakelockPlusApi = r1
            int r5 = r5 % r0
            r5 = 0
        L32:
            if (r5 != 0) goto L37
            r4.IsEnabledMessageCompanion()
        L37:
            int r5 = br.com.xpinc.plugin.xpscanner.XPScannerPlugin.Messages_gKt
            int r5 = r5 + 113
            int r1 = r5 % 128
            br.com.xpinc.plugin.xpscanner.XPScannerPlugin.WakelockPlusApi = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.XPScannerPlugin.FlutterError(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding r1 = r5.IsEnabledMessageCompanion
            r2 = 0
            if (r1 == 0) goto L2f
            int r3 = br.com.xpinc.plugin.xpscanner.XPScannerPlugin.WakelockPlusApi
            int r3 = r3 + 67
            int r4 = r3 % 128
            br.com.xpinc.plugin.xpscanner.XPScannerPlugin.Messages_gKt = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L2b
            android.app.Activity r1 = r1.getActivity()
            if (r1 == 0) goto L2f
            br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$Companion_ r0 = br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity.INSTANCE
            r0 = r1
            android.content.Context r0 = (android.content.Context) r0
            android.content.Intent r6 = br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity.Companion.IsEnabledMessage(r0, r6)
            r0 = 49374(0xc0de, float:6.9188E-41)
            r1.startActivityForResult(r6, r0)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L38
        L2b:
            r1.getActivity()
            throw r2
        L2f:
            int r6 = br.com.xpinc.plugin.xpscanner.XPScannerPlugin.Messages_gKt
            int r6 = r6 + 5
            int r1 = r6 % 128
            br.com.xpinc.plugin.xpscanner.XPScannerPlugin.WakelockPlusApi = r1
            int r6 = r6 % r0
        L38:
            if (r2 != 0) goto L3d
            r5.IsEnabledMessageCompanion()
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.XPScannerPlugin.ColorUtilsCompanion(java.lang.String):void");
    }

    private final void IsEnabledMessage(Intent p0) {
        String stringExtra;
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null || (stringExtra = p0.getStringExtra("code")) == null) {
            stringExtra = "";
        }
        Serializable serializableExtra = p0 != null ? p0.getSerializableExtra("actionFeedback") : null;
        XPScannerResult xPScannerResultIsEnabledMessage = new XPScannerResult.Builder().IsEnabledMessage(stringExtra).IsEnabledMessageCompanion(serializableExtra instanceof XPScannerActionFeedback ? (XPScannerActionFeedback) serializableExtra : null).IsEnabledMessageCompanion(true).IsEnabledMessage();
        MethodChannel.Result result = this.ColorUtilsCompanion;
        if (result != null) {
            int i4 = WakelockPlusApi + 69;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            result.success(xPScannerResultIsEnabledMessage.ColorUtilsCompanion());
            if (i5 != 0) {
                throw null;
            }
        }
    }

    private final void FlutterError(Intent p0) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Serializable serializableExtra;
        XPScannerErrorType xPScannerErrorType;
        int i = 2 % 2;
        if (p0 != null) {
            boolValueOf = Boolean.valueOf(p0.getBooleanExtra(Intents.Scan.TIMEOUT, false));
        } else {
            int i2 = WakelockPlusApi + 1;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 3;
            }
            boolValueOf = null;
        }
        if (p0 != null) {
            boolValueOf2 = Boolean.valueOf(p0.getBooleanExtra(Intents.Scan.MISSING_CAMERA_PERMISSION, false));
            int i4 = Messages_gKt + 49;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else {
            boolValueOf2 = null;
        }
        Boolean boolValueOf3 = p0 != null ? Boolean.valueOf(p0.getBooleanExtra("invalidBarcodeSize", false)) : null;
        Boolean boolValueOf4 = p0 != null ? Boolean.valueOf(p0.getBooleanExtra("runtimeError", false)) : null;
        if (p0 != null) {
            serializableExtra = p0.getSerializableExtra("actionFeedback");
        } else {
            int i6 = WakelockPlusApi + 117;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            serializableExtra = null;
        }
        XPScannerActionFeedback xPScannerActionFeedback = (serializableExtra instanceof XPScannerActionFeedback) ^ true ? null : (XPScannerActionFeedback) serializableExtra;
        XPScannerResult.Builder builderIsEnabledMessageCompanion = new XPScannerResult.Builder().IsEnabledMessageCompanion(false);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            xPScannerErrorType = XPScannerErrorType.ColorUtils;
        } else if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) {
            xPScannerErrorType = XPScannerErrorType.FlutterError;
        } else if (Intrinsics.areEqual(boolValueOf3, Boolean.TRUE)) {
            xPScannerErrorType = XPScannerErrorType.IsEnabledMessage;
        } else if (Intrinsics.areEqual(boolValueOf4, Boolean.TRUE)) {
            int i8 = Messages_gKt + 81;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            xPScannerErrorType = XPScannerErrorType.IsEnabledMessageCompanion;
        } else {
            xPScannerErrorType = XPScannerErrorType.ColorUtilsCompanion;
        }
        XPScannerResult xPScannerResultIsEnabledMessage = builderIsEnabledMessageCompanion.FlutterError(xPScannerErrorType).IsEnabledMessageCompanion(xPScannerActionFeedback).IsEnabledMessage();
        MethodChannel.Result result = this.ColorUtilsCompanion;
        if (result != null) {
            result.success(xPScannerResultIsEnabledMessage.ColorUtilsCompanion());
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        MethodChannel.Result result = this.ColorUtilsCompanion;
        if (result != null) {
            int i2 = WakelockPlusApi + 83;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Resources resourcesFlutterError = FlutterError();
            result.error("ScanErrorCode", resourcesFlutterError != null ? resourcesFlutterError.getString(R.string.FlutterError) : null, null);
        }
        int i4 = Messages_gKt + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        IsEnabledMessage(163163396, new Object[]{this, p0}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -163163395, ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        IsEnabledMessage(-214854666, new Object[]{this, p0}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 214854668, ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    private final void ColorUtilsCompanion(ActivityPluginBinding p0) {
        IsEnabledMessage(-1493816796, new Object[]{this, p0}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1493816796, ObservableMap.ColorUtils(), ObservableMap.ColorUtils());
    }

    static {
        int i = FlutterError + 7;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
