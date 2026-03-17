package androidx.webkit.internal;

import android.webkit.CookieManager;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import br.com.topaz.c.b$$ExternalSyntheticApiModelOutline0;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebkitToCompatConverter {
    private final WebkitToCompatConverterBoundaryInterface FlutterError;

    public WebkitToCompatConverter(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.FlutterError = webkitToCompatConverterBoundaryInterface;
    }

    public WebSettingsAdapter IsEnabledMessageCompanion(WebSettings webSettings) {
        return new WebSettingsAdapter((WebSettingsBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebSettingsBoundaryInterface.class, this.FlutterError.convertSettings(webSettings)));
    }

    public WebResourceRequestAdapter ColorUtilsCompanion(WebResourceRequest webResourceRequest) {
        return new WebResourceRequestAdapter((WebResourceRequestBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebResourceRequestBoundaryInterface.class, this.FlutterError.convertWebResourceRequest(webResourceRequest)));
    }

    public InvocationHandler oL_(ServiceWorkerWebSettings serviceWorkerWebSettings) {
        return this.FlutterError.convertServiceWorkerSettings(serviceWorkerWebSettings);
    }

    public ServiceWorkerWebSettings oK_(InvocationHandler invocationHandler) {
        return b$$ExternalSyntheticApiModelOutline0.m41m(this.FlutterError.convertServiceWorkerSettings(invocationHandler));
    }

    public InvocationHandler FlutterError(WebResourceError webResourceError) {
        return this.FlutterError.convertWebResourceError(webResourceError);
    }

    public WebResourceError ColorUtilsCompanion(InvocationHandler invocationHandler) {
        return (WebResourceError) this.FlutterError.convertWebResourceError(invocationHandler);
    }

    public InvocationHandler oJ_(SafeBrowsingResponse safeBrowsingResponse) {
        return this.FlutterError.convertSafeBrowsingResponse(safeBrowsingResponse);
    }

    public SafeBrowsingResponse oI_(InvocationHandler invocationHandler) {
        return b$$ExternalSyntheticApiModelOutline0.m39m(this.FlutterError.convertSafeBrowsingResponse(invocationHandler));
    }

    public InvocationHandler ColorUtilsCompanion(WebMessagePort webMessagePort) {
        return this.FlutterError.convertWebMessagePort(webMessagePort);
    }

    public WebMessagePort ColorUtils(InvocationHandler invocationHandler) {
        return (WebMessagePort) this.FlutterError.convertWebMessagePort(invocationHandler);
    }

    public CookieManagerAdapter IsEnabledMessage(CookieManager cookieManager) {
        return new CookieManagerAdapter((WebViewCookieManagerBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebViewCookieManagerBoundaryInterface.class, this.FlutterError.convertCookieManager(cookieManager)));
    }
}
