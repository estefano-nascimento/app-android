package com.pichillilorenzo.flutter_inappwebview_android.headless_in_app_webview;

import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class HeadlessWebViewChannelDelegate extends ChannelDelegateImpl {
    private HeadlessInAppWebView headlessWebView;

    public void onWebViewCreated() {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.invokeMethod("onWebViewCreated", new HashMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r6, io.flutter.plugin.common.MethodChannel.Result r7) {
        /*
            r5 = this;
            java.lang.String r0 = r6.method
            r0.hashCode()
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = -75151241(0xfffffffffb854877, float:-1.3840905E36)
            r3 = 2
            r4 = 1
            if (r1 == r2) goto L32
            r2 = 1671767583(0x63a5261f, float:6.0929194E21)
            if (r1 == r2) goto L28
            r2 = 1984958339(0x76500f83, float:1.05499254E33)
            if (r1 == r2) goto L1e
            goto L3c
        L1e:
            java.lang.String r1 = "setSize"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3c
            r0 = r3
            goto L3d
        L28:
            java.lang.String r1 = "dispose"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3c
            r0 = r4
            goto L3d
        L32:
            java.lang.String r1 = "getSize"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3c
            r0 = 0
            goto L3d
        L3c:
            r0 = -1
        L3d:
            if (r0 == 0) goto L6f
            if (r0 == r4) goto L5f
            if (r0 == r3) goto L47
            r7.notImplemented()
            return
        L47:
            com.pichillilorenzo.flutter_inappwebview_android.headless_in_app_webview.HeadlessInAppWebView r0 = r5.headlessWebView
            if (r0 == 0) goto L69
            java.lang.String r0 = "size"
            java.lang.Object r6 = r6.argument(r0)
            java.util.Map r6 = (java.util.Map) r6
            com.pichillilorenzo.flutter_inappwebview_android.types.Size2D r6 = com.pichillilorenzo.flutter_inappwebview_android.types.Size2D.fromMap(r6)
            if (r6 == 0) goto L66
            com.pichillilorenzo.flutter_inappwebview_android.headless_in_app_webview.HeadlessInAppWebView r0 = r5.headlessWebView
            r0.setSize(r6)
            goto L66
        L5f:
            com.pichillilorenzo.flutter_inappwebview_android.headless_in_app_webview.HeadlessInAppWebView r6 = r5.headlessWebView
            if (r6 == 0) goto L69
            r6.dispose()
        L66:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L6b
        L69:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
        L6b:
            r7.success(r6)
            return
        L6f:
            com.pichillilorenzo.flutter_inappwebview_android.headless_in_app_webview.HeadlessInAppWebView r6 = r5.headlessWebView
            r0 = 0
            if (r6 == 0) goto L7e
            com.pichillilorenzo.flutter_inappwebview_android.types.Size2D r6 = r6.getSize()
            if (r6 == 0) goto L7e
            java.util.Map r0 = r6.toMap()
        L7e:
            r7.success(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.headless_in_app_webview.HeadlessWebViewChannelDelegate.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.headlessWebView = null;
    }

    public HeadlessWebViewChannelDelegate(HeadlessInAppWebView headlessInAppWebView, MethodChannel methodChannel) {
        super(methodChannel);
        this.headlessWebView = headlessInAppWebView;
    }
}
