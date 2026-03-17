package androidx.webkit.internal;

import androidx.webkit.WebViewRenderProcess;
import androidx.webkit.internal.ApiFeature;
import br.com.topaz.c.b$$ExternalSyntheticApiModelOutline0;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewRenderProcessImpl extends WebViewRenderProcess {
    private static final WeakHashMap<android.webkit.WebViewRenderProcess, WebViewRenderProcessImpl> FlutterError = new WeakHashMap<>();
    private WebViewRendererBoundaryInterface ColorUtils;
    private WeakReference<android.webkit.WebViewRenderProcess> IsEnabledMessageCompanion;

    private WebViewRenderProcessImpl(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) {
        this.ColorUtils = webViewRendererBoundaryInterface;
    }

    private WebViewRenderProcessImpl(android.webkit.WebViewRenderProcess webViewRenderProcess) {
        this.IsEnabledMessageCompanion = new WeakReference<>(webViewRenderProcess);
    }

    public static WebViewRenderProcessImpl IsEnabledMessage(InvocationHandler invocationHandler) {
        final WebViewRendererBoundaryInterface webViewRendererBoundaryInterface = (WebViewRendererBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebViewRendererBoundaryInterface.class, invocationHandler);
        return (WebViewRenderProcessImpl) webViewRendererBoundaryInterface.getOrCreatePeer(new Callable() { // from class: androidx.webkit.internal.WebViewRenderProcessImpl$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return WebViewRenderProcessImpl.ColorUtils(webViewRendererBoundaryInterface);
            }
        });
    }

    static /* synthetic */ Object ColorUtils(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) throws Exception {
        return new WebViewRenderProcessImpl(webViewRendererBoundaryInterface);
    }

    public static WebViewRenderProcessImpl oH_(android.webkit.WebViewRenderProcess webViewRenderProcess) {
        WeakHashMap<android.webkit.WebViewRenderProcess, WebViewRenderProcessImpl> weakHashMap = FlutterError;
        WebViewRenderProcessImpl webViewRenderProcessImpl = weakHashMap.get(webViewRenderProcess);
        if (webViewRenderProcessImpl != null) {
            return webViewRenderProcessImpl;
        }
        WebViewRenderProcessImpl webViewRenderProcessImpl2 = new WebViewRenderProcessImpl(webViewRenderProcess);
        weakHashMap.put(webViewRenderProcess, webViewRenderProcessImpl2);
        return webViewRenderProcessImpl2;
    }

    @Override // androidx.webkit.WebViewRenderProcess
    public final boolean IsEnabledMessage() {
        ApiFeature.Q q = WebViewFeatureInternal.MediaBrowserCompatConnectionCallback;
        if (q.IsEnabledMessageCompanion()) {
            android.webkit.WebViewRenderProcess webViewRenderProcessM47m = b$$ExternalSyntheticApiModelOutline0.m47m((Object) this.IsEnabledMessageCompanion.get());
            return webViewRenderProcessM47m != null && ApiHelperForQ.oC_(webViewRenderProcessM47m);
        }
        if (q.ColorUtilsCompanion()) {
            return this.ColorUtils.terminate();
        }
        throw WebViewFeatureInternal.FlutterError();
    }
}
