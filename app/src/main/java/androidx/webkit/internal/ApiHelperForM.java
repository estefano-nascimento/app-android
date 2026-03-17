package androidx.webkit.internal;

import android.net.Uri;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import androidx.webkit.WebViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class ApiHelperForM {
    private ApiHelperForM() {
    }

    public static void IsEnabledMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
        webMessagePort.postMessage(webMessage);
    }

    public static void FlutterError(WebMessagePort webMessagePort) {
        webMessagePort.close();
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiHelperForM$1 */
    class AnonymousClass1 extends WebMessagePort.WebMessageCallback {
        AnonymousClass1() {
        }

        @Override // android.webkit.WebMessagePort.WebMessageCallback
        public void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
            webMessageCallbackCompat.onMessage(new WebMessagePortImpl(webMessagePort), WebMessagePortImpl.IsEnabledMessage(webMessage));
        }
    }

    public static void FlutterError(WebMessagePort webMessagePort, WebMessagePortCompat.WebMessageCallbackCompat webMessageCallbackCompat) {
        webMessagePort.setWebMessageCallback(new WebMessagePort.WebMessageCallback() { // from class: androidx.webkit.internal.ApiHelperForM.1
            AnonymousClass1() {
            }

            @Override // android.webkit.WebMessagePort.WebMessageCallback
            public void onMessage(WebMessagePort webMessagePort2, WebMessage webMessage) {
                webMessageCallbackCompat.onMessage(new WebMessagePortImpl(webMessagePort2), WebMessagePortImpl.IsEnabledMessage(webMessage));
            }
        });
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiHelperForM$2 */
    class AnonymousClass2 extends WebMessagePort.WebMessageCallback {
        final /* synthetic */ WebMessagePortCompat.WebMessageCallbackCompat IsEnabledMessage;

        @Override // android.webkit.WebMessagePort.WebMessageCallback
        public void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
            this.IsEnabledMessage.onMessage(new WebMessagePortImpl(webMessagePort), WebMessagePortImpl.IsEnabledMessage(webMessage));
        }
    }

    public static WebMessage IsEnabledMessageCompanion(WebMessageCompat webMessageCompat) {
        return new WebMessage(webMessageCompat.IsEnabledMessageCompanion(), WebMessagePortImpl.ColorUtilsCompanion(webMessageCompat.IsEnabledMessage()));
    }

    public static WebMessageCompat IsEnabledMessage(WebMessage webMessage) {
        return new WebMessageCompat(webMessage.getData(), WebMessagePortImpl.IsEnabledMessage(webMessage.getPorts()));
    }

    public static int ColorUtilsCompanion(WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    public static CharSequence IsEnabledMessage(WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    public static void ColorUtilsCompanion(WebSettings webSettings, boolean z) {
        webSettings.setOffscreenPreRaster(z);
    }

    public static boolean ColorUtils(WebSettings webSettings) {
        return webSettings.getOffscreenPreRaster();
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiHelperForM$3 */
    class AnonymousClass3 extends WebView.VisualStateCallback {
        final /* synthetic */ WebViewCompat.VisualStateCallback ColorUtils;

        @Override // android.webkit.WebView.VisualStateCallback
        public void onComplete(long j) {
            this.ColorUtils.IsEnabledMessageCompanion(j);
        }
    }

    public static void ColorUtils(WebView webView, WebMessage webMessage, Uri uri) {
        webView.postWebMessage(webMessage, uri);
    }

    public static WebMessagePort[] IsEnabledMessage(WebView webView) {
        return webView.createWebMessageChannel();
    }
}
