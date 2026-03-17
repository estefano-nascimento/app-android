package androidx.paging;

import androidx.recyclerview.widget.ListUpdateCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Landroidx/paging/OffsettingListUpdateCallback;", "Landroidx/recyclerview/widget/ListUpdateCallback;", "", "p0", "p1", "", "p2", "", "IsEnabledMessage", "(IILjava/lang/Object;)V", "FlutterError", "(II)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/recyclerview/widget/ListUpdateCallback;", "I", "ColorUtils"}, k = 1, mv = {1, 4, 2})
final class OffsettingListUpdateCallback implements ListUpdateCallback {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ListUpdateCallback FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void FlutterError(int p0, int p1) {
        this.FlutterError.FlutterError(p0 + this.ColorUtils, p1);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void ColorUtilsCompanion(int p0, int p1) {
        this.FlutterError.ColorUtilsCompanion(p0 + this.ColorUtils, p1);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void IsEnabledMessageCompanion(int p0, int p1) {
        ListUpdateCallback listUpdateCallback = this.FlutterError;
        int i = this.ColorUtils;
        listUpdateCallback.IsEnabledMessageCompanion(p0 + i, p1 + i);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void IsEnabledMessage(int p0, int p1, Object p2) {
        this.FlutterError.IsEnabledMessage(p0 + this.ColorUtils, p1, p2);
    }
}
