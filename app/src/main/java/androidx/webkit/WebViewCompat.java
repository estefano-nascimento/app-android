package androidx.webkit;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.webkit.internal.ApiFeature;
import androidx.webkit.internal.ApiHelperForM;
import androidx.webkit.internal.ApiHelperForO;
import androidx.webkit.internal.ApiHelperForOMR1;
import androidx.webkit.internal.ApiHelperForP;
import androidx.webkit.internal.ApiHelperForQ;
import androidx.webkit.internal.ScriptHandlerImpl;
import androidx.webkit.internal.WebMessageAdapter;
import androidx.webkit.internal.WebMessageListenerAdapter;
import androidx.webkit.internal.WebMessagePortImpl;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;
import androidx.webkit.internal.WebViewProviderAdapter;
import androidx.webkit.internal.WebViewProviderFactory;
import androidx.webkit.internal.WebViewRenderProcessClientAdapter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewCompat {
    private static final Uri IsEnabledMessageCompanion = Uri.parse("*");
    private static final Uri ColorUtilsCompanion = Uri.parse("");

    /* JADX INFO: loaded from: classes6.dex */
    public interface VisualStateCallback {
        void IsEnabledMessageCompanion(long j);
    }

    public interface WebMessageListener {
        void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy);
    }

    private WebViewCompat() {
    }

    public static void ColorUtilsCompanion(Context context, ValueCallback<Boolean> valueCallback) {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.ITrustedWebActivityServiceDefault;
        if (o_mr1.IsEnabledMessageCompanion()) {
            ApiHelperForOMR1.ColorUtilsCompanion(context, valueCallback);
        } else {
            if (o_mr1.ColorUtilsCompanion()) {
                ColorUtilsCompanion().ColorUtils().initSafeBrowsing(context, valueCallback);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    public static void FlutterError(Set<String> set, ValueCallback<Boolean> valueCallback) {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.ICustomTabsService_Parcel;
        ApiFeature.O_MR1 o_mr12 = WebViewFeatureInternal.ICustomTabsServiceStubProxy;
        if (o_mr1.ColorUtilsCompanion()) {
            ColorUtilsCompanion().ColorUtils().setSafeBrowsingAllowlist(set, valueCallback);
            return;
        }
        ArrayList arrayList = new ArrayList(set);
        if (o_mr12.IsEnabledMessageCompanion()) {
            ApiHelperForOMR1.IsEnabledMessage(arrayList, valueCallback);
        } else {
            if (o_mr12.ColorUtilsCompanion()) {
                ColorUtilsCompanion().ColorUtils().setSafeBrowsingWhitelist(arrayList, valueCallback);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    @Deprecated
    public static void IsEnabledMessage(List<String> list, ValueCallback<Boolean> valueCallback) {
        FlutterError(new HashSet(list), valueCallback);
    }

    public static Uri ColorUtils() {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.IEngagementSignalsCallback_Parcel;
        if (o_mr1.IsEnabledMessageCompanion()) {
            return ApiHelperForOMR1.ColorUtils();
        }
        if (o_mr1.ColorUtilsCompanion()) {
            return ColorUtilsCompanion().ColorUtils().getSafeBrowsingPrivacyPolicyUrl();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    public static PackageInfo FlutterError(Context context) {
        PackageInfo packageInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        return packageInfoIsEnabledMessageCompanion != null ? packageInfoIsEnabledMessageCompanion : IsEnabledMessage(context);
    }

    public static PackageInfo IsEnabledMessageCompanion() {
        if (Build.VERSION.SDK_INT >= 26) {
            return ApiHelperForO.FlutterError();
        }
        try {
            return Messages_gKt();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static PackageInfo Messages_gKt() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
    }

    private static PackageInfo IsEnabledMessage(Context context) {
        String str;
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                str = (String) Class.forName("android.webkit.WebViewFactory").getMethod("getWebViewPackageName", new Class[0]).invoke(null, new Object[0]);
            } else {
                str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", new Class[0]).invoke(null, new Object[0]);
            }
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static WebViewProviderAdapter ColorUtils(WebView webView) {
        return new WebViewProviderAdapter(IsEnabledMessage(webView));
    }

    public static WebMessagePortCompat[] FlutterError(WebView webView) {
        ApiFeature.M m = WebViewFeatureInternal.IsEnabledMessage;
        if (m.IsEnabledMessageCompanion()) {
            return WebMessagePortImpl.IsEnabledMessage(ApiHelperForM.IsEnabledMessage(webView));
        }
        if (m.ColorUtilsCompanion()) {
            IsEnabledMessageCompanion(webView);
            InvocationHandler[] invocationHandlerArrCreateWebMessageChannel = ColorUtils(webView).FlutterError.createWebMessageChannel();
            WebMessagePortCompat[] webMessagePortCompatArr = new WebMessagePortCompat[invocationHandlerArrCreateWebMessageChannel.length];
            for (int i = 0; i < invocationHandlerArrCreateWebMessageChannel.length; i++) {
                webMessagePortCompatArr[i] = new WebMessagePortImpl(invocationHandlerArrCreateWebMessageChannel[i]);
            }
            return webMessagePortCompatArr;
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    public static void ColorUtilsCompanion(WebView webView, WebMessageCompat webMessageCompat, Uri uri) {
        if (IsEnabledMessageCompanion.equals(uri)) {
            uri = ColorUtilsCompanion;
        }
        ApiFeature.M m = WebViewFeatureInternal.CoroutineDebuggingKt;
        if (m.IsEnabledMessageCompanion() && webMessageCompat.ColorUtils() == 0) {
            ApiHelperForM.ColorUtils(webView, WebMessagePortImpl.FlutterError(webMessageCompat), uri);
        } else {
            if (m.ColorUtilsCompanion() && WebMessageAdapter.IsEnabledMessageCompanion(webMessageCompat.ColorUtils())) {
                IsEnabledMessageCompanion(webView);
                ColorUtils(webView).FlutterError.postMessageToMainFrame(BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(new WebMessageAdapter(webMessageCompat)), uri);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    public static void ColorUtilsCompanion(WebView webView, String str, Set<String> set, WebMessageListener webMessageListener) {
        if (WebViewFeatureInternal.read.ColorUtilsCompanion()) {
            WebViewProviderAdapter webViewProviderAdapterColorUtils = ColorUtils(webView);
            webViewProviderAdapterColorUtils.FlutterError.addWebMessageListener(str, (String[]) set.toArray(new String[0]), BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(new WebMessageListenerAdapter(webMessageListener)));
            return;
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    public static ScriptHandler IsEnabledMessageCompanion(WebView webView, String str, Set<String> set) {
        if (WebViewFeatureInternal.Messages_gKt.ColorUtilsCompanion()) {
            WebViewProviderAdapter webViewProviderAdapterColorUtils = ColorUtils(webView);
            return ScriptHandlerImpl.ColorUtilsCompanion(webViewProviderAdapterColorUtils.FlutterError.addDocumentStartJavaScript(str, (String[]) set.toArray(new String[0])));
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    public static void ColorUtilsCompanion(WebView webView, WebViewRenderProcessClient webViewRenderProcessClient) {
        ApiFeature.Q q = WebViewFeatureInternal.AudioAttributesImplApi21Parcelizer;
        if (q.IsEnabledMessageCompanion()) {
            ApiHelperForQ.FlutterError(webView, webViewRenderProcessClient);
        } else {
            if (q.ColorUtilsCompanion()) {
                IsEnabledMessageCompanion(webView);
                ColorUtils(webView).FlutterError.setWebViewRendererClient(webViewRenderProcessClient != null ? BoundaryInterfaceReflectionUtil.ColorUtilsCompanion(new WebViewRenderProcessClientAdapter(null, webViewRenderProcessClient)) : null);
                return;
            }
            throw WebViewFeatureInternal.FlutterError();
        }
    }

    public static boolean FlutterError() {
        if (WebViewFeatureInternal.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion()) {
            return ColorUtilsCompanion().ColorUtils().isMultiProcessEnabled();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    public static String IsEnabledMessage() {
        if (WebViewFeatureInternal.WakelockPlusApiCodec.ColorUtilsCompanion()) {
            return ColorUtilsCompanion().ColorUtils().getVariationsHeader();
        }
        throw WebViewFeatureInternal.FlutterError();
    }

    private static WebViewProviderFactory ColorUtilsCompanion() {
        return WebViewGlueCommunicator.ColorUtilsCompanion();
    }

    private static WebViewProviderBoundaryInterface IsEnabledMessage(WebView webView) {
        return ColorUtilsCompanion().ColorUtils(webView);
    }

    private static void IsEnabledMessageCompanion(WebView webView) {
        if (Build.VERSION.SDK_INT >= 28) {
            Looper looperColorUtils = ApiHelperForP.ColorUtils(webView);
            if (looperColorUtils == Looper.myLooper()) {
                return;
            }
            StringBuilder sb = new StringBuilder("A WebView method was called on thread '");
            sb.append(Thread.currentThread().getName());
            sb.append("'. All WebView methods must be called on the same thread. (Expected Looper ");
            sb.append(looperColorUtils);
            sb.append(" called on ");
            sb.append(Looper.myLooper());
            sb.append(", FYI main Looper is ");
            sb.append(Looper.getMainLooper());
            sb.append(")");
            throw new RuntimeException(sb.toString());
        }
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("checkThread", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(webView, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
