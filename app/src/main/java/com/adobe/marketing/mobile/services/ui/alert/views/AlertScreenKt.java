package com.adobe.marketing.mobile.services.ui.alert.views;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.AndroidAlertDialog_androidKt;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.SecureFlagPolicy;
import com.adobe.marketing.mobile.services.ui.alert.AlertSettings;
import com.adobe.marketing.mobile.services.ui.common.PresentationStateManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aI\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "presentationStateManager", "Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;", "alertSettings", "Lkotlin/Function0;", "", "onPositiveResponse", "onNegativeResponse", "onBackPressed", "AlertScreen", "(Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AlertScreenKt {
    public static final void AlertScreen(final PresentationStateManager presentationStateManager, final AlertSettings alertSettings, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(presentationStateManager, "");
        Intrinsics.checkNotNullParameter(alertSettings, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function02, "");
        Intrinsics.checkNotNullParameter(function03, "");
        Composer composerFlutterError = composer.FlutterError(-628276247);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(presentationStateManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(alertSettings) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function02) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function03) ? 16384 : 8192;
        }
        final int i3 = i2;
        if ((46811 & i3) != 9362 || !composerFlutterError.ICustomTabsServiceDefault()) {
            AnimatedVisibilityKt.FlutterError(presentationStateManager.getVisibilityState(), null, EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) null, 0.0f, 3), null, null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 238366737, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt.AlertScreen.1
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                    invoke(animatedVisibilityScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(animatedVisibilityScope, "");
                    DialogProperties dialogProperties = new DialogProperties(true, false, (SecureFlagPolicy) null, 4, (DefaultConstructorMarker) null);
                    final Function0<Unit> function04 = function03;
                    composer2.IsEnabledMessage(1157296644);
                    boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(function04);
                    Object objICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
                    if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt$AlertScreen$1$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public final /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function04.invoke();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }
                        };
                        composer2.FlutterError(objICustomTabsCallback_Parcel);
                    }
                    composer2.Messages_gKt();
                    Function0 function05 = (Function0) objICustomTabsCallback_Parcel;
                    final AlertSettings alertSettings2 = alertSettings;
                    final Function0<Unit> function06 = function0;
                    final int i5 = i3;
                    ComposableLambda composableLambdaColorUtilsCompanion = ComposableLambdaKt.ColorUtilsCompanion(composer2, -577311655, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt.AlertScreen.1.2
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i6) {
                            if ((i6 & 11) == 2 && composer3.ICustomTabsServiceDefault()) {
                                composer3.ICustomTabsCallbackStub();
                                return;
                            }
                            final String positiveButtonText = alertSettings2.getPositiveButtonText();
                            if (positiveButtonText != null) {
                                final Function0<Unit> function07 = function06;
                                composer3.IsEnabledMessage(1157296644);
                                boolean zIsEnabledMessageCompanion2 = composer3.IsEnabledMessageCompanion(function07);
                                Object objICustomTabsCallback_Parcel2 = composer3.ICustomTabsCallback_Parcel();
                                if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                                    objICustomTabsCallback_Parcel2 = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt$AlertScreen$1$2$1$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final /* bridge */ /* synthetic */ Unit invoke() {
                                            invoke2();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            function07.invoke();
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }
                                    };
                                    composer3.FlutterError(objICustomTabsCallback_Parcel2);
                                }
                                composer3.Messages_gKt();
                                ButtonKt.FlutterError((Function0) objICustomTabsCallback_Parcel2, TestTagKt.IsEnabledMessageCompanion(Modifier.INSTANCE, AlertTestTags.POSITIVE_BUTTON), false, null, null, null, null, ComposableLambdaKt.ColorUtilsCompanion(composer3, -821678530, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt$AlertScreen$1$2$1$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                        invoke(rowScope, composer4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope rowScope, Composer composer4, int i7) {
                                        Intrinsics.checkNotNullParameter(rowScope, "");
                                        if ((i7 & 81) == 16 && composer4.ICustomTabsServiceDefault()) {
                                            composer4.ICustomTabsCallbackStub();
                                        } else {
                                            TextKt.IsEnabledMessageCompanion(positiveButtonText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 131070);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }
                                }), composer3, 805306416, 508);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }
                    });
                    final AlertSettings alertSettings3 = alertSettings;
                    final Function0<Unit> function07 = function02;
                    final int i6 = i3;
                    ComposableLambda composableLambdaColorUtilsCompanion2 = ComposableLambdaKt.ColorUtilsCompanion(composer2, 1587721179, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt.AlertScreen.1.3
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            if ((i7 & 11) == 2 && composer3.ICustomTabsServiceDefault()) {
                                composer3.ICustomTabsCallbackStub();
                                return;
                            }
                            final String negativeButtonText = alertSettings3.getNegativeButtonText();
                            if (negativeButtonText != null) {
                                final Function0<Unit> function08 = function07;
                                composer3.IsEnabledMessage(1157296644);
                                boolean zIsEnabledMessageCompanion2 = composer3.IsEnabledMessageCompanion(function08);
                                Object objICustomTabsCallback_Parcel2 = composer3.ICustomTabsCallback_Parcel();
                                if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                                    objICustomTabsCallback_Parcel2 = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt$AlertScreen$1$3$1$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final /* bridge */ /* synthetic */ Unit invoke() {
                                            invoke2();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            function08.invoke();
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }
                                    };
                                    composer3.FlutterError(objICustomTabsCallback_Parcel2);
                                }
                                composer3.Messages_gKt();
                                ButtonKt.FlutterError((Function0) objICustomTabsCallback_Parcel2, TestTagKt.IsEnabledMessageCompanion(Modifier.INSTANCE, AlertTestTags.NEGATIVE_BUTTON), false, null, null, null, null, ComposableLambdaKt.ColorUtilsCompanion(composer3, 1343354304, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt$AlertScreen$1$3$1$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public final /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                        invoke(rowScope, composer4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope rowScope, Composer composer4, int i8) {
                                        Intrinsics.checkNotNullParameter(rowScope, "");
                                        if ((i8 & 81) == 16 && composer4.ICustomTabsServiceDefault()) {
                                            composer4.ICustomTabsCallbackStub();
                                        } else {
                                            TextKt.IsEnabledMessageCompanion(negativeButtonText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 131070);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }
                                }), composer3, 805306416, 508);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }
                    });
                    final AlertSettings alertSettings4 = alertSettings;
                    ComposableLambda composableLambdaColorUtilsCompanion3 = ComposableLambdaKt.ColorUtilsCompanion(composer2, 522753948, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt.AlertScreen.1.4
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            if ((i7 & 11) != 2 || !composer3.ICustomTabsServiceDefault()) {
                                TextKt.IsEnabledMessageCompanion(alertSettings4.getTitle(), TestTagKt.IsEnabledMessageCompanion(Modifier.INSTANCE, AlertTestTags.TITLE_TEXT), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 48, 0, 131068);
                            } else {
                                composer3.ICustomTabsCallbackStub();
                            }
                        }

                        {
                            super(2);
                        }
                    });
                    final AlertSettings alertSettings5 = alertSettings;
                    AndroidAlertDialog_androidKt.FlutterError(function05, composableLambdaColorUtilsCompanion, null, composableLambdaColorUtilsCompanion2, composableLambdaColorUtilsCompanion3, ComposableLambdaKt.ColorUtilsCompanion(composer2, -542213283, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt.AlertScreen.1.5
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            if ((i7 & 11) != 2 || !composer3.ICustomTabsServiceDefault()) {
                                TextKt.IsEnabledMessageCompanion(alertSettings5.getMessage(), TestTagKt.IsEnabledMessageCompanion(Modifier.INSTANCE, AlertTestTags.MESSAGE_TEXT), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 48, 0, 131068);
                            } else {
                                composer3.ICustomTabsCallbackStub();
                            }
                        }

                        {
                            super(2);
                        }
                    }), null, 0L, 0L, dialogProperties, composer2, 805530672, 452);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            }), composerFlutterError, MutableTransitionState.FlutterError | 196992, 26);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.alert.views.AlertScreenKt.AlertScreen.2
                public final void invoke(Composer composer2, int i4) {
                    AlertScreenKt.AlertScreen(presentationStateManager, alertSettings, function0, function02, function03, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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
