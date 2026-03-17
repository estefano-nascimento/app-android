package androidx.compose.foundation.pager;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayout;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0099\u0001\u0010\u001d\u001a\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0018¢\u0006\u0002\b\u001c2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001f\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Lkotlin/Function0;", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "p0", "Landroidx/compose/foundation/pager/PagerState;", "p1", "Landroidx/compose/foundation/layout/PaddingValues;", "p2", "", "p3", "Landroidx/compose/foundation/gestures/Orientation;", "p4", "", "p5", "Landroidx/compose/ui/unit/Dp;", "p6", "Landroidx/compose/foundation/pager/PageSize;", "p7", "Landroidx/compose/ui/Alignment$Horizontal;", "p8", "Landroidx/compose/ui/Alignment$Vertical;", "p9", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "p10", "p11", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "FlutterError", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;IFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;)Lkotlin/jvm/functions/Function2;", "ColorUtilsCompanion", "(Landroidx/compose/foundation/pager/PagerState;I)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerMeasurePolicyKt {
    public static final Function2<LazyLayoutMeasureScope, Constraints, MeasureResult> FlutterError(final Function0<PagerLazyLayoutItemProvider> function0, final PagerState pagerState, final PaddingValues paddingValues, final boolean z, final Orientation orientation, final int i, final float f, final PageSize pageSize, final Alignment.Horizontal horizontal, final Alignment.Vertical vertical, final SnapPositionInLayout snapPositionInLayout, final Function0<Integer> function02, Composer composer) {
        composer.IsEnabledMessage(-1615726010);
        Object[] objArr = {pagerState, paddingValues, Boolean.valueOf(z), orientation, horizontal, vertical, Dp.IsEnabledMessageCompanion(f), pageSize, snapPositionInLayout, function02};
        composer.IsEnabledMessage(-568225417);
        boolean zIsEnabledMessageCompanion = false;
        for (int i2 = 0; i2 < 10; i2++) {
            zIsEnabledMessageCompanion |= composer.IsEnabledMessageCompanion(objArr[i2]);
        }
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function2) new Function2<LazyLayoutMeasureScope, Constraints, PagerMeasureResult>() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ PagerMeasureResult invoke(LazyLayoutMeasureScope lazyLayoutMeasureScope, Constraints constraints) {
                    return IsEnabledMessage(lazyLayoutMeasureScope, constraints.IsEnabledMessage);
                }

                public final PagerMeasureResult IsEnabledMessage(final LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j) {
                    int iColorUtils;
                    int iColorUtils2;
                    int iWakelockPlusApiCompanion;
                    long jColorUtilsCompanion;
                    boolean z2 = orientation == Orientation.Vertical;
                    CheckScrollableContainerConstraintsKt.ColorUtilsCompanion(j, z2 ? Orientation.Vertical : Orientation.Horizontal);
                    if (z2) {
                        iColorUtils = lazyLayoutMeasureScope.ColorUtils(paddingValues.ColorUtilsCompanion(lazyLayoutMeasureScope.getColorUtilsCompanion()));
                    } else {
                        iColorUtils = lazyLayoutMeasureScope.ColorUtils(PaddingKt.FlutterError(paddingValues, lazyLayoutMeasureScope.getColorUtilsCompanion()));
                    }
                    if (z2) {
                        iColorUtils2 = lazyLayoutMeasureScope.ColorUtils(paddingValues.IsEnabledMessageCompanion(lazyLayoutMeasureScope.getColorUtilsCompanion()));
                    } else {
                        iColorUtils2 = lazyLayoutMeasureScope.ColorUtils(PaddingKt.IsEnabledMessage(paddingValues, lazyLayoutMeasureScope.getColorUtilsCompanion()));
                    }
                    int iColorUtils3 = lazyLayoutMeasureScope.ColorUtils(paddingValues.getFlutterError());
                    int iColorUtils4 = lazyLayoutMeasureScope.ColorUtils(paddingValues.getColorUtils());
                    final int i3 = iColorUtils3 + iColorUtils4;
                    final int i4 = iColorUtils + iColorUtils2;
                    int i5 = z2 ? i3 : i4;
                    int i6 = (!z2 || z) ? (z2 && z) ? iColorUtils4 : (z2 || z) ? iColorUtils2 : iColorUtils : iColorUtils3;
                    long jFlutterError = ConstraintsKt.FlutterError(j, -i4, -i3);
                    LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                    pagerState.IsEnabledMessage = lazyLayoutMeasureScope2;
                    int iColorUtils5 = lazyLayoutMeasureScope.ColorUtils(f);
                    if (z2) {
                        iWakelockPlusApiCompanion = Constraints.Messages_gKt(j) - i3;
                    } else {
                        iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j) - i4;
                    }
                    if (!z || iWakelockPlusApiCompanion > 0) {
                        jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iColorUtils, iColorUtils3);
                    } else {
                        if (!z2) {
                            iColorUtils += iWakelockPlusApiCompanion;
                        }
                        if (z2) {
                            iColorUtils3 += iWakelockPlusApiCompanion;
                        }
                        jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iColorUtils, iColorUtils3);
                    }
                    long j2 = jColorUtilsCompanion;
                    int iFlutterError = pageSize.FlutterError(lazyLayoutMeasureScope2, iWakelockPlusApiCompanion);
                    pagerState.ToggleMessage = ConstraintsKt.IsEnabledMessage(orientation == Orientation.Vertical ? Constraints.WakelockPlusApiCompanion(jFlutterError) : iFlutterError, orientation != Orientation.Vertical ? Constraints.Messages_gKt(jFlutterError) : iFlutterError, 5);
                    PagerLazyLayoutItemProvider pagerLazyLayoutItemProviderInvoke = function0.invoke();
                    Snapshot.Companion companion = Snapshot.INSTANCE;
                    PagerState pagerState2 = pagerState;
                    Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
                    try {
                        Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
                        try {
                            int iIsEnabledMessageCompanion = pagerState2.Messages_gKt.IsEnabledMessageCompanion();
                            PagerScrollPosition pagerScrollPosition = pagerState2.Messages_gKt;
                            int iColorUtilsCompanion = LazyLayoutItemProviderKt.ColorUtilsCompanion(pagerLazyLayoutItemProviderInvoke, pagerScrollPosition.ColorUtilsCompanion, iIsEnabledMessageCompanion);
                            if (iIsEnabledMessageCompanion != iColorUtilsCompanion) {
                                pagerScrollPosition.ColorUtils(iColorUtilsCompanion);
                                pagerScrollPosition.IsEnabledMessageCompanion.IsEnabledMessage(iIsEnabledMessageCompanion);
                            }
                            int iColorUtilsCompanion2 = PagerMeasurePolicyKt.ColorUtilsCompanion(pagerState2, iFlutterError + iColorUtils5);
                            Unit unit = Unit.INSTANCE;
                            snapshotFlutterError.ColorUtilsCompanion();
                            PagerMeasureResult pagerMeasureResultIsEnabledMessageCompanion = PagerMeasureKt.IsEnabledMessageCompanion(lazyLayoutMeasureScope, function02.invoke().intValue(), pagerLazyLayoutItemProviderInvoke, iWakelockPlusApiCompanion, i6, i5 - i6, iColorUtils5, iColorUtilsCompanion, iColorUtilsCompanion2, jFlutterError, orientation, vertical, horizontal, z, j2, iFlutterError, i, LazyLayoutBeyondBoundsStateKt.ColorUtilsCompanion(pagerLazyLayoutItemProviderInvoke, pagerState.getICustomTabsService(), pagerState.getWakelockPlusApiCompanioncodec2()), snapPositionInLayout, pagerState.WakelockPlusApi(), new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1.2
                                @Override // kotlin.jvm.functions.Function3
                                public final /* synthetic */ MeasureResult invoke(Integer num, Integer num2, Function1<? super Placeable.PlacementScope, ? extends Unit> function1) {
                                    return ColorUtils(num.intValue(), num2.intValue(), function1);
                                }

                                public final MeasureResult ColorUtils(int i7, int i8, Function1<? super Placeable.PlacementScope, Unit> function1) {
                                    return lazyLayoutMeasureScope.IsEnabledMessage(ConstraintsKt.ColorUtilsCompanion(j, i7 + i4), ConstraintsKt.ColorUtils(j, i8 + i3), MapsKt.emptyMap(), function1);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }
                            });
                            pagerState.IsEnabledMessageCompanion(pagerMeasureResultIsEnabledMessageCompanion, false);
                            return pagerMeasureResultIsEnabledMessageCompanion;
                        } finally {
                            Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                        }
                    } catch (Throwable th) {
                        snapshotFlutterError.ColorUtilsCompanion();
                        throw th;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        Function2<LazyLayoutMeasureScope, Constraints, MeasureResult> function2 = (Function2) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return function2;
    }

    public static final int ColorUtilsCompanion(PagerState pagerState, int i) {
        PageInfo pageInfo;
        List<PageInfo> listWakelockPlusApi = pagerState.WakelockPlusApi.getIsEnabledMessage().WakelockPlusApi();
        int size = listWakelockPlusApi.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                pageInfo = null;
                break;
            }
            pageInfo = listWakelockPlusApi.get(i2);
            if (pageInfo.getIsEnabledMessage() == pagerState.Messages_gKt.IsEnabledMessageCompanion()) {
                break;
            }
            i2++;
        }
        PageInfo pageInfo2 = pageInfo;
        int messages_gKt = pageInfo2 != null ? pageInfo2.getMessages_gKt() : 0;
        return -MathKt.roundToInt(((pagerState.Messages_gKt.ColorUtils() - (i == 0 ? pagerState.Messages_gKt.ColorUtils() : (-messages_gKt) / i)) * i) - messages_gKt);
    }
}
