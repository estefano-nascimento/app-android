package androidx.webkit;

import android.webkit.CookieManager;
import androidx.webkit.internal.CookieManagerAdapter;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CookieManagerCompat {
    private CookieManagerCompat() {
    }

    public static List<String> ColorUtilsCompanion(CookieManager cookieManager, String str) {
        if (!WebViewFeatureInternal.ToggleMessage.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return IsEnabledMessageCompanion(cookieManager).FlutterError.getCookieInfo(str);
    }

    private static CookieManagerAdapter IsEnabledMessageCompanion(CookieManager cookieManager) {
        return WebViewGlueCommunicator.IsEnabledMessageCompanion().IsEnabledMessage(cookieManager);
    }
}
