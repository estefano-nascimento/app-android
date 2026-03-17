package androidx.paging;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0007"}, d2 = {"Landroidx/paging/AsyncPagingDataDiffer$differCallback$1;", "Landroidx/paging/DifferCallback;", "", "p0", "p1", "", "ColorUtils", "(II)V", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
public final class AsyncPagingDataDiffer$differCallback$1 implements DifferCallback {
    final /* synthetic */ AsyncPagingDataDiffer ColorUtilsCompanion;

    @Override // androidx.paging.DifferCallback
    public final void FlutterError(int p0, int p1) {
        if (p1 > 0) {
            this.ColorUtilsCompanion.ToggleMessageCompanion.FlutterError(p0, p1);
        }
    }

    @Override // androidx.paging.DifferCallback
    public final void IsEnabledMessageCompanion(int p0, int p1) {
        if (p1 > 0) {
            this.ColorUtilsCompanion.ToggleMessageCompanion.ColorUtilsCompanion(p0, p1);
        }
    }

    @Override // androidx.paging.DifferCallback
    public final void ColorUtils(int p0, int p1) {
        if (p1 > 0) {
            this.ColorUtilsCompanion.ToggleMessageCompanion.IsEnabledMessage(p0, p1, null);
        }
    }
}
