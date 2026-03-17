package androidx.webkit;

import androidx.webkit.internal.ProxyControllerImpl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ProxyController {
    public abstract void ColorUtilsCompanion(Executor executor, Runnable runnable);

    public abstract void IsEnabledMessageCompanion(ProxyConfig proxyConfig, Executor executor, Runnable runnable);

    public static ProxyController IsEnabledMessage() {
        if (!WebViewFeature.FlutterError("PROXY_OVERRIDE")) {
            throw new UnsupportedOperationException("Proxy override not supported");
        }
        return LAZY_HOLDER.ColorUtilsCompanion;
    }

    static class LAZY_HOLDER {
        static final ProxyController ColorUtilsCompanion = new ProxyControllerImpl();

        private LAZY_HOLDER() {
        }
    }
}
