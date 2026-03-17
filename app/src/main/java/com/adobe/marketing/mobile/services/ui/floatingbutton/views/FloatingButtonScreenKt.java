package com.adobe.marketing.mobile.services.ui.floatingbutton.views;

import android.content.res.Configuration;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aL\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "presentationStateManager", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "floatingButtonSettings", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;", "floatingButtonViewModel", "Lkotlin/Function0;", "", "onTapDetected", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "onPanDetected", "FloatingButtonScreen", "(Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class FloatingButtonScreenKt {
    public static final void FloatingButtonScreen(final PresentationStateManager presentationStateManager, final FloatingButtonSettings floatingButtonSettings, final FloatingButtonViewModel floatingButtonViewModel, final Function0<Unit> function0, final Function1<? super Offset, Unit> function1, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(presentationStateManager, "");
        Intrinsics.checkNotNullParameter(floatingButtonSettings, "");
        Intrinsics.checkNotNullParameter(floatingButtonViewModel, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Composer composerFlutterError = composer.FlutterError(687015214);
        AnimatedVisibilityKt.FlutterError(presentationStateManager.getVisibilityState(), null, EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) null, 0.0f, 3), null, null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -771451050, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreenKt.FloatingButtonScreen.1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                invoke(animatedVisibilityScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, int i2) {
                long portraitOffSet;
                Intrinsics.checkNotNullParameter(animatedVisibilityScope, "");
                final int i3 = ((Configuration) composer2.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError())).orientation;
                FloatingButtonSettings floatingButtonSettings2 = floatingButtonSettings;
                State<ImageBitmap> currentGraphic$core_phoneRelease = floatingButtonViewModel.getCurrentGraphic$core_phoneRelease();
                if (i3 == 2) {
                    portraitOffSet = floatingButtonViewModel.getLandscapeOffSet();
                } else {
                    portraitOffSet = floatingButtonViewModel.getPortraitOffSet();
                }
                final Function0<Unit> function02 = function0;
                composer2.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(function02);
                Object objICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreenKt$FloatingButtonScreen$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function02.invoke();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }
                    };
                    composer2.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer2.Messages_gKt();
                Function0 function03 = (Function0) objICustomTabsCallback_Parcel;
                final FloatingButtonViewModel floatingButtonViewModel2 = floatingButtonViewModel;
                final Function1<Offset, Unit> function12 = function1;
                FloatingButtonKt.m525FloatingButtonSu4bsnU(floatingButtonSettings2, currentGraphic$core_phoneRelease, portraitOffSet, function03, new Function1<Offset, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreenKt.FloatingButtonScreen.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Offset offset) {
                        m528invokek4lQ0M(offset.ColorUtils);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                    public final void m528invokek4lQ0M(long j) {
                        floatingButtonViewModel2.m522onPositionUpdate3MmeM6k$core_phoneRelease(j, i3);
                        function12.invoke(Offset.ColorUtilsCompanion(j));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                }, composer2, 8, 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }
        }), composerFlutterError, MutableTransitionState.FlutterError | 196992, 26);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreenKt.FloatingButtonScreen.2
                public final void invoke(Composer composer2, int i2) {
                    FloatingButtonScreenKt.FloatingButtonScreen(presentationStateManager, floatingButtonSettings, floatingButtonViewModel, function0, function1, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
