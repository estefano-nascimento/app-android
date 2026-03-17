package com.adobe.marketing.mobile.services.ui.message;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.adobe.marketing.mobile.services.ui.Alert;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationListener;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.common.AEPPresentable;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import com.adobe.marketing.mobile.services.ui.message.views.MessageKt;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J!\u0010+\u001a\u00020\u001a2\u0010\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0(H\u0016¢\u0006\u0004\b+\u0010,R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessagePresentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "Lcom/adobe/marketing/mobile/services/ui/InAppMessage;", "inAppMessage", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "appLifecycleProvider", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "<init>", "(Lcom/adobe/marketing/mobile/services/ui/InAppMessage;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "Landroid/webkit/WebView;", "webView", "applyWebViewSettings$core_phoneRelease", "(Landroid/webkit/WebView;)Landroid/webkit/WebView;", "Lkotlin/Function0;", "", "onAnimationComplete", "awaitExitAnimation", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageWebViewClient;", "createWebViewClient", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageWebViewClient;", "", "gateDisplay", "()Z", "Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "getContent", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "getPresentation", "()Lcom/adobe/marketing/mobile/services/ui/InAppMessage;", "", "uri", "handleInAppUri$core_phoneRelease", "(Ljava/lang/String;)Z", "", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "visiblePresentations", "hasConflicts", "(Ljava/util/List;)Z", "animationCompleteCallback", "Lkotlin/jvm/functions/Function0;", "Lcom/adobe/marketing/mobile/services/ui/InAppMessage;", "Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler;", "inAppMessageEventHandler", "Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler;", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InAppMessagePresentable extends AEPPresentable<InAppMessage> {
    public static final String BASE_URL = "file:///android_asset/";
    private static final String LOG_SOURCE = "InAppMessagePresentable";
    public static final String TEXT_HTML_MIME_TYPE = "text/html";
    private Function0<Unit> animationCompleteCallback;
    private final InAppMessage inAppMessage;
    private final DefaultInAppMessageEventHandler inAppMessageEventHandler;
    private final PresentationDelegate presentationDelegate;
    private final PresentationUtilityProvider presentationUtilityProvider;

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final boolean gateDisplay() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppMessagePresentable(InAppMessage inAppMessage, PresentationDelegate presentationDelegate, PresentationUtilityProvider presentationUtilityProvider, AppLifecycleProvider appLifecycleProvider, CoroutineScope coroutineScope) {
        super(inAppMessage, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, coroutineScope);
        Intrinsics.checkNotNullParameter(inAppMessage, "");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        this.inAppMessage = inAppMessage;
        this.presentationDelegate = presentationDelegate;
        this.presentationUtilityProvider = presentationUtilityProvider;
        DefaultInAppMessageEventHandler defaultInAppMessageEventHandler = new DefaultInAppMessageEventHandler(new LinkedHashMap(), coroutineScope);
        this.inAppMessageEventHandler = defaultInAppMessageEventHandler;
        inAppMessage.setEventHandler$core_phoneRelease(defaultInAppMessageEventHandler);
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final ComposeView getContent(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "");
        ComposeView composeView = new ComposeView(activityContext, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        composeView.setContent(ComposableLambdaKt.FlutterError(-2139146386, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 11) != 2 || !composer.ICustomTabsServiceDefault()) {
                    PresentationStateManager presentationStateManager = this.this$0.getPresentationStateManager();
                    InAppMessageSettings settings = this.this$0.inAppMessage.getSettings();
                    final InAppMessagePresentable inAppMessagePresentable = this.this$0;
                    Function1<WebView, Unit> function1 = new Function1<WebView, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Unit invoke(WebView webView) {
                            invoke2(webView);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(WebView webView) {
                            Intrinsics.checkNotNullParameter(webView, "");
                            inAppMessagePresentable.applyWebViewSettings$core_phoneRelease(webView);
                            inAppMessagePresentable.inAppMessageEventHandler.onNewWebView$core_phoneRelease(webView);
                        }

                        {
                            super(1);
                        }
                    };
                    final InAppMessagePresentable inAppMessagePresentable2 = this.this$0;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            if (inAppMessagePresentable2.getState() != Presentable.State.DETACHED) {
                                return;
                            }
                            Function0 function02 = inAppMessagePresentable2.animationCompleteCallback;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            inAppMessagePresentable2.animationCompleteCallback = null;
                        }

                        {
                            super(0);
                        }
                    };
                    final InAppMessagePresentable inAppMessagePresentable3 = this.this$0;
                    Function0<Unit> function02 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.3
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            inAppMessagePresentable3.inAppMessage.getEventListener().onBackPressed(inAppMessagePresentable3);
                            inAppMessagePresentable3.dismiss();
                        }

                        {
                            super(0);
                        }
                    };
                    final InAppMessagePresentable inAppMessagePresentable4 = this.this$0;
                    MessageKt.MessageScreen(presentationStateManager, settings, function1, function0, function02, new Function1<InAppMessageSettings.MessageGesture, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable$getContent$1$1.4
                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Unit invoke(InAppMessageSettings.MessageGesture messageGesture) {
                            invoke2(messageGesture);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(InAppMessageSettings.MessageGesture messageGesture) {
                            Intrinsics.checkNotNullParameter(messageGesture, "");
                            inAppMessagePresentable4.dismiss();
                            String str = inAppMessagePresentable4.inAppMessage.getSettings().getGestureMap().get(messageGesture);
                            if (str != null) {
                                inAppMessagePresentable4.handleInAppUri$core_phoneRelease(str);
                            }
                        }

                        {
                            super(1);
                        }
                    }, composer, MutableTransitionState.FlutterError | 64);
                    return;
                }
                composer.ICustomTabsCallbackStub();
            }

            {
                super(2);
            }
        }));
        return composeView;
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final boolean hasConflicts(List<? extends Presentation<?>> visiblePresentations) {
        Intrinsics.checkNotNullParameter(visiblePresentations, "");
        List<? extends Presentation<?>> list = visiblePresentations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Presentation presentation = (Presentation) it.next();
            if ((presentation instanceof InAppMessage) || (presentation instanceof Alert)) {
                return true;
            }
        }
        return false;
    }

    public final WebView applyWebViewSettings$core_phoneRelease(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "");
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setDomStorageEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        settings.setDefaultTextEncodingName(StandardCharsets.UTF_8.name());
        settings.setMediaPlaybackRequiresUserGesture(false);
        webView.setVerticalScrollBarEnabled(this.inAppMessage.getSettings().getGestureMap().isEmpty());
        webView.setHorizontalScrollBarEnabled(this.inAppMessage.getSettings().getGestureMap().isEmpty());
        webView.setScrollbarFadingEnabled(true);
        webView.setScrollBarStyle(0);
        webView.setBackgroundColor(0);
        webView.setWebViewClient(createWebViewClient());
        return webView;
    }

    private final InAppMessageWebViewClient createWebViewClient() {
        return new InAppMessageWebViewClient(this.inAppMessage.getSettings(), this.presentationUtilityProvider, new Function1<String, Boolean>() { // from class: com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable.createWebViewClient.1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "");
                return Boolean.valueOf(InAppMessagePresentable.this.handleInAppUri$core_phoneRelease(str));
            }

            {
                super(1);
            }
        });
    }

    public final boolean handleInAppUri$core_phoneRelease(String uri) {
        PresentationDelegate presentationDelegate;
        Intrinsics.checkNotNullParameter(uri, "");
        InAppMessagePresentable inAppMessagePresentable = this;
        boolean z = this.inAppMessage.getEventListener().onUrlLoading(inAppMessagePresentable, uri) || this.presentationUtilityProvider.openUri(uri);
        if (z && (presentationDelegate = this.presentationDelegate) != null) {
            presentationDelegate.onContentLoaded(inAppMessagePresentable, new PresentationListener.PresentationContent.UrlContent(uri));
        }
        return z;
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    /* JADX INFO: renamed from: getPresentation, reason: from getter */
    public final InAppMessage getInAppMessage() {
        return this.inAppMessage;
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final void awaitExitAnimation(Function0<Unit> onAnimationComplete) {
        Intrinsics.checkNotNullParameter(onAnimationComplete, "");
        this.animationCompleteCallback = onAnimationComplete;
    }
}
