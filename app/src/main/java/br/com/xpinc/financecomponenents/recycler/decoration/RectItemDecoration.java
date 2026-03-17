package br.com.xpinc.financecomponenents.recycler.decoration;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/decoration/RectItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "p0", "Landroid/view/View;", "p1", "Landroidx/recyclerview/widget/RecyclerView;", "p2", "Landroidx/recyclerview/widget/RecyclerView$State;", "p3", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "", "ColorUtilsCompanion", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)Z", "Landroid/graphics/Paint;", "ColorUtils", "Landroid/graphics/Paint;", "IsEnabledMessage", "", "I", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RectItemDecoration extends RecyclerView.ItemDecoration {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Paint IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        if (!ColorUtilsCompanion(p1, p2, p3)) {
            p0.setEmpty();
            return;
        }
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            p0.set(1, 0, 1, this.IsEnabledMessageCompanion);
        } else {
            p0.set(0, 0, 0, this.IsEnabledMessageCompanion);
        }
        int i3 = FlutterError + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
        }
        int childCount = p1.getChildCount();
        for (int i3 = 0; i3 < childCount - 1; i3++) {
            View childAt = p1.getChildAt(i3);
            Intrinsics.checkNotNull(childAt);
            if (ColorUtilsCompanion(childAt, p1, p2)) {
                p0.drawRect(childAt.getLeft() + this.FlutterError, childAt.getBottom(), childAt.getRight(), childAt.getBottom() + this.IsEnabledMessageCompanion, this.IsEnabledMessage);
                int i4 = IsEnabledMessage + 47;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a A[PHI: r5
      0x004a: PHI (r5v5 int) = (r5v4 int), (r5v11 int) binds: [B:10:0x0047, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtilsCompanion(android.view.View r5, androidx.recyclerview.widget.RecyclerView r6, androidx.recyclerview.widget.RecyclerView.State r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.IsEnabledMessage
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.FlutterError = r2
            int r1 = r1 % r0
            androidx.recyclerview.widget.RecyclerView$Adapter r6 = r6.getAdapter()
            if (r6 == 0) goto L82
            int r1 = br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.FlutterError
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 1
            if (r1 == 0) goto L35
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r2)
            androidx.recyclerview.widget.RecyclerView$LayoutParams r5 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r5
            int r5 = r5.getViewAdapterPosition()
            int r1 = r6.getItemCount()
            int r1 = r1 >> r3
            if (r5 != r1) goto L4a
            goto L80
        L35:
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r2)
            androidx.recyclerview.widget.RecyclerView$LayoutParams r5 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r5
            int r5 = r5.getViewAdapterPosition()
            int r1 = r6.getItemCount()
            int r1 = r1 - r3
            if (r5 != r1) goto L4a
            goto L80
        L4a:
            int r1 = r6.getItemViewType(r5)
            int r2 = r5 + 1
            int r6 = r6.getItemViewType(r2)
            boolean r2 = r7.ColorUtils
            if (r2 == 0) goto L67
            int r2 = br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.IsEnabledMessage
            int r2 = r2 + 7
            int r4 = r2 % 128
            br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.FlutterError = r4
            int r2 = r2 % r0
            int r2 = r7.ToggleMessageCompanion
            int r7 = r7.ColorUtilsCompanion
            int r2 = r2 - r7
            goto L69
        L67:
            int r2 = r7.WakelockPlusApiCompanion
        L69:
            if (r5 >= r2) goto L80
            int r5 = br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.IsEnabledMessage
            int r5 = r5 + 119
            int r7 = r5 % 128
            br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.FlutterError = r7
            int r5 = r5 % r0
            if (r5 != 0) goto L79
            if (r1 == 0) goto L80
            goto L7b
        L79:
            if (r1 == r3) goto L80
        L7b:
            if (r6 == r3) goto L80
            if (r1 == 0) goto L80
            goto L81
        L80:
            r3 = 0
        L81:
            return r3
        L82:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.recycler.decoration.RectItemDecoration.ColorUtilsCompanion(android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):boolean");
    }
}
