package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "p1", "", "", "ColorUtilsCompanion", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;)Ljava/util/List;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutBeyondBoundsStateKt {
    public static final List<Integer> ColorUtilsCompanion(LazyLayoutItemProvider lazyLayoutItemProvider, LazyLayoutPinnedItemList lazyLayoutPinnedItemList, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo) {
        IntRange empty;
        if (lazyLayoutBeyondBoundsInfo.FlutterError.ColorUtils == 0 && lazyLayoutPinnedItemList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (lazyLayoutBeyondBoundsInfo.FlutterError.ColorUtils != 0) {
            empty = new IntRange(lazyLayoutBeyondBoundsInfo.IsEnabledMessageCompanion(), Math.min(lazyLayoutBeyondBoundsInfo.FlutterError(), lazyLayoutItemProvider.IsEnabledMessage() - 1));
        } else {
            empty = IntRange.INSTANCE.getEMPTY();
        }
        LazyLayoutPinnedItemList lazyLayoutPinnedItemList2 = lazyLayoutPinnedItemList;
        int size = lazyLayoutPinnedItemList2.size();
        for (int i = 0; i < size; i++) {
            LazyLayoutPinnedItemList.PinnedItem pinnedItem = lazyLayoutPinnedItemList2.get(i);
            int iColorUtilsCompanion = LazyLayoutItemProviderKt.ColorUtilsCompanion(lazyLayoutItemProvider, pinnedItem.getIsEnabledMessage(), pinnedItem.IsEnabledMessage());
            int first = empty.getFirst();
            if ((iColorUtilsCompanion > empty.getLast() || first > iColorUtilsCompanion) && iColorUtilsCompanion >= 0 && iColorUtilsCompanion < lazyLayoutItemProvider.IsEnabledMessage()) {
                arrayList.add(Integer.valueOf(iColorUtilsCompanion));
            }
        }
        int first2 = empty.getFirst();
        int last = empty.getLast();
        if (first2 <= last) {
            while (true) {
                arrayList.add(Integer.valueOf(first2));
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        return arrayList;
    }
}
