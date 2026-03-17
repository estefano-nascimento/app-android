package androidx.paging;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a?\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\f\u001a\u00020\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\f\u001a\u00020\u000e*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\n\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\f\u0010\u000f"}, d2 = {"", "T", "Landroidx/paging/NullPaddedList;", "p0", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "p1", "Landroidx/paging/NullPaddedDiffResult;", "ColorUtilsCompanion", "(Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedList;Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)Landroidx/paging/NullPaddedDiffResult;", "Landroidx/recyclerview/widget/ListUpdateCallback;", "p2", "", "ColorUtils", "(Landroidx/paging/NullPaddedList;Landroidx/recyclerview/widget/ListUpdateCallback;Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedDiffResult;)V", "", "(Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedDiffResult;Landroidx/paging/NullPaddedList;I)I"}, k = 2, mv = {1, 4, 2})
public final class NullPaddedListDiffHelperKt {
    public static final <T> NullPaddedDiffResult ColorUtilsCompanion(final NullPaddedList<T> nullPaddedList, final NullPaddedList<T> nullPaddedList2, final DiffUtil.ItemCallback<T> itemCallback) {
        Intrinsics.checkNotNullParameter(nullPaddedList, "");
        Intrinsics.checkNotNullParameter(nullPaddedList2, "");
        Intrinsics.checkNotNullParameter(itemCallback, "");
        final int isEnabledMessageCompanion = nullPaddedList.getIsEnabledMessageCompanion();
        final int isEnabledMessageCompanion2 = nullPaddedList2.getIsEnabledMessageCompanion();
        DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new DiffUtil.Callback() { // from class: androidx.paging.NullPaddedListDiffHelperKt$computeDiff$diffResult$1
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int p0, int p1) {
                Object objIsEnabledMessage = nullPaddedList.IsEnabledMessage(p0);
                Object objIsEnabledMessage2 = nullPaddedList2.IsEnabledMessage(p1);
                if (objIsEnabledMessage == objIsEnabledMessage2) {
                    return Boolean.TRUE;
                }
                return itemCallback.getChangePayload(objIsEnabledMessage, objIsEnabledMessage2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int p0, int p1) {
                Object objIsEnabledMessage = nullPaddedList.IsEnabledMessage(p0);
                Object objIsEnabledMessage2 = nullPaddedList2.IsEnabledMessage(p1);
                if (objIsEnabledMessage == objIsEnabledMessage2) {
                    return true;
                }
                return itemCallback.areItemsTheSame(objIsEnabledMessage, objIsEnabledMessage2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int p0, int p1) {
                Object objIsEnabledMessage = nullPaddedList.IsEnabledMessage(p0);
                Object objIsEnabledMessage2 = nullPaddedList2.IsEnabledMessage(p1);
                if (objIsEnabledMessage == objIsEnabledMessage2) {
                    return true;
                }
                return itemCallback.areContentsTheSame(objIsEnabledMessage, objIsEnabledMessage2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* JADX INFO: renamed from: getOldListSize, reason: from getter */
            public final int getFlutterError() {
                return isEnabledMessageCompanion;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* JADX INFO: renamed from: getNewListSize, reason: from getter */
            public final int getColorUtils() {
                return isEnabledMessageCompanion2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
        boolean z = false;
        Iterable iterableUntil = RangesKt.until(0, nullPaddedList.getIsEnabledMessageCompanion());
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            Iterator<T> it = iterableUntil.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (diffResultColorUtilsCompanion.IsEnabledMessage(((IntIterator) it).nextInt()) != -1) {
                    z = true;
                    break;
                }
            }
        }
        return new NullPaddedDiffResult(diffResultColorUtilsCompanion, z);
    }

    public static final <T> void ColorUtils(NullPaddedList<T> nullPaddedList, ListUpdateCallback listUpdateCallback, NullPaddedList<T> nullPaddedList2, NullPaddedDiffResult nullPaddedDiffResult) {
        Intrinsics.checkNotNullParameter(nullPaddedList, "");
        Intrinsics.checkNotNullParameter(listUpdateCallback, "");
        Intrinsics.checkNotNullParameter(nullPaddedList2, "");
        Intrinsics.checkNotNullParameter(nullPaddedDiffResult, "");
        if (nullPaddedDiffResult.getIsEnabledMessage()) {
            OverlappingListsDiffDispatcher overlappingListsDiffDispatcher = OverlappingListsDiffDispatcher.INSTANCE;
            OverlappingListsDiffDispatcher.FlutterError(nullPaddedList, nullPaddedList2, listUpdateCallback, nullPaddedDiffResult);
            return;
        }
        DistinctListsDiffDispatcher distinctListsDiffDispatcher = DistinctListsDiffDispatcher.INSTANCE;
        Intrinsics.checkNotNullParameter(listUpdateCallback, "");
        Intrinsics.checkNotNullParameter(nullPaddedList, "");
        Intrinsics.checkNotNullParameter(nullPaddedList2, "");
        int iMax = Math.max(nullPaddedList.getColorUtils(), nullPaddedList2.getColorUtils());
        int iMin = Math.min(nullPaddedList.getColorUtils() + nullPaddedList.getIsEnabledMessageCompanion(), nullPaddedList2.getColorUtils() + nullPaddedList2.getIsEnabledMessageCompanion());
        int i = iMin - iMax;
        if (i > 0) {
            listUpdateCallback.ColorUtilsCompanion(iMax, i);
            listUpdateCallback.FlutterError(iMax, i);
        }
        int iMin2 = Math.min(iMax, iMin);
        int iMax2 = Math.max(iMax, iMin);
        DistinctListsDiffDispatcher.IsEnabledMessageCompanion(listUpdateCallback, iMin2, iMax2, RangesKt.coerceAtMost(nullPaddedList.getColorUtils(), nullPaddedList2.IsEnabledMessageCompanion()), RangesKt.coerceAtMost(nullPaddedList.getColorUtils() + nullPaddedList.getIsEnabledMessageCompanion(), nullPaddedList2.IsEnabledMessageCompanion()), DiffingChangePayload.ITEM_TO_PLACEHOLDER);
        DistinctListsDiffDispatcher.IsEnabledMessageCompanion(listUpdateCallback, iMin2, iMax2, RangesKt.coerceAtMost(nullPaddedList2.getColorUtils(), nullPaddedList.IsEnabledMessageCompanion()), RangesKt.coerceAtMost(nullPaddedList2.getColorUtils() + nullPaddedList2.getIsEnabledMessageCompanion(), nullPaddedList.IsEnabledMessageCompanion()), DiffingChangePayload.PLACEHOLDER_TO_ITEM);
        int iIsEnabledMessageCompanion = nullPaddedList2.IsEnabledMessageCompanion() - nullPaddedList.IsEnabledMessageCompanion();
        if (iIsEnabledMessageCompanion > 0) {
            listUpdateCallback.FlutterError(nullPaddedList.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion);
        } else if (iIsEnabledMessageCompanion < 0) {
            listUpdateCallback.ColorUtilsCompanion(nullPaddedList.IsEnabledMessageCompanion() + iIsEnabledMessageCompanion, -iIsEnabledMessageCompanion);
        }
    }

    public static final int ColorUtils(NullPaddedList<?> nullPaddedList, NullPaddedDiffResult nullPaddedDiffResult, NullPaddedList<?> nullPaddedList2, int i) {
        int iIsEnabledMessage;
        Intrinsics.checkNotNullParameter(nullPaddedList, "");
        Intrinsics.checkNotNullParameter(nullPaddedDiffResult, "");
        Intrinsics.checkNotNullParameter(nullPaddedList2, "");
        if (!nullPaddedDiffResult.getIsEnabledMessage()) {
            return RangesKt.coerceIn(i, (ClosedRange<Integer>) RangesKt.until(0, nullPaddedList2.IsEnabledMessageCompanion()));
        }
        int colorUtils = i - nullPaddedList.getColorUtils();
        int isEnabledMessageCompanion = nullPaddedList.getIsEnabledMessageCompanion();
        if (colorUtils >= 0 && isEnabledMessageCompanion > colorUtils) {
            for (int i2 = 0; i2 <= 29; i2++) {
                int i3 = ((i2 / 2) * (i2 % 2 == 1 ? -1 : 1)) + colorUtils;
                if (i3 >= 0 && i3 < nullPaddedList.getIsEnabledMessageCompanion() && (iIsEnabledMessage = nullPaddedDiffResult.getFlutterError().IsEnabledMessage(i3)) != -1) {
                    return iIsEnabledMessage + nullPaddedList2.getColorUtils();
                }
            }
        }
        return RangesKt.coerceIn(i, (ClosedRange<Integer>) RangesKt.until(0, nullPaddedList2.IsEnabledMessageCompanion()));
    }
}
