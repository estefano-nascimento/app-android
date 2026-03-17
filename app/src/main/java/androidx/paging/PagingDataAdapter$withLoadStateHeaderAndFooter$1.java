package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/paging/CombinedLoadStates;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/paging/CombinedLoadStates;)V"}, k = 3, mv = {1, 4, 2})
final class PagingDataAdapter$withLoadStateHeaderAndFooter$1 extends Lambda implements Function1<CombinedLoadStates, Unit> {
    final /* synthetic */ LoadStateAdapter $ColorUtilsCompanion;
    final /* synthetic */ LoadStateAdapter $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(CombinedLoadStates combinedLoadStates) {
        IsEnabledMessageCompanion(combinedLoadStates);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(CombinedLoadStates combinedLoadStates) {
        Intrinsics.checkNotNullParameter(combinedLoadStates, "");
        this.$IsEnabledMessageCompanion.ColorUtils(combinedLoadStates.getFlutterError());
        this.$ColorUtilsCompanion.ColorUtils(combinedLoadStates.getIsEnabledMessageCompanion());
    }
}
