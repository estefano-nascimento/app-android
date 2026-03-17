package com.adobe.marketing.mobile.services.ui.message.views;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.platform.TestTagKt;
import com.adobe.marketing.mobile.services.ui.message.GestureTracker;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a-\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/animation/core/MutableTransitionState;", "", "visibility", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "inAppMessageSettings", "Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;", "gestureTracker", "", "MessageBackdrop", "(Landroidx/compose/animation/core/MutableTransitionState;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MessageBackdropKt {
    public static final void MessageBackdrop(final MutableTransitionState<Boolean> mutableTransitionState, final InAppMessageSettings inAppMessageSettings, final GestureTracker gestureTracker, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(mutableTransitionState, "");
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "");
        Intrinsics.checkNotNullParameter(gestureTracker, "");
        Composer composerFlutterError = composer.FlutterError(1950745108);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = Color.ColorUtilsCompanion(ColorKt.FlutterError(android.graphics.Color.parseColor(inAppMessageSettings.getBackdropColor())));
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        final long j = ((Color) objICustomTabsCallback_Parcel).Messages_gKt;
        AnimatedVisibilityKt.FlutterError(mutableTransitionState, null, EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) null, 0.0f, 3), EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) null, 3), null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1477579204, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageBackdropKt.MessageBackdrop.1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                invoke(animatedVisibilityScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(animatedVisibilityScope, "");
                Modifier modifierIsEnabledMessage = BackgroundKt.IsEnabledMessage(Modifier.INSTANCE.FlutterError(SizeKt.IsEnabledMessageCompanion), Color.FlutterError(j, inAppMessageSettings.getBackdropOpacity()), RectangleShapeKt.ColorUtilsCompanion());
                composer2.IsEnabledMessage(-492369756);
                Object objICustomTabsCallback_Parcel2 = composer2.ICustomTabsCallback_Parcel();
                if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel2 = InteractionSourceKt.FlutterError();
                    composer2.FlutterError(objICustomTabsCallback_Parcel2);
                }
                composer2.Messages_gKt();
                final GestureTracker gestureTracker2 = gestureTracker;
                BoxKt.ColorUtilsCompanion(TestTagKt.IsEnabledMessageCompanion(ClickableKt.IsEnabledMessage(modifierIsEnabledMessage, (MutableInteractionSource) objICustomTabsCallback_Parcel2, null, true, null, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageBackdropKt.MessageBackdrop.1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        gestureTracker2.onGesture$core_phoneRelease(InAppMessageSettings.MessageGesture.TAP_BACKGROUND);
                    }

                    {
                        super(0);
                    }
                }, 24), MessageTestTags.MESSAGE_BACKDROP), composer2, 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }), composerFlutterError, 200064 | MutableTransitionState.FlutterError | (i & 14), 18);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageBackdropKt.MessageBackdrop.2
                public final void invoke(Composer composer2, int i2) {
                    MessageBackdropKt.MessageBackdrop(mutableTransitionState, inAppMessageSettings, gestureTracker, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }
}
