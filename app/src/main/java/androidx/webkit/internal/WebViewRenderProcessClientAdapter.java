package androidx.webkit.internal;

import android.webkit.WebView;
import androidx.webkit.WebViewRenderProcessClient;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewRenderProcessClientAdapter implements WebViewRendererClientBoundaryInterface {
    private static final String[] IsEnabledMessageCompanion = {"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};
    private final WebViewRenderProcessClient ColorUtils;
    private final Executor ColorUtilsCompanion = null;

    public WebViewRenderProcessClientAdapter(Executor executor, WebViewRenderProcessClient webViewRenderProcessClient) {
        this.ColorUtils = webViewRenderProcessClient;
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererUnresponsive(final WebView webView, InvocationHandler invocationHandler) {
        final WebViewRenderProcessImpl webViewRenderProcessImplIsEnabledMessage = WebViewRenderProcessImpl.IsEnabledMessage(invocationHandler);
        final WebViewRenderProcessClient webViewRenderProcessClient = this.ColorUtils;
        Executor executor = this.ColorUtilsCompanion;
        if (executor == null) {
            webViewRenderProcessClient.onRenderProcessUnresponsive(webView, webViewRenderProcessImplIsEnabledMessage);
        } else {
            executor.execute(new Runnable() { // from class: androidx.webkit.internal.WebViewRenderProcessClientAdapter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    webViewRenderProcessClient.onRenderProcessUnresponsive(webView, webViewRenderProcessImplIsEnabledMessage);
                }
            });
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererResponsive(final WebView webView, InvocationHandler invocationHandler) {
        final WebViewRenderProcessImpl webViewRenderProcessImplIsEnabledMessage = WebViewRenderProcessImpl.IsEnabledMessage(invocationHandler);
        final WebViewRenderProcessClient webViewRenderProcessClient = this.ColorUtils;
        Executor executor = this.ColorUtilsCompanion;
        if (executor == null) {
            webViewRenderProcessClient.onRenderProcessResponsive(webView, webViewRenderProcessImplIsEnabledMessage);
        } else {
            executor.execute(new Runnable() { // from class: androidx.webkit.internal.WebViewRenderProcessClientAdapter$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    webViewRenderProcessClient.onRenderProcessResponsive(webView, webViewRenderProcessImplIsEnabledMessage);
                }
            });
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return IsEnabledMessageCompanion;
    }
}
