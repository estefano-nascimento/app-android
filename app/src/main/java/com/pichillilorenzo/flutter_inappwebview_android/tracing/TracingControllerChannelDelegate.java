package com.pichillilorenzo.flutter_inappwebview_android.tracing;

import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public class TracingControllerChannelDelegate extends ChannelDelegateImpl {
    private TracingControllerManager tracingControllerManager;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r7, io.flutter.plugin.common.MethodChannel.Result r8) {
        /*
            r6 = this;
            com.pichillilorenzo.flutter_inappwebview_android.tracing.TracingControllerManager.init()
            androidx.webkit.TracingController r0 = com.pichillilorenzo.flutter_inappwebview_android.tracing.TracingControllerManager.tracingController
            java.lang.String r1 = r7.method
            r1.hashCode()
            r1.hashCode()
            int r2 = r1.hashCode()
            r3 = -1647175624(0xffffffff9dd21838, float:-5.561158E-21)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L37
            r3 = 3540994(0x360802, float:4.96199E-39)
            if (r2 == r3) goto L2d
            r3 = 109757538(0x68ac462, float:5.219839E-35)
            if (r2 == r3) goto L23
            goto L41
        L23:
            java.lang.String r2 = "start"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L41
            r1 = r4
            goto L42
        L2d:
            java.lang.String r2 = "stop"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L41
            r1 = r5
            goto L42
        L37:
            java.lang.String r2 = "isTracing"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L41
            r1 = 0
            goto L42
        L41:
            r1 = -1
        L42:
            if (r1 == 0) goto L9f
            java.lang.String r2 = "TRACING_CONTROLLER_BASIC_USAGE"
            if (r1 == r5) goto L70
            if (r1 == r4) goto L4e
            r8.notImplemented()
            return
        L4e:
            if (r0 == 0) goto Laa
            boolean r1 = androidx.webkit.WebViewFeature.FlutterError(r2)
            if (r1 == 0) goto Laa
            java.lang.String r1 = "settings"
            java.lang.Object r7 = r7.argument(r1)
            java.util.Map r7 = (java.util.Map) r7
            com.pichillilorenzo.flutter_inappwebview_android.tracing.TracingSettings r1 = new com.pichillilorenzo.flutter_inappwebview_android.tracing.TracingSettings
            r1.<init>()
            r1.parse2(r7)
            androidx.webkit.TracingConfig r7 = com.pichillilorenzo.flutter_inappwebview_android.tracing.TracingControllerManager.buildTracingConfig(r1)
            r0.IsEnabledMessageCompanion(r7)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            goto Lac
        L70:
            if (r0 == 0) goto Laa
            boolean r1 = androidx.webkit.WebViewFeature.FlutterError(r2)
            if (r1 == 0) goto Laa
            java.lang.String r1 = "filePath"
            java.lang.Object r7 = r7.argument(r1)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L8a
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.FileNotFoundException -> L88
            r1.<init>(r7)     // Catch: java.io.FileNotFoundException -> L88
            goto L8b
        L88:
            r7 = move-exception
            goto L9b
        L8a:
            r1 = 0
        L8b:
            java.util.concurrent.ExecutorService r7 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch: java.io.FileNotFoundException -> L88
            boolean r7 = r0.ColorUtilsCompanion(r1, r7)     // Catch: java.io.FileNotFoundException -> L88
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: java.io.FileNotFoundException -> L88
            r8.success(r7)     // Catch: java.io.FileNotFoundException -> L88
            return
        L9b:
            r7.printStackTrace()
            goto Laa
        L9f:
            if (r0 == 0) goto Laa
            boolean r7 = r0.IsEnabledMessage()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto Lac
        Laa:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
        Lac:
            r8.success(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.tracing.TracingControllerChannelDelegate.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.tracingControllerManager = null;
    }

    public TracingControllerChannelDelegate(TracingControllerManager tracingControllerManager, MethodChannel methodChannel) {
        super(methodChannel);
        this.tracingControllerManager = tracingControllerManager;
    }
}
