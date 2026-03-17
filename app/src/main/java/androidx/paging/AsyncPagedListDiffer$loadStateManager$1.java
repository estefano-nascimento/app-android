package androidx.paging;

import androidx.paging.PagedList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/paging/AsyncPagedListDiffer$loadStateManager$1;", "Landroidx/paging/PagedList$LoadStateManager;", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/LoadState;", "p1", "", "ColorUtils", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V"}, k = 1, mv = {1, 4, 2})
public final class AsyncPagedListDiffer$loadStateManager$1 extends PagedList.LoadStateManager {
    final /* synthetic */ AsyncPagedListDiffer ColorUtils;

    @Override // androidx.paging.PagedList.LoadStateManager
    public final void ColorUtils(LoadType p0, LoadState p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Iterator<T> it = this.ColorUtils.IsEnabledMessageCompanion().iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(p0, p1);
        }
    }
}
