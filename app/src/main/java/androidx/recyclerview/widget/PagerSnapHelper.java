package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class PagerSnapHelper extends SnapHelper {
    private OrientationHelper ColorUtils;
    private OrientationHelper IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] ColorUtils(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            OrientationHelper orientationHelper = this.IsEnabledMessageCompanion;
            if (orientationHelper == null || orientationHelper.ColorUtils != layoutManager) {
                this.IsEnabledMessageCompanion = OrientationHelper.IsEnabledMessageCompanion(layoutManager);
            }
            OrientationHelper orientationHelper2 = this.IsEnabledMessageCompanion;
            iArr[0] = (orientationHelper2.ColorUtilsCompanion(view) + (orientationHelper2.FlutterError(view) / 2)) - (orientationHelper2.ToggleMessage() + (orientationHelper2.Messages_gKt() / 2));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelper3 = this.ColorUtils;
            if (orientationHelper3 == null || orientationHelper3.ColorUtils != layoutManager) {
                this.ColorUtils = OrientationHelper.FlutterError(layoutManager);
            }
            OrientationHelper orientationHelper4 = this.ColorUtils;
            iArr[1] = (orientationHelper4.ColorUtilsCompanion(view) + (orientationHelper4.FlutterError(view) / 2)) - (orientationHelper4.ToggleMessage() + (orientationHelper4.Messages_gKt() / 2));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public View IsEnabledMessage(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelper = this.ColorUtils;
            if (orientationHelper == null || orientationHelper.ColorUtils != layoutManager) {
                this.ColorUtils = OrientationHelper.FlutterError(layoutManager);
            }
            return IsEnabledMessage(layoutManager, this.ColorUtils);
        }
        if (!layoutManager.canScrollHorizontally()) {
            return null;
        }
        OrientationHelper orientationHelper2 = this.IsEnabledMessageCompanion;
        if (orientationHelper2 == null || orientationHelper2.ColorUtils != layoutManager) {
            this.IsEnabledMessageCompanion = OrientationHelper.IsEnabledMessageCompanion(layoutManager);
        }
        return IsEnabledMessage(layoutManager, this.IsEnabledMessageCompanion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    public final int ColorUtilsCompanion(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        OrientationHelper orientationHelper;
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelper2 = this.ColorUtils;
            if (orientationHelper2 == null || orientationHelper2.ColorUtils != layoutManager) {
                this.ColorUtils = OrientationHelper.FlutterError(layoutManager);
            }
            orientationHelper = this.ColorUtils;
        } else if (layoutManager.canScrollHorizontally()) {
            OrientationHelper orientationHelper3 = this.IsEnabledMessageCompanion;
            if (orientationHelper3 == null || orientationHelper3.ColorUtils != layoutManager) {
                this.IsEnabledMessageCompanion = OrientationHelper.IsEnabledMessageCompanion(layoutManager);
            }
            orientationHelper = this.IsEnabledMessageCompanion;
        } else {
            orientationHelper = null;
        }
        if (orientationHelper == null) {
            return -1;
        }
        int childCount = layoutManager.getChildCount();
        boolean z = false;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = layoutManager.getChildAt(i5);
            if (childAt != null) {
                int iColorUtilsCompanion = (orientationHelper.ColorUtilsCompanion(childAt) + (orientationHelper.FlutterError(childAt) / 2)) - (orientationHelper.ToggleMessage() + (orientationHelper.Messages_gKt() / 2));
                if (iColorUtilsCompanion <= 0 && iColorUtilsCompanion > i3) {
                    view = childAt;
                    i3 = iColorUtilsCompanion;
                }
                if (iColorUtilsCompanion >= 0 && iColorUtilsCompanion < i4) {
                    view2 = childAt;
                    i4 = iColorUtilsCompanion;
                }
            }
        }
        boolean z2 = !layoutManager.canScrollHorizontally() ? i2 <= 0 : i <= 0;
        if (z2 && view2 != null) {
            return layoutManager.getPosition(view2);
        }
        if (!z2 && view != null) {
            return layoutManager.getPosition(view);
        }
        if (!z2) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = layoutManager.getPosition(view);
        int itemCount2 = layoutManager.getItemCount();
        if ((layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) && (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount2 - 1)) != null && (pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f)) {
            z = true;
        }
        int i6 = position + (z == z2 ? -1 : 1);
        if (i6 < 0 || i6 >= itemCount) {
            return -1;
        }
        return i6;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    protected final RecyclerView.SmoothScroller IsEnabledMessageCompanion(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new LinearSmoothScroller(this.FlutterError.getContext()) { // from class: androidx.recyclerview.widget.PagerSnapHelper.1
                AnonymousClass1(Context context) {
                    super(context);
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    PagerSnapHelper pagerSnapHelper = PagerSnapHelper.this;
                    int[] iArrColorUtils = pagerSnapHelper.ColorUtils(pagerSnapHelper.FlutterError.getLayoutManager(), view);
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

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                protected int calculateTimeForScrolling(int i) {
                    return Math.min(100, super.calculateTimeForScrolling(i));
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.PagerSnapHelper$1 */
    class AnonymousClass1 extends LinearSmoothScroller {
        AnonymousClass1(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            PagerSnapHelper pagerSnapHelper = PagerSnapHelper.this;
            int[] iArrColorUtils = pagerSnapHelper.ColorUtils(pagerSnapHelper.FlutterError.getLayoutManager(), view);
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

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int calculateTimeForScrolling(int i) {
            return Math.min(100, super.calculateTimeForScrolling(i));
        }
    }

    private static View IsEnabledMessage(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iToggleMessage = orientationHelper.ToggleMessage();
        int iMessages_gKt = orientationHelper.Messages_gKt() / 2;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int iAbs = Math.abs((orientationHelper.ColorUtilsCompanion(childAt) + (orientationHelper.FlutterError(childAt) / 2)) - (iToggleMessage + iMessages_gKt));
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }
}
