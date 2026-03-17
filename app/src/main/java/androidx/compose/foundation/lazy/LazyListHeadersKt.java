package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\u001aM\u0010\u000b\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "p0", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "p1", "", "", "p2", "p3", "p4", "p5", "IsEnabledMessage", "(Ljava/util/List;Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;Ljava/util/List;III)Landroidx/compose/foundation/lazy/LazyListMeasuredItem;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyListHeadersKt {
    public static final LazyListMeasuredItem IsEnabledMessage(List<LazyListMeasuredItem> list, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, List<Integer> list2, int i, int i2, int i3) {
        int wakelockPlusApi = ((LazyListMeasuredItem) CollectionsKt.first((List) list)).getWakelockPlusApi();
        int size = list2.size();
        int iIntValue = -1;
        int iIntValue2 = -1;
        int i4 = 0;
        while (i4 < size && list2.get(i4).intValue() <= wakelockPlusApi) {
            iIntValue = list2.get(i4).intValue();
            i4++;
            iIntValue2 = ((i4 < 0 || i4 > CollectionsKt.getLastIndex(list2)) ? -1 : list2.get(i4)).intValue();
        }
        int size2 = list.size();
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MIN_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < size2; i8++) {
            LazyListMeasuredItem lazyListMeasuredItem = list.get(i8);
            if (lazyListMeasuredItem.getWakelockPlusApi() != iIntValue) {
                if (lazyListMeasuredItem.getWakelockPlusApi() == iIntValue2) {
                    i6 = lazyListMeasuredItem.WakelockPlusApiCompanioncodec2;
                }
            } else {
                i5 = lazyListMeasuredItem.WakelockPlusApiCompanioncodec2;
                i7 = i8;
            }
        }
        if (iIntValue == -1) {
            return null;
        }
        LazyListMeasuredItem lazyListMeasuredItemFlutterError = lazyListMeasuredItemProvider.FlutterError(iIntValue);
        lazyListMeasuredItemFlutterError.WakelockPlusApiCodec = true;
        int iMax = i5 != Integer.MIN_VALUE ? Math.max(-i, i5) : -i;
        if (i6 != Integer.MIN_VALUE) {
            iMax = Math.min(iMax, i6 - lazyListMeasuredItemFlutterError.getCoroutineDebuggingKt());
        }
        lazyListMeasuredItemFlutterError.IsEnabledMessage(iMax, i2, i3);
        if (i7 != -1) {
            list.set(i7, lazyListMeasuredItemFlutterError);
        } else {
            list.add(0, lazyListMeasuredItemFlutterError);
        }
        return lazyListMeasuredItemFlutterError;
    }
}
