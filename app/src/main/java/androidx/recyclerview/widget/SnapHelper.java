package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SnapHelper extends RecyclerView.OnFlingListener {
    private Scroller ColorUtilsCompanion;
    RecyclerView FlutterError;
    private final RecyclerView.OnScrollListener IsEnabledMessageCompanion = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.SnapHelper.1
        boolean ColorUtilsCompanion = false;

        AnonymousClass1() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = false;
                SnapHelper.this.IsEnabledMessageCompanion();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.ColorUtilsCompanion = true;
        }
    };

    public abstract int[] ColorUtils(RecyclerView.LayoutManager layoutManager, View view);

    public abstract int ColorUtilsCompanion(RecyclerView.LayoutManager layoutManager, int i, int i2);

    public abstract View IsEnabledMessage(RecyclerView.LayoutManager layoutManager);

    /* JADX INFO: renamed from: androidx.recyclerview.widget.SnapHelper$1 */
    class AnonymousClass1 extends RecyclerView.OnScrollListener {
        boolean ColorUtilsCompanion = false;

        AnonymousClass1() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = false;
                SnapHelper.this.IsEnabledMessageCompanion();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.ColorUtilsCompanion = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
    public final boolean ColorUtils(int i, int i2) {
        RecyclerView.SmoothScroller smoothScrollerIsEnabledMessageCompanion;
        int iColorUtilsCompanion;
        RecyclerView.LayoutManager layoutManager = this.FlutterError.getLayoutManager();
        if (layoutManager == null || this.FlutterError.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.FlutterError.getMinFlingVelocity();
        if ((Math.abs(i2) <= minFlingVelocity && Math.abs(i) <= minFlingVelocity) || !(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (smoothScrollerIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutManager)) == null || (iColorUtilsCompanion = ColorUtilsCompanion(layoutManager, i, i2)) == -1) {
            return false;
        }
        smoothScrollerIsEnabledMessageCompanion.setTargetPosition(iColorUtilsCompanion);
        layoutManager.startSmoothScroll(smoothScrollerIsEnabledMessageCompanion);
        return true;
    }

    public final void IsEnabledMessage(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.FlutterError;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this.IsEnabledMessageCompanion);
            this.FlutterError.setOnFlingListener(null);
        }
        this.FlutterError = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.FlutterError.addOnScrollListener(this.IsEnabledMessageCompanion);
            this.FlutterError.setOnFlingListener(this);
            this.ColorUtilsCompanion = new Scroller(this.FlutterError.getContext(), new DecelerateInterpolator());
            IsEnabledMessageCompanion();
        }
    }

    public final int[] IsEnabledMessageCompanion(int i, int i2) {
        this.ColorUtilsCompanion.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.ColorUtilsCompanion.getFinalX(), this.ColorUtilsCompanion.getFinalY()};
    }

    final void IsEnabledMessageCompanion() {
        RecyclerView.LayoutManager layoutManager;
        View viewIsEnabledMessage;
        RecyclerView recyclerView = this.FlutterError;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewIsEnabledMessage = IsEnabledMessage(layoutManager)) == null) {
            return;
        }
        int[] iArrColorUtils = ColorUtils(layoutManager, viewIsEnabledMessage);
        int i = iArrColorUtils[0];
        if (i == 0 && iArrColorUtils[1] == 0) {
            return;
        }
        this.FlutterError.smoothScrollBy(i, iArrColorUtils[1]);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.SnapHelper$2 */
    class AnonymousClass2 extends LinearSmoothScroller {
        AnonymousClass2(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            if (SnapHelper.this.FlutterError == null) {
                return;
            }
            SnapHelper snapHelper = SnapHelper.this;
            int[] iArrColorUtils = snapHelper.ColorUtils(snapHelper.FlutterError.getLayoutManager(), view);
            int i = iArrColorUtils[0];
            int i2 = iArrColorUtils[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
            if (iCalculateTimeForDeceleration > 0) {
                DecelerateInterpolator decelerateInterpolator = this.mDecelerateInterpolator;
                action.ColorUtils = i;
                action.IsEnabledMessage = i2;
                action.IsEnabledMessageCompanion = iCalculateTimeForDeceleration;
                action.ColorUtilsCompanion = decelerateInterpolator;
                action.FlutterError = true;
            }
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    protected RecyclerView.SmoothScroller IsEnabledMessageCompanion(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new LinearSmoothScroller(this.FlutterError.getContext()) { // from class: androidx.recyclerview.widget.SnapHelper.2
                AnonymousClass2(Context context) {
                    super(context);
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    if (SnapHelper.this.FlutterError == null) {
                        return;
                    }
                    SnapHelper snapHelper = SnapHelper.this;
                    int[] iArrColorUtils = snapHelper.ColorUtils(snapHelper.FlutterError.getLayoutManager(), view);
                    int i = iArrColorUtils[0];
                    int i2 = iArrColorUtils[1];
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iCalculateTimeForDeceleration > 0) {
                        DecelerateInterpolator decelerateInterpolator = this.mDecelerateInterpolator;
                        action.ColorUtils = i;
                        action.IsEnabledMessage = i2;
                        action.IsEnabledMessageCompanion = iCalculateTimeForDeceleration;
                        action.ColorUtilsCompanion = decelerateInterpolator;
                        action.FlutterError = true;
                    }
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }
}
