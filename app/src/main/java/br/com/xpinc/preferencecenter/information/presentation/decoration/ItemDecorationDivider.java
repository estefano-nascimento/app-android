package br.com.xpinc.preferencecenter.information.presentation.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.preferencecenter.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/decoration/ItemDecorationDivider;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/drawable/Drawable;", "p0", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "Landroidx/recyclerview/widget/RecyclerView;", "p1", "Landroidx/recyclerview/widget/RecyclerView$State;", "p2", "", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "FlutterError", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/graphics/Rect;", "Landroid/view/View;", "p3", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "IsEnabledMessageCompanion", "Landroid/graphics/drawable/Drawable;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemDecorationDivider extends RecyclerView.ItemDecoration {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Drawable ColorUtilsCompanion;

    public ItemDecorationDivider(Drawable drawable) {
        this.ColorUtilsCompanion = drawable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            p1.getLayoutManager();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1.getLayoutManager() == null) {
            return;
        }
        FlutterError(p0, p1);
        int i3 = FlutterError + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void FlutterError(Canvas p0, RecyclerView p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            p0.save();
            RecyclerView.LayoutManager layoutManager = p1.getLayoutManager();
            if (layoutManager != null) {
                Context context = p1.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                int iColorUtilsCompanion = (int) ExtentionsKt.ColorUtilsCompanion(context, R.dimen.FlutterError);
                int width = p1.getWidth();
                Context context2 = p1.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                int iColorUtilsCompanion2 = (int) ExtentionsKt.ColorUtilsCompanion(context2, R.dimen.FlutterError);
                int childCount = p1.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    Drawable drawable = this.ColorUtilsCompanion;
                    if (drawable != null) {
                        View childAt = p1.getChildAt(i3);
                        int decoratedBottom = layoutManager.getDecoratedBottom(childAt) + MathKt.roundToInt(childAt.getTranslationY());
                        drawable.setBounds(iColorUtilsCompanion, decoratedBottom - drawable.getIntrinsicHeight(), width - iColorUtilsCompanion2, decoratedBottom);
                        drawable.draw(p0);
                        int i4 = ColorUtilsCompanion + 113;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                    }
                }
            }
            p0.restore();
            return;
        }
        p0.save();
        p1.getLayoutManager();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        super.getItemOffsets(p0, p1, p2, p3);
        Drawable drawable = this.ColorUtilsCompanion;
        if (drawable != null) {
            p0.set(0, 0, 0, drawable.getIntrinsicHeight());
            int i4 = FlutterError + 81;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
