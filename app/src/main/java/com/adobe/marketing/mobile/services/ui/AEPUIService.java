package com.adobe.marketing.mobile.services.ui;

import android.app.Application;
import com.adobe.marketing.mobile.services.ui.alert.AlertPresentable;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonViewModel;
import com.adobe.marketing.mobile.services.ui.message.InAppMessagePresentable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u000e\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/AEPUIService;", "Lcom/adobe/marketing/mobile/services/ui/UIService;", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "presentation", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "create", "(Lcom/adobe/marketing/mobile/services/ui/Presentation;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;)Lcom/adobe/marketing/mobile/services/ui/Presentable;", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationDelegate", "", "setPresentationDelegate", "(Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;)V", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineScope;", "mainScope$delegate", "Lkotlin/Lazy;", "getMainScope", "()Lkotlinx/coroutines/CoroutineScope;", "mainScope", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AEPUIService implements UIService {
    private static final String LOG_TAG = "AEPUIService";
    private final CoroutineExceptionHandler exceptionHandler = new AEPUIService$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE);

    /* JADX INFO: renamed from: mainScope$delegate, reason: from kotlin metadata */
    private final Lazy mainScope = LazyKt.lazy(new Function0<CoroutineScope>() { // from class: com.adobe.marketing.mobile.services.ui.AEPUIService$mainScope$2
        @Override // kotlin.jvm.functions.Function0
        public final CoroutineScope invoke() {
            return CoroutineScopeKt.IsEnabledMessage(Dispatchers.FlutterError().plus(SupervisorKt.IsEnabledMessage()).plus(this.this$0.exceptionHandler));
        }

        {
            super(0);
        }
    });
    private PresentationDelegate presentationDelegate;

    private final CoroutineScope getMainScope() {
        return (CoroutineScope) this.mainScope.getValue();
    }

    @Override // com.adobe.marketing.mobile.services.ui.UIService
    public final <T extends Presentation<T>> Presentable<T> create(T presentation, PresentationUtilityProvider presentationUtilityProvider) {
        Intrinsics.checkNotNullParameter(presentation, "");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "");
        Application application = presentationUtilityProvider.getApplication();
        if (application == null) {
            throw new IllegalStateException("Application is null. Please provide a valid application instance.");
        }
        AppLifecycleProvider.INSTANCE.getINSTANCE().start$core_phoneRelease(application);
        if (presentation instanceof InAppMessage) {
            return new InAppMessagePresentable((InAppMessage) presentation, this.presentationDelegate, presentationUtilityProvider, AppLifecycleProvider.INSTANCE.getINSTANCE(), getMainScope());
        }
        if (presentation instanceof Alert) {
            return new AlertPresentable((Alert) presentation, this.presentationDelegate, presentationUtilityProvider, AppLifecycleProvider.INSTANCE.getINSTANCE(), getMainScope());
        }
        if (presentation instanceof FloatingButton) {
            FloatingButton floatingButton = (FloatingButton) presentation;
            return new FloatingButtonPresentable(floatingButton, new FloatingButtonViewModel(floatingButton.getSettings()), this.presentationDelegate, presentationUtilityProvider, AppLifecycleProvider.INSTANCE.getINSTANCE(), getMainScope());
        }
        StringBuilder sb = new StringBuilder("Presentation type: ");
        sb.append(presentation);
        sb.append(" not supported");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.adobe.marketing.mobile.services.ui.UIService
    public final void setPresentationDelegate(PresentationDelegate presentationDelegate) {
        Intrinsics.checkNotNullParameter(presentationDelegate, "");
        this.presentationDelegate = presentationDelegate;
    }
}
