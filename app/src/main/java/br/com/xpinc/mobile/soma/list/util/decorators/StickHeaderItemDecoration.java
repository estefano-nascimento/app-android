package br.com.xpinc.mobile.soma.list.util.decorators;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001aJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000fJ'\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/util/decorators/StickHeaderItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Canvas;", "p0", "Landroidx/recyclerview/widget/RecyclerView;", "p1", "Landroidx/recyclerview/widget/RecyclerView$State;", "p2", "", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "", "Landroid/view/View;", "FlutterError", "(ILandroidx/recyclerview/widget/RecyclerView;)Landroid/view/View;", "(Landroid/graphics/Canvas;Landroid/view/View;)V", "IsEnabledMessageCompanion", "(Landroid/graphics/Canvas;Landroid/view/View;Landroid/view/View;)V", "ColorUtilsCompanion", "(Landroidx/recyclerview/widget/RecyclerView;II)Landroid/view/View;", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/list/util/decorators/StickHeaderItemDecoration$StickyHeaderInterface;", "Lbr/com/xpinc/mobile/soma/list/util/decorators/StickHeaderItemDecoration$StickyHeaderInterface;", "ColorUtils", "I", "StickyHeaderInterface"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StickHeaderItemDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int FlutterError;
    private final StickyHeaderInterface IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u0004\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/util/decorators/StickHeaderItemDecoration$StickyHeaderInterface;", "", "", "p0", "FlutterError", "(I)I", "ColorUtilsCompanion", "()I", "Landroid/view/View;", "p1", "", "(Landroid/view/View;I)V", "", "IsEnabledMessageCompanion", "(I)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface StickyHeaderInterface {
        int ColorUtilsCompanion();

        int FlutterError(int p0);

        void FlutterError(View p0, int p1);

        boolean IsEnabledMessageCompanion(int p0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas p0, RecyclerView p1, RecyclerView.State p2) {
        View childAt;
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            super.onDrawOver(p0, p1, p2);
            childAt = p1.getChildAt(0);
            if (childAt == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            super.onDrawOver(p0, p1, p2);
            childAt = p1.getChildAt(0);
            if (childAt == null) {
                return;
            }
        }
        int childAdapterPosition = p1.getChildAdapterPosition(childAt);
        if (childAdapterPosition == -1) {
            return;
        }
        int iFlutterError = this.IsEnabledMessageCompanion.FlutterError(childAdapterPosition);
        View viewFlutterError = FlutterError(iFlutterError, p1);
        FlutterError(p1, viewFlutterError);
        View viewColorUtilsCompanion = ColorUtilsCompanion(p1, viewFlutterError.getBottom(), iFlutterError);
        if (viewColorUtilsCompanion != null) {
            int i3 = FlutterError + 49;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p1.getChildAdapterPosition(viewColorUtilsCompanion));
                throw null;
            }
            if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p1.getChildAdapterPosition(viewColorUtilsCompanion))) {
                IsEnabledMessageCompanion(p0, viewFlutterError, viewColorUtilsCompanion);
                return;
            }
        }
        FlutterError(p0, viewFlutterError);
    }

    private final View FlutterError(int p0, RecyclerView p1) {
        View viewInflate;
        StickyHeaderInterface stickyHeaderInterface;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            viewInflate = LayoutInflater.from(p1.getContext()).inflate(this.IsEnabledMessageCompanion.ColorUtilsCompanion(), (ViewGroup) p1, true);
            stickyHeaderInterface = this.IsEnabledMessageCompanion;
        } else {
            viewInflate = LayoutInflater.from(p1.getContext()).inflate(this.IsEnabledMessageCompanion.ColorUtilsCompanion(), (ViewGroup) p1, false);
            stickyHeaderInterface = this.IsEnabledMessageCompanion;
        }
        stickyHeaderInterface.FlutterError(viewInflate, p0);
        Intrinsics.checkNotNull(viewInflate);
        int i3 = FlutterError + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return viewInflate;
    }

    private static void FlutterError(Canvas p0, View p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            p0.save();
            p0.translate(2.0f, 2.0f);
        } else {
            p0.save();
            p0.translate(0.0f, 0.0f);
        }
        p1.draw(p0);
        p0.restore();
    }

    private static void IsEnabledMessageCompanion(Canvas p0, View p1, View p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        p0.save();
        p0.translate(0.0f, p2.getTop() - p1.getHeight());
        p1.draw(p0);
        p0.restore();
        int i4 = FlutterError + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final View ColorUtilsCompanion(RecyclerView p0, int p1, int p2) {
        View childAt;
        int height;
        int bottom;
        int i = 2 % 2;
        int childCount = p0.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                childAt = null;
                break;
            }
            childAt = p0.getChildAt(i2);
            if (p2 == i2 || (!this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0.getChildAdapterPosition(childAt)))) {
                height = 0;
            } else {
                height = this.FlutterError - childAt.getHeight();
                int i3 = FlutterError + 9;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 3 / 5;
                }
            }
            if (childAt.getTop() > 0) {
                bottom = childAt.getBottom() + height;
                int i5 = ColorUtilsCompanion + 11;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 % 3;
                }
            } else {
                bottom = childAt.getBottom();
            }
            if (bottom <= p1 || childAt.getTop() > p1) {
                i2++;
            } else {
                int i7 = ColorUtilsCompanion + 77;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 19 / 0;
                }
            }
        }
        int i9 = ColorUtilsCompanion + 39;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return childAt;
    }

    private final void FlutterError(ViewGroup p0, View p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(p0.getWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(p0.getHeight(), 0);
        p1.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, p0.getPaddingLeft() + p0.getPaddingRight(), p1.getLayoutParams().width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, p0.getPaddingTop() + p0.getPaddingBottom(), p1.getLayoutParams().height));
        int measuredWidth = p1.getMeasuredWidth();
        int measuredHeight = p1.getMeasuredHeight();
        this.FlutterError = measuredHeight;
        Unit unit = Unit.INSTANCE;
        p1.layout(0, 0, measuredWidth, measuredHeight);
        int i4 = FlutterError + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
