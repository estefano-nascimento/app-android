package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.ClipScrollableContainerKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0089\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"LazyStaggeredGrid", "", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacing", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "Lkotlin/ExtensionFunctionType;", "LazyStaggeredGrid-LJWHXA8", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZFFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridKt {
    public static final void ColorUtils(final LazyStaggeredGridState lazyStaggeredGridState, final Orientation orientation, final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider, Modifier modifier, PaddingValues paddingValues, boolean z, FlingBehavior flingBehavior, boolean z2, float f, float f2, final Function1<? super LazyStaggeredGridScope, Unit> function1, Composer composer, final int i, final int i2, final int i3) {
        FlingBehavior flingBehaviorIsEnabledMessage;
        Composer composerFlutterError = composer.FlutterError(288295126);
        Modifier modifier2 = (i3 & 8) != 0 ? Modifier.INSTANCE : modifier;
        PaddingValues paddingValuesIsEnabledMessageCompanion = (i3 & 16) != 0 ? PaddingKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)) : paddingValues;
        boolean z3 = (i3 & 32) != 0 ? false : z;
        if ((i3 & 64) != 0) {
            ScrollableDefaults scrollableDefaults = ScrollableDefaults.INSTANCE;
            flingBehaviorIsEnabledMessage = ScrollableDefaults.IsEnabledMessage(composerFlutterError);
        } else {
            flingBehaviorIsEnabledMessage = flingBehavior;
        }
        boolean z4 = (i3 & 128) != 0 ? true : z2;
        float fFlutterError = (i3 & 256) != 0 ? Dp.FlutterError(0.0f) : f;
        float fFlutterError2 = (i3 & 512) != 0 ? Dp.FlutterError(0.0f) : f2;
        ScrollableDefaults scrollableDefaults2 = ScrollableDefaults.INSTANCE;
        OverscrollEffect overscrollEffectColorUtils = ScrollableDefaults.ColorUtils(composerFlutterError);
        Function0<LazyStaggeredGridItemProvider> function0FlutterError = LazyStaggeredGridItemProviderKt.FlutterError(lazyStaggeredGridState, function1, composerFlutterError, ((i2 << 3) & 112) | 8);
        composerFlutterError.IsEnabledMessage(773894976);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composerFlutterError));
            composerFlutterError.FlutterError(compositionScopedCoroutineScopeCanceller);
            objICustomTabsCallback_Parcel = compositionScopedCoroutineScopeCanceller;
        }
        composerFlutterError.Messages_gKt();
        CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
        composerFlutterError.Messages_gKt();
        final PaddingValues paddingValues2 = paddingValuesIsEnabledMessageCompanion;
        final boolean z5 = z3;
        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function2ColorUtilsCompanion = LazyStaggeredGridMeasurePolicyKt.ColorUtilsCompanion(lazyStaggeredGridState, function0FlutterError, paddingValuesIsEnabledMessageCompanion, z3, orientation, fFlutterError, fFlutterError2, colorUtilsCompanion, lazyGridStaggeredGridSlotsProvider, composerFlutterError);
        Modifier modifierColorUtilsCompanion = ClipScrollableContainerKt.ColorUtilsCompanion(LazyLayoutSemanticsKt.FlutterError(modifier2.FlutterError(lazyStaggeredGridState.getIEngagementSignalsCallbackDefault()).FlutterError(lazyStaggeredGridState.getArtificialStackFrames()), function0FlutterError, LazyStaggeredGridSemanticsKt.ColorUtils(lazyStaggeredGridState, z5, composerFlutterError), orientation, z4, z5, composerFlutterError), orientation);
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateIsEnabledMessage = LazyStaggeredGridBeyondBoundsModifierKt.IsEnabledMessage(lazyStaggeredGridState, composerFlutterError);
        LazyLayoutBeyondBoundsInfo iCustomTabsCallback = lazyStaggeredGridState.getICustomTabsCallback();
        LayoutDirection layoutDirection = (LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
        int i4 = MutableVector.IsEnabledMessageCompanion;
        Modifier modifierColorUtilsCompanion2 = OverscrollKt.ColorUtilsCompanion(LazyLayoutBeyondBoundsModifierLocalKt.ColorUtils(modifierColorUtilsCompanion, lazyLayoutBeyondBoundsStateIsEnabledMessage, iCustomTabsCallback, z5, layoutDirection, orientation, z4, composerFlutterError), overscrollEffectColorUtils);
        ScrollableDefaults scrollableDefaults3 = ScrollableDefaults.INSTANCE;
        LazyLayoutKt.IsEnabledMessage(function0FlutterError, ScrollableKt.ColorUtils(modifierColorUtilsCompanion2, lazyStaggeredGridState, orientation, overscrollEffectColorUtils, z4, ScrollableDefaults.IsEnabledMessageCompanion((LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi()), orientation, z5), flingBehaviorIsEnabledMessage, lazyStaggeredGridState.getICustomTabsCallback_Parcel()), lazyStaggeredGridState.getICustomTabsService_Parcel(), function2ColorUtilsCompanion, composerFlutterError, 0, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            final Modifier modifier3 = modifier2;
            final FlingBehavior flingBehavior2 = flingBehaviorIsEnabledMessage;
            final boolean z6 = z4;
            final float f3 = fFlutterError;
            final float f4 = fFlutterError2;
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    LazyStaggeredGridKt.ColorUtils(lazyStaggeredGridState, orientation, lazyGridStaggeredGridSlotsProvider, modifier3, paddingValues2, z5, flingBehavior2, z6, f3, f4, function1, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i2), i3);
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
