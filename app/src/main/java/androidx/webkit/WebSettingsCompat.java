package androidx.webkit;

import android.webkit.WebSettings;
import androidx.webkit.internal.ApiFeature;
import androidx.webkit.internal.ApiHelperForM;
import androidx.webkit.internal.ApiHelperForN;
import androidx.webkit.internal.ApiHelperForO;
import androidx.webkit.internal.ApiHelperForQ;
import androidx.webkit.internal.WebSettingsAdapter;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class WebSettingsCompat {

    @Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalBackForwardCache {
    }

    @Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalSpeculativeLoading {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ForceDark {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ForceDarkStrategy {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface MenuItemFlags {
    }

    private WebSettingsCompat() {
    }

    public static void IsEnabledMessage(WebSettings webSettings, boolean z) {
        ApiFeature.M m = WebViewFeatureInternal._CREATION;
        if (m.IsEnabledMessageCompanion()) {
            ApiHelperForM.ColorUtilsCompanion(webSettings, z);
        } else {
            if (!m.ColorUtilsCompanion()) {
                throw WebViewFeatureInternal.FlutterError();
            }
            WakelockPlusApiCompanion(webSettings).FlutterError.setOffscreenPreRaster(z);
        }
    }

    public static boolean ColorUtils(WebSettings webSettings) {
        ApiFeature.M m = WebViewFeatureInternal._CREATION;
        if (m.IsEnabledMessageCompanion()) {
            return ApiHelperForM.ColorUtils(webSettings);
        }
        if (!m.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.getOffscreenPreRaster();
    }

    public static void FlutterError(WebSettings webSettings, boolean z) {
        ApiFeature.O o2 = WebViewFeatureInternal.IEngagementSignalsCallbackDefault;
        if (o2.IsEnabledMessageCompanion()) {
            ApiHelperForO.ColorUtilsCompanion(webSettings, z);
        } else {
            if (!o2.ColorUtilsCompanion()) {
                throw WebViewFeatureInternal.FlutterError();
            }
            WakelockPlusApiCompanion(webSettings).FlutterError.setSafeBrowsingEnabled(z);
        }
    }

    public static boolean Messages_gKt(WebSettings webSettings) {
        ApiFeature.O o2 = WebViewFeatureInternal.IEngagementSignalsCallbackDefault;
        if (o2.IsEnabledMessageCompanion()) {
            return ApiHelperForO.IsEnabledMessageCompanion(webSettings);
        }
        if (!o2.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.getSafeBrowsingEnabled();
    }

    public static void IsEnabledMessage(WebSettings webSettings, int i) {
        ApiFeature.N n = WebViewFeatureInternal.ColorUtils;
        if (n.IsEnabledMessageCompanion()) {
            ApiHelperForN.FlutterError(webSettings, i);
        } else {
            if (!n.ColorUtilsCompanion()) {
                throw WebViewFeatureInternal.FlutterError();
            }
            WakelockPlusApiCompanion(webSettings).FlutterError.setDisabledActionModeMenuItems(i);
        }
    }

    public static int IsEnabledMessage(WebSettings webSettings) {
        ApiFeature.N n = WebViewFeatureInternal.ColorUtils;
        if (n.IsEnabledMessageCompanion()) {
            return ApiHelperForN.FlutterError(webSettings);
        }
        if (!n.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.getDisabledActionModeMenuItems();
    }

    @Deprecated
    public static void ColorUtilsCompanion(WebSettings webSettings, int i) {
        ApiFeature.Q q = WebViewFeatureInternal.ToggleMessageCompanion;
        if (q.IsEnabledMessageCompanion()) {
            ApiHelperForQ.IsEnabledMessageCompanion(webSettings, i);
        } else {
            if (!q.ColorUtilsCompanion()) {
                throw WebViewFeatureInternal.FlutterError();
            }
            WakelockPlusApiCompanion(webSettings).FlutterError.setForceDark(i);
        }
    }

    @Deprecated
    public static int FlutterError(WebSettings webSettings) {
        ApiFeature.Q q = WebViewFeatureInternal.ToggleMessageCompanion;
        if (q.IsEnabledMessageCompanion()) {
            return ApiHelperForQ.FlutterError(webSettings);
        }
        if (!q.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.getForceDark();
    }

    public static void IsEnabledMessageCompanion(WebSettings webSettings, boolean z) {
        if (!WebViewFeatureInternal.ColorUtilsCompanion.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        WakelockPlusApiCompanion(webSettings).FlutterError.setAlgorithmicDarkeningAllowed(z);
    }

    public static boolean ToggleMessage(WebSettings webSettings) {
        if (!WebViewFeatureInternal.ColorUtilsCompanion.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.isAlgorithmicDarkeningAllowed();
    }

    @Deprecated
    public static void ColorUtils(WebSettings webSettings, int i) {
        if (!WebViewFeatureInternal.WakelockPlusApiCompanion.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        WakelockPlusApiCompanion(webSettings).FlutterError.setForceDarkBehavior(i);
    }

    @Deprecated
    public static int ColorUtilsCompanion(WebSettings webSettings) {
        if (!WebViewFeatureInternal.WakelockPlusApiCompanion.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.getForceDark();
    }

    public static void ColorUtils(WebSettings webSettings, boolean z) {
        if (!WebViewFeatureInternal.WakelockPlusApi.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        WakelockPlusApiCompanion(webSettings).FlutterError.setEnterpriseAuthenticationAppLinkPolicyEnabled(z);
    }

    public static boolean IsEnabledMessageCompanion(WebSettings webSettings) {
        if (!WebViewFeatureInternal.WakelockPlusApi.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.getEnterpriseAuthenticationAppLinkPolicyEnabled();
    }

    public static Set<String> WakelockPlusApi(WebSettings webSettings) {
        if (!WebViewFeatureInternal.ICustomTabsCallbackStub.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        return WakelockPlusApiCompanion(webSettings).FlutterError.getRequestedWithHeaderOriginAllowList();
    }

    public static void IsEnabledMessageCompanion(WebSettings webSettings, Set<String> set) {
        if (!WebViewFeatureInternal.ICustomTabsCallbackStub.ColorUtilsCompanion()) {
            throw WebViewFeatureInternal.FlutterError();
        }
        WakelockPlusApiCompanion(webSettings).FlutterError.setRequestedWithHeaderOriginAllowList(set);
    }

    private static WebSettingsAdapter WakelockPlusApiCompanion(WebSettings webSettings) {
        return WebViewGlueCommunicator.IsEnabledMessageCompanion().IsEnabledMessageCompanion(webSettings);
    }
}
