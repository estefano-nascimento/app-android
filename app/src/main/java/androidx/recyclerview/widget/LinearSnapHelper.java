package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class LinearSnapHelper extends SnapHelper {
    private OrientationHelper IsEnabledMessage;
    private OrientationHelper IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] ColorUtils(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            OrientationHelper orientationHelper = this.IsEnabledMessage;
            if (orientationHelper == null || orientationHelper.ColorUtils != layoutManager) {
                this.IsEnabledMessage = OrientationHelper.IsEnabledMessageCompanion(layoutManager);
            }
            OrientationHelper orientationHelper2 = this.IsEnabledMessage;
            iArr[0] = (orientationHelper2.ColorUtilsCompanion(view) + (orientationHelper2.FlutterError(view) / 2)) - (orientationHelper2.ToggleMessage() + (orientationHelper2.Messages_gKt() / 2));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelper3 = this.IsEnabledMessageCompanion;
            if (orientationHelper3 == null || orientationHelper3.ColorUtils != layoutManager) {
                this.IsEnabledMessageCompanion = OrientationHelper.FlutterError(layoutManager);
            }
            OrientationHelper orientationHelper4 = this.IsEnabledMessageCompanion;
            iArr[1] = (orientationHelper4.ColorUtilsCompanion(view) + (orientationHelper4.FlutterError(view) / 2)) - (orientationHelper4.ToggleMessage() + (orientationHelper4.Messages_gKt() / 2));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    public final int ColorUtilsCompanion(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int itemCount;
        View viewIsEnabledMessage;
        int position;
        int i3;
        PointF pointFComputeScrollVectorForPosition;
        int iColorUtilsCompanion;
        int iColorUtilsCompanion2;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (itemCount = layoutManager.getItemCount()) == 0 || (viewIsEnabledMessage = IsEnabledMessage(layoutManager)) == null || (position = layoutManager.getPosition(viewIsEnabledMessage)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        if (layoutManager.canScrollHorizontally()) {
            OrientationHelper orientationHelper = this.IsEnabledMessage;
            if (orientationHelper == null || orientationHelper.ColorUtils != layoutManager) {
                this.IsEnabledMessage = OrientationHelper.IsEnabledMessageCompanion(layoutManager);
            }
            iColorUtilsCompanion = ColorUtilsCompanion(layoutManager, this.IsEnabledMessage, i, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iColorUtilsCompanion = -iColorUtilsCompanion;
            }
        } else {
            iColorUtilsCompanion = 0;
        }
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelper2 = this.IsEnabledMessageCompanion;
            if (orientationHelper2 == null || orientationHelper2.ColorUtils != layoutManager) {
                this.IsEnabledMessageCompanion = OrientationHelper.FlutterError(layoutManager);
            }
            iColorUtilsCompanion2 = ColorUtilsCompanion(layoutManager, this.IsEnabledMessageCompanion, 0, i2);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iColorUtilsCompanion2 = -iColorUtilsCompanion2;
            }
        } else {
            iColorUtilsCompanion2 = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iColorUtilsCompanion = iColorUtilsCompanion2;
        }
        if (iColorUtilsCompanion == 0) {
            return -1;
        }
        int i4 = position + iColorUtilsCompanion;
        int i5 = i4 >= 0 ? i4 : 0;
        return i5 >= itemCount ? i3 : i5;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final View IsEnabledMessage(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            OrientationHelper orientationHelper = this.IsEnabledMessageCompanion;
            if (orientationHelper == null || orientationHelper.ColorUtils != layoutManager) {
                this.IsEnabledMessageCompanion = OrientationHelper.FlutterError(layoutManager);
            }
            return IsEnabledMessageCompanion(layoutManager, this.IsEnabledMessageCompanion);
        }
        if (!layoutManager.canScrollHorizontally()) {
            return null;
        }
        OrientationHelper orientationHelper2 = this.IsEnabledMessage;
        if (orientationHelper2 == null || orientationHelper2.ColorUtils != layoutManager) {
            this.IsEnabledMessage = OrientationHelper.IsEnabledMessageCompanion(layoutManager);
        }
        return IsEnabledMessageCompanion(layoutManager, this.IsEnabledMessage);
    }

    private int ColorUtilsCompanion(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, int i2) {
        int[] iArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, i2);
        int childCount = layoutManager.getChildCount();
        float f = 1.0f;
        if (childCount != 0) {
            View view = null;
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MIN_VALUE;
            View view2 = null;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = layoutManager.getChildAt(i5);
                int position = layoutManager.getPosition(childAt);
                if (position != -1) {
                    if (position < i3) {
                        view = childAt;
                        i3 = position;
                    }
                    if (position > i4) {
                        view2 = childAt;
                        i4 = position;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(orientationHelper.ColorUtils(view), orientationHelper.ColorUtils(view2)) - Math.min(orientationHelper.ColorUtilsCompanion(view), orientationHelper.ColorUtilsCompanion(view2));
                if (iMax != 0) {
                    f = (iMax * 1.0f) / ((i4 - i3) + 1);
                }
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrIsEnabledMessageCompanion[0]) > Math.abs(iArrIsEnabledMessageCompanion[1]) ? iArrIsEnabledMessageCompanion[0] : iArrIsEnabledMessageCompanion[1]) / f);
    }

    private static View IsEnabledMessageCompanion(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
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
