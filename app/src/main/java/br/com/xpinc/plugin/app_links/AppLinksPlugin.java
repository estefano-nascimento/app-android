package br.com.xpinc.plugin.app_links;

import android.content.Intent;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u00019B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0007J\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0007J\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J#\u0010\u001f\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u00182\b\u0010\n\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020!2\u0006\u0010\n\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u0010J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u0010\u0014J\u001f\u0010'\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b)\u0010*R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010)\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010/R\u0018\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00100R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00101R\u0016\u00103\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00108\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00107R\u0018\u00102\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00100"}, d2 = {"Lbr/com/xpinc/plugin/app_links/AppLinksPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/PluginRegistry$NewIntentListener;", "<init>", "()V", "", "p0", "p1", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Intent;)Z", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "", "onCancel", "(Ljava/lang/Object;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "Lio/flutter/plugin/common/EventChannel$EventSink;", "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "onNewIntent", "onReattachedToActivityForConfigChanges", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Z", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "Lio/flutter/plugin/common/EventChannel;", "Lio/flutter/plugin/common/EventChannel;", "Lio/flutter/plugin/common/EventChannel$EventSink;", "Ljava/lang/String;", "Z", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApi", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "ToggleMessage", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppLinksPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, EventChannel.StreamHandler, ActivityAware, PluginRegistry.NewIntentListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private EventChannel.EventSink IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ActivityPluginBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private EventChannel ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private MethodChannel ToggleMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = i | i7 | (~i4);
        int i9 = ~i;
        int i10 = (~(i4 | i7)) | (~(i7 | i9));
        int i11 = i6 + i + i3 + ((-92689393) * i5) + (1942122663 * i2);
        int i12 = i11 * i11;
        int i13 = (((-665130586) * i6) - 357761024) + ((-674687396) * i) + (4778405 * i8) + (i9 * (-4778405)) + ((-4778405) * i10) + ((-669908992) * i3) + ((-1056047104) * i5) + ((-742522880) * i2) + ((-592117760) * i12);
        int i14 = (i6 * 1048061654) + 1366922925 + (i * 1048062268) + (i8 * (-307)) + (i9 * StatusLine.HTTP_TEMP_REDIRECT) + (i10 * StatusLine.HTTP_TEMP_REDIRECT) + (i3 * 1048061961) + (i5 * 439444615) + (i2 * (-1279783457)) + (i12 * 173867008);
        return i13 + ((i14 * i14) * (-1898250240)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/app_links/AppLinksPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "app_links/messages");
        this.ToggleMessage = methodChannel;
        methodChannel.setMethodCallHandler(this);
        EventChannel eventChannel = new EventChannel(p0.getBinaryMessenger(), "app_links/events");
        this.ColorUtils = eventChannel;
        eventChannel.setStreamHandler(this);
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.ToggleMessage;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        EventChannel eventChannel = this.ColorUtils;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCodec + 95;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            eventChannel = null;
        }
        eventChannel.setStreamHandler(null);
        this.IsEnabledMessageCompanion = null;
        this.WakelockPlusApiCompanion = false;
        this.ToggleMessageCompanion = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r4.equals("getInitialLink") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r4.equals("getInitialLink") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        r19.success(r17.FlutterError);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        return;
     */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r18, io.flutter.plugin.common.MethodChannel.Result r19) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.app_links.AppLinksPlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Intent intent;
        AppLinksPlugin appLinksPlugin = (AppLinksPlugin) objArr[0];
        ActivityPluginBinding activityPluginBinding = (ActivityPluginBinding) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activityPluginBinding, "");
            appLinksPlugin.ColorUtilsCompanion = activityPluginBinding;
            activityPluginBinding.addOnNewIntentListener(appLinksPlugin);
            intent = activityPluginBinding.getActivity().getIntent();
            int i3 = 86 / 0;
            if (intent == null) {
                return null;
            }
        } else {
            Intrinsics.checkNotNullParameter(activityPluginBinding, "");
            appLinksPlugin.ColorUtilsCompanion = activityPluginBinding;
            activityPluginBinding.addOnNewIntentListener(appLinksPlugin);
            intent = activityPluginBinding.getActivity().getIntent();
            if (intent == null) {
                return null;
            }
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        appLinksPlugin.IsEnabledMessageCompanion(intent);
        return null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 113;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = p0;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0;
        int i3 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 1;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        ActivityPluginBinding activityPluginBinding = this.ColorUtilsCompanion;
        if (activityPluginBinding != null) {
            int i5 = i3 + 49;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            activityPluginBinding.removeOnNewIntentListener(this);
            if (i6 == 0) {
                int i7 = 15 / 0;
            }
        }
        this.ColorUtilsCompanion = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        onDetachedFromActivity();
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        int i5 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 56 / 0;
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.NewIntentListener
    public final boolean onNewIntent(Intent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getData();
            return IsEnabledMessageCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.getData();
        int i3 = 62 / 0;
        return IsEnabledMessageCompanion(p0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onListen(java.lang.Object r6, io.flutter.plugin.common.EventChannel.EventSink r7) {
        /*
            r5 = this;
            r6 = 2
            int r0 = r6 % r6
            int r0 = br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCompanioncodec2
            int r1 = r0 + 53
            int r2 = r1 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCodec = r2
            int r1 = r1 % r6
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L19
            r5.IsEnabledMessageCompanion = r7
            r5.WakelockPlusApiCompanion = r3
            boolean r1 = r5.IsEnabledMessage
            if (r1 != 0) goto L46
            goto L23
        L19:
            r5.IsEnabledMessageCompanion = r7
            r5.WakelockPlusApiCompanion = r4
            boolean r1 = r5.IsEnabledMessage
            r1 = r1 ^ r4
            if (r1 == r4) goto L23
            goto L46
        L23:
            java.lang.String r1 = r5.FlutterError
            if (r1 == 0) goto L46
            int r0 = r0 + 27
            int r2 = r0 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCodec = r2
            int r0 = r0 % r6
            if (r0 != 0) goto L35
            r5.IsEnabledMessage = r3
            if (r7 == 0) goto L45
            goto L39
        L35:
            r5.IsEnabledMessage = r4
            if (r7 == 0) goto L45
        L39:
            r7.success(r1)
            int r7 = br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCodec
            int r7 = r7 + 125
            int r0 = r7 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCompanioncodec2 = r0
            int r7 = r7 % r6
        L45:
            return
        L46:
            java.lang.String r0 = r5.ToggleMessageCompanion
            if (r0 == 0) goto L5d
            int r2 = r2 + 75
            int r1 = r2 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCompanioncodec2 = r1
            int r2 = r2 % r6
            r1 = 0
            if (r2 != 0) goto L5c
            if (r7 == 0) goto L59
            r7.success(r0)
        L59:
            r5.ToggleMessageCompanion = r1
            goto L5d
        L5c:
            throw r1
        L5d:
            int r7 = br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCodec
            int r7 = r7 + 43
            int r0 = r7 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCompanioncodec2 = r0
            int r7 = r7 % r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.app_links.AppLinksPlugin.onListen(java.lang.Object, io.flutter.plugin.common.EventChannel$EventSink):void");
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = null;
        this.WakelockPlusApiCompanion = false;
        int i5 = i3 + 65;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
    }

    private final boolean IsEnabledMessageCompanion(Intent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 101;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        if (p0 == null) {
            int i5 = i2 + 11;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if ((p0.getFlags() & 1048576) != 1048576) {
            AppLinksHelper appLinksHelper = AppLinksHelper.INSTANCE;
            String strColorUtils = AppLinksHelper.ColorUtils(p0);
            String str = strColorUtils;
            if (str == null || StringsKt.isBlank(str)) {
                return false;
            }
            return FlutterError(strColorUtils, "intent");
        }
        int i7 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AppLinksPlugin appLinksPlugin = (AppLinksPlugin) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        appLinksPlugin.FlutterError(str, "external");
        int i4 = WakelockPlusApiCodec + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final boolean FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            if (!StringsKt.isBlank(p0)) {
                this.WakelockPlusApi = p0;
                if (this.FlutterError == null) {
                    this.FlutterError = p0;
                }
                return ColorUtilsCompanion(p0);
            }
            int i3 = WakelockPlusApiCodec + 107;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        StringsKt.isBlank(p0);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean ColorUtilsCompanion(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCodec
            int r2 = r1 + 61
            int r3 = r2 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCompanioncodec2 = r3
            int r2 = r2 % r0
            r3 = 1
            if (r2 == 0) goto L18
            boolean r2 = r6.WakelockPlusApiCompanion
            r4 = 55
            int r4 = r4 / 0
            if (r2 == 0) goto L37
            goto L1d
        L18:
            boolean r2 = r6.WakelockPlusApiCompanion
            r2 = r2 ^ r3
            if (r2 == r3) goto L37
        L1d:
            io.flutter.plugin.common.EventChannel$EventSink r2 = r6.IsEnabledMessageCompanion
            if (r2 == 0) goto L37
            int r4 = r1 + 71
            int r5 = r4 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCompanioncodec2 = r5
            int r4 = r4 % r0
            r6.IsEnabledMessage = r3
            if (r2 == 0) goto L39
            int r1 = r1 + 87
            int r4 = r1 % 128
            br.com.xpinc.plugin.app_links.AppLinksPlugin.WakelockPlusApiCompanioncodec2 = r4
            int r1 = r1 % r0
            r2.success(r7)
            goto L39
        L37:
            r6.ToggleMessageCompanion = r7
        L39:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.app_links.AppLinksPlugin.ColorUtilsCompanion(java.lang.String):boolean");
    }

    private void ColorUtils(String p0) {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        IsEnabledMessageCompanion(1703771003, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this, p0}, -1703771002);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        IsEnabledMessageCompanion(687805888, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this, p0}, -687805888);
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 97 / 0;
        }
    }
}
