package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/paging/PagedList;", "p0", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/paging/PagedList;Landroidx/paging/PagedList;)V"}, k = 3, mv = {1, 4, 2})
final class PagedListAdapter$listener$1<T> extends Lambda implements Function2<PagedList<T>, PagedList<T>, Unit> {
    final /* synthetic */ PagedListAdapter ColorUtils;

    public final void IsEnabledMessageCompanion(PagedList<T> pagedList, PagedList<T> pagedList2) {
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Object obj, Object obj2) {
        IsEnabledMessageCompanion((PagedList) obj, (PagedList) obj2);
        return Unit.INSTANCE;
    }
}
