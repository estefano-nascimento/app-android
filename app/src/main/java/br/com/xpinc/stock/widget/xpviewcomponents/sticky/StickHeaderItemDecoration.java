package br.com.xpinc.stock.widget.xpviewcomponents.sticky;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class StickHeaderItemDecoration extends RecyclerView.ItemDecoration {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private StickyHeaderInterface ColorUtilsCompanion;
    private int IsEnabledMessageCompanion;

    public interface StickyHeaderInterface {
        int ColorUtils();

        boolean ColorUtils(int i);

        int IsEnabledMessage(int i);

        void IsEnabledMessage(View view, int i);
    }

    public StickHeaderItemDecoration(StickyHeaderInterface stickyHeaderInterface) {
        this.ColorUtilsCompanion = stickyHeaderInterface;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int i = 2 % 2;
        super.onDrawOver(canvas, recyclerView, state);
        View childAt = recyclerView.getChildAt(0);
        if (childAt == null) {
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
        if (childAdapterPosition == -1) {
            int i4 = ColorUtils + 57;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 17 / 0;
                return;
            }
            return;
        }
        int iIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(childAdapterPosition);
        View viewColorUtils = ColorUtils(iIsEnabledMessage, recyclerView);
        IsEnabledMessageCompanion(recyclerView, viewColorUtils);
        View viewColorUtilsCompanion = ColorUtilsCompanion(recyclerView, viewColorUtils.getBottom(), iIsEnabledMessage);
        if (viewColorUtilsCompanion != null) {
            int i6 = FlutterError + 51;
            ColorUtils = i6 % 128;
            Object obj = null;
            if (i6 % 2 != 0) {
                this.ColorUtilsCompanion.ColorUtils(recyclerView.getChildAdapterPosition(viewColorUtilsCompanion));
                throw null;
            }
            if (this.ColorUtilsCompanion.ColorUtils(recyclerView.getChildAdapterPosition(viewColorUtilsCompanion))) {
                ColorUtils(canvas, viewColorUtils, viewColorUtilsCompanion);
                int i7 = FlutterError + 27;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        }
        FlutterError(canvas, viewColorUtils);
    }

    private View ColorUtils(int i, RecyclerView recyclerView) {
        View viewInflate;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 69;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(this.ColorUtilsCompanion.ColorUtils(), (ViewGroup) recyclerView, false);
        } else {
            viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(this.ColorUtilsCompanion.ColorUtils(), (ViewGroup) recyclerView, false);
        }
        this.ColorUtilsCompanion.IsEnabledMessage(viewInflate, i);
        return viewInflate;
    }

    private static void FlutterError(Canvas canvas, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        view.draw(canvas);
        canvas.restore();
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void ColorUtils(Canvas canvas, View view, View view2) {
        float top;
        float f;
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            canvas.save();
            top = view2.getTop() >>> view.getHeight();
            f = 2.0f;
        } else {
            canvas.save();
            top = view2.getTop() - view.getHeight();
            f = 0.0f;
        }
        canvas.translate(f, top);
        view.draw(canvas);
        canvas.restore();
        int i3 = FlutterError + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 41 / 0;
        }
    }

    private View ColorUtilsCompanion(RecyclerView recyclerView, int i, int i2) {
        int bottom;
        int i3 = 2 % 2;
        int i4 = 0;
        while (true) {
            Object obj = null;
            if (i4 >= recyclerView.getChildCount()) {
                return null;
            }
            int i5 = ColorUtils + 39;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            View childAt = recyclerView.getChildAt(i4);
            int height = (i2 == i4 || !this.ColorUtilsCompanion.ColorUtils(recyclerView.getChildAdapterPosition(childAt))) ? 0 : this.IsEnabledMessageCompanion - childAt.getHeight();
            if (childAt.getTop() > 0) {
                int i7 = FlutterError + 35;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                bottom = childAt.getBottom() + height;
            } else {
                bottom = childAt.getBottom();
            }
            if (bottom > i) {
                int i9 = ColorUtils + 49;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    childAt.getTop();
                    obj.hashCode();
                    throw null;
                }
                if (childAt.getTop() <= i) {
                    return childAt;
                }
            }
            i4++;
        }
    }

    private void IsEnabledMessageCompanion(ViewGroup viewGroup, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingLeft() + viewGroup.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        this.IsEnabledMessageCompanion = measuredHeight;
        view.layout(0, 0, measuredWidth, measuredHeight);
        int i4 = ColorUtils + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
