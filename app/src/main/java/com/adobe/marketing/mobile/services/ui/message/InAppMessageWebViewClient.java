package com.adobe.marketing.mobile.services.ui.message;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageWebViewClient;", "Landroid/webkit/WebViewClient;", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "messageSettings", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "presentationUtilityProvider", "Lkotlin/Function1;", "", "", "onUrlLoading", "<init>", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lkotlin/jvm/functions/Function1;)V", "url", "handleUrl", "(Ljava/lang/String;)Z", "Landroid/webkit/WebResourceResponse;", "handleWebResourceRequest", "(Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "Landroid/webkit/WebView;", Promotion.ACTION_VIEW, "Landroid/webkit/WebResourceRequest;", "request", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "Lkotlin/jvm/functions/Function1;", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InAppMessageWebViewClient extends WebViewClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String LOG_TAG = "InAppMessageWebViewClient";
    private final InAppMessageSettings messageSettings;
    private final Function1<String, Boolean> onUrlLoading;
    private final PresentationUtilityProvider presentationUtilityProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public InAppMessageWebViewClient(InAppMessageSettings inAppMessageSettings, PresentationUtilityProvider presentationUtilityProvider, Function1<? super String, Boolean> function1) {
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.messageSettings = inAppMessageSettings;
        this.presentationUtilityProvider = presentationUtilityProvider;
        this.onUrlLoading = function1;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageWebViewClient$Companion;", "", "<init>", "()V", "", "stringUrl", "", "isValidUrl", "(Ljava/lang/String;)Z", "LOG_TAG", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final boolean isValidUrl(String stringUrl) {
            String str = stringUrl;
            if (str == null || StringsKt.isBlank(str)) {
                return false;
            }
            try {
                new URL(stringUrl);
                return true;
            } catch (MalformedURLException unused) {
                return false;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Uri url = request != null ? request.getUrl() : null;
        return handleUrl(url != null ? url.toString() : null);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "");
        WebResourceResponse webResourceResponseHandleWebResourceRequest = handleWebResourceRequest(request.getUrl().toString());
        return webResourceResponseHandleWebResourceRequest == null ? super.shouldInterceptRequest(view, request) : webResourceResponseHandleWebResourceRequest;
    }

    private final boolean handleUrl(String url) {
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            Log.trace(ServiceConstants.LOG_TAG, LOG_TAG, "Unable to handle a null or empty url.", new Object[0]);
            return true;
        }
        return this.onUrlLoading.invoke(url).booleanValue();
    }

    private final WebResourceResponse handleWebResourceRequest(String url) {
        String str = url;
        if (str == null || StringsKt.isBlank(str) || !INSTANCE.isValidUrl(url)) {
            StringBuilder sb = new StringBuilder("Cannot handle url: ");
            sb.append(url);
            Log.trace(ServiceConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
        String str2 = this.messageSettings.getAssetMap().get(url);
        String str3 = str2;
        if (str3 == null || StringsKt.isBlank(str3)) {
            StringBuilder sb2 = new StringBuilder("No cache location found for url: ");
            sb2.append(url);
            Log.trace(ServiceConstants.LOG_TAG, LOG_TAG, sb2.toString(), new Object[0]);
            return null;
        }
        InputStream cachedContent = this.presentationUtilityProvider.getCachedContent(str2, url);
        if (cachedContent == null) {
            StringBuilder sb3 = new StringBuilder("Cached asset not found for url: ");
            sb3.append(url);
            sb3.append(" from cache location ");
            sb3.append(str2);
            sb3.append('.');
            Log.trace(ServiceConstants.LOG_TAG, LOG_TAG, sb3.toString(), new Object[0]);
            return null;
        }
        return new WebResourceResponse(MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(url)), null, cachedContent);
    }
}
