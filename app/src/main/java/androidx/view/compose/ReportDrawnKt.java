package androidx.view.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.view.FullyDrawnReporter;
import androidx.view.FullyDrawnReporterOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\u0007\u001a\u00020\u00002\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "p0", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "", "ColorUtils", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ReportDrawnKt {
    public static final void ColorUtils(final Function0<Boolean> function0, Composer composer, final int i) {
        int i2;
        final FullyDrawnReporter fullyDrawnReporter;
        Composer composerFlutterError = composer.FlutterError(-2047119994);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            LocalFullyDrawnReporterOwner localFullyDrawnReporterOwner = LocalFullyDrawnReporterOwner.INSTANCE;
            FullyDrawnReporterOwner fullyDrawnReporterOwnerIsEnabledMessageCompanion = LocalFullyDrawnReporterOwner.IsEnabledMessageCompanion(composerFlutterError);
            if (fullyDrawnReporterOwnerIsEnabledMessageCompanion == null || (fullyDrawnReporter = fullyDrawnReporterOwnerIsEnabledMessageCompanion.getFullyDrawnReporter()) == null) {
                ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
                if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                    scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            ReportDrawnKt.ColorUtils(function0, composer2, i | 1);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }
                    });
                    return;
                }
                return;
            }
            composerFlutterError.IsEnabledMessage(-537074000);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(fullyDrawnReporter);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(function0);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        if (!fullyDrawnReporter.IsEnabledMessage()) {
                            final ReportDrawnComposition reportDrawnComposition = new ReportDrawnComposition(fullyDrawnReporter, function0);
                            return new DisposableEffectResult() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1$invoke$$inlined$onDispose$2
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public final void dispose() {
                                    reportDrawnComposition.ColorUtilsCompanion();
                                }
                            };
                        }
                        return new DisposableEffectResult() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                            }
                        };
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.IsEnabledMessage(fullyDrawnReporter, function0, (Function1) objICustomTabsCallback_Parcel, composerFlutterError);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ReportDrawnKt.ColorUtils(function0, composer2, i | 1);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final void IsEnabledMessage(Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-1357012904);
        if (i == 0 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            ColorUtils(new Function0<Boolean>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawn$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    return Boolean.TRUE;
                }
            }, composerFlutterError, 6);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawn$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ReportDrawnKt.IsEnabledMessage(composer2, i | 1);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final void ColorUtilsCompanion(final Function1<? super Continuation<? super Unit>, ? extends Object> function1, Composer composer, final int i) {
        int i2;
        FullyDrawnReporter fullyDrawnReporter;
        Composer composerFlutterError = composer.FlutterError(945311272);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            LocalFullyDrawnReporterOwner localFullyDrawnReporterOwner = LocalFullyDrawnReporterOwner.INSTANCE;
            FullyDrawnReporterOwner fullyDrawnReporterOwnerIsEnabledMessageCompanion = LocalFullyDrawnReporterOwner.IsEnabledMessageCompanion(composerFlutterError);
            if (fullyDrawnReporterOwnerIsEnabledMessageCompanion == null || (fullyDrawnReporter = fullyDrawnReporterOwnerIsEnabledMessageCompanion.getFullyDrawnReporter()) == null) {
                ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
                if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                    scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$fullyDrawnReporter$1
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            ReportDrawnKt.ColorUtilsCompanion(function1, composer2, i | 1);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }
                    });
                    return;
                }
                return;
            }
            composerFlutterError.IsEnabledMessage(-100805929);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(fullyDrawnReporter);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(function1);
            ReportDrawnKt$ReportDrawnAfter$1$1 reportDrawnKt$ReportDrawnAfter$1$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || reportDrawnKt$ReportDrawnAfter$1$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                reportDrawnKt$ReportDrawnAfter$1$1ICustomTabsCallback_Parcel = new ReportDrawnKt$ReportDrawnAfter$1$1(fullyDrawnReporter, function1, null);
                composerFlutterError.FlutterError(reportDrawnKt$ReportDrawnAfter$1$1ICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.IsEnabledMessageCompanion(function1, fullyDrawnReporter, (Function2) reportDrawnKt$ReportDrawnAfter$1$1ICustomTabsCallback_Parcel, composerFlutterError);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ReportDrawnKt.ColorUtilsCompanion(function1, composer2, i | 1);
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
