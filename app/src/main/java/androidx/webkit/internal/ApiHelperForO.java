package androidx.webkit.internal;

import android.content.pm.PackageInfo;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class ApiHelperForO {
    private ApiHelperForO() {
    }

    public static void ColorUtilsCompanion(WebSettings webSettings, boolean z) {
        webSettings.setSafeBrowsingEnabled(z);
    }

    public static boolean IsEnabledMessageCompanion(WebSettings webSettings) {
        return webSettings.getSafeBrowsingEnabled();
    }

    public static PackageInfo FlutterError() {
        return WebView.getCurrentWebViewPackage();
    }
}
