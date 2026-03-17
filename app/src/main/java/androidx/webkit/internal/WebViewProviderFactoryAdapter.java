package androidx.webkit.internal;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewProviderFactoryAdapter implements WebViewProviderFactory {
    final WebViewProviderFactoryBoundaryInterface ColorUtils;

    public WebViewProviderFactoryAdapter(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.ColorUtils = webViewProviderFactoryBoundaryInterface;
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final WebViewProviderBoundaryInterface ColorUtils(WebView webView) {
        return (WebViewProviderBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebViewProviderBoundaryInterface.class, this.ColorUtils.createWebView(webView));
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final WebkitToCompatConverterBoundaryInterface Messages_gKt() {
        return (WebkitToCompatConverterBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebkitToCompatConverterBoundaryInterface.class, this.ColorUtils.getWebkitToCompatConverter());
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final StaticsBoundaryInterface ColorUtils() {
        return (StaticsBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(StaticsBoundaryInterface.class, this.ColorUtils.getStatics());
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final String[] ToggleMessage() {
        return this.ColorUtils.getSupportedFeatures();
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final ServiceWorkerControllerBoundaryInterface IsEnabledMessage() {
        return (ServiceWorkerControllerBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(ServiceWorkerControllerBoundaryInterface.class, this.ColorUtils.getServiceWorkerController());
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final TracingControllerBoundaryInterface ColorUtilsCompanion() {
        return (TracingControllerBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(TracingControllerBoundaryInterface.class, this.ColorUtils.getTracingController());
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final ProxyControllerBoundaryInterface IsEnabledMessageCompanion() {
        return (ProxyControllerBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(ProxyControllerBoundaryInterface.class, this.ColorUtils.getProxyController());
    }

    @Override // androidx.webkit.internal.WebViewProviderFactory
    public final DropDataContentProviderBoundaryInterface FlutterError() {
        return (DropDataContentProviderBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(DropDataContentProviderBoundaryInterface.class, this.ColorUtils.getDropDataProvider());
    }
}
