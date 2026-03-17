package androidx.paging;

import androidx.paging.PagePresenter;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0007J'\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\b\u0010\u000e"}, d2 = {"Landroidx/paging/PagingDataDiffer$processPageEventCallback$1;", "Landroidx/paging/PagePresenter$ProcessPageEventCallback;", "", "p0", "p1", "", "ColorUtils", "(II)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroidx/paging/LoadType;", "", "Landroidx/paging/LoadState;", "p2", "(Landroidx/paging/LoadType;ZLandroidx/paging/LoadState;)V"}, k = 1, mv = {1, 4, 2})
public final class PagingDataDiffer$processPageEventCallback$1 implements PagePresenter.ProcessPageEventCallback {
    final /* synthetic */ PagingDataDiffer IsEnabledMessage;

    @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
    public final void ColorUtils(int p0, int p1) {
        this.IsEnabledMessage.ColorUtilsCompanion.ColorUtils(p0, p1);
    }

    @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
    public final void ColorUtilsCompanion(int p0, int p1) {
        this.IsEnabledMessage.ColorUtilsCompanion.FlutterError(p0, p1);
    }

    @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
    public final void IsEnabledMessageCompanion(int p0, int p1) {
        this.IsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, p1);
    }

    @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
    public final void ColorUtilsCompanion(LoadType p0, boolean p1, LoadState p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (Intrinsics.areEqual(this.IsEnabledMessage.FlutterError.ColorUtils(p0, p1), p2)) {
            return;
        }
        this.IsEnabledMessage.FlutterError.FlutterError(p0, p1, p2);
        MutableLoadStateCollection mutableLoadStateCollection = this.IsEnabledMessage.FlutterError;
        CombinedLoadStates combinedLoadStates = new CombinedLoadStates(mutableLoadStateCollection.ColorUtils, mutableLoadStateCollection.ColorUtilsCompanion, mutableLoadStateCollection.FlutterError, mutableLoadStateCollection.IsEnabledMessageCompanion, mutableLoadStateCollection.IsEnabledMessage);
        Iterator it = this.IsEnabledMessage.ToggleMessage.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(combinedLoadStates);
        }
    }
}
