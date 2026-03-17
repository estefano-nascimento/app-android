package br.com.xpinc.mobile.soma.list.util.customlisteners;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H$¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/util/customlisteners/EndlessRecyclerScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView;", "p0", "", "p1", "p2", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "FlutterError", "()V", "IsEnabledMessage", "(I)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "I", "ColorUtils", "", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class EndlessRecyclerScrollListener extends RecyclerView.OnScrollListener {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LinearLayoutManager IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;

    protected abstract void IsEnabledMessage(int p0);

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView p0, int p1, int p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onScrolled(p0, p1, p2);
        int childCount = p0.getChildCount();
        int itemCount = this.IsEnabledMessageCompanion.getItemCount();
        int iFindFirstVisibleItemPosition = this.IsEnabledMessageCompanion.findFirstVisibleItemPosition();
        if (this.IsEnabledMessage > itemCount) {
            FlutterError();
        }
        if (!(!this.ColorUtilsCompanion) && itemCount > this.IsEnabledMessage) {
            this.ColorUtilsCompanion = false;
            this.IsEnabledMessage = itemCount;
            int i2 = WakelockPlusApi + 105;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
        }
        if (this.ColorUtilsCompanion || itemCount - childCount > iFindFirstVisibleItemPosition + this.ColorUtils) {
            return;
        }
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = this.FlutterError >> 1;
            this.FlutterError = i5;
            IsEnabledMessage(i5);
            this.ColorUtilsCompanion = false;
            return;
        }
        int i6 = this.FlutterError + 1;
        this.FlutterError = i6;
        IsEnabledMessage(i6);
        this.ColorUtilsCompanion = true;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessage = 0;
        this.FlutterError = 0;
        this.ColorUtilsCompanion = true;
        int i5 = i3 + 91;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }
}
