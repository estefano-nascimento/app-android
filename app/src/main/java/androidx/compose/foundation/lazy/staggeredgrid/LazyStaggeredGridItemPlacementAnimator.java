package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0004J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0002JL\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020\u001bJ\u0010\u0010+\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\u00020\u0013*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;", "", "()V", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyToItemInfoMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/lazy/staggeredgrid/ItemInfo;", "movingAwayKeys", "Landroidx/collection/MutableScatterSet;", "movingAwayToEndBound", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "movingAwayToStartBound", "movingInFromEndBound", "movingInFromStartBound", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;)Z", "getAnimation", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", Constants.KEY, "placeableIndex", "initializeAnimation", "", "item", "mainAxisOffset", "itemInfo", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "isVertical", "laneCount", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "reset", "startAnimationsIfNeeded", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridItemPlacementAnimator {
    int IsEnabledMessageCompanion;
    final MutableScatterMap<Object, ItemInfo> IsEnabledMessage = ScatterMapKt.IsEnabledMessageCompanion();
    LazyLayoutKeyIndexMap FlutterError = LazyLayoutKeyIndexMap.INSTANCE;
    final MutableScatterSet<Object> ColorUtilsCompanion = ScatterSetKt.IsEnabledMessage();
    final List<LazyStaggeredGridMeasuredItem> WakelockPlusApiCompanion = new ArrayList();
    final List<LazyStaggeredGridMeasuredItem> ToggleMessageCompanion = new ArrayList();
    final List<LazyStaggeredGridMeasuredItem> Messages_gKt = new ArrayList();
    final List<LazyStaggeredGridMeasuredItem> ColorUtils = new ArrayList();

    static /* synthetic */ void IsEnabledMessage(LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator, LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem, int i) {
        ItemInfo itemInfoIsEnabledMessageCompanion = lazyStaggeredGridItemPlacementAnimator.IsEnabledMessage.IsEnabledMessageCompanion(lazyStaggeredGridMeasuredItem.getToggleMessageCompanion());
        Intrinsics.checkNotNull(itemInfoIsEnabledMessageCompanion);
        IsEnabledMessageCompanion(lazyStaggeredGridMeasuredItem, i, itemInfoIsEnabledMessageCompanion);
    }

    final void ColorUtilsCompanion(LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem) {
        ItemInfo itemInfoIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(lazyStaggeredGridMeasuredItem.getToggleMessageCompanion());
        Intrinsics.checkNotNull(itemInfoIsEnabledMessageCompanion);
        for (LazyLayoutAnimation lazyLayoutAnimation : itemInfoIsEnabledMessageCompanion.ColorUtilsCompanion) {
            if (lazyLayoutAnimation != null) {
                long j = lazyStaggeredGridMeasuredItem._CREATION;
                long j2 = lazyLayoutAnimation.WakelockPlusApiCompanion;
                LazyLayoutAnimation.Companion companion = LazyLayoutAnimation.INSTANCE;
                if (!IntOffset.IsEnabledMessageCompanion(j2, LazyLayoutAnimation.Companion.FlutterError()) && !IntOffset.IsEnabledMessageCompanion(j2, j)) {
                    lazyLayoutAnimation.IsEnabledMessage(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j) - IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(j) - IntOffset.ToggleMessageCompanion(j2)));
                }
                lazyLayoutAnimation.WakelockPlusApiCompanion = j;
            }
        }
    }

    static boolean ColorUtils(LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem) {
        int size = lazyStaggeredGridMeasuredItem.CoroutineDebuggingKt.size();
        for (int i = 0; i < size; i++) {
            if (LazyStaggeredGridItemPlacementAnimatorKt.FlutterError(lazyStaggeredGridMeasuredItem.CoroutineDebuggingKt.get(i).getICustomTabsServiceDefault()) != null) {
                return true;
            }
        }
        return false;
    }

    static void IsEnabledMessageCompanion(LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem, int i, ItemInfo itemInfo) {
        long jIsEnabledMessage;
        long j = lazyStaggeredGridMeasuredItem._CREATION;
        if (lazyStaggeredGridMeasuredItem.getMessages_gKt()) {
            jIsEnabledMessage = IntOffset.IsEnabledMessage(j, 0, i, 1);
        } else {
            jIsEnabledMessage = IntOffset.IsEnabledMessage(j, i, 0, 2);
        }
        for (LazyLayoutAnimation lazyLayoutAnimation : itemInfo.ColorUtilsCompanion) {
            if (lazyLayoutAnimation != null) {
                long j2 = lazyStaggeredGridMeasuredItem._CREATION;
                long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j2) - IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(j2) - IntOffset.ToggleMessageCompanion(j));
                lazyLayoutAnimation.WakelockPlusApiCompanion = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jIsEnabledMessage) + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion), IntOffset.ToggleMessageCompanion(jIsEnabledMessage) + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
            }
        }
    }

    public final LazyLayoutAnimation ColorUtilsCompanion(Object obj, int i) {
        ItemInfo itemInfoIsEnabledMessageCompanion;
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        if (this.IsEnabledMessage.ColorUtils == 0 || (itemInfoIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(obj)) == null || (lazyLayoutAnimationArr = itemInfoIsEnabledMessageCompanion.ColorUtilsCompanion) == null) {
            return null;
        }
        return lazyLayoutAnimationArr[i];
    }
}
