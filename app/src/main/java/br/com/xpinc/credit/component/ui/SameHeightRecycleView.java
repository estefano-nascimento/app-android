package br.com.xpinc.credit.component.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/component/ui/SameHeightRecycleView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "ctx", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "p0", "p1", "", "onMeasure", "(II)V", "IsEnabledMessage", "I", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SameHeightRecycleView extends RecyclerView {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SameHeightRecycleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047 A[PHI: r3
      0x0047: PHI (r3v5 int) = (r3v4 int), (r3v7 int) binds: [B:10:0x0045, B:7:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            r8 = 2
            int r0 = r8 % r8
            int r0 = br.com.xpinc.credit.component.ui.SameHeightRecycleView.FlutterError
            int r0 = r0 + 73
            int r1 = r0 % 128
            br.com.xpinc.credit.component.ui.SameHeightRecycleView.ColorUtilsCompanion = r1
            int r0 = r0 % r8
            int r0 = r6.getChildCount()
            r1 = 0
            r2 = r1
        L12:
            if (r2 >= r0) goto L55
            int r3 = br.com.xpinc.credit.component.ui.SameHeightRecycleView.ColorUtilsCompanion
            int r3 = r3 + 81
            int r4 = r3 % 128
            br.com.xpinc.credit.component.ui.SameHeightRecycleView.FlutterError = r4
            int r3 = r3 % r8
            if (r3 == 0) goto L34
            android.view.View r3 = r6.getChildAt(r2)
            r4 = 1
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)
            r3.measure(r7, r4)
            int r3 = r3.getMeasuredHeight()
            int r4 = r6.ColorUtilsCompanion
            if (r3 <= r4) goto L52
            goto L47
        L34:
            android.view.View r3 = r6.getChildAt(r2)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
            r3.measure(r7, r4)
            int r3 = r3.getMeasuredHeight()
            int r4 = r6.ColorUtilsCompanion
            if (r3 <= r4) goto L52
        L47:
            int r4 = br.com.xpinc.credit.component.ui.SameHeightRecycleView.ColorUtilsCompanion
            int r4 = r4 + 63
            int r5 = r4 % 128
            br.com.xpinc.credit.component.ui.SameHeightRecycleView.FlutterError = r5
            int r4 = r4 % r8
            r6.ColorUtilsCompanion = r3
        L52:
            int r2 = r2 + 1
            goto L12
        L55:
            int r8 = r6.ColorUtilsCompanion
            r0 = 1073741824(0x40000000, float:2.0)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r0)
            super.onMeasure(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.component.ui.SameHeightRecycleView.onMeasure(int, int):void");
    }
}
