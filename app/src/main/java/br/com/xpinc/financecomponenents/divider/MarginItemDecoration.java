package br.com.xpinc.financecomponenents.divider;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financecomponenents/divider/MarginItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "ColorUtilsCompanion", "Landroid/content/Context;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MarginItemDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    public MarginItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        super.getItemOffsets(p0, p1, p2, p3);
        int childAdapterPosition = p2.getChildAdapterPosition(p1);
        RecyclerView.Adapter adapter = p2.getAdapter();
        Integer numValueOf = null;
        if (adapter != null) {
            int i2 = ColorUtils + 51;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Integer.valueOf(adapter.getItemCount());
                throw null;
            }
            numValueOf = Integer.valueOf(adapter.getItemCount());
        }
        if (numValueOf == null || childAdapterPosition < 0) {
            return;
        }
        int i3 = IsEnabledMessage + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            if (childAdapterPosition >= numValueOf.intValue()) {
                return;
            }
        } else if (childAdapterPosition >= numValueOf.intValue() - 1) {
            return;
        }
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        p0.right = this.IsEnabledMessageCompanion.getResources().getDimensionPixelSize(R.dimen.Messages_gKt);
    }
}
