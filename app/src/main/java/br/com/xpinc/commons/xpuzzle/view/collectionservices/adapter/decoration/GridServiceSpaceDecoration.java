package br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/decoration/GridServiceSpaceDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "", "p0", "<init>", "(I)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "ColorUtilsCompanion", "I", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GridServiceSpaceDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtils = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int ColorUtilsCompanion;

    public GridServiceSpaceDecoration(int i) {
        this.ColorUtilsCompanion = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        int childAdapterPosition = p2.getChildAdapterPosition(p1);
        boolean z2 = childAdapterPosition > 1;
        int i2 = childAdapterPosition % 2;
        if (i2 == 0) {
            int i3 = FlutterError + 111;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        boolean z3 = i2 != 0;
        if (z2) {
            int i5 = IsEnabledMessageCompanion + 71;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                p0.top = this.ColorUtilsCompanion;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            p0.top = this.ColorUtilsCompanion;
        }
        if (z) {
            p0.right = this.ColorUtilsCompanion / 2;
        } else if (z3) {
            p0.left = this.ColorUtilsCompanion / 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/decoration/GridServiceSpaceDecoration$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 27;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
