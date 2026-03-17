package io.flutter.plugins.webviewflutter;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebResourceErrorCompat;
import androidx.webkit.WebViewClientCompat;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewClientProxyApi extends PigeonApiWebViewClient {

    public static class WebViewClientImpl extends WebViewClient {
        private final WebViewClientProxyApi api;
        private boolean returnValueForShouldOverrideUrlLoading = false;

        static /* synthetic */ Unit lambda$doUpdateVisitedHistory$14(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onPageFinished$2(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onPageStarted$0(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedError$6(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedError$8(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedHttpAuthRequest$16(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedHttpError$4(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$shouldOverrideUrlLoading$10(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$shouldOverrideUrlLoading$12(Result result) {
            return null;
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        }

        public WebViewClientImpl(WebViewClientProxyApi webViewClientProxyApi) {
            this.api = webViewClientProxyApi;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(final WebView webView, final String str, Bitmap bitmap) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1497x4a8a024a(webView, str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onPageStarted$1$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1497x4a8a024a(WebView webView, String str) {
            this.api.onPageStarted(this, webView, str, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$onPageStarted$0((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView webView, final String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1496x568bd1f3(webView, str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onPageFinished$3$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1496x568bd1f3(WebView webView, String str) {
            this.api.onPageFinished(this, webView, str, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$onPageFinished$2((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(final WebView webView, final WebResourceRequest webResourceRequest, final WebResourceResponse webResourceResponse) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1501x934c515b(webView, webResourceRequest, webResourceResponse);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedHttpError$5$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1501x934c515b(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.api.onReceivedHttpError(this, webView, webResourceRequest, webResourceResponse, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedHttpError$4((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(final WebView webView, final WebResourceRequest webResourceRequest, final WebResourceError webResourceError) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1498x974b9805(webView, webResourceRequest, webResourceError);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedError$7$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1498x974b9805(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.api.onReceivedRequestError(this, webView, webResourceRequest, webResourceError, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedError$6((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(final WebView webView, final int i, final String str, final String str2) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1499xfea7ed87(webView, i, str, str2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedError$9$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1499xfea7ed87(WebView webView, int i, String str, String str2) {
            this.api.onReceivedError(this, webView, i, str, str2, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedError$8((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(final WebView webView, final WebResourceRequest webResourceRequest) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1502x296b9962(webView, webResourceRequest);
                }
            });
            return webResourceRequest.isForMainFrame() && this.returnValueForShouldOverrideUrlLoading;
        }

        /* JADX INFO: renamed from: lambda$shouldOverrideUrlLoading$11$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1502x296b9962(WebView webView, WebResourceRequest webResourceRequest) {
            this.api.requestLoading(this, webView, webResourceRequest, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$shouldOverrideUrlLoading$10((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(final WebView webView, final String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1503x90c7eee4(webView, str);
                }
            });
            return this.returnValueForShouldOverrideUrlLoading;
        }

        /* JADX INFO: renamed from: lambda$shouldOverrideUrlLoading$13$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1503x90c7eee4(WebView webView, String str) {
            this.api.urlLoading(this, webView, str, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$shouldOverrideUrlLoading$12((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(final WebView webView, final String str, final boolean z) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1495x8373e6d4(webView, str, z);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$doUpdateVisitedHistory$15$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1495x8373e6d4(WebView webView, String str, boolean z) {
            this.api.doUpdateVisitedHistory(this, webView, str, z, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$doUpdateVisitedHistory$14((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(final WebView webView, final HttpAuthHandler httpAuthHandler, final String str, final String str2) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1500xa177970f(webView, httpAuthHandler, str, str2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedHttpAuthRequest$17$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientImpl, reason: not valid java name */
        /* synthetic */ void m1500xa177970f(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.api.onReceivedHttpAuthRequest(this, webView, httpAuthHandler, str, str2, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientImpl$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedHttpAuthRequest$16((Result) obj);
                }
            });
        }

        public void setReturnValueForShouldOverrideUrlLoading(boolean z) {
            this.returnValueForShouldOverrideUrlLoading = z;
        }
    }

    public static class WebViewClientCompatImpl extends WebViewClientCompat {
        private final WebViewClientProxyApi api;
        private boolean returnValueForShouldOverrideUrlLoading = false;

        static /* synthetic */ Unit lambda$doUpdateVisitedHistory$14(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onPageFinished$2(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onPageStarted$0(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedError$6(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedError$8(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedHttpAuthRequest$16(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$onReceivedHttpError$4(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$shouldOverrideUrlLoading$10(Result result) {
            return null;
        }

        static /* synthetic */ Unit lambda$shouldOverrideUrlLoading$12(Result result) {
            return null;
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        }

        public WebViewClientCompatImpl(WebViewClientProxyApi webViewClientProxyApi) {
            this.api = webViewClientProxyApi;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(final WebView webView, final String str, Bitmap bitmap) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1488x88ded16c(webView, str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onPageStarted$1$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1488x88ded16c(WebView webView, String str) {
            this.api.onPageStarted(this, webView, str, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$onPageStarted$0((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView webView, final String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1487xe6067e55(webView, str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onPageFinished$3$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1487xe6067e55(WebView webView, String str) {
            this.api.onPageFinished(this, webView, str, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$onPageFinished$2((Result) obj);
                }
            });
        }

        @Override // androidx.webkit.WebViewClientCompat, android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
        public void onReceivedHttpError(final WebView webView, final WebResourceRequest webResourceRequest, final WebResourceResponse webResourceResponse) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1492x47b3cfbd(webView, webResourceRequest, webResourceResponse);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedHttpError$5$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1492x47b3cfbd(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.api.onReceivedHttpError(this, webView, webResourceRequest, webResourceResponse, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$onReceivedHttpError$4((Result) obj);
                }
            });
        }

        @Override // androidx.webkit.WebViewClientCompat
        public void onReceivedError(final WebView webView, final WebResourceRequest webResourceRequest, final WebResourceErrorCompat webResourceErrorCompat) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1489x2589eee7(webView, webResourceRequest, webResourceErrorCompat);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedError$7$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1489x2589eee7(WebView webView, WebResourceRequest webResourceRequest, WebResourceErrorCompat webResourceErrorCompat) {
            this.api.onReceivedRequestErrorCompat(this, webView, webResourceRequest, webResourceErrorCompat, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$onReceivedError$6((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(final WebView webView, final int i, final String str, final String str2) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1490xe67c9ae9(webView, i, str, str2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedError$9$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1490xe67c9ae9(WebView webView, int i, String str, String str2) {
            this.api.onReceivedError(this, webView, i, str, str2, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$onReceivedError$8((Result) obj);
                }
            });
        }

        @Override // androidx.webkit.WebViewClientCompat, android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
        public boolean shouldOverrideUrlLoading(final WebView webView, final WebResourceRequest webResourceRequest) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1493xbd88b684(webView, webResourceRequest);
                }
            });
            return webResourceRequest.isForMainFrame() && this.returnValueForShouldOverrideUrlLoading;
        }

        /* JADX INFO: renamed from: lambda$shouldOverrideUrlLoading$11$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1493xbd88b684(WebView webView, WebResourceRequest webResourceRequest) {
            this.api.requestLoading(this, webView, webResourceRequest, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$shouldOverrideUrlLoading$10((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(final WebView webView, final String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1494x7e7b6286(webView, str);
                }
            });
            return this.returnValueForShouldOverrideUrlLoading;
        }

        /* JADX INFO: renamed from: lambda$shouldOverrideUrlLoading$13$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1494x7e7b6286(WebView webView, String str) {
            this.api.urlLoading(this, webView, str, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$shouldOverrideUrlLoading$12((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(final WebView webView, final String str, final boolean z) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1486x3fe9a676(webView, str, z);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$doUpdateVisitedHistory$15$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1486x3fe9a676(WebView webView, String str, boolean z) {
            this.api.doUpdateVisitedHistory(this, webView, str, z, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$doUpdateVisitedHistory$14((Result) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(final WebView webView, final HttpAuthHandler httpAuthHandler, final String str, final String str2) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1491x978fe71(webView, httpAuthHandler, str, str2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onReceivedHttpAuthRequest$17$io-flutter-plugins-webviewflutter-WebViewClientProxyApi$WebViewClientCompatImpl, reason: not valid java name */
        /* synthetic */ void m1491x978fe71(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.api.onReceivedHttpAuthRequest(this, webView, httpAuthHandler, str, str2, new Function1() { // from class: io.flutter.plugins.webviewflutter.WebViewClientProxyApi$WebViewClientCompatImpl$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebViewClientProxyApi.WebViewClientCompatImpl.lambda$onReceivedHttpAuthRequest$16((Result) obj);
                }
            });
        }

        public void setReturnValueForShouldOverrideUrlLoading(boolean z) {
            this.returnValueForShouldOverrideUrlLoading = z;
        }
    }

    public WebViewClientProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewClient
    public WebViewClient pigeon_defaultConstructor() {
        if (getPigeonRegistrar().sdkIsAtLeast(24)) {
            return new WebViewClientImpl(this);
        }
        return new WebViewClientCompatImpl(this);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewClient
    public void setSynchronousReturnValueForShouldOverrideUrlLoading(WebViewClient webViewClient, boolean z) {
        if (webViewClient instanceof WebViewClientCompatImpl) {
            ((WebViewClientCompatImpl) webViewClient).setReturnValueForShouldOverrideUrlLoading(z);
        } else {
            if (getPigeonRegistrar().sdkIsAtLeast(24) && (webViewClient instanceof WebViewClientImpl)) {
                ((WebViewClientImpl) webViewClient).setReturnValueForShouldOverrideUrlLoading(z);
                return;
            }
            throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
        }
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewClient
    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }
}
