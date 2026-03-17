package androidx.webkit;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.webkit.internal.ApiHelperForP;
import androidx.webkit.internal.WebViewFeatureInternal;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessGlobalConfig {
    public String ColorUtils;
    public String IsEnabledMessage;
    public String IsEnabledMessageCompanion;
    private static final AtomicReference<HashMap<String, Object>> sProcessGlobalConfig = new AtomicReference<>();
    private static final Object ColorUtilsCompanion = new Object();
    private static boolean FlutterError = false;

    public static void ColorUtils(ProcessGlobalConfig processGlobalConfig) {
        synchronized (ColorUtilsCompanion) {
            if (FlutterError) {
                throw new IllegalStateException("ProcessGlobalConfig#apply was called more than once, which is an illegal operation. The configuration settings provided by ProcessGlobalConfig take effect only once, when WebView is first loaded into the current process. Every process should only ever create a single instance of ProcessGlobalConfig and apply it once, before any calls to android.webkit APIs, such as during early app startup.");
            }
            FlutterError = true;
        }
        HashMap map = new HashMap();
        if (ColorUtilsCompanion()) {
            throw new IllegalStateException("WebView has already been loaded in the current process, so any attempt to apply the settings in ProcessGlobalConfig will have no effect. ProcessGlobalConfig#apply needs to be called before any calls to android.webkit APIs, such as during early app startup.");
        }
        if (processGlobalConfig.IsEnabledMessage != null) {
            if (WebViewFeatureInternal.ITrustedWebActivityCallbackStubProxy.ColorUtils()) {
                ApiHelperForP.IsEnabledMessageCompanion(processGlobalConfig.IsEnabledMessage);
            } else {
                map.put(ProcessGlobalConfigConstants.DATA_DIRECTORY_SUFFIX, processGlobalConfig.IsEnabledMessage);
            }
        }
        String str = processGlobalConfig.ColorUtils;
        if (str != null) {
            map.put(ProcessGlobalConfigConstants.DATA_DIRECTORY_BASE_PATH, str);
        }
        String str2 = processGlobalConfig.IsEnabledMessageCompanion;
        if (str2 != null) {
            map.put(ProcessGlobalConfigConstants.CACHE_DIRECTORY_BASE_PATH, str2);
        }
        if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(sProcessGlobalConfig, null, map)) {
            throw new RuntimeException("Attempting to set ProcessGlobalConfig#sProcessGlobalConfig when it was already set");
        }
    }

    private static boolean ColorUtilsCompanion() {
        Field declaredField;
        try {
            declaredField = Class.forName("android.webkit.WebViewFactory").getDeclaredField("sProviderInstance");
            declaredField.setAccessible(true);
        } catch (Exception unused) {
        }
        return declaredField.get(null) != null;
    }
}
