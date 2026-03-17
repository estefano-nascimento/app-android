package androidx.compose.foundation.pager;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import androidx.compose.ui.layout.Remeasurement;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/pager/PagerState;", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/pager/PagerState;)Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerLazyAnimateScrollScopeKt {
    public static final LazyLayoutAnimateScrollScope IsEnabledMessageCompanion(final PagerState pagerState) {
        return new LazyLayoutAnimateScrollScope() { // from class: androidx.compose.foundation.pager.PagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1
            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final int ColorUtils() {
                return ((PageInfo) CollectionsKt.last((List) pagerState.WakelockPlusApi.getIsEnabledMessage().WakelockPlusApi())).getIsEnabledMessage();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final int IsEnabledMessageCompanion() {
                return pagerState.ToggleMessageCompanion();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final int IsEnabledMessage(int p0) {
                PageInfo pageInfo;
                List<PageInfo> listWakelockPlusApi = pagerState.WakelockPlusApi.getIsEnabledMessage().WakelockPlusApi();
                int size = listWakelockPlusApi.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        pageInfo = null;
                        break;
                    }
                    pageInfo = listWakelockPlusApi.get(i);
                    if (pageInfo.getIsEnabledMessage() == p0) {
                        break;
                    }
                    i++;
                }
                PageInfo pageInfo2 = pageInfo;
                if (pageInfo2 != null) {
                    return pageInfo2.getMessages_gKt();
                }
                return 0;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final float ColorUtilsCompanion(int p0, int p1) {
                return ((p0 - pagerState.Messages_gKt.IsEnabledMessageCompanion()) * (pagerState.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanioncodec2() + pagerState.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanionExternalSyntheticLambda1())) + p1;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final Object FlutterError(Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
                Object objColorUtilsCompanion = pagerState.ColorUtilsCompanion(MutatePriority.Default, function2, continuation);
                return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final int IsEnabledMessage() {
                return pagerState.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanioncodec2() + pagerState.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanionExternalSyntheticLambda1();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final int FlutterError() {
                return pagerState.ColorUtils;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final int ColorUtilsCompanion() {
                return pagerState.ColorUtilsCompanion;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public final void IsEnabledMessage(ScrollScope scrollScope, int i, int i2) {
                float f = i2;
                PagerState pagerState2 = pagerState;
                float wakelockPlusApiCompanioncodec2 = f / (pagerState2.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanioncodec2() + pagerState2.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanionExternalSyntheticLambda1());
                PagerState pagerState3 = pagerState;
                PagerScrollPosition pagerScrollPosition = pagerState3.Messages_gKt;
                pagerScrollPosition.ColorUtils(i);
                pagerScrollPosition.IsEnabledMessageCompanion.IsEnabledMessage(i);
                if (Math.abs(wakelockPlusApiCompanioncodec2) == 0.0f) {
                    wakelockPlusApiCompanioncodec2 = 0.0f;
                }
                pagerScrollPosition.FlutterError(wakelockPlusApiCompanioncodec2);
                pagerScrollPosition.ColorUtilsCompanion = null;
                Remeasurement remeasurementWakelockPlusApiCompanioncodec2 = pagerState3.WakelockPlusApiCompanioncodec2();
                if (remeasurementWakelockPlusApiCompanioncodec2 != null) {
                    remeasurementWakelockPlusApiCompanioncodec2.ToggleMessage();
                }
            }
        };
    }
}
