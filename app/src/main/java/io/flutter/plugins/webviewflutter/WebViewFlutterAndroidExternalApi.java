package io.flutter.plugins.webviewflutter;

import android.webkit.WebView;
import io.flutter.embedding.engine.FlutterEngine;

/* JADX INFO: loaded from: classes10.dex */
public interface WebViewFlutterAndroidExternalApi {

    /* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.WebViewFlutterAndroidExternalApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static WebView getWebView(FlutterEngine flutterEngine, long j) {
            WebViewFlutterPlugin webViewFlutterPlugin = (WebViewFlutterPlugin) flutterEngine.getPlugins().get(WebViewFlutterPlugin.class);
            if (webViewFlutterPlugin == null || webViewFlutterPlugin.getInstanceManager() == null) {
                return null;
            }
            Object androidWebkitLibraryPigeonInstanceManager = webViewFlutterPlugin.getInstanceManager().getInstance(j);
            if (androidWebkitLibraryPigeonInstanceManager instanceof WebView) {
                return (WebView) androidWebkitLibraryPigeonInstanceManager;
            }
            return null;
        }
    }
}
