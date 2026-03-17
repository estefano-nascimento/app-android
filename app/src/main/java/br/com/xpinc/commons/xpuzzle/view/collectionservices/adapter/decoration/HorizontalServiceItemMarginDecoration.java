package br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/decoration/HorizontalServiceItemMarginDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "", "p0", "<init>", "(I)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "IsEnabledMessage", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HorizontalServiceItemMarginDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final int IsEnabledMessage;

    public HorizontalServiceItemMarginDecoration(int i) {
        this.IsEnabledMessage = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        int childLayoutPosition = p2.getChildLayoutPosition(p1);
        if (p2.getAdapter() != null) {
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (childLayoutPosition != 0) {
                p0.left = this.IsEnabledMessage;
                return;
            }
            p0.left = 0;
            int i3 = IsEnabledMessageCompanion + 69;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }
}
