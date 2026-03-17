package com.pichillilorenzo.flutter_inappwebview_android.proxy;

import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.WebViewFeature;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.ProxyRuleExt;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class ProxyManager extends ChannelDelegateImpl {
    protected static final String LOG_TAG = "ProxyManager";
    public static final String METHOD_CHANNEL_NAME = "com.pichillilorenzo/flutter_inappwebview_proxycontroller";
    public static ProxyController proxyController;
    public InAppWebViewFlutterPlugin plugin;

    private void setProxyOverride(ProxySettings proxySettings, final MethodChannel.Result result) {
        if (proxyController != null) {
            ProxyConfig.Builder builder = new ProxyConfig.Builder();
            Iterator<String> it = proxySettings.bypassRules.iterator();
            while (it.hasNext()) {
                builder.ColorUtilsCompanion.add(it.next());
            }
            Iterator<String> it2 = proxySettings.directs.iterator();
            while (it2.hasNext()) {
                builder.IsEnabledMessage.add(new ProxyConfig.ProxyRule(it2.next(), "direct://"));
            }
            for (ProxyRuleExt proxyRuleExt : proxySettings.proxyRules) {
                if (proxyRuleExt.getSchemeFilter() != null) {
                    String url = proxyRuleExt.getUrl();
                    builder.IsEnabledMessage.add(new ProxyConfig.ProxyRule(proxyRuleExt.getSchemeFilter(), url));
                } else {
                    builder.IsEnabledMessage.add(new ProxyConfig.ProxyRule(proxyRuleExt.getUrl()));
                }
            }
            Boolean bool = proxySettings.bypassSimpleHostnames;
            if (bool != null && bool.booleanValue()) {
                builder.ColorUtilsCompanion.add("<local>");
            }
            Boolean bool2 = proxySettings.removeImplicitRules;
            if (bool2 != null && bool2.booleanValue()) {
                builder.ColorUtilsCompanion.add("<-loopback>");
            }
            if (proxySettings.reverseBypassEnabled != null && WebViewFeature.FlutterError("PROXY_OVERRIDE_REVERSE_BYPASS")) {
                builder.ColorUtils = proxySettings.reverseBypassEnabled.booleanValue();
            }
            proxyController.IsEnabledMessageCompanion(new ProxyConfig(builder.IsEnabledMessage, builder.ColorUtilsCompanion, builder.ColorUtils), new Executor() { // from class: com.pichillilorenzo.flutter_inappwebview_android.proxy.ProxyManager.1
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    runnable.run();
                }
            }, new Runnable() { // from class: com.pichillilorenzo.flutter_inappwebview_android.proxy.ProxyManager.2
                @Override // java.lang.Runnable
                public void run() {
                    result.success(Boolean.TRUE);
                }
            });
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        init();
        String str = methodCall.method;
        str.hashCode();
        if (str.equals("clearProxyOverride")) {
            if (proxyController != null) {
                clearProxyOverride(result);
                return;
            }
        } else if (!str.equals("setProxyOverride")) {
            result.notImplemented();
            return;
        } else if (proxyController != null) {
            HashMap map = (HashMap) methodCall.argument("settings");
            ProxySettings proxySettings = new ProxySettings();
            if (map != null) {
                proxySettings.parse2((Map<String, Object>) map);
            }
            setProxyOverride(proxySettings, result);
            return;
        }
        result.success(Boolean.FALSE);
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.plugin = null;
    }

    public static void init() {
        if (proxyController == null && WebViewFeature.FlutterError("PROXY_OVERRIDE")) {
            proxyController = ProxyController.IsEnabledMessage();
        }
    }

    private void clearProxyOverride(final MethodChannel.Result result) {
        ProxyController proxyController2 = proxyController;
        if (proxyController2 != null) {
            proxyController2.ColorUtilsCompanion(new Executor() { // from class: com.pichillilorenzo.flutter_inappwebview_android.proxy.ProxyManager.3
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    runnable.run();
                }
            }, new Runnable() { // from class: com.pichillilorenzo.flutter_inappwebview_android.proxy.ProxyManager.4
                @Override // java.lang.Runnable
                public void run() {
                    result.success(Boolean.TRUE);
                }
            });
        }
    }

    public ProxyManager(InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin) {
        super(new MethodChannel(inAppWebViewFlutterPlugin.messenger, METHOD_CHANNEL_NAME));
        this.plugin = inAppWebViewFlutterPlugin;
    }
}
