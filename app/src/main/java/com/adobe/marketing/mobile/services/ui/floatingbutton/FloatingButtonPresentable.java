package com.adobe.marketing.mobile.services.ui.floatingbutton;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.ComposeView;
import com.adobe.marketing.mobile.services.ui.FloatingButton;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.common.AEPPresentable;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreenKt;
import com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonTestTags;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u00102\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonPresentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", FloatingButtonTestTags.FLOATING_BUTTON, "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;", "floatingButtonViewModel", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "appLifecycleProvider", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "<init>", "(Lcom/adobe/marketing/mobile/services/ui/FloatingButton;Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "", "gateDisplay", "()Z", "Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "getContent", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "getPresentation", "()Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", "", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "visiblePresentations", "hasConflicts", "(Ljava/util/List;)Z", "Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonPresentable$floatingButtonEventHandler$1;", "floatingButtonEventHandler", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonPresentable$floatingButtonEventHandler$1;", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FloatingButtonPresentable extends AEPPresentable<FloatingButton> {
    private final FloatingButton floatingButton;
    private final FloatingButtonPresentable$floatingButtonEventHandler$1 floatingButtonEventHandler;
    private final FloatingButtonViewModel floatingButtonViewModel;

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final boolean gateDisplay() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$floatingButtonEventHandler$1] */
    public FloatingButtonPresentable(FloatingButton floatingButton, FloatingButtonViewModel floatingButtonViewModel, PresentationDelegate presentationDelegate, PresentationUtilityProvider presentationUtilityProvider, AppLifecycleProvider appLifecycleProvider, CoroutineScope coroutineScope) {
        super(floatingButton, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, coroutineScope);
        Intrinsics.checkNotNullParameter(floatingButton, "");
        Intrinsics.checkNotNullParameter(floatingButtonViewModel, "");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        this.floatingButton = floatingButton;
        this.floatingButtonViewModel = floatingButtonViewModel;
        ?? r10 = new FloatingButtonEventHandler() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$floatingButtonEventHandler$1
            @Override // com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventHandler
            public final void updateGraphic(Bitmap graphic) {
                Intrinsics.checkNotNullParameter(graphic, "");
                this.this$0.floatingButtonViewModel.onGraphicUpdate$core_phoneRelease(graphic);
            }
        };
        this.floatingButtonEventHandler = r10;
        floatingButton.setEventHandler$core_phoneRelease((FloatingButtonEventHandler) r10);
        floatingButtonViewModel.onGraphicUpdate$core_phoneRelease(floatingButton.getSettings().getInitialGraphic());
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AEPPresentable
    public final ComposeView getContent(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "");
        ComposeView composeView = new ComposeView(getThemedContext$core_phoneRelease(activityContext), null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.FlutterError(302621519, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$getContent$1$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 11) != 2 || !composer.ICustomTabsServiceDefault()) {
                    PresentationStateManager presentationStateManager = this.this$0.getPresentationStateManager();
                    FloatingButtonSettings settings = this.this$0.floatingButton.getSettings();
                    FloatingButtonViewModel floatingButtonViewModel = this.this$0.floatingButtonViewModel;
                    final FloatingButtonPresentable floatingButtonPresentable = this.this$0;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$getContent$1$1.1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            floatingButtonPresentable.floatingButton.getEventListener().onTapDetected(floatingButtonPresentable);
                        }

                        {
                            super(0);
                        }
                    };
                    final FloatingButtonPresentable floatingButtonPresentable2 = this.this$0;
                    FloatingButtonScreenKt.FloatingButtonScreen(presentationStateManager, settings, floatingButtonViewModel, function0, new Function1<Offset, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonPresentable$getContent$1$1.2
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(Offset offset) {
                            m519invokek4lQ0M(offset.ColorUtils);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                        public final void m519invokek4lQ0M(long j) {
                            floatingButtonPresentable2.floatingButton.getEventListener().onPanDetected(floatingButtonPresentable2);
                        }

                        {
                            super(1);
                        }
                    }, composer, MutableTransitionState.FlutterError | 576);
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
        return false;
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    /* JADX INFO: renamed from: getPresentation, reason: from getter */
    public final FloatingButton getFloatingButton() {
        return this.floatingButton;
    }
}
