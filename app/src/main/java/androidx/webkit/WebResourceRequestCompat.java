package androidx.webkit;

import android.webkit.WebResourceRequest;
import androidx.webkit.internal.ApiFeature;
import androidx.webkit.internal.ApiHelperForN;
import androidx.webkit.internal.WebResourceRequestAdapter;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;

/* JADX INFO: loaded from: classes2.dex */
public class WebResourceRequestCompat {
    private WebResourceRequestCompat() {
    }

    public static boolean FlutterError(WebResourceRequest webResourceRequest) {
        ApiFeature.N n = WebViewFeatureInternal.AudioAttributesCompatParcelizer;
        if (n.IsEnabledMessageCompanion()) {
            return ApiHelperForN.IsEnabledMessageCompanion(webResourceRequest);
        }
        if (!n.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return IsEnabledMessage(webResourceRequest).ColorUtilsCompanion.isRedirect();
    }

    private static WebResourceRequestAdapter IsEnabledMessage(WebResourceRequest webResourceRequest) {
        return WebViewGlueCommunicator.IsEnabledMessageCompanion().ColorUtilsCompanion(webResourceRequest);
    }
}
