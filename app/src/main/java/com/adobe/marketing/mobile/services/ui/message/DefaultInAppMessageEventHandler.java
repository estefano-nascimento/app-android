package com.adobe.marketing.mobile.services.ui.message;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB%\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R4\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00182\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00188A@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler;", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventHandler;", "", "", "Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler$WebViewJavascriptInterface;", "scriptHandlers", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "<init>", "(Ljava/util/Map;Lkotlinx/coroutines/CoroutineScope;)V", "jsContent", "Lcom/adobe/marketing/mobile/AdobeCallback;", "callback", "", "evaluateJavascript", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "handlerName", "handleJavascriptMessage", "Landroid/webkit/WebView;", "webView", "onNewWebView$core_phoneRelease", "(Landroid/webkit/WebView;)V", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/Map;", "Ljava/lang/ref/WeakReference;", "p0", "Ljava/lang/ref/WeakReference;", "getWebView$core_phoneRelease", "()Ljava/lang/ref/WeakReference;", "Companion", "WebViewJavascriptInterface"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultInAppMessageEventHandler implements InAppMessageEventHandler {
    private static final String LOG_SOURCE = "DefaultInAppMessageEventHandler";
    private final CoroutineScope mainScope;
    private final Map<String, WebViewJavascriptInterface> scriptHandlers;
    private WeakReference<WebView> webView;

    public DefaultInAppMessageEventHandler(Map<String, WebViewJavascriptInterface> map, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        this.scriptHandlers = map;
        this.mainScope = coroutineScope;
        this.webView = new WeakReference<>(null);
    }

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventHandler
    public final void handleJavascriptMessage(String handlerName, final AdobeCallback<String> callback) {
        Intrinsics.checkNotNullParameter(handlerName, "");
        Intrinsics.checkNotNullParameter(callback, "");
        WebViewJavascriptInterface webViewJavascriptInterface = new WebViewJavascriptInterface(new Function1<String, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$handleJavascriptMessage$javascriptInterface$1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "");
                callback.call(str);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        this.scriptHandlers.put(handlerName, webViewJavascriptInterface);
        StringBuilder sb = new StringBuilder("Adding javascript interface for handler: ");
        sb.append(handlerName);
        Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, sb.toString(), new Object[0]);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.mainScope, null, null, new C03601(webViewJavascriptInterface, handlerName, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$handleJavascriptMessage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DefaultInAppMessageEventHandler.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$handleJavascriptMessage$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $handlerName;
        final /* synthetic */ WebViewJavascriptInterface $javascriptInterface;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WebView webView = DefaultInAppMessageEventHandler.this.getWebView$core_phoneRelease().get();
                if (webView == null) {
                    Log.warning(ServiceConstants.LOG_TAG, DefaultInAppMessageEventHandler.LOG_SOURCE, "Web view is null. Cannot add javascript interface.", new Object[0]);
                    return Unit.INSTANCE;
                }
                webView.addJavascriptInterface(this.$javascriptInterface, this.$handlerName);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultInAppMessageEventHandler.this.new C03601(this.$javascriptInterface, this.$handlerName, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03601(WebViewJavascriptInterface webViewJavascriptInterface, String str, Continuation<? super C03601> continuation) {
            super(2, continuation);
            this.$javascriptInterface = webViewJavascriptInterface;
            this.$handlerName = str;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventHandler
    public final void evaluateJavascript(String jsContent, AdobeCallback<String> callback) {
        Intrinsics.checkNotNullParameter(jsContent, "");
        Intrinsics.checkNotNullParameter(callback, "");
        if (jsContent.length() == 0) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Javascript content is empty. Cannot evaluate javascript.", new Object[0]);
            return;
        }
        WebView webView = this.webView.get();
        if (webView == null) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Web view is null. Cannot evaluate javascript.", new Object[0]);
            return;
        }
        try {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.mainScope, null, null, new AnonymousClass1(webView, URLDecoder.decode(jsContent, "UTF-8"), callback, null), 3, null);
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = new StringBuilder("Unsupported encoding exception while decoding javascript content. ");
            sb.append(e.getMessage());
            Log.warning(ServiceConstants.LOG_TAG, LOG_SOURCE, sb.toString(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$evaluateJavascript$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DefaultInAppMessageEventHandler.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$evaluateJavascript$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebView $activeWebView;
        final /* synthetic */ AdobeCallback<String> $callback;
        final /* synthetic */ String $urlDecodedString;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WebView webView = this.$activeWebView;
                String str = this.$urlDecodedString;
                final AdobeCallback<String> adobeCallback = this.$callback;
                webView.evaluateJavascript(str, new ValueCallback() { // from class: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$evaluateJavascript$1$$ExternalSyntheticLambda0
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        DefaultInAppMessageEventHandler.AnonymousClass1.invokeSuspend$lambda$0(adobeCallback, (String) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(AdobeCallback adobeCallback, String str) {
            StringBuilder sb = new StringBuilder("Invoking callback with result: ");
            sb.append(str);
            Log.trace(ServiceConstants.LOG_TAG, DefaultInAppMessageEventHandler.LOG_SOURCE, sb.toString(), new Object[0]);
            adobeCallback.call(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$activeWebView, this.$urlDecodedString, this.$callback, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WebView webView, String str, AdobeCallback<String> adobeCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activeWebView = webView;
            this.$urlDecodedString = str;
            this.$callback = adobeCallback;
        }
    }

    public final void onNewWebView$core_phoneRelease(WebView webView) {
        Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Internal web view was reset.", new Object[0]);
        if (webView != null) {
            this.webView = new WeakReference<>(webView);
            for (Map.Entry<String, WebViewJavascriptInterface> entry : this.scriptHandlers.entrySet()) {
                String key = entry.getKey();
                WebViewJavascriptInterface value = entry.getValue();
                StringBuilder sb = new StringBuilder("Re-adding javascript interface for handler: ");
                sb.append(key);
                Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, sb.toString(), new Object[0]);
                webView.addJavascriptInterface(value, key);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler$WebViewJavascriptInterface;", "", "Lkotlin/Function1;", "", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "js", "run", "(Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class WebViewJavascriptInterface {
        private final Function1<String, Unit> callback;

        /* JADX WARN: Multi-variable type inference failed */
        public WebViewJavascriptInterface(Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "");
            this.callback = function1;
        }

        @JavascriptInterface
        public final void run(String js) {
            Intrinsics.checkNotNullParameter(js, "");
            this.callback.invoke(js);
        }
    }

    public final WeakReference<WebView> getWebView$core_phoneRelease() {
        return this.webView;
    }
}
