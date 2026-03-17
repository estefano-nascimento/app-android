package br.com.xpinc.financecomponenents.recycler.decoration;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/decoration/VerticalSpaceItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "", "p0", "p1", "<init>", "(I[I)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "FlutterError", "I", "ColorUtils", "", "ColorUtilsCompanion", "[I", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalSpaceItemDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int[] IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    public VerticalSpaceItemDecoration(int i, int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "");
        this.ColorUtils = i;
        this.IsEnabledMessage = iArr;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/decoration/VerticalSpaceItemDecoration$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getItemOffsets(android.graphics.Rect r3, android.view.View r4, androidx.recyclerview.widget.RecyclerView r5, androidx.recyclerview.widget.RecyclerView.State r6) {
        /*
            r2 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            super.getItemOffsets(r3, r4, r5, r6)
            int r4 = r5.getChildAdapterPosition(r4)
            androidx.recyclerview.widget.RecyclerView$Adapter r5 = r5.getAdapter()
            if (r5 == 0) goto L27
            int r5 = r5.getItemCount()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L28
        L27:
            r5 = 0
        L28:
            if (r5 == 0) goto L7e
            int r6 = br.com.xpinc.financecomponenents.recycler.decoration.VerticalSpaceItemDecoration.ToggleMessage
            int r6 = r6 + 75
            int r1 = r6 % 128
            br.com.xpinc.financecomponenents.recycler.decoration.VerticalSpaceItemDecoration.IsEnabledMessage = r1
            int r6 = r6 % r0
            r1 = 0
            if (r6 == 0) goto L3f
            r6 = r5
            java.lang.Number r6 = (java.lang.Number) r6
            r6 = 79
            int r6 = r6 / r1
            if (r4 < 0) goto L7e
            goto L44
        L3f:
            r6 = r5
            java.lang.Number r6 = (java.lang.Number) r6
            if (r4 < 0) goto L7e
        L44:
            int r5 = r5.intValue()
            r6 = 1
            int r5 = r5 - r6
            if (r4 > r5) goto L7e
            int[] r4 = r2.IsEnabledMessage
            boolean r4 = kotlin.collections.ArraysKt.contains(r4, r1)
            if (r4 == 0) goto L58
            int r4 = r2.ColorUtils
            r3.bottom = r4
        L58:
            int[] r4 = r2.IsEnabledMessage
            boolean r4 = kotlin.collections.ArraysKt.contains(r4, r6)
            if (r4 == 0) goto L64
            int r4 = r2.ColorUtils
            r3.top = r4
        L64:
            int[] r4 = r2.IsEnabledMessage
            boolean r4 = kotlin.collections.ArraysKt.contains(r4, r0)
            if (r4 == 0) goto L70
            int r4 = r2.ColorUtils
            r3.left = r4
        L70:
            int[] r4 = r2.IsEnabledMessage
            r5 = 3
            boolean r4 = kotlin.collections.ArraysKt.contains(r4, r5)
            if (r4 == r6) goto L7a
            goto L7e
        L7a:
            int r4 = r2.ColorUtils
            r3.right = r4
        L7e:
            int r3 = br.com.xpinc.financecomponenents.recycler.decoration.VerticalSpaceItemDecoration.ToggleMessage
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.financecomponenents.recycler.decoration.VerticalSpaceItemDecoration.IsEnabledMessage = r4
            int r3 = r3 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.recycler.decoration.VerticalSpaceItemDecoration.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 103;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
