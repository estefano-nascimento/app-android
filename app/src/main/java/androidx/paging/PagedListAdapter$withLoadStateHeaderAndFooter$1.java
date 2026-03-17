package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/LoadState;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V"}, k = 3, mv = {1, 4, 2})
final class PagedListAdapter$withLoadStateHeaderAndFooter$1 extends Lambda implements Function2<LoadType, LoadState, Unit> {
    final /* synthetic */ LoadStateAdapter $IsEnabledMessage;
    final /* synthetic */ LoadStateAdapter $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(LoadType loadType, LoadState loadState) {
        IsEnabledMessageCompanion(loadType, loadState);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(LoadType loadType, LoadState loadState) {
        Intrinsics.checkNotNullParameter(loadType, "");
        Intrinsics.checkNotNullParameter(loadState, "");
        if (loadType == LoadType.PREPEND) {
            this.$IsEnabledMessage.ColorUtils(loadState);
        } else if (loadType == LoadType.APPEND) {
            this.$IsEnabledMessageCompanion.ColorUtils(loadState);
        }
    }
}
