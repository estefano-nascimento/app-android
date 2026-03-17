package com.pichillilorenzo.flutter_inappwebview_android.webview.web_message;

import android.webkit.ValueCallback;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.pichillilorenzo.flutter_inappwebview_android.types.Disposable;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebMessageCompatExt;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebMessagePort;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebMessagePortCompatExt;
import com.pichillilorenzo.flutter_inappwebview_android.webview.InAppWebViewInterface;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebView;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class WebMessageChannel implements Disposable {
    protected static final String LOG_TAG = "WebMessageChannel";
    public static final String METHOD_CHANNEL_NAME_PREFIX = "com.pichillilorenzo/flutter_inappwebview_web_message_channel_";
    public WebMessageChannelChannelDelegate channelDelegate;
    public final List<WebMessagePortCompat> compatPorts;
    public String id;
    public final List<WebMessagePort> ports;
    public InAppWebViewInterface webView;

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("id", this.id);
        return map;
    }

    public void setWebMessageCallbackForInAppWebView(int i, MethodChannel.Result result) {
        if (this.webView == null || this.compatPorts.size() <= 0 || !WebViewFeature.FlutterError("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK")) {
            result.success(Boolean.TRUE);
            return;
        }
        try {
            this.compatPorts.get(i).ColorUtilsCompanion(new WebMessagePortCompat.WebMessageCallbackCompat() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.web_message.WebMessageChannel.2
                final /* synthetic */ int val$index;
                final /* synthetic */ WebMessageChannel val$webMessageChannel;

                @Override // androidx.webkit.WebMessagePortCompat.WebMessageCallbackCompat
                public void onMessage(WebMessagePortCompat webMessagePortCompat, WebMessageCompat webMessageCompat) {
                    super.onMessage(webMessagePortCompat, webMessageCompat);
                    webMessageChannel.onMessage(i, webMessageCompat != null ? WebMessageCompatExt.fromMapWebMessageCompat(webMessageCompat) : null);
                }

                AnonymousClass2(WebMessageChannel this, int i2) {
                    webMessageChannel = this;
                    i = i2;
                }
            });
            result.success(Boolean.TRUE);
        } catch (Exception e) {
            result.error(LOG_TAG, e.getMessage(), null);
        }
    }

    public void postMessageForInAppWebView(Integer num, WebMessageCompatExt webMessageCompatExt, MethodChannel.Result result) {
        if (this.webView == null || this.compatPorts.size() <= 0 || !WebViewFeature.FlutterError("WEB_MESSAGE_PORT_POST_MESSAGE")) {
            result.success(Boolean.TRUE);
            return;
        }
        WebMessagePortCompat webMessagePortCompat = this.compatPorts.get(num.intValue());
        ArrayList arrayList = new ArrayList();
        List<WebMessagePortCompatExt> ports = webMessageCompatExt.getPorts();
        if (ports != null) {
            for (WebMessagePortCompatExt webMessagePortCompatExt : ports) {
                WebMessageChannel webMessageChannel = this.webView.getWebMessageChannels().get(webMessagePortCompatExt.getWebMessageChannelId());
                if (webMessageChannel != null) {
                    arrayList.add(webMessageChannel.compatPorts.get(webMessagePortCompatExt.getIndex()));
                }
            }
        }
        Object data = webMessageCompatExt.getData();
        try {
            webMessagePortCompat.ColorUtilsCompanion((WebViewFeature.FlutterError("WEB_MESSAGE_ARRAY_BUFFER") && data != null && webMessageCompatExt.getType() == 1) ? new WebMessageCompat((byte[]) data, (WebMessagePortCompat[]) arrayList.toArray(new WebMessagePortCompat[0])) : new WebMessageCompat(data != null ? data.toString() : null, (WebMessagePortCompat[]) arrayList.toArray(new WebMessagePortCompat[0])));
            result.success(Boolean.TRUE);
        } catch (Exception e) {
            result.error(LOG_TAG, e.getMessage(), null);
        }
    }

    public void onMessage(int i, WebMessageCompatExt webMessageCompatExt) {
        WebMessageChannelChannelDelegate webMessageChannelChannelDelegate = this.channelDelegate;
        if (webMessageChannelChannelDelegate != null) {
            webMessageChannelChannelDelegate.onMessage(i, webMessageCompatExt);
        }
    }

    /* JADX INFO: renamed from: com.pichillilorenzo.flutter_inappwebview_android.webview.web_message.WebMessageChannel$1 */
    class AnonymousClass1 implements ValueCallback<String> {
        final /* synthetic */ ValueCallback val$callback;
        final /* synthetic */ WebMessageChannel val$webMessageChannel;

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(String str) {
            valueCallback.onReceiveValue(webMessageChannel);
        }

        AnonymousClass1(ValueCallback valueCallback, WebMessageChannel webMessageChannel) {
            valueCallback = valueCallback;
            webMessageChannel = webMessageChannel;
        }
    }

    public void initJsInstance(InAppWebViewInterface inAppWebViewInterface, ValueCallback<WebMessageChannel> valueCallback) {
        if (inAppWebViewInterface == null) {
            valueCallback.onReceiveValue(this);
            return;
        }
        StringBuilder sb = new StringBuilder("(function() {window.flutter_inappwebview._webMessageChannels['");
        sb.append(this.id);
        sb.append("'] = new MessageChannel();})();");
        inAppWebViewInterface.evaluateJavascript(sb.toString(), null, new ValueCallback<String>() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.web_message.WebMessageChannel.1
            final /* synthetic */ ValueCallback val$callback;
            final /* synthetic */ WebMessageChannel val$webMessageChannel;

            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str) {
                valueCallback.onReceiveValue(webMessageChannel);
            }

            AnonymousClass1(ValueCallback valueCallback2, WebMessageChannel this) {
                valueCallback = valueCallback2;
                webMessageChannel = this;
            }
        });
    }

    /* JADX INFO: renamed from: com.pichillilorenzo.flutter_inappwebview_android.webview.web_message.WebMessageChannel$2 */
    class AnonymousClass2 extends WebMessagePortCompat.WebMessageCallbackCompat {
        final /* synthetic */ int val$index;
        final /* synthetic */ WebMessageChannel val$webMessageChannel;

        @Override // androidx.webkit.WebMessagePortCompat.WebMessageCallbackCompat
        public void onMessage(WebMessagePortCompat webMessagePortCompat, WebMessageCompat webMessageCompat) {
            super.onMessage(webMessagePortCompat, webMessageCompat);
            webMessageChannel.onMessage(i, webMessageCompat != null ? WebMessageCompatExt.fromMapWebMessageCompat(webMessageCompat) : null);
        }

        AnonymousClass2(WebMessageChannel this, int i2) {
            webMessageChannel = this;
            i = i2;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        if (WebViewFeature.FlutterError("WEB_MESSAGE_PORT_CLOSE")) {
            Iterator<WebMessagePortCompat> it = this.compatPorts.iterator();
            while (it.hasNext()) {
                try {
                    it.next().IsEnabledMessage();
                } catch (Exception unused) {
                }
            }
        }
        WebMessageChannelChannelDelegate webMessageChannelChannelDelegate = this.channelDelegate;
        if (webMessageChannelChannelDelegate != null) {
            webMessageChannelChannelDelegate.dispose();
            this.channelDelegate = null;
        }
        this.compatPorts.clear();
        this.webView = null;
    }

    public void closeForInAppWebView(Integer num, MethodChannel.Result result) {
        if (this.webView == null || this.compatPorts.size() <= 0 || !WebViewFeature.FlutterError("WEB_MESSAGE_PORT_CLOSE")) {
            result.success(Boolean.TRUE);
            return;
        }
        try {
            this.compatPorts.get(num.intValue()).IsEnabledMessage();
            result.success(Boolean.TRUE);
        } catch (Exception e) {
            result.error(LOG_TAG, e.getMessage(), null);
        }
    }

    public WebMessageChannel(String str, InAppWebViewInterface inAppWebViewInterface) {
        this.id = str;
        BinaryMessenger binaryMessenger = inAppWebViewInterface.getPlugin().messenger;
        StringBuilder sb = new StringBuilder(METHOD_CHANNEL_NAME_PREFIX);
        sb.append(str);
        this.channelDelegate = new WebMessageChannelChannelDelegate(this, new MethodChannel(binaryMessenger, sb.toString()));
        if (inAppWebViewInterface instanceof InAppWebView) {
            this.compatPorts = new ArrayList(Arrays.asList(WebViewCompat.FlutterError((InAppWebView) inAppWebViewInterface)));
            this.ports = new ArrayList();
        } else {
            this.ports = Arrays.asList(new WebMessagePort("port1", this), new WebMessagePort("port2", this));
            this.compatPorts = new ArrayList();
        }
        this.webView = inAppWebViewInterface;
    }
}
