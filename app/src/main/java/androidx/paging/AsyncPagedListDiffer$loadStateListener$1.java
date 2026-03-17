package androidx.paging;

import androidx.paging.PagedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000b\u0010\u0004\u001a\u00070\u0002¢\u0006\u0002\b\u00032\u000b\u0010\u0006\u001a\u00070\u0005¢\u0006\u0002\b\u0003¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "T", "Landroidx/paging/LoadType;", "Lkotlin/ParameterName;", "p0", "Landroidx/paging/LoadState;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V"}, k = 3, mv = {1, 4, 2})
final /* synthetic */ class AsyncPagedListDiffer$loadStateListener$1 extends FunctionReferenceImpl implements Function2<LoadType, LoadState, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(LoadType loadType, LoadState loadState) {
        IsEnabledMessageCompanion(loadType, loadState);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(LoadType loadType, LoadState loadState) {
        Intrinsics.checkNotNullParameter(loadType, "");
        Intrinsics.checkNotNullParameter(loadState, "");
        ((PagedList.LoadStateManager) this.receiver).ColorUtils(loadType, loadState);
    }
}
