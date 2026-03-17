package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class GridLayoutManager extends LinearLayoutManager {
    private static final boolean DEBUG = false;
    public static final int DEFAULT_SPAN_COUNT = -1;
    private static final String TAG = "GridLayoutManager";
    int[] mCachedBorders;
    final Rect mDecorInsets;
    boolean mPendingSpanCountChange;
    final SparseIntArray mPreLayoutSpanIndexCache;
    final SparseIntArray mPreLayoutSpanSizeCache;
    View[] mSet;
    int mSpanCount;
    SpanSizeLookup mSpanSizeLookup;
    private boolean mUsingSpansToEstimateScrollBarDimensions;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new DefaultSpanSizeLookup();
        this.mDecorInsets = new Rect();
        setSpanCount(getProperties(context, attributeSet, i, i2).ColorUtilsCompanion);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new DefaultSpanSizeLookup();
        this.mDecorInsets = new Rect();
        setSpanCount(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new DefaultSpanSizeLookup();
        this.mDecorInsets = new Rect();
        setSpanCount(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 0) {
            return this.mSpanCount;
        }
        if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) <= 0) {
            return 0;
        }
        return getSpanGroupIndex(recycler, state, (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 1) {
            return this.mSpanCount;
        }
        if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) <= 0) {
            return 0;
        }
        return getSpanGroupIndex(recycler, state, (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, accessibilityNodeInfoCompat);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int spanGroupIndex = getSpanGroupIndex(recycler, state, layoutParams2.getViewLayoutPosition());
        if (this.mOrientation == 0) {
            accessibilityNodeInfoCompat.FlutterError(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.IsEnabledMessageCompanion(layoutParams2.ColorUtilsCompanion, layoutParams2.IsEnabledMessage, spanGroupIndex, 1, false, false));
        } else {
            accessibilityNodeInfoCompat.FlutterError(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.IsEnabledMessageCompanion(spanGroupIndex, 1, layoutParams2.ColorUtilsCompanion, layoutParams2.IsEnabledMessage, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.mPendingSpanCountChange = false;
    }

    private void clearPreLayoutSpanMappingCache() {
        this.mPreLayoutSpanSizeCache.clear();
        this.mPreLayoutSpanIndexCache.clear();
    }

    private void cachePreLayoutSpanMapping() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int viewLayoutPosition = layoutParams.getViewLayoutPosition();
            this.mPreLayoutSpanSizeCache.put(viewLayoutPosition, layoutParams.IsEnabledMessage);
            this.mPreLayoutSpanIndexCache.put(viewLayoutPosition, layoutParams.ColorUtilsCompanion);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        this.mSpanSizeLookup.IsEnabledMessageCompanion.clear();
        this.mSpanSizeLookup.ColorUtils.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.mSpanSizeLookup.IsEnabledMessageCompanion.clear();
        this.mSpanSizeLookup.ColorUtils.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        this.mSpanSizeLookup.IsEnabledMessageCompanion.clear();
        this.mSpanSizeLookup.ColorUtils.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.mSpanSizeLookup.IsEnabledMessageCompanion.clear();
        this.mSpanSizeLookup.ColorUtils.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        this.mSpanSizeLookup.IsEnabledMessageCompanion.clear();
        this.mSpanSizeLookup.ColorUtils.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    private void updateMeasurements() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        calculateItemBorders(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        if (this.mCachedBorders == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.mCachedBorders;
            iChooseSize = chooseSize(i, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.mCachedBorders;
            iChooseSize2 = chooseSize(i2, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    private void calculateItemBorders(int i) {
        this.mCachedBorders = calculateItemBorders(this.mCachedBorders, this.mSpanCount, i);
    }

    static int[] calculateItemBorders(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    int getSpaceForSpanRange(int i, int i2) {
        if (this.mOrientation == 1 && isLayoutRTL()) {
            int[] iArr = this.mCachedBorders;
            int i3 = this.mSpanCount - i;
            return iArr[i3] - iArr[i3 - i2];
        }
        int[] iArr2 = this.mCachedBorders;
        return iArr2[i2 + i] - iArr2[i];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void onAnchorReady(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i) {
        super.onAnchorReady(recycler, state, anchorInfo, i);
        updateMeasurements();
        if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) > 0 && !state.ColorUtils) {
            ensureAnchorIsInCorrectSpan(recycler, state, anchorInfo, i);
        }
        ensureViewSet();
    }

    private void ensureViewSet() {
        View[] viewArr = this.mSet;
        if (viewArr == null || viewArr.length != this.mSpanCount) {
            this.mSet = new View[this.mSpanCount];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        updateMeasurements();
        ensureViewSet();
        return super.scrollHorizontallyBy(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        updateMeasurements();
        ensureViewSet();
        return super.scrollVerticallyBy(i, recycler, state);
    }

    private void ensureAnchorIsInCorrectSpan(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i) {
        int i2;
        int spanIndex;
        boolean z = i == 1;
        int spanIndex2 = getSpanIndex(recycler, state, anchorInfo.IsEnabledMessageCompanion);
        if (z) {
            while (spanIndex2 > 0 && anchorInfo.IsEnabledMessageCompanion > 0) {
                anchorInfo.IsEnabledMessageCompanion--;
                spanIndex2 = getSpanIndex(recycler, state, anchorInfo.IsEnabledMessageCompanion);
            }
            return;
        }
        int i3 = state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion;
        int i4 = anchorInfo.IsEnabledMessageCompanion;
        while (i4 < i3 - 1 && (spanIndex = getSpanIndex(recycler, state, (i2 = i4 + 1))) > spanIndex2) {
            i4 = i2;
            spanIndex2 = spanIndex;
        }
        anchorInfo.IsEnabledMessageCompanion = i4;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z, boolean z2) {
        int i;
        int childCount;
        int childCount2 = getChildCount();
        int i2 = 1;
        if (z2) {
            childCount = getChildCount() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = childCount2;
            childCount = 0;
        }
        int i3 = state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion;
        ensureLayoutState();
        int iToggleMessage = this.mOrientationHelper.ToggleMessage();
        int iColorUtilsCompanion = this.mOrientationHelper.ColorUtilsCompanion();
        View view = null;
        View view2 = null;
        while (childCount != i) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3 && getSpanIndex(recycler, state, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.ColorUtilsCompanion(childAt) < iColorUtilsCompanion && this.mOrientationHelper.ColorUtils(childAt) >= iToggleMessage) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i2;
        }
        return view == null ? view2 : view;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i;
        int iColorUtils = this.mSpanCount;
        for (int i2 = 0; i2 < this.mSpanCount && (i = layoutState.FlutterError) >= 0; i2++) {
            if (i >= (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) || iColorUtils <= 0) {
                return;
            }
            layoutPrefetchRegistry.ColorUtils(layoutState.FlutterError, Math.max(0, layoutState.ArtificialStackFrames));
            iColorUtils -= this.mSpanSizeLookup.ColorUtils();
            layoutState.FlutterError += layoutState.WakelockPlusApi;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, LinearLayoutManager.LayoutChunkResult layoutChunkResult) {
        int i;
        int i2;
        int paddingLeft;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iIsEnabledMessage;
        int iIsEnabledMessage2;
        int i8;
        int childMeasureSpec;
        int childMeasureSpec2;
        int i9;
        View viewFlutterError;
        int iIsEnabledMessage3 = this.mOrientationHelper.IsEnabledMessage();
        boolean z = iIsEnabledMessage3 != 1073741824;
        int i10 = getChildCount() > 0 ? this.mCachedBorders[this.mSpanCount] : 0;
        if (z) {
            updateMeasurements();
        }
        boolean z2 = layoutState.WakelockPlusApi == 1;
        int spanIndex = this.mSpanCount;
        if (!z2) {
            spanIndex = getSpanIndex(recycler, state, layoutState.FlutterError) + getSpanSize(recycler, state, layoutState.FlutterError);
        }
        int i11 = 0;
        while (i11 < this.mSpanCount && (i9 = layoutState.FlutterError) >= 0) {
            if (i9 >= (state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) || spanIndex <= 0) {
                break;
            }
            int i12 = layoutState.FlutterError;
            int spanSize = getSpanSize(recycler, state, i12);
            if (spanSize > this.mSpanCount) {
                StringBuilder sb = new StringBuilder("Item at position ");
                sb.append(i12);
                sb.append(" requires ");
                sb.append(spanSize);
                sb.append(" spans but GridLayoutManager has only ");
                sb.append(this.mSpanCount);
                sb.append(" spans.");
                throw new IllegalArgumentException(sb.toString());
            }
            spanIndex -= spanSize;
            if (spanIndex < 0 || (viewFlutterError = layoutState.FlutterError(recycler)) == null) {
                break;
            }
            this.mSet[i11] = viewFlutterError;
            i11++;
        }
        if (i11 == 0) {
            layoutChunkResult.FlutterError = true;
            return;
        }
        assignSpans(recycler, state, i11, z2);
        float f = 0.0f;
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            View view = this.mSet[i14];
            if (layoutState.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
                if (z2) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z2) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.mDecorInsets);
            measureChild(view, iIsEnabledMessage3, false);
            int iFlutterError = this.mOrientationHelper.FlutterError(view);
            if (iFlutterError > i13) {
                i13 = iFlutterError;
            }
            float fIsEnabledMessage = (this.mOrientationHelper.IsEnabledMessage(view) * 1.0f) / ((LayoutParams) view.getLayoutParams()).IsEnabledMessage;
            if (fIsEnabledMessage > f) {
                f = fIsEnabledMessage;
            }
        }
        if (z) {
            guessMeasurement(f, i10);
            i13 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                View view2 = this.mSet[i15];
                measureChild(view2, 1073741824, true);
                int iFlutterError2 = this.mOrientationHelper.FlutterError(view2);
                if (iFlutterError2 > i13) {
                    i13 = iFlutterError2;
                }
            }
        }
        for (int i16 = 0; i16 < i11; i16++) {
            View view3 = this.mSet[i16];
            if (this.mOrientationHelper.FlutterError(view3) != i13) {
                LayoutParams layoutParams = (LayoutParams) view3.getLayoutParams();
                Rect rect = layoutParams.mDecorInsets;
                int i17 = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
                int i18 = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
                int spaceForSpanRange = getSpaceForSpanRange(layoutParams.ColorUtilsCompanion, layoutParams.IsEnabledMessage);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = getChildMeasureSpec(spaceForSpanRange, 1073741824, i18, layoutParams.width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - i17, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - i18, 1073741824);
                    childMeasureSpec = getChildMeasureSpec(spaceForSpanRange, 1073741824, i17, layoutParams.height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                measureChildWithDecorationsAndMargin(view3, childMeasureSpec2, childMeasureSpec, true);
            }
        }
        layoutChunkResult.ColorUtils = i13;
        if (this.mOrientation == 1) {
            if (layoutState.ToggleMessageCompanion == -1) {
                i5 = layoutState.Messages_gKt;
                i8 = i5 - i13;
            } else {
                i8 = layoutState.Messages_gKt;
                i5 = i8 + i13;
            }
            i3 = i8;
            i4 = 0;
            paddingLeft = 0;
        } else {
            if (layoutState.ToggleMessageCompanion == -1) {
                i2 = layoutState.Messages_gKt;
                i = i2 - i13;
            } else {
                i = layoutState.Messages_gKt;
                i2 = i + i13;
            }
            paddingLeft = i;
            i3 = 0;
            i4 = i2;
            i5 = 0;
        }
        int i19 = 0;
        while (i19 < i11) {
            View view4 = this.mSet[i19];
            LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
            if (this.mOrientation == 1) {
                if (isLayoutRTL()) {
                    iIsEnabledMessage2 = getPaddingLeft() + this.mCachedBorders[this.mSpanCount - layoutParams2.ColorUtilsCompanion];
                    paddingLeft = iIsEnabledMessage2 - this.mOrientationHelper.IsEnabledMessage(view4);
                } else {
                    paddingLeft = this.mCachedBorders[layoutParams2.ColorUtilsCompanion] + getPaddingLeft();
                    iIsEnabledMessage2 = this.mOrientationHelper.IsEnabledMessage(view4) + paddingLeft;
                }
                iIsEnabledMessage = i5;
                i7 = iIsEnabledMessage2;
                i6 = i3;
            } else {
                int paddingTop = getPaddingTop() + this.mCachedBorders[layoutParams2.ColorUtilsCompanion];
                i6 = paddingTop;
                i7 = i4;
                iIsEnabledMessage = this.mOrientationHelper.IsEnabledMessage(view4) + paddingTop;
            }
            int i20 = paddingLeft;
            layoutDecoratedWithMargins(view4, i20, i6, i7, iIsEnabledMessage);
            if (layoutParams2.isItemRemoved() || layoutParams2.isItemChanged()) {
                layoutChunkResult.IsEnabledMessage = true;
            }
            layoutChunkResult.ColorUtilsCompanion |= view4.hasFocusable();
            i19++;
            i5 = iIsEnabledMessage;
            i4 = i7;
            i3 = i6;
            paddingLeft = i20;
        }
        Arrays.fill(this.mSet, (Object) null);
    }

    private void measureChild(View view, int i, boolean z) {
        int childMeasureSpec;
        int childMeasureSpec2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.mDecorInsets;
        int i2 = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
        int i3 = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
        int spaceForSpanRange = getSpaceForSpanRange(layoutParams.ColorUtilsCompanion, layoutParams.IsEnabledMessage);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = getChildMeasureSpec(spaceForSpanRange, i, i3, layoutParams.width, false);
            childMeasureSpec = getChildMeasureSpec(this.mOrientationHelper.Messages_gKt(), getHeightMode(), i2, layoutParams.height, true);
        } else {
            int childMeasureSpec3 = getChildMeasureSpec(spaceForSpanRange, i, i2, layoutParams.height, false);
            int childMeasureSpec4 = getChildMeasureSpec(this.mOrientationHelper.Messages_gKt(), getWidthMode(), i3, layoutParams.width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        measureChildWithDecorationsAndMargin(view, childMeasureSpec2, childMeasureSpec, z);
    }

    private void guessMeasurement(float f, int i) {
        calculateItemBorders(Math.max(Math.round(f * this.mSpanCount), i));
    }

    private void measureChildWithDecorationsAndMargin(View view, int i, int i2, boolean z) {
        boolean zShouldMeasureChild;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z) {
            zShouldMeasureChild = shouldReMeasureChild(view, i, i2, layoutParams);
        } else {
            zShouldMeasureChild = shouldMeasureChild(view, i, i2, layoutParams);
        }
        if (zShouldMeasureChild) {
            view.measure(i, i2);
        }
    }

    private void assignSpans(RecyclerView.Recycler recycler, RecyclerView.State state, int i, boolean z) {
        int i2;
        int i3;
        int i4 = 0;
        if (z) {
            i2 = 1;
            i3 = 0;
        } else {
            i2 = -1;
            i3 = 0;
            i4 = i - 1;
            i = -1;
        }
        while (i4 != i) {
            View view = this.mSet[i4];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.IsEnabledMessage = getSpanSize(recycler, state, getPosition(view));
            layoutParams.ColorUtilsCompanion = i3;
            i3 += layoutParams.IsEnabledMessage;
            i4 += i2;
        }
    }

    public void setSpanCount(int i) {
        if (i == this.mSpanCount) {
            return;
        }
        this.mPendingSpanCountChange = true;
        if (i <= 0) {
            StringBuilder sb = new StringBuilder("Span count should be at least 1. Provided ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.mSpanCount = i;
        this.mSpanSizeLookup.IsEnabledMessageCompanion.clear();
        requestLayout();
    }

    public static abstract class SpanSizeLookup {
        final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray();
        final SparseIntArray ColorUtils = new SparseIntArray();
        private boolean IsEnabledMessage = false;
        private boolean ColorUtilsCompanion = false;

        public abstract int ColorUtils();

        final int IsEnabledMessage(int i, int i2) {
            if (!this.IsEnabledMessage) {
                return FlutterError(i, i2);
            }
            int i3 = this.IsEnabledMessageCompanion.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iFlutterError = FlutterError(i, i2);
            this.IsEnabledMessageCompanion.put(i, iFlutterError);
            return iFlutterError;
        }

        final int ColorUtilsCompanion(int i, int i2) {
            if (!this.ColorUtilsCompanion) {
                return ColorUtils(i, i2);
            }
            int i3 = this.ColorUtils.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iColorUtils = ColorUtils(i, i2);
            this.ColorUtils.put(i, iColorUtils);
            return iColorUtils;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0025 -> B:17:0x002a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0027 -> B:17:0x002a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0029 -> B:17:0x002a). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int FlutterError(int r6, int r7) {
            /*
                r5 = this;
                r0 = 0
                r1 = 1
                if (r1 != r7) goto L5
                return r0
            L5:
                boolean r2 = r5.IsEnabledMessage
                if (r2 == 0) goto L1d
                android.util.SparseIntArray r2 = r5.IsEnabledMessageCompanion
                int r2 = ColorUtilsCompanion(r2, r6)
                if (r2 < 0) goto L1d
                android.util.SparseIntArray r3 = r5.IsEnabledMessageCompanion
                int r3 = r3.get(r2)
                int r4 = r5.ColorUtils()
                int r3 = r3 + r4
                goto L2a
            L1d:
                r2 = r0
                r3 = r2
            L1f:
                if (r2 >= r6) goto L2c
                int r3 = r3 + 1
                if (r3 != r7) goto L27
                r3 = r0
                goto L2a
            L27:
                if (r3 <= r7) goto L2a
                r3 = r1
            L2a:
                int r2 = r2 + r1
                goto L1f
            L2c:
                int r6 = r3 + 1
                if (r6 > r7) goto L31
                return r3
            L31:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup.FlutterError(int, int):int");
        }

        private static int ColorUtilsCompanion(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        private int ColorUtils(int i, int i2) {
            int iIsEnabledMessage;
            int i3;
            int i4;
            int iColorUtilsCompanion;
            if (!this.ColorUtilsCompanion || (iColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, i)) == -1) {
                iIsEnabledMessage = 0;
                i3 = 0;
                i4 = 0;
            } else {
                i3 = this.ColorUtils.get(iColorUtilsCompanion);
                i4 = iColorUtilsCompanion + 1;
                iIsEnabledMessage = IsEnabledMessage(iColorUtilsCompanion, i2) + ColorUtils();
                if (iIsEnabledMessage == i2) {
                    i3++;
                    iIsEnabledMessage = 0;
                }
            }
            while (i4 < i) {
                iIsEnabledMessage++;
                if (iIsEnabledMessage == i2) {
                    i3++;
                    iIsEnabledMessage = 0;
                } else if (iIsEnabledMessage > i2) {
                    i3++;
                    iIsEnabledMessage = 1;
                }
                i4++;
            }
            return iIsEnabledMessage + 1 > i2 ? i3 + 1 : i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c1, code lost:
    
        if (r13 == (r2 > r15)) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0108  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r23, int r24, androidx.recyclerview.widget.RecyclerView.Recycler r25, androidx.recyclerview.widget.RecyclerView.State r26) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.mPendingSpanCountChange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        if (this.mUsingSpansToEstimateScrollBarDimensions) {
            return computeScrollRangeWithSpanInfo(state);
        }
        return super.computeHorizontalScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        if (this.mUsingSpansToEstimateScrollBarDimensions) {
            return computeScrollRangeWithSpanInfo(state);
        }
        return super.computeVerticalScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        if (this.mUsingSpansToEstimateScrollBarDimensions) {
            return computeScrollOffsetWithSpanInfo(state);
        }
        return super.computeHorizontalScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        if (this.mUsingSpansToEstimateScrollBarDimensions) {
            return computeScrollOffsetWithSpanInfo(state);
        }
        return super.computeVerticalScrollOffset(state);
    }

    private int computeScrollRangeWithSpanInfo(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) == 0) {
            return 0;
        }
        ensureLayoutState();
        View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
        View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
        if (viewFindFirstVisibleChildClosestToStart == null || viewFindFirstVisibleChildClosestToEnd == null) {
            return 0;
        }
        if (!isSmoothScrollbarEnabled()) {
            return this.mSpanSizeLookup.ColorUtilsCompanion((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) - 1, this.mSpanCount) + 1;
        }
        return (int) (((this.mOrientationHelper.ColorUtils(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.ColorUtilsCompanion(viewFindFirstVisibleChildClosestToStart)) / ((this.mSpanSizeLookup.ColorUtilsCompanion(getPosition(viewFindFirstVisibleChildClosestToEnd), this.mSpanCount) - this.mSpanSizeLookup.ColorUtilsCompanion(getPosition(viewFindFirstVisibleChildClosestToStart), this.mSpanCount)) + 1)) * (this.mSpanSizeLookup.ColorUtilsCompanion((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) - 1, this.mSpanCount) + 1));
    }

    private int computeScrollOffsetWithSpanInfo(RecyclerView.State state) {
        int iMax;
        if (getChildCount() != 0) {
            if ((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) != 0) {
                ensureLayoutState();
                boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
                boolean z = !zIsSmoothScrollbarEnabled;
                View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(z, true);
                View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(z, true);
                if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                    int iColorUtilsCompanion = this.mSpanSizeLookup.ColorUtilsCompanion(getPosition(viewFindFirstVisibleChildClosestToStart), this.mSpanCount);
                    int iColorUtilsCompanion2 = this.mSpanSizeLookup.ColorUtilsCompanion(getPosition(viewFindFirstVisibleChildClosestToEnd), this.mSpanCount);
                    int iMin = Math.min(iColorUtilsCompanion, iColorUtilsCompanion2);
                    int iMax2 = Math.max(iColorUtilsCompanion, iColorUtilsCompanion2);
                    int iColorUtilsCompanion3 = this.mSpanSizeLookup.ColorUtilsCompanion((state.ColorUtils ? state.ToggleMessageCompanion - state.ColorUtilsCompanion : state.WakelockPlusApiCompanion) - 1, this.mSpanCount);
                    if (this.mShouldReverseLayout) {
                        iMax = Math.max(0, ((iColorUtilsCompanion3 + 1) - iMax2) - 1);
                    } else {
                        iMax = Math.max(0, iMin);
                    }
                    if (zIsSmoothScrollbarEnabled) {
                        return Math.round((iMax * (Math.abs(this.mOrientationHelper.ColorUtils(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.ColorUtilsCompanion(viewFindFirstVisibleChildClosestToStart)) / ((this.mSpanSizeLookup.ColorUtilsCompanion(getPosition(viewFindFirstVisibleChildClosestToEnd), this.mSpanCount) - this.mSpanSizeLookup.ColorUtilsCompanion(getPosition(viewFindFirstVisibleChildClosestToStart), this.mSpanCount)) + 1))) + (this.mOrientationHelper.ToggleMessage() - this.mOrientationHelper.ColorUtilsCompanion(viewFindFirstVisibleChildClosestToStart)));
                    }
                    return iMax;
                }
            }
        }
        return 0;
    }

    public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public final int ColorUtils() {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public final int FlutterError(int i, int i2) {
            return i % i2;
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        int ColorUtilsCompanion;
        int IsEnabledMessage;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ColorUtilsCompanion = -1;
            this.IsEnabledMessage = 0;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.ColorUtilsCompanion = -1;
            this.IsEnabledMessage = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.ColorUtilsCompanion = -1;
            this.IsEnabledMessage = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ColorUtilsCompanion = -1;
            this.IsEnabledMessage = 0;
        }
    }

    private int getSpanGroupIndex(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.ColorUtils) {
            return this.mSpanSizeLookup.ColorUtilsCompanion(i, this.mSpanCount);
        }
        int iIsEnabledMessage = recycler.IsEnabledMessage(i);
        if (iIsEnabledMessage == -1) {
            return 0;
        }
        return this.mSpanSizeLookup.ColorUtilsCompanion(iIsEnabledMessage, this.mSpanCount);
    }

    private int getSpanIndex(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.ColorUtils) {
            return this.mSpanSizeLookup.IsEnabledMessage(i, this.mSpanCount);
        }
        int i2 = this.mPreLayoutSpanIndexCache.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iIsEnabledMessage = recycler.IsEnabledMessage(i);
        if (iIsEnabledMessage == -1) {
            return 0;
        }
        return this.mSpanSizeLookup.IsEnabledMessage(iIsEnabledMessage, this.mSpanCount);
    }

    private int getSpanSize(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.ColorUtils) {
            return this.mSpanSizeLookup.ColorUtils();
        }
        int i2 = this.mPreLayoutSpanSizeCache.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (recycler.IsEnabledMessage(i) == -1) {
            return 1;
        }
        return this.mSpanSizeLookup.ColorUtils();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.ColorUtils) {
            cachePreLayoutSpanMapping();
        }
        super.onLayoutChildren(recycler, state);
        clearPreLayoutSpanMappingCache();
    }

    public void setUsingSpansToEstimateScrollbarDimensions(boolean z) {
        this.mUsingSpansToEstimateScrollBarDimensions = z;
    }

    public void setSpanSizeLookup(SpanSizeLookup spanSizeLookup) {
        this.mSpanSizeLookup = spanSizeLookup;
    }

    public boolean isUsingSpansToEstimateScrollbarDimensions() {
        return this.mUsingSpansToEstimateScrollBarDimensions;
    }

    public SpanSizeLookup getSpanSizeLookup() {
        return this.mSpanSizeLookup;
    }

    public int getSpanCount() {
        return this.mSpanCount;
    }
}
