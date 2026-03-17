package androidx.paging;

import androidx.paging.PagedList;
import androidx.recyclerview.widget.ListUpdateCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0007"}, d2 = {"Landroidx/paging/AsyncPagedListDiffer$pagedListCallback$1;", "Landroidx/paging/PagedList$Callback;", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(II)V", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
public final class AsyncPagedListDiffer$pagedListCallback$1 extends PagedList.Callback {
    final /* synthetic */ AsyncPagedListDiffer ColorUtilsCompanion;

    @Override // androidx.paging.PagedList.Callback
    public final void FlutterError(int p0, int p1) {
        ListUpdateCallback listUpdateCallback = this.ColorUtilsCompanion.ToggleMessage;
        if (listUpdateCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        listUpdateCallback.FlutterError(p0, p1);
    }

    @Override // androidx.paging.PagedList.Callback
    public final void IsEnabledMessage(int p0, int p1) {
        ListUpdateCallback listUpdateCallback = this.ColorUtilsCompanion.ToggleMessage;
        if (listUpdateCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        listUpdateCallback.ColorUtilsCompanion(p0, p1);
    }

    @Override // androidx.paging.PagedList.Callback
    public final void IsEnabledMessageCompanion(int p0, int p1) {
        ListUpdateCallback listUpdateCallback = this.ColorUtilsCompanion.ToggleMessage;
        if (listUpdateCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        listUpdateCallback.IsEnabledMessage(p0, p1, null);
    }
}
