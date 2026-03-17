package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aw\u0010\u0017\u001a\u0019\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0012¢\u0006\u0002\b\u00162\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "p0", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "p1", "Landroidx/compose/foundation/layout/PaddingValues;", "p2", "", "p3", "Landroidx/compose/foundation/gestures/Orientation;", "p4", "Landroidx/compose/ui/unit/Dp;", "p5", "p6", "Lkotlinx/coroutines/CoroutineScope;", "p7", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "p8", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;FFLkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/runtime/Composer;)Lkotlin/jvm/functions/Function2;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasurePolicyKt {
    public static final Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> ColorUtilsCompanion(final LazyStaggeredGridState lazyStaggeredGridState, final Function0<? extends LazyStaggeredGridItemProvider> function0, final PaddingValues paddingValues, final boolean z, final Orientation orientation, final float f, float f2, final CoroutineScope coroutineScope, final LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider, Composer composer) {
        composer.IsEnabledMessage(-72951591);
        Object[] objArr = {lazyStaggeredGridState, function0, paddingValues, Boolean.valueOf(z), orientation, Dp.IsEnabledMessageCompanion(f), Dp.IsEnabledMessageCompanion(f2), lazyGridStaggeredGridSlotsProvider};
        composer.IsEnabledMessage(-568225417);
        boolean zIsEnabledMessageCompanion = false;
        for (int i = 0; i < 8; i++) {
            zIsEnabledMessageCompanion |= composer.IsEnabledMessageCompanion(objArr[i]);
        }
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function2) new Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ LazyStaggeredGridMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                    return IsEnabledMessageCompanion(lazyLayoutMeasureScope, constraints.IsEnabledMessage);
                }

                public final LazyStaggeredGridMeasureResult IsEnabledMessageCompanion(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j) {
                    long jColorUtilsCompanion;
                    CheckScrollableContainerConstraintsKt.ColorUtilsCompanion(j, orientation);
                    LazyStaggeredGridSlots lazyStaggeredGridSlotsIsEnabledMessage = lazyGridStaggeredGridSlotsProvider.IsEnabledMessage(lazyLayoutMeasureScope, j);
                    boolean z2 = orientation == Orientation.Vertical;
                    LazyStaggeredGridItemProvider lazyStaggeredGridItemProviderInvoke = function0.invoke();
                    lazyStaggeredGridState.WakelockPlusApiCompanionExternalSyntheticLambda1 = lazyStaggeredGridSlotsIsEnabledMessage;
                    lazyStaggeredGridState.ColorUtils = z2;
                    lazyStaggeredGridState.WakelockPlusApiCompanioncodec2 = lazyStaggeredGridItemProviderInvoke.ColorUtils();
                    int iColorUtils = lazyLayoutMeasureScope.ColorUtils(LazyStaggeredGridMeasurePolicyKt.IsEnabledMessageCompanion(paddingValues, orientation, z, lazyLayoutMeasureScope.getColorUtilsCompanion()));
                    int iColorUtils2 = lazyLayoutMeasureScope.ColorUtils(LazyStaggeredGridMeasurePolicyKt.ColorUtils(paddingValues, orientation, z, lazyLayoutMeasureScope.getColorUtilsCompanion()));
                    int iColorUtils3 = lazyLayoutMeasureScope.ColorUtils(LazyStaggeredGridMeasurePolicyKt.IsEnabledMessageCompanion(paddingValues, orientation, lazyLayoutMeasureScope.getColorUtilsCompanion()));
                    int iMessages_gKt = z2 ? Constraints.Messages_gKt(j) : Constraints.WakelockPlusApiCompanion(j);
                    if (z2) {
                        jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iColorUtils3, iColorUtils);
                    } else {
                        jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iColorUtils, iColorUtils3);
                    }
                    long j2 = jColorUtilsCompanion;
                    PaddingValues paddingValues2 = paddingValues;
                    int iColorUtils4 = lazyLayoutMeasureScope.ColorUtils(Dp.FlutterError(PaddingKt.FlutterError(paddingValues2, lazyLayoutMeasureScope.getColorUtilsCompanion()) + PaddingKt.IsEnabledMessage(paddingValues2, lazyLayoutMeasureScope.getColorUtilsCompanion())));
                    PaddingValues paddingValues3 = paddingValues;
                    int i2 = (iMessages_gKt - iColorUtils) - iColorUtils2;
                    LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResultFlutterError = LazyStaggeredGridMeasureKt.FlutterError(lazyLayoutMeasureScope, lazyStaggeredGridState, LazyLayoutBeyondBoundsStateKt.ColorUtilsCompanion(lazyStaggeredGridItemProviderInvoke, lazyStaggeredGridState.getICustomTabsService(), lazyStaggeredGridState.getICustomTabsCallback()), lazyStaggeredGridItemProviderInvoke, lazyStaggeredGridSlotsIsEnabledMessage, Constraints.IsEnabledMessageCompanion(j, ConstraintsKt.ColorUtilsCompanion(j, iColorUtils4), 0, ConstraintsKt.ColorUtils(j, lazyLayoutMeasureScope.ColorUtils(Dp.FlutterError(paddingValues3.getFlutterError() + paddingValues3.getColorUtils()))), 0, 10), z2, z, j2, i2, lazyLayoutMeasureScope.ColorUtils(f), iColorUtils, iColorUtils2, coroutineScope);
                    lazyStaggeredGridState.ColorUtils(lazyStaggeredGridMeasureResultFlutterError, false);
                    return lazyStaggeredGridMeasureResultFlutterError;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        Function2<LazyLayoutMeasureScope, Constraints, LazyStaggeredGridMeasureResult> function2 = (Function2) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return function2;
    }

    public static final /* synthetic */ float ColorUtils(PaddingValues paddingValues, Orientation orientation, boolean z, LayoutDirection layoutDirection) {
        int i = WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i == 1) {
            return z ? paddingValues.getFlutterError() : paddingValues.getColorUtils();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (z) {
            return PaddingKt.FlutterError(paddingValues, layoutDirection);
        }
        return PaddingKt.IsEnabledMessage(paddingValues, layoutDirection);
    }

    public static final /* synthetic */ float IsEnabledMessageCompanion(PaddingValues paddingValues, Orientation orientation, boolean z, LayoutDirection layoutDirection) {
        int i = WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i == 1) {
            return z ? paddingValues.getColorUtils() : paddingValues.getFlutterError();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (z) {
            return PaddingKt.IsEnabledMessage(paddingValues, layoutDirection);
        }
        return PaddingKt.FlutterError(paddingValues, layoutDirection);
    }

    public static final /* synthetic */ float IsEnabledMessageCompanion(PaddingValues paddingValues, Orientation orientation, LayoutDirection layoutDirection) {
        int i = WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i == 1) {
            return PaddingKt.FlutterError(paddingValues, layoutDirection);
        }
        if (i == 2) {
            return paddingValues.getFlutterError();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
