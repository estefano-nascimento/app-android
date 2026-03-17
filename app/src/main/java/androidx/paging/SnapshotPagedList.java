package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J)\u0010\t\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011"}, d2 = {"Landroidx/paging/SnapshotPagedList;", "", "T", "Landroidx/paging/PagedList;", "Lkotlin/Function2;", "Landroidx/paging/LoadType;", "Landroidx/paging/LoadState;", "", "p0", "FlutterError", "(Lkotlin/jvm/functions/Function2;)V", "", "IsEnabledMessage", "(I)V", "ColorUtilsCompanion", "()Ljava/lang/Object;", "ColorUtils", "Landroidx/paging/PagedList;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
public final class SnapshotPagedList<T> extends PagedList<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PagedList<T> IsEnabledMessageCompanion;

    @Override // androidx.paging.PagedList
    public final void IsEnabledMessage(int p0) {
    }

    @Override // androidx.paging.PagedList
    public final Object ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.paging.PagedList
    public final void FlutterError(Function2<? super LoadType, ? super LoadState, Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
