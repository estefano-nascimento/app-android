package androidx.webkit.internal;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewRenderProcessClientFrameworkAdapter extends WebViewRenderProcessClient {
    private final androidx.webkit.WebViewRenderProcessClient IsEnabledMessage;

    public WebViewRenderProcessClientFrameworkAdapter(androidx.webkit.WebViewRenderProcessClient webViewRenderProcessClient) {
        this.IsEnabledMessage = webViewRenderProcessClient;
    }

    public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        this.IsEnabledMessage.onRenderProcessUnresponsive(webView, WebViewRenderProcessImpl.oH_(webViewRenderProcess));
    }

    public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        this.IsEnabledMessage.onRenderProcessResponsive(webView, WebViewRenderProcessImpl.oH_(webViewRenderProcess));
    }
}
