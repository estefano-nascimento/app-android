package androidx.webkit.internal;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebMessageListenerAdapter implements WebMessageListenerBoundaryInterface {
    private final WebViewCompat.WebMessageListener IsEnabledMessage;

    public WebMessageListenerAdapter(WebViewCompat.WebMessageListener webMessageListener) {
        this.IsEnabledMessage = webMessageListener;
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        WebMessageCompat webMessageCompatFlutterError = WebMessageAdapter.FlutterError((WebMessageBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebMessageBoundaryInterface.class, invocationHandler));
        if (webMessageCompatFlutterError != null) {
            this.IsEnabledMessage.onPostMessage(webView, webMessageCompatFlutterError, uri, z, JavaScriptReplyProxyImpl.IsEnabledMessage(invocationHandler2));
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }
}
