package androidx.webkit.internal;

import android.os.Looper;
import android.webkit.TracingController;
import android.webkit.WebView;
import androidx.webkit.TracingConfig;
import br.com.topaz.c.b$$ExternalSyntheticApiModelOutline0;
import java.io.OutputStream;
import java.util.Collection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class ApiHelperForP {
    private ApiHelperForP() {
    }

    public static TracingController oy_() {
        return TracingController.getInstance();
    }

    public static boolean oz_(TracingController tracingController) {
        return tracingController.isTracing();
    }

    public static void oA_(TracingController tracingController, TracingConfig tracingConfig) {
        tracingController.start(b$$ExternalSyntheticApiModelOutline0.m42m().addCategories(tracingConfig.ColorUtils).addCategories((Collection<String>) tracingConfig.ColorUtilsCompanion).setTracingMode(tracingConfig.FlutterError).build());
    }

    public static boolean oB_(TracingController tracingController, OutputStream outputStream, Executor executor) {
        return tracingController.stop(outputStream, executor);
    }

    public static ClassLoader ColorUtils() {
        return WebView.getWebViewClassLoader();
    }

    public static Looper ColorUtils(WebView webView) {
        return webView.getWebViewLooper();
    }

    public static void IsEnabledMessageCompanion(String str) {
        WebView.setDataDirectorySuffix(str);
    }
}
