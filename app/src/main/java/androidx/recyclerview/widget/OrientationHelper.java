package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OrientationHelper {
    protected final RecyclerView.LayoutManager ColorUtils;
    public int ColorUtilsCompanion;
    final Rect IsEnabledMessageCompanion;

    public abstract int ColorUtils();

    public abstract int ColorUtils(View view);

    public abstract int ColorUtilsCompanion();

    public abstract int ColorUtilsCompanion(View view);

    public abstract int FlutterError();

    public abstract int FlutterError(View view);

    public abstract int IsEnabledMessage();

    public abstract int IsEnabledMessage(View view);

    public abstract void IsEnabledMessage(int i);

    public abstract int IsEnabledMessageCompanion();

    public abstract int IsEnabledMessageCompanion(View view);

    public abstract int Messages_gKt();

    public abstract int ToggleMessage();

    public abstract int ToggleMessage(View view);

    /* synthetic */ OrientationHelper(RecyclerView.LayoutManager layoutManager, byte b) {
        this(layoutManager);
    }

    private OrientationHelper(RecyclerView.LayoutManager layoutManager) {
        this.ColorUtilsCompanion = Integer.MIN_VALUE;
        this.IsEnabledMessageCompanion = new Rect();
        this.ColorUtils = layoutManager;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OrientationHelper$1, reason: invalid class name */
    class AnonymousClass1 extends OrientationHelper {
        AnonymousClass1(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, (byte) 0);
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtilsCompanion() {
            return this.ColorUtils.getWidth() - this.ColorUtils.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int FlutterError() {
            return this.ColorUtils.getWidth();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final void IsEnabledMessage(int i) {
            this.ColorUtils.offsetChildrenHorizontal(i);
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ToggleMessage() {
            return this.ColorUtils.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int FlutterError(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.ColorUtils.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessage(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.ColorUtils.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtils(View view) {
            return this.ColorUtils.getDecoratedRight(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtilsCompanion(View view) {
            return this.ColorUtils.getDecoratedLeft(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessageCompanion(View view) {
            this.ColorUtils.getTransformedBoundingBox(view, true, this.IsEnabledMessageCompanion);
            return this.IsEnabledMessageCompanion.right;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ToggleMessage(View view) {
            this.ColorUtils.getTransformedBoundingBox(view, true, this.IsEnabledMessageCompanion);
            return this.IsEnabledMessageCompanion.left;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int Messages_gKt() {
            return (this.ColorUtils.getWidth() - this.ColorUtils.getPaddingLeft()) - this.ColorUtils.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtils() {
            return this.ColorUtils.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessageCompanion() {
            return this.ColorUtils.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessage() {
            return this.ColorUtils.getHeightMode();
        }
    }

    public static OrientationHelper IsEnabledMessageCompanion(RecyclerView.LayoutManager layoutManager) {
        return new AnonymousClass1(layoutManager);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OrientationHelper$2, reason: invalid class name */
    class AnonymousClass2 extends OrientationHelper {
        AnonymousClass2(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, (byte) 0);
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtilsCompanion() {
            return this.ColorUtils.getHeight() - this.ColorUtils.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int FlutterError() {
            return this.ColorUtils.getHeight();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final void IsEnabledMessage(int i) {
            this.ColorUtils.offsetChildrenVertical(i);
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ToggleMessage() {
            return this.ColorUtils.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int FlutterError(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.ColorUtils.getDecoratedMeasuredHeight(view) + layoutParams.topMargin + layoutParams.bottomMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessage(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.ColorUtils.getDecoratedMeasuredWidth(view) + layoutParams.leftMargin + layoutParams.rightMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtils(View view) {
            return this.ColorUtils.getDecoratedBottom(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtilsCompanion(View view) {
            return this.ColorUtils.getDecoratedTop(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessageCompanion(View view) {
            this.ColorUtils.getTransformedBoundingBox(view, true, this.IsEnabledMessageCompanion);
            return this.IsEnabledMessageCompanion.bottom;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ToggleMessage(View view) {
            this.ColorUtils.getTransformedBoundingBox(view, true, this.IsEnabledMessageCompanion);
            return this.IsEnabledMessageCompanion.top;
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int Messages_gKt() {
            return (this.ColorUtils.getHeight() - this.ColorUtils.getPaddingTop()) - this.ColorUtils.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int ColorUtils() {
            return this.ColorUtils.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessageCompanion() {
            return this.ColorUtils.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.OrientationHelper
        public final int IsEnabledMessage() {
            return this.ColorUtils.getWidthMode();
        }
    }

    public static OrientationHelper FlutterError(RecyclerView.LayoutManager layoutManager) {
        return new AnonymousClass2(layoutManager);
    }

    public static OrientationHelper ColorUtils(RecyclerView.LayoutManager layoutManager, int i) {
        if (i == 0) {
            return new AnonymousClass1(layoutManager);
        }
        if (i != 1) {
            throw new IllegalArgumentException("invalid orientation");
        }
        return new AnonymousClass2(layoutManager);
    }
}
