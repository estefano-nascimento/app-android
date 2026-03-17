package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final AnchorInfo mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final LayoutChunkResult mLayoutChunkResult;
    private LayoutState mLayoutState;
    int mOrientation;
    OrientationHelper mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    void onAnchorReady(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo, int i) {
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new LayoutChunkResult();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i);
        setReverseLayout(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new LayoutChunkResult();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.LayoutManager.Properties properties = getProperties(context, attributeSet, i, i2);
        setOrientation(properties.IsEnabledMessage);
        setReverseLayout(properties.ColorUtils);
        setStackFromEnd(properties.IsEnabledMessageCompanion);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(recycler);
            recycler.IsEnabledMessageCompanion.clear();
            recycler.ColorUtils();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            savedState.mAnchorLayoutFromEnd = z;
            if (z) {
                View childClosestToEnd = getChildClosestToEnd();
                savedState.mAnchorOffset = this.mOrientationHelper.ColorUtilsCompanion() - this.mOrientationHelper.ColorUtils(childClosestToEnd);
                savedState.mAnchorPosition = getPosition(childClosestToEnd);
            } else {
                View childClosestToStart = getChildClosestToStart();
                savedState.mAnchorPosition = getPosition(childClosestToStart);
                savedState.mAnchorOffset = this.mOrientationHelper.ColorUtilsCompanion(childClosestToStart) - this.mOrientationHelper.ToggleMessage();
            }
        } else {
            savedState.mAnchorPosition = -1;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.mAnchorPosition = -1;
            }
            requestLayout();
        }
    }

    public void setStackFromEnd(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z) {
            return;
        }
        this.mStackFromEnd = z;
        requestLayout();
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            StringBuilder sb = new StringBuilder("invalid orientation:");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        assertNotInLayoutOrScroll(null);
        if (i != this.mOrientation || this.mOrientationHelper == null) {
            OrientationHelper orientationHelperColorUtils = OrientationHelper.ColorUtils(this, i);
            this.mOrientationHelper = orientationHelperColorUtils;
            this.mAnchorInfo.FlutterError = orientationHelperColorUtils;
            this.mOrientation = i;
            requestLayout();
        }
    }

    private void resolveShouldLayoutReverse() {
        this.mShouldReverseLayout = (this.mOrientation == 1 || !isLayoutRTL()) ? this.mReverseLayout : !this.mReverseLayout;
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i) {
                return childAt;
            }
        }
        return super.findViewByPosition(i);
    }

    public void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
        int i;
        int extraLayoutSpace = getExtraLayoutSpace(state);
        if (this.mLayoutState.ToggleMessageCompanion == -1) {
            i = 0;
        } else {
            i = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        int i2 = (i < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        if (this.mOrientation == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        AnchorInfo anchorInfo = this.mAnchorInfo;
        anchorInfo.IsEnabledMessageCompanion = -1;
        anchorInfo.IsEnabledMessage = Integer.MIN_VALUE;
        anchorInfo.ColorUtils = false;
        anchorInfo.ColorUtilsCompanion = false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        int iToggleMessage;
        int i;
        if (updateAnchorFromPendingData(state, anchorInfo) || updateAnchorFromChildren(recycler, state, anchorInfo)) {
            return;
        }
        if (anchorInfo.ColorUtils) {
            iToggleMessage = anchorInfo.FlutterError.ColorUtilsCompanion();
        } else {
            iToggleMessage = anchorInfo.FlutterError.ToggleMessage();
        }
        anchorInfo.IsEnabledMessage = iToggleMessage;
        if (this.mStackFromEnd) {
            i = (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) - 1;
        } else {
            i = 0;
        }
        anchorInfo.IsEnabledMessageCompanion = i;
    }

    private boolean updateAnchorFromChildren(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        View viewFindReferenceChild;
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && AnchorInfo.IsEnabledMessageCompanion(focusedChild, state)) {
            anchorInfo.IsEnabledMessageCompanion(focusedChild, getPosition(focusedChild));
            return true;
        }
        if (this.mLastStackFromEnd != this.mStackFromEnd || (viewFindReferenceChild = findReferenceChild(recycler, state, anchorInfo.ColorUtils, this.mStackFromEnd)) == null) {
            return false;
        }
        anchorInfo.IsEnabledMessage(viewFindReferenceChild, getPosition(viewFindReferenceChild));
        if (!state.ColorUtils && supportsPredictiveItemAnimations()) {
            int iColorUtilsCompanion = this.mOrientationHelper.ColorUtilsCompanion(viewFindReferenceChild);
            int iColorUtils = this.mOrientationHelper.ColorUtils(viewFindReferenceChild);
            int iToggleMessage = this.mOrientationHelper.ToggleMessage();
            int iColorUtilsCompanion2 = this.mOrientationHelper.ColorUtilsCompanion();
            boolean z2 = iColorUtils <= iToggleMessage && iColorUtilsCompanion < iToggleMessage;
            if (iColorUtilsCompanion >= iColorUtilsCompanion2 && iColorUtils > iColorUtilsCompanion2) {
                z = true;
            }
            if (z2 || z) {
                if (anchorInfo.ColorUtils) {
                    iToggleMessage = iColorUtilsCompanion2;
                }
                anchorInfo.IsEnabledMessage = iToggleMessage;
            }
        }
        return true;
    }

    private int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iColorUtilsCompanion;
        int iColorUtilsCompanion2 = this.mOrientationHelper.ColorUtilsCompanion() - i;
        if (iColorUtilsCompanion2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(-iColorUtilsCompanion2, recycler, state);
        if (!z || (iColorUtilsCompanion = this.mOrientationHelper.ColorUtilsCompanion() - (i + i2)) <= 0) {
            return i2;
        }
        this.mOrientationHelper.IsEnabledMessage(iColorUtilsCompanion);
        return iColorUtilsCompanion + i2;
    }

    private int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iToggleMessage;
        int iToggleMessage2 = i - this.mOrientationHelper.ToggleMessage();
        if (iToggleMessage2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(iToggleMessage2, recycler, state);
        if (!z || (iToggleMessage = (i + i2) - this.mOrientationHelper.ToggleMessage()) <= 0) {
            return i2;
        }
        this.mOrientationHelper.IsEnabledMessage(-iToggleMessage);
        return i2 - iToggleMessage;
    }

    private void updateLayoutStateToFillEnd(AnchorInfo anchorInfo) {
        updateLayoutStateToFillEnd(anchorInfo.IsEnabledMessageCompanion, anchorInfo.IsEnabledMessage);
    }

    private void updateLayoutStateToFillEnd(int i, int i2) {
        this.mLayoutState.IsEnabledMessageCompanion = this.mOrientationHelper.ColorUtilsCompanion() - i2;
        this.mLayoutState.WakelockPlusApi = this.mShouldReverseLayout ? -1 : 1;
        this.mLayoutState.FlutterError = i;
        this.mLayoutState.ToggleMessageCompanion = 1;
        this.mLayoutState.Messages_gKt = i2;
        this.mLayoutState.ArtificialStackFrames = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(AnchorInfo anchorInfo) {
        updateLayoutStateToFillStart(anchorInfo.IsEnabledMessageCompanion, anchorInfo.IsEnabledMessage);
    }

    private void updateLayoutStateToFillStart(int i, int i2) {
        this.mLayoutState.IsEnabledMessageCompanion = i2 - this.mOrientationHelper.ToggleMessage();
        this.mLayoutState.FlutterError = i;
        this.mLayoutState.WakelockPlusApi = this.mShouldReverseLayout ? 1 : -1;
        this.mLayoutState.ToggleMessageCompanion = -1;
        this.mLayoutState.Messages_gKt = i2;
        this.mLayoutState.ArtificialStackFrames = Integer.MIN_VALUE;
    }

    protected boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    LayoutState createLayoutState() {
        return new LayoutState();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    private int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.IsEnabledMessageCompanion(state, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.ColorUtils(state, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.IsEnabledMessageCompanion(state, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private void updateLayoutState(int i, int i2, boolean z, RecyclerView.State state) {
        int iToggleMessage;
        this.mLayoutState.IsEnabledMessage = resolveIsInfinite();
        this.mLayoutState.ToggleMessageCompanion = i;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(state, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z2 = i == 1;
        this.mLayoutState.ColorUtils = z2 ? iMax2 : iMax;
        LayoutState layoutState = this.mLayoutState;
        if (!z2) {
            iMax = iMax2;
        }
        layoutState.ToggleMessage = iMax;
        if (z2) {
            this.mLayoutState.ColorUtils += this.mOrientationHelper.ColorUtils();
            View childClosestToEnd = getChildClosestToEnd();
            this.mLayoutState.WakelockPlusApi = this.mShouldReverseLayout ? -1 : 1;
            this.mLayoutState.FlutterError = getPosition(childClosestToEnd) + this.mLayoutState.WakelockPlusApi;
            this.mLayoutState.Messages_gKt = this.mOrientationHelper.ColorUtils(childClosestToEnd);
            iToggleMessage = this.mOrientationHelper.ColorUtils(childClosestToEnd) - this.mOrientationHelper.ColorUtilsCompanion();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.mLayoutState.ColorUtils += this.mOrientationHelper.ToggleMessage();
            this.mLayoutState.WakelockPlusApi = this.mShouldReverseLayout ? 1 : -1;
            this.mLayoutState.FlutterError = getPosition(childClosestToStart) + this.mLayoutState.WakelockPlusApi;
            this.mLayoutState.Messages_gKt = this.mOrientationHelper.ColorUtilsCompanion(childClosestToStart);
            iToggleMessage = (-this.mOrientationHelper.ColorUtilsCompanion(childClosestToStart)) + this.mOrientationHelper.ToggleMessage();
        }
        this.mLayoutState.IsEnabledMessageCompanion = i2;
        if (z) {
            this.mLayoutState.IsEnabledMessageCompanion -= iToggleMessage;
        }
        this.mLayoutState.ArtificialStackFrames = iToggleMessage;
    }

    boolean resolveIsInfinite() {
        return this.mOrientationHelper.IsEnabledMessageCompanion() == 0 && this.mOrientationHelper.FlutterError() == 0;
    }

    void collectPrefetchPositionsForLayoutState(RecyclerView.State state, LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i = layoutState.FlutterError;
        if (i >= 0) {
            if (i < (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion)) {
                layoutPrefetchRegistry.ColorUtils(i, Math.max(0, layoutState.ArtificialStackFrames));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        ensureLayoutState();
        updateLayoutState(i > 0 ? 1 : -1, Math.abs(i), true, state);
        collectPrefetchPositionsForLayoutState(state, this.mLayoutState, layoutPrefetchRegistry);
    }

    int scrollBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.WakelockPlusApiCodec = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        updateLayoutState(i2, iAbs, true, state);
        int iFill = this.mLayoutState.ArtificialStackFrames + fill(recycler, this.mLayoutState, state, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i = i2 * iFill;
        }
        this.mOrientationHelper.IsEnabledMessage(-i);
        this.mLayoutState.WakelockPlusApiCompanion = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    private void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                removeAndRecycleViewAt(i, recycler);
                i--;
            }
        } else {
            while (true) {
                i2--;
                if (i2 < i) {
                    return;
                } else {
                    removeAndRecycleViewAt(i2, recycler);
                }
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.Recycler recycler, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int childCount = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (this.mOrientationHelper.ColorUtils(childAt) > i3 || this.mOrientationHelper.IsEnabledMessageCompanion(childAt) > i3) {
                    recycleChildren(recycler, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = childCount - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View childAt2 = getChildAt(i6);
            if (this.mOrientationHelper.ColorUtils(childAt2) > i3 || this.mOrientationHelper.IsEnabledMessageCompanion(childAt2) > i3) {
                recycleChildren(recycler, i5, i6);
                return;
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.Recycler recycler, int i, int i2) {
        int childCount = getChildCount();
        if (i < 0) {
            return;
        }
        int iFlutterError = (this.mOrientationHelper.FlutterError() - i) + i2;
        if (this.mShouldReverseLayout) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (this.mOrientationHelper.ColorUtilsCompanion(childAt) < iFlutterError || this.mOrientationHelper.ToggleMessage(childAt) < iFlutterError) {
                    recycleChildren(recycler, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = childCount - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            if (this.mOrientationHelper.ColorUtilsCompanion(childAt2) < iFlutterError || this.mOrientationHelper.ToggleMessage(childAt2) < iFlutterError) {
                recycleChildren(recycler, i4, i5);
                return;
            }
        }
    }

    private void recycleByLayoutState(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (!layoutState.WakelockPlusApiCodec || layoutState.IsEnabledMessage) {
            return;
        }
        int i = layoutState.ArtificialStackFrames;
        int i2 = layoutState.ToggleMessage;
        if (layoutState.ToggleMessageCompanion == -1) {
            recycleViewsFromEnd(recycler, i, i2);
        } else {
            recycleViewsFromStart(recycler, i, i2);
        }
    }

    int fill(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state, boolean z) {
        int i;
        int i2 = layoutState.IsEnabledMessageCompanion;
        if (layoutState.ArtificialStackFrames != Integer.MIN_VALUE) {
            if (layoutState.IsEnabledMessageCompanion < 0) {
                layoutState.ArtificialStackFrames += layoutState.IsEnabledMessageCompanion;
            }
            recycleByLayoutState(recycler, layoutState);
        }
        int i3 = layoutState.IsEnabledMessageCompanion + layoutState.ColorUtils;
        LayoutChunkResult layoutChunkResult = this.mLayoutChunkResult;
        while (true) {
            if ((!layoutState.IsEnabledMessage && i3 <= 0) || (i = layoutState.FlutterError) < 0) {
                break;
            }
            if (i >= (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion)) {
                break;
            }
            layoutChunkResult.ColorUtils = 0;
            layoutChunkResult.FlutterError = false;
            layoutChunkResult.IsEnabledMessage = false;
            layoutChunkResult.ColorUtilsCompanion = false;
            layoutChunk(recycler, state, layoutState, layoutChunkResult);
            if (!layoutChunkResult.FlutterError) {
                layoutState.Messages_gKt += layoutChunkResult.ColorUtils * layoutState.ToggleMessageCompanion;
                if (!layoutChunkResult.IsEnabledMessage || layoutState.WakelockPlusApiCompanionExternalSyntheticLambda0 != null || !state.ColorUtils) {
                    layoutState.IsEnabledMessageCompanion -= layoutChunkResult.ColorUtils;
                    i3 -= layoutChunkResult.ColorUtils;
                }
                if (layoutState.ArtificialStackFrames != Integer.MIN_VALUE) {
                    layoutState.ArtificialStackFrames += layoutChunkResult.ColorUtils;
                    if (layoutState.IsEnabledMessageCompanion < 0) {
                        layoutState.ArtificialStackFrames += layoutState.IsEnabledMessageCompanion;
                    }
                    recycleByLayoutState(recycler, layoutState);
                }
                if (z && layoutChunkResult.ColorUtilsCompanion) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - layoutState.IsEnabledMessageCompanion;
    }

    void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        int i;
        int i2;
        int i3;
        int paddingLeft;
        int iIsEnabledMessage;
        View viewFlutterError = layoutState.FlutterError(recycler);
        if (viewFlutterError == null) {
            layoutChunkResult.FlutterError = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewFlutterError.getLayoutParams();
        if (layoutState.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            if (this.mShouldReverseLayout == (layoutState.ToggleMessageCompanion == -1)) {
                addView(viewFlutterError);
            } else {
                addView(viewFlutterError, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (layoutState.ToggleMessageCompanion == -1)) {
                addDisappearingView(viewFlutterError);
            } else {
                addDisappearingView(viewFlutterError, 0);
            }
        }
        measureChildWithMargins(viewFlutterError, 0, 0);
        layoutChunkResult.ColorUtils = this.mOrientationHelper.FlutterError(viewFlutterError);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iIsEnabledMessage = getWidth() - getPaddingRight();
                paddingLeft = iIsEnabledMessage - this.mOrientationHelper.IsEnabledMessage(viewFlutterError);
            } else {
                paddingLeft = getPaddingLeft();
                iIsEnabledMessage = this.mOrientationHelper.IsEnabledMessage(viewFlutterError) + paddingLeft;
            }
            if (layoutState.ToggleMessageCompanion == -1) {
                int i4 = layoutState.Messages_gKt;
                i2 = layoutState.Messages_gKt - layoutChunkResult.ColorUtils;
                i = iIsEnabledMessage;
                i3 = i4;
            } else {
                int i5 = layoutState.Messages_gKt;
                i3 = layoutState.Messages_gKt + layoutChunkResult.ColorUtils;
                i = iIsEnabledMessage;
                i2 = i5;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iIsEnabledMessage2 = this.mOrientationHelper.IsEnabledMessage(viewFlutterError) + paddingTop;
            if (layoutState.ToggleMessageCompanion == -1) {
                i2 = paddingTop;
                i = layoutState.Messages_gKt;
                i3 = iIsEnabledMessage2;
                paddingLeft = layoutState.Messages_gKt - layoutChunkResult.ColorUtils;
            } else {
                int i6 = layoutState.Messages_gKt;
                i = layoutState.Messages_gKt + layoutChunkResult.ColorUtils;
                i2 = paddingTop;
                i3 = iIsEnabledMessage2;
                paddingLeft = i6;
            }
        }
        layoutDecoratedWithMargins(viewFlutterError, paddingLeft, i2, i, i3);
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            layoutChunkResult.IsEnabledMessage = true;
        }
        layoutChunkResult.ColorUtilsCompanion = viewFlutterError.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    int convertFocusDirectionToLayoutDirection(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE : this.mOrientation == 0 ? 1 : Integer.MIN_VALUE : this.mOrientation != 1 ? Integer.MIN_VALUE : -1 : this.mOrientation != 0 ? Integer.MIN_VALUE : -1 : (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1 : (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
    }

    private View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
        }
        return findOneVisibleChild(0, getChildCount(), z, z2);
    }

    View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(0, getChildCount(), z, z2);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.view.View findReferenceChild(androidx.recyclerview.widget.RecyclerView.Recycler r17, androidx.recyclerview.widget.RecyclerView.State r18, boolean r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            r16.ensureLayoutState()
            int r2 = r16.getChildCount()
            r3 = 0
            r4 = 1
            if (r20 == 0) goto L17
            int r2 = r16.getChildCount()
            int r2 = r2 - r4
            r5 = -1
            r6 = r5
            goto L1a
        L17:
            r5 = r2
            r2 = r3
            r6 = r4
        L1a:
            boolean r7 = r1.ColorUtils
            if (r7 == 0) goto L24
            int r7 = r1.ToggleMessageCompanion
            int r1 = r1.ColorUtilsCompanion
            int r7 = r7 - r1
            goto L26
        L24:
            int r7 = r1.WakelockPlusApiCompanion
        L26:
            androidx.recyclerview.widget.OrientationHelper r1 = r0.mOrientationHelper
            int r1 = r1.ToggleMessage()
            androidx.recyclerview.widget.OrientationHelper r8 = r0.mOrientationHelper
            int r8 = r8.ColorUtilsCompanion()
            r9 = 0
            r10 = r9
            r11 = r10
        L35:
            if (r2 == r5) goto L82
            android.view.View r12 = r0.getChildAt(r2)
            int r13 = r0.getPosition(r12)
            androidx.recyclerview.widget.OrientationHelper r14 = r0.mOrientationHelper
            int r14 = r14.ColorUtilsCompanion(r12)
            androidx.recyclerview.widget.OrientationHelper r15 = r0.mOrientationHelper
            int r15 = r15.ColorUtils(r12)
            if (r13 < 0) goto L80
            if (r13 >= r7) goto L80
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$LayoutParams r13 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r13
            boolean r13 = r13.isItemRemoved()
            if (r13 == 0) goto L5f
            if (r11 != 0) goto L80
            r11 = r12
            goto L80
        L5f:
            if (r15 > r1) goto L65
            if (r14 >= r1) goto L65
            r13 = r4
            goto L66
        L65:
            r13 = r3
        L66:
            if (r14 < r8) goto L6c
            if (r15 <= r8) goto L6c
            r14 = r4
            goto L6d
        L6c:
            r14 = r3
        L6d:
            if (r13 != 0) goto L72
            if (r14 != 0) goto L72
            return r12
        L72:
            if (r19 == 0) goto L79
            if (r14 != 0) goto L7b
            if (r9 != 0) goto L80
            goto L7f
        L79:
            if (r13 == 0) goto L7d
        L7b:
            r10 = r12
            goto L80
        L7d:
            if (r9 != 0) goto L80
        L7f:
            r9 = r12
        L80:
            int r2 = r2 + r6
            goto L35
        L82:
            if (r9 != 0) goto L89
            if (r10 == 0) goto L88
            r9 = r10
            goto L89
        L88:
            r9 = r11
        L89:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.findReferenceChild(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, boolean, boolean):android.view.View");
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        if (this.mShouldReverseLayout) {
            return findFirstPartiallyOrCompletelyInvisibleChild();
        }
        return findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        if (this.mShouldReverseLayout) {
            return findLastPartiallyOrCompletelyInvisibleChild();
        }
        return findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild != null) {
            return getPosition(viewFindOneVisibleChild);
        }
        return -1;
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild != null) {
            return getPosition(viewFindOneVisibleChild);
        }
        return -1;
    }

    View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        ensureLayoutState();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.ColorUtils(i, i2, i3, i4);
        }
        return this.mVerticalBoundCheck.ColorUtils(i, i2, i3, i4);
    }

    View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if (i2 <= i && i2 >= i) {
            return getChildAt(i);
        }
        if (this.mOrientationHelper.ColorUtilsCompanion(getChildAt(i)) < this.mOrientationHelper.ToggleMessage()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.ColorUtils(i, i2, i3, i4);
        }
        return this.mVerticalBoundCheck.ColorUtils(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iConvertFocusDirectionToLayoutDirection;
        View viewFindPartiallyOrCompletelyInvisibleChildClosestToEnd;
        View childClosestToEnd;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        updateLayoutState(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.Messages_gKt() * MAX_SCROLL_FACTOR), false, state);
        this.mLayoutState.ArtificialStackFrames = Integer.MIN_VALUE;
        this.mLayoutState.WakelockPlusApiCodec = false;
        fill(recycler, this.mLayoutState, state, true);
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            viewFindPartiallyOrCompletelyInvisibleChildClosestToEnd = findPartiallyOrCompletelyInvisibleChildClosestToStart();
        } else {
            viewFindPartiallyOrCompletelyInvisibleChildClosestToEnd = findPartiallyOrCompletelyInvisibleChildClosestToEnd();
        }
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            childClosestToEnd = getChildClosestToStart();
        } else {
            childClosestToEnd = getChildClosestToEnd();
        }
        if (!childClosestToEnd.hasFocusable()) {
            return viewFindPartiallyOrCompletelyInvisibleChildClosestToEnd;
        }
        if (viewFindPartiallyOrCompletelyInvisibleChildClosestToEnd == null) {
            return null;
        }
        return childClosestToEnd;
    }

    private void logChildren() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            getPosition(childAt);
            this.mOrientationHelper.ColorUtilsCompanion(childAt);
        }
    }

    void validateChildOrder() {
        getChildCount();
        if (getChildCount() <= 0) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iColorUtilsCompanion = this.mOrientationHelper.ColorUtilsCompanion(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i = 1; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                int position2 = getPosition(childAt);
                int iColorUtilsCompanion2 = this.mOrientationHelper.ColorUtilsCompanion(childAt);
                if (position2 < position) {
                    logChildren();
                    StringBuilder sb = new StringBuilder("detected invalid position. loc invalid? ");
                    sb.append(iColorUtilsCompanion2 < iColorUtilsCompanion);
                    throw new RuntimeException(sb.toString());
                }
                if (iColorUtilsCompanion2 > iColorUtilsCompanion) {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i2 = 1; i2 < getChildCount(); i2++) {
            View childAt2 = getChildAt(i2);
            int position3 = getPosition(childAt2);
            int iColorUtilsCompanion3 = this.mOrientationHelper.ColorUtilsCompanion(childAt2);
            if (position3 < position) {
                logChildren();
                StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                sb2.append(iColorUtilsCompanion3 < iColorUtilsCompanion);
                throw new RuntimeException(sb2.toString());
            }
            if (iColorUtilsCompanion3 < iColorUtilsCompanion) {
                logChildren();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
    public void prepareForDrop(View view, View view2, int i, int i2) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        byte b = position < position2 ? (byte) 1 : (byte) -1;
        if (this.mShouldReverseLayout) {
            if (b == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.ColorUtilsCompanion() - (this.mOrientationHelper.ColorUtilsCompanion(view2) + this.mOrientationHelper.FlutterError(view)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.ColorUtilsCompanion() - this.mOrientationHelper.ColorUtils(view2));
                return;
            }
        }
        if (b == -1) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.ColorUtilsCompanion(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.ColorUtils(view2) - this.mOrientationHelper.FlutterError(view));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class LayoutState {
        int ArtificialStackFrames;
        int FlutterError;
        boolean IsEnabledMessage;
        int IsEnabledMessageCompanion;
        int Messages_gKt;
        int ToggleMessageCompanion;
        int WakelockPlusApi;
        int WakelockPlusApiCompanion;
        boolean WakelockPlusApiCodec = true;
        int ColorUtils = 0;
        int ToggleMessage = 0;
        boolean ColorUtilsCompanion = false;
        List<RecyclerView.ViewHolder> WakelockPlusApiCompanionExternalSyntheticLambda0 = null;

        LayoutState() {
        }

        final View FlutterError(RecyclerView.Recycler recycler) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
                return IsEnabledMessage();
            }
            View viewIsEnabledMessageCompanion = recycler.IsEnabledMessageCompanion(this.FlutterError);
            this.FlutterError += this.WakelockPlusApi;
            return viewIsEnabledMessageCompanion;
        }

        private View IsEnabledMessage() {
            int size = this.WakelockPlusApiCompanionExternalSyntheticLambda0.size();
            for (int i = 0; i < size; i++) {
                View view = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(i).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.isItemRemoved() && this.FlutterError == layoutParams.getViewLayoutPosition()) {
                    ColorUtilsCompanion(view);
                    return view;
                }
            }
            return null;
        }

        public final void ColorUtilsCompanion(View view) {
            View viewIsEnabledMessageCompanion = IsEnabledMessageCompanion(view);
            if (viewIsEnabledMessageCompanion == null) {
                this.FlutterError = -1;
            } else {
                this.FlutterError = ((RecyclerView.LayoutParams) viewIsEnabledMessageCompanion.getLayoutParams()).getViewLayoutPosition();
            }
        }

        private View IsEnabledMessageCompanion(View view) {
            int viewLayoutPosition;
            int size = this.WakelockPlusApiCompanionExternalSyntheticLambda0.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(i2).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.isItemRemoved() && (viewLayoutPosition = (layoutParams.getViewLayoutPosition() - this.FlutterError) * this.WakelockPlusApi) >= 0 && viewLayoutPosition < i) {
                    view2 = view3;
                    if (viewLayoutPosition == 0) {
                        break;
                    }
                    i = viewLayoutPosition;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.LinearLayoutManager.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean mAnchorLayoutFromEnd;
        int mAnchorOffset;
        int mAnchorPosition;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mAnchorOffset = parcel.readInt();
            this.mAnchorLayoutFromEnd = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
            this.mAnchorLayoutFromEnd = savedState.mAnchorLayoutFromEnd;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
            parcel.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class AnchorInfo {
        OrientationHelper FlutterError;
        int IsEnabledMessageCompanion = -1;
        int IsEnabledMessage = Integer.MIN_VALUE;
        boolean ColorUtils = false;
        boolean ColorUtilsCompanion = false;

        AnchorInfo() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", mCoordinate=");
            sb.append(this.IsEnabledMessage);
            sb.append(", mLayoutFromEnd=");
            sb.append(this.ColorUtils);
            sb.append(", mValid=");
            sb.append(this.ColorUtilsCompanion);
            sb.append('}');
            return sb.toString();
        }

        static boolean IsEnabledMessageCompanion(View view, RecyclerView.State state) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (!layoutParams.isItemRemoved() && layoutParams.getViewLayoutPosition() >= 0) {
                if (layoutParams.getViewLayoutPosition() < (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion)) {
                    return true;
                }
            }
            return false;
        }

        public final void IsEnabledMessageCompanion(View view, int i) {
            OrientationHelper orientationHelper = this.FlutterError;
            int iMessages_gKt = Integer.MIN_VALUE == orientationHelper.ColorUtilsCompanion ? 0 : orientationHelper.Messages_gKt() - orientationHelper.ColorUtilsCompanion;
            if (iMessages_gKt >= 0) {
                IsEnabledMessage(view, i);
                return;
            }
            this.IsEnabledMessageCompanion = i;
            if (this.ColorUtils) {
                int iColorUtilsCompanion = (this.FlutterError.ColorUtilsCompanion() - iMessages_gKt) - this.FlutterError.ColorUtils(view);
                this.IsEnabledMessage = this.FlutterError.ColorUtilsCompanion() - iColorUtilsCompanion;
                if (iColorUtilsCompanion > 0) {
                    int iFlutterError = this.FlutterError.FlutterError(view);
                    int i2 = this.IsEnabledMessage;
                    int iToggleMessage = this.FlutterError.ToggleMessage();
                    int iMin = (i2 - iFlutterError) - (iToggleMessage + Math.min(this.FlutterError.ColorUtilsCompanion(view) - iToggleMessage, 0));
                    if (iMin < 0) {
                        this.IsEnabledMessage += Math.min(iColorUtilsCompanion, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iColorUtilsCompanion2 = this.FlutterError.ColorUtilsCompanion(view);
            int iToggleMessage2 = iColorUtilsCompanion2 - this.FlutterError.ToggleMessage();
            this.IsEnabledMessage = iColorUtilsCompanion2;
            if (iToggleMessage2 > 0) {
                int iColorUtilsCompanion3 = (this.FlutterError.ColorUtilsCompanion() - Math.min(0, (this.FlutterError.ColorUtilsCompanion() - iMessages_gKt) - this.FlutterError.ColorUtils(view))) - (iColorUtilsCompanion2 + this.FlutterError.FlutterError(view));
                if (iColorUtilsCompanion3 < 0) {
                    this.IsEnabledMessage -= Math.min(iToggleMessage2, -iColorUtilsCompanion3);
                }
            }
        }

        public final void IsEnabledMessage(View view, int i) {
            if (this.ColorUtils) {
                int iColorUtils = this.FlutterError.ColorUtils(view);
                OrientationHelper orientationHelper = this.FlutterError;
                this.IsEnabledMessage = iColorUtils + (Integer.MIN_VALUE == orientationHelper.ColorUtilsCompanion ? 0 : orientationHelper.Messages_gKt() - orientationHelper.ColorUtilsCompanion);
            } else {
                this.IsEnabledMessage = this.FlutterError.ColorUtilsCompanion(view);
            }
            this.IsEnabledMessageCompanion = i;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    protected static class LayoutChunkResult {
        public int ColorUtils;
        public boolean ColorUtilsCompanion;
        public boolean FlutterError;
        public boolean IsEnabledMessage;

        protected LayoutChunkResult() {
        }
    }

    private void layoutForPredictiveAnimations(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        if (!state.WakelockPlusApiCodec || getChildCount() == 0 || state.ColorUtils || !supportsPredictiveItemAnimations()) {
            return;
        }
        List<RecyclerView.ViewHolder> list = recycler.Messages_gKt;
        int size = list.size();
        int position = getPosition(getChildAt(0));
        int iFlutterError = 0;
        int iFlutterError2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.ViewHolder viewHolder = list.get(i3);
            if (!viewHolder.isRemoved()) {
                if ((viewHolder.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                    iFlutterError += this.mOrientationHelper.FlutterError(viewHolder.itemView);
                } else {
                    iFlutterError2 += this.mOrientationHelper.FlutterError(viewHolder.itemView);
                }
            }
        }
        this.mLayoutState.WakelockPlusApiCompanionExternalSyntheticLambda0 = list;
        if (iFlutterError > 0) {
            updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i);
            this.mLayoutState.ColorUtils = iFlutterError;
            this.mLayoutState.IsEnabledMessageCompanion = 0;
            this.mLayoutState.ColorUtilsCompanion(null);
            fill(recycler, this.mLayoutState, state, false);
        }
        if (iFlutterError2 > 0) {
            updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i2);
            this.mLayoutState.ColorUtils = iFlutterError2;
            this.mLayoutState.IsEnabledMessageCompanion = 0;
            this.mLayoutState.ColorUtilsCompanion(null);
            fill(recycler, this.mLayoutState, state, false);
        }
        this.mLayoutState.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i;
        int iToggleMessage;
        int iColorUtilsCompanion;
        int iToggleMessage2;
        if (!state.ColorUtils && (i = this.mPendingScrollPosition) != -1) {
            if (i >= 0) {
                if (i < (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion)) {
                    anchorInfo.IsEnabledMessageCompanion = this.mPendingScrollPosition;
                    SavedState savedState = this.mPendingSavedState;
                    if (savedState != null && savedState.mAnchorPosition >= 0) {
                        anchorInfo.ColorUtils = this.mPendingSavedState.mAnchorLayoutFromEnd;
                        if (anchorInfo.ColorUtils) {
                            anchorInfo.IsEnabledMessage = this.mOrientationHelper.ColorUtilsCompanion() - this.mPendingSavedState.mAnchorOffset;
                        } else {
                            anchorInfo.IsEnabledMessage = this.mOrientationHelper.ToggleMessage() + this.mPendingSavedState.mAnchorOffset;
                        }
                        return true;
                    }
                    if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                        View viewFindViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                        if (viewFindViewByPosition != null) {
                            if (this.mOrientationHelper.FlutterError(viewFindViewByPosition) > this.mOrientationHelper.Messages_gKt()) {
                                if (anchorInfo.ColorUtils) {
                                    iToggleMessage2 = anchorInfo.FlutterError.ColorUtilsCompanion();
                                } else {
                                    iToggleMessage2 = anchorInfo.FlutterError.ToggleMessage();
                                }
                                anchorInfo.IsEnabledMessage = iToggleMessage2;
                                return true;
                            }
                            if (this.mOrientationHelper.ColorUtilsCompanion(viewFindViewByPosition) - this.mOrientationHelper.ToggleMessage() < 0) {
                                anchorInfo.IsEnabledMessage = this.mOrientationHelper.ToggleMessage();
                                anchorInfo.ColorUtils = false;
                                return true;
                            }
                            if (this.mOrientationHelper.ColorUtilsCompanion() - this.mOrientationHelper.ColorUtils(viewFindViewByPosition) < 0) {
                                anchorInfo.IsEnabledMessage = this.mOrientationHelper.ColorUtilsCompanion();
                                anchorInfo.ColorUtils = true;
                                return true;
                            }
                            if (anchorInfo.ColorUtils) {
                                int iColorUtils = this.mOrientationHelper.ColorUtils(viewFindViewByPosition);
                                OrientationHelper orientationHelper = this.mOrientationHelper;
                                iColorUtilsCompanion = iColorUtils + (Integer.MIN_VALUE != orientationHelper.ColorUtilsCompanion ? orientationHelper.Messages_gKt() - orientationHelper.ColorUtilsCompanion : 0);
                            } else {
                                iColorUtilsCompanion = this.mOrientationHelper.ColorUtilsCompanion(viewFindViewByPosition);
                            }
                            anchorInfo.IsEnabledMessage = iColorUtilsCompanion;
                        } else {
                            if (getChildCount() > 0) {
                                anchorInfo.ColorUtils = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                            }
                            if (anchorInfo.ColorUtils) {
                                iToggleMessage = anchorInfo.FlutterError.ColorUtilsCompanion();
                            } else {
                                iToggleMessage = anchorInfo.FlutterError.ToggleMessage();
                            }
                            anchorInfo.IsEnabledMessage = iToggleMessage;
                        }
                        return true;
                    }
                    anchorInfo.ColorUtils = this.mShouldReverseLayout;
                    if (this.mShouldReverseLayout) {
                        anchorInfo.IsEnabledMessage = this.mOrientationHelper.ColorUtilsCompanion() - this.mPendingScrollPositionOffset;
                    } else {
                        anchorInfo.IsEnabledMessage = this.mOrientationHelper.ToggleMessage() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectInitialPrefetchPositions(int i, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        boolean z;
        int i2;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.mAnchorPosition >= 0) {
            z = this.mPendingSavedState.mAnchorLayoutFromEnd;
            i2 = this.mPendingSavedState.mAnchorPosition;
        } else {
            resolveShouldLayoutReverse();
            z = this.mShouldReverseLayout;
            i2 = this.mPendingScrollPosition;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.mInitialPrefetchItemCount && i2 >= 0 && i2 < i; i4++) {
            layoutPrefetchRegistry.ColorUtils(i2, 0);
            i2 += i3;
        }
    }

    @Deprecated
    protected int getExtraLayoutSpace(RecyclerView.State state) {
        if (state.WakelockPlusApiCompanionExternalSyntheticLambda1 != -1) {
            return this.mOrientationHelper.Messages_gKt();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int i4;
        int iFixLayoutEndGap;
        int i5;
        View viewFindViewByPosition;
        int iColorUtilsCompanion;
        int iColorUtilsCompanion2;
        if (this.mPendingSavedState != null || this.mPendingScrollPosition != -1) {
            if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) == 0) {
                removeAndRecycleAllViews(recycler);
                return;
            }
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.mAnchorPosition >= 0) {
            this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
        }
        ensureLayoutState();
        this.mLayoutState.WakelockPlusApiCodec = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        if (this.mAnchorInfo.ColorUtilsCompanion && this.mPendingScrollPosition == -1 && this.mPendingSavedState == null) {
            if (focusedChild != null && (this.mOrientationHelper.ColorUtilsCompanion(focusedChild) >= this.mOrientationHelper.ColorUtilsCompanion() || this.mOrientationHelper.ColorUtils(focusedChild) <= this.mOrientationHelper.ToggleMessage())) {
                this.mAnchorInfo.IsEnabledMessageCompanion(focusedChild, getPosition(focusedChild));
            }
        } else {
            AnchorInfo anchorInfo = this.mAnchorInfo;
            anchorInfo.IsEnabledMessageCompanion = -1;
            anchorInfo.IsEnabledMessage = Integer.MIN_VALUE;
            anchorInfo.ColorUtils = false;
            anchorInfo.ColorUtilsCompanion = false;
            this.mAnchorInfo.ColorUtils = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(recycler, state, this.mAnchorInfo);
            this.mAnchorInfo.ColorUtilsCompanion = true;
        }
        LayoutState layoutState = this.mLayoutState;
        layoutState.ToggleMessageCompanion = layoutState.WakelockPlusApiCompanion >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(state, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.ToggleMessage();
        int iMax2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.ColorUtils();
        if (state.ColorUtils && (i5 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i5)) != null) {
            if (this.mShouldReverseLayout) {
                iColorUtilsCompanion2 = this.mOrientationHelper.ColorUtilsCompanion() - this.mOrientationHelper.ColorUtils(viewFindViewByPosition);
                iColorUtilsCompanion = this.mPendingScrollPositionOffset;
            } else {
                iColorUtilsCompanion = this.mOrientationHelper.ColorUtilsCompanion(viewFindViewByPosition) - this.mOrientationHelper.ToggleMessage();
                iColorUtilsCompanion2 = this.mPendingScrollPositionOffset;
            }
            int i6 = iColorUtilsCompanion2 - iColorUtilsCompanion;
            if (i6 > 0) {
                iMax += i6;
            } else {
                iMax2 -= i6;
            }
        }
        onAnchorReady(recycler, state, this.mAnchorInfo, (!this.mAnchorInfo.ColorUtils ? this.mShouldReverseLayout : !this.mShouldReverseLayout) ? 1 : -1);
        detachAndScrapAttachedViews(recycler);
        this.mLayoutState.IsEnabledMessage = resolveIsInfinite();
        this.mLayoutState.ColorUtilsCompanion = state.ColorUtils;
        this.mLayoutState.ToggleMessage = 0;
        if (this.mAnchorInfo.ColorUtils) {
            updateLayoutStateToFillStart(this.mAnchorInfo);
            this.mLayoutState.ColorUtils = iMax;
            fill(recycler, this.mLayoutState, state, false);
            i2 = this.mLayoutState.Messages_gKt;
            int i7 = this.mLayoutState.FlutterError;
            if (this.mLayoutState.IsEnabledMessageCompanion > 0) {
                iMax2 += this.mLayoutState.IsEnabledMessageCompanion;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            this.mLayoutState.ColorUtils = iMax2;
            this.mLayoutState.FlutterError += this.mLayoutState.WakelockPlusApi;
            fill(recycler, this.mLayoutState, state, false);
            i = this.mLayoutState.Messages_gKt;
            if (this.mLayoutState.IsEnabledMessageCompanion > 0) {
                int i8 = this.mLayoutState.IsEnabledMessageCompanion;
                updateLayoutStateToFillStart(i7, i2);
                this.mLayoutState.ColorUtils = i8;
                fill(recycler, this.mLayoutState, state, false);
                i2 = this.mLayoutState.Messages_gKt;
            }
        } else {
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            this.mLayoutState.ColorUtils = iMax2;
            fill(recycler, this.mLayoutState, state, false);
            i = this.mLayoutState.Messages_gKt;
            int i9 = this.mLayoutState.FlutterError;
            if (this.mLayoutState.IsEnabledMessageCompanion > 0) {
                iMax += this.mLayoutState.IsEnabledMessageCompanion;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            this.mLayoutState.ColorUtils = iMax;
            this.mLayoutState.FlutterError += this.mLayoutState.WakelockPlusApi;
            fill(recycler, this.mLayoutState, state, false);
            i2 = this.mLayoutState.Messages_gKt;
            if (this.mLayoutState.IsEnabledMessageCompanion > 0) {
                int i10 = this.mLayoutState.IsEnabledMessageCompanion;
                updateLayoutStateToFillEnd(i9, i);
                this.mLayoutState.ColorUtils = i10;
                fill(recycler, this.mLayoutState, state, false);
                i = this.mLayoutState.Messages_gKt;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iFixLayoutEndGap2 = fixLayoutEndGap(i, recycler, state, true);
                i3 = i2 + iFixLayoutEndGap2;
                i4 = i + iFixLayoutEndGap2;
                iFixLayoutEndGap = fixLayoutStartGap(i3, recycler, state, false);
            } else {
                int iFixLayoutStartGap = fixLayoutStartGap(i2, recycler, state, true);
                i3 = i2 + iFixLayoutStartGap;
                i4 = i + iFixLayoutStartGap;
                iFixLayoutEndGap = fixLayoutEndGap(i4, recycler, state, false);
            }
            i2 = i3 + iFixLayoutEndGap;
            i = i4 + iFixLayoutEndGap;
        }
        layoutForPredictiveAnimations(recycler, state, i2, i);
        if (!state.ColorUtils) {
            OrientationHelper orientationHelper = this.mOrientationHelper;
            orientationHelper.ColorUtilsCompanion = orientationHelper.Messages_gKt();
        } else {
            AnchorInfo anchorInfo2 = this.mAnchorInfo;
            anchorInfo2.IsEnabledMessageCompanion = -1;
            anchorInfo2.IsEnabledMessage = Integer.MIN_VALUE;
            anchorInfo2.ColorUtils = false;
            anchorInfo2.ColorUtilsCompanion = false;
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.mAnchorPosition = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.mAnchorPosition = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    public void setInitialPrefetchItemCount(int i) {
        this.mInitialPrefetchItemCount = i;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }
}
