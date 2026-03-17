package com.adobe.marketing.mobile.services.ui.alert;

import android.content.Context;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.adobe.marketing.mobile.services.ui.Alert;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt;
import com.adobe.marketing.mobile.services.ui.common.AEPPresentable;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u000e2\u0010\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/alert/AlertPresentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "Lcom/adobe/marketing/mobile/services/ui/Alert;", "alert", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "appLifecycleProvider", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "<init>", "(Lcom/adobe/marketing/mobile/services/ui/Alert;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "", "gateDisplay", "()Z", "Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "getContent", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "getPresentation", "()Lcom/adobe/marketing/mobile/services/ui/Alert;", "", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "visiblePresentations", "hasConflicts", "(Ljava/util/List;)Z", "Lcom/adobe/marketing/mobile/services/ui/Alert;", "getAlert"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AlertPresentable extends AEPPresentable<Alert> {
    private final Alert alert;

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final boolean gateDisplay() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertPresentable(Alert alert, PresentationDelegate presentationDelegate, PresentationUtilityProvider presentationUtilityProvider, AppLifecycleProvider appLifecycleProvider, CoroutineScope coroutineScope) {
        super(alert, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, coroutineScope);
        Intrinsics.checkNotNullParameter(alert, "");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        this.alert = alert;
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final ComposeView getContent(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "");
        ComposeView composeView = new ComposeView(activityContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.FlutterError(1228840351, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 11) != 2 || !composer.ICustomTabsServiceDefault()) {
                    PresentationStateManager presentationStateManager = this.this$0.getPresentationStateManager();
                    AlertSettings settings = this.this$0.getAlert().getSettings();
                    final AlertPresentable alertPresentable = this.this$0;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1.1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            alertPresentable.getAlert().getEventListener().onPositiveResponse(alertPresentable);
                            alertPresentable.dismiss();
                        }

                        {
                            super(0);
                        }
                    };
                    final AlertPresentable alertPresentable2 = this.this$0;
                    Function0<Unit> function02 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            alertPresentable2.getAlert().getEventListener().onNegativeResponse(alertPresentable2);
                            alertPresentable2.dismiss();
                        }

                        {
                            super(0);
                        }
                    };
                    final AlertPresentable alertPresentable3 = this.this$0;
                    AlertScreenKt.AlertScreen(presentationStateManager, settings, function0, function02, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.AlertPresentable$getContent$1$1.3
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            alertPresentable3.dismiss();
                        }

                        {
                            super(0);
                        }
                    }, composer, MutableTransitionState.FlutterError);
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
            if ((presentation instanceof Alert) || (presentation instanceof InAppMessage)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public final Alert getPresentation() {
        return this.alert;
    }

    public final Alert getAlert() {
        return this.alert;
    }
}
