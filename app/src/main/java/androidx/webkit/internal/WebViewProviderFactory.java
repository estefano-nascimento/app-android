package androidx.webkit.internal;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public interface WebViewProviderFactory {
    StaticsBoundaryInterface ColorUtils();

    WebViewProviderBoundaryInterface ColorUtils(WebView webView);

    TracingControllerBoundaryInterface ColorUtilsCompanion();

    DropDataContentProviderBoundaryInterface FlutterError();

    ServiceWorkerControllerBoundaryInterface IsEnabledMessage();

    ProxyControllerBoundaryInterface IsEnabledMessageCompanion();

    WebkitToCompatConverterBoundaryInterface Messages_gKt();

    String[] ToggleMessage();
}
