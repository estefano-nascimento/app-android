package androidx.paging;

import androidx.paging.LoadState;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/paging/LoadStateAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "<init>", "()V", "Landroidx/paging/LoadState;", "p0", "ColorUtilsCompanion", "Landroidx/paging/LoadState;", "ColorUtils", "(Landroidx/paging/LoadState;)V", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
public abstract class LoadStateAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private LoadState IsEnabledMessageCompanion = new LoadState.NotLoading(false);

    public final void ColorUtils(LoadState loadState) {
        Intrinsics.checkNotNullParameter(loadState, "");
        boolean z = true;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, loadState)) {
            LoadState loadState2 = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullParameter(loadState2, "");
            boolean z2 = (loadState2 instanceof LoadState.Loading) || (loadState2 instanceof LoadState.Error);
            Intrinsics.checkNotNullParameter(loadState, "");
            if (!(loadState instanceof LoadState.Loading) && !(loadState instanceof LoadState.Error)) {
                z = false;
            }
            if (z2 && !z) {
                notifyItemRemoved(0);
            } else if (z && !z2) {
                notifyItemInserted(0);
            } else if (z2) {
                notifyItemChanged(0);
            }
            this.IsEnabledMessageCompanion = loadState;
        }
    }
}
