package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.R;
import androidx.viewpager2.adapter.StatefulAdapter;
import com.google.android.material.badge.BadgeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewPager2 extends ViewGroup {
    static boolean IsEnabledMessageCompanion = true;
    private CompositeOnPageChangeCallback ArtificialStackFrames;
    boolean ColorUtils;
    AccessibilityProvider ColorUtilsCompanion;
    private final Rect CoroutineDebuggingKt;
    public CompositeOnPageChangeCallback FlutterError;
    private RecyclerView.ItemAnimator ICustomTabsCallback;
    private Parcelable ICustomTabsCallbackDefault;
    private final Rect ICustomTabsService;
    public int IsEnabledMessage;
    int Messages_gKt;
    FakeDrag ToggleMessage;
    public ScrollEventAdapter ToggleMessageCompanion;
    public RecyclerView WakelockPlusApi;
    boolean WakelockPlusApiCodec;
    LinearLayoutManager WakelockPlusApiCompanion;
    private RecyclerView.AdapterDataObserver WakelockPlusApiCompanionExternalSyntheticLambda0;
    private PagerSnapHelper WakelockPlusApiCompanionExternalSyntheticLambda1;
    private PageTransformerAdapter WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;
    private boolean _CREATION;

    @Retention(RetentionPolicy.SOURCE)
    public @interface OffscreenPageLimit {
    }

    public static abstract class OnPageChangeCallback {
        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Orientation {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface PageTransformer {
        void ColorUtils(View view, float f);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollState {
    }

    public ViewPager2(Context context) {
        super(context);
        this.ICustomTabsService = new Rect();
        this.CoroutineDebuggingKt = new Rect();
        this.FlutterError = new CompositeOnPageChangeCallback();
        this.ColorUtils = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2.this.ColorUtils = true;
                ViewPager2.this.ToggleMessageCompanion.FlutterError = true;
            }
        };
        this._BOUNDARY = -1;
        this.ICustomTabsCallback = null;
        this._CREATION = false;
        this.WakelockPlusApiCodec = true;
        this.Messages_gKt = -1;
        ColorUtilsCompanion(context, null);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ICustomTabsService = new Rect();
        this.CoroutineDebuggingKt = new Rect();
        this.FlutterError = new CompositeOnPageChangeCallback();
        this.ColorUtils = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2.this.ColorUtils = true;
                ViewPager2.this.ToggleMessageCompanion.FlutterError = true;
            }
        };
        this._BOUNDARY = -1;
        this.ICustomTabsCallback = null;
        this._CREATION = false;
        this.WakelockPlusApiCodec = true;
        this.Messages_gKt = -1;
        ColorUtilsCompanion(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ICustomTabsService = new Rect();
        this.CoroutineDebuggingKt = new Rect();
        this.FlutterError = new CompositeOnPageChangeCallback();
        this.ColorUtils = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2.this.ColorUtils = true;
                ViewPager2.this.ToggleMessageCompanion.FlutterError = true;
            }
        };
        this._BOUNDARY = -1;
        this.ICustomTabsCallback = null;
        this._CREATION = false;
        this.WakelockPlusApiCodec = true;
        this.Messages_gKt = -1;
        ColorUtilsCompanion(context, attributeSet);
    }

    private void ColorUtilsCompanion(Context context, AttributeSet attributeSet) {
        this.ColorUtilsCompanion = IsEnabledMessageCompanion ? new PageAwareAccessibilityProvider() : new BasicAccessibilityProvider();
        RecyclerViewImpl recyclerViewImpl = new RecyclerViewImpl(context);
        this.WakelockPlusApi = recyclerViewImpl;
        recyclerViewImpl.setId(ViewCompat.ColorUtils());
        this.WakelockPlusApi.setDescendantFocusability(131072);
        LinearLayoutManagerImpl linearLayoutManagerImpl = new LinearLayoutManagerImpl(context);
        this.WakelockPlusApiCompanion = linearLayoutManagerImpl;
        this.WakelockPlusApi.setLayoutManager(linearLayoutManagerImpl);
        this.WakelockPlusApi.setScrollingTouchSlop(1);
        FlutterError(context, attributeSet);
        this.WakelockPlusApi.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.WakelockPlusApi.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: androidx.viewpager2.widget.ViewPager2.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void ColorUtils(View view) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void ColorUtilsCompanion(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (layoutParams.width != -1 || layoutParams.height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        });
        ScrollEventAdapter scrollEventAdapter = new ScrollEventAdapter(this);
        this.ToggleMessageCompanion = scrollEventAdapter;
        this.ToggleMessage = new FakeDrag(this, scrollEventAdapter, this.WakelockPlusApi);
        PagerSnapHelperImpl pagerSnapHelperImpl = new PagerSnapHelperImpl();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = pagerSnapHelperImpl;
        pagerSnapHelperImpl.IsEnabledMessage(this.WakelockPlusApi);
        this.WakelockPlusApi.addOnScrollListener(this.ToggleMessageCompanion);
        CompositeOnPageChangeCallback compositeOnPageChangeCallback = new CompositeOnPageChangeCallback();
        this.ArtificialStackFrames = compositeOnPageChangeCallback;
        this.ToggleMessageCompanion.ColorUtils = compositeOnPageChangeCallback;
        OnPageChangeCallback onPageChangeCallback = new OnPageChangeCallback() { // from class: androidx.viewpager2.widget.ViewPager2.2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                if (ViewPager2.this.IsEnabledMessage != i) {
                    ViewPager2.this.IsEnabledMessage = i;
                    ViewPager2.this.ColorUtilsCompanion.ToggleMessageCompanion();
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    ViewPager2.this.FlutterError();
                }
            }
        };
        OnPageChangeCallback onPageChangeCallback2 = new OnPageChangeCallback() { // from class: androidx.viewpager2.widget.ViewPager2.3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                ViewPager2.this.clearFocus();
                if (ViewPager2.this.hasFocus()) {
                    ViewPager2.this.WakelockPlusApi.requestFocus(2);
                }
            }
        };
        this.ArtificialStackFrames.FlutterError.add(onPageChangeCallback);
        this.ArtificialStackFrames.FlutterError.add(onPageChangeCallback2);
        this.ColorUtilsCompanion.ColorUtils(this.WakelockPlusApi);
        this.ArtificialStackFrames.FlutterError.add(this.FlutterError);
        PageTransformerAdapter pageTransformerAdapter = new PageTransformerAdapter(this.WakelockPlusApiCompanion);
        this.WakelockPlusApiCompanioncodec2 = pageTransformerAdapter;
        this.ArtificialStackFrames.FlutterError.add(pageTransformerAdapter);
        RecyclerView recyclerView = this.WakelockPlusApi;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        if (this.ColorUtilsCompanion.FlutterError()) {
            return this.ColorUtilsCompanion.ColorUtils();
        }
        return super.getAccessibilityClassName();
    }

    private void FlutterError(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Messages_gKt);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, R.styleable.Messages_gKt, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R.styleable.ToggleMessageCompanion, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mRecyclerViewId = this.WakelockPlusApi.getId();
        int i = this._BOUNDARY;
        if (i == -1) {
            i = this.IsEnabledMessage;
        }
        savedState.mCurrentItem = i;
        Parcelable parcelable = this.ICustomTabsCallbackDefault;
        if (parcelable != null) {
            savedState.mAdapterState = parcelable;
        } else {
            Object adapter = this.WakelockPlusApi.getAdapter();
            if (adapter instanceof StatefulAdapter) {
                savedState.mAdapterState = ((StatefulAdapter) adapter).IsEnabledMessageCompanion();
            }
        }
        return savedState;
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this._BOUNDARY = savedState.mCurrentItem;
        this.ICustomTabsCallbackDefault = savedState.mAdapterState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void IsEnabledMessageCompanion() {
        RecyclerView.Adapter adapter;
        if (this._BOUNDARY == -1 || (adapter = this.WakelockPlusApi.getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.ICustomTabsCallbackDefault;
        if (parcelable != null) {
            if (adapter instanceof StatefulAdapter) {
                ((StatefulAdapter) adapter).IsEnabledMessage(parcelable);
            }
            this.ICustomTabsCallbackDefault = null;
        }
        int iMax = Math.max(0, Math.min(this._BOUNDARY, adapter.getItemCount() - 1));
        this.IsEnabledMessage = iMax;
        this._BOUNDARY = -1;
        this.WakelockPlusApi.scrollToPosition(iMax);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).mRecyclerViewId;
            sparseArray.put(this.WakelockPlusApi.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        IsEnabledMessageCompanion();
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager2.widget.ViewPager2.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final /* synthetic */ SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object createFromParcel(Parcel parcel) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, null) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ Object[] newArray(int i) {
                return new SavedState[i];
            }
        };
        Parcelable mAdapterState;
        int mCurrentItem;
        int mRecyclerViewId;

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.mRecyclerViewId = parcel.readInt();
            this.mCurrentItem = parcel.readInt();
            this.mAdapterState = parcel.readParcelable(classLoader);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.mRecyclerViewId = parcel.readInt();
            this.mCurrentItem = parcel.readInt();
            this.mAdapterState = parcel.readParcelable(null);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mRecyclerViewId);
            parcel.writeInt(this.mCurrentItem);
            parcel.writeParcelable(this.mAdapterState, i);
        }
    }

    public final void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter<?> adapter2 = this.WakelockPlusApi.getAdapter();
        this.ColorUtilsCompanion.ColorUtils(adapter2);
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        this.WakelockPlusApi.setAdapter(adapter);
        this.IsEnabledMessage = 0;
        IsEnabledMessageCompanion();
        this.ColorUtilsCompanion.ColorUtilsCompanion((RecyclerView.Adapter<?>) adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" does not support direct child views");
        throw new IllegalStateException(sb.toString());
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        measureChild(this.WakelockPlusApi, i, i2);
        int measuredWidth = this.WakelockPlusApi.getMeasuredWidth();
        int measuredHeight = this.WakelockPlusApi.getMeasuredHeight();
        int measuredState = this.WakelockPlusApi.getMeasuredState();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        setMeasuredDimension(resolveSizeAndState(Math.max(measuredWidth + paddingLeft + paddingRight, getSuggestedMinimumWidth()), i, measuredState), resolveSizeAndState(Math.max(measuredHeight + paddingTop + paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.WakelockPlusApi.getMeasuredWidth();
        int measuredHeight = this.WakelockPlusApi.getMeasuredHeight();
        this.ICustomTabsService.left = getPaddingLeft();
        this.ICustomTabsService.right = (i3 - i) - getPaddingRight();
        this.ICustomTabsService.top = getPaddingTop();
        this.ICustomTabsService.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(BadgeDrawable.TOP_START, measuredWidth, measuredHeight, this.ICustomTabsService, this.CoroutineDebuggingKt);
        this.WakelockPlusApi.layout(this.CoroutineDebuggingKt.left, this.CoroutineDebuggingKt.top, this.CoroutineDebuggingKt.right, this.CoroutineDebuggingKt.bottom);
        if (this.ColorUtils) {
            FlutterError();
        }
    }

    final void FlutterError() {
        PagerSnapHelper pagerSnapHelper = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (pagerSnapHelper == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewIsEnabledMessage = pagerSnapHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
        if (viewIsEnabledMessage == null) {
            return;
        }
        int position = this.WakelockPlusApiCompanion.getPosition(viewIsEnabledMessage);
        if (position != this.IsEnabledMessage && this.ToggleMessageCompanion.IsEnabledMessageCompanion == 0) {
            this.ArtificialStackFrames.onPageSelected(position);
        }
        this.ColorUtils = false;
    }

    final int ColorUtils() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.WakelockPlusApi;
        if (this.WakelockPlusApiCompanion.getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public final void setOrientation(int i) {
        this.WakelockPlusApiCompanion.setOrientation(i);
        this.ColorUtilsCompanion.Messages_gKt();
    }

    public final void setCurrentItem(int i) {
        setCurrentItem(i, true);
    }

    public final void setCurrentItem(int i, boolean z) {
        if (this.ToggleMessage.FlutterError.ColorUtilsCompanion) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        FlutterError(i, z);
    }

    final void FlutterError(int i, boolean z) {
        RecyclerView.Adapter adapter = this.WakelockPlusApi.getAdapter();
        if (adapter == null) {
            if (this._BOUNDARY != -1) {
                this._BOUNDARY = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        if (iMin == this.IsEnabledMessage && this.ToggleMessageCompanion.IsEnabledMessageCompanion == 0) {
            return;
        }
        int i2 = this.IsEnabledMessage;
        if (iMin == i2 && z) {
            return;
        }
        double d = i2;
        this.IsEnabledMessage = iMin;
        this.ColorUtilsCompanion.ToggleMessageCompanion();
        if (this.ToggleMessageCompanion.IsEnabledMessageCompanion != 0) {
            ScrollEventAdapter scrollEventAdapter = this.ToggleMessageCompanion;
            scrollEventAdapter.IsEnabledMessageCompanion();
            d = ((double) scrollEventAdapter.IsEnabledMessage.IsEnabledMessageCompanion) + ((double) scrollEventAdapter.IsEnabledMessage.IsEnabledMessage);
        }
        this.ToggleMessageCompanion.IsEnabledMessage(iMin, z);
        if (!z) {
            this.WakelockPlusApi.scrollToPosition(iMin);
            return;
        }
        double d2 = iMin;
        if (Math.abs(d2 - d) > 3.0d) {
            this.WakelockPlusApi.scrollToPosition(d2 > d ? iMin - 3 : iMin + 3);
            RecyclerView recyclerView = this.WakelockPlusApi;
            recyclerView.post(new SmoothScrollToPosition(iMin, recyclerView));
            return;
        }
        this.WakelockPlusApi.smoothScrollToPosition(iMin);
    }

    public final void setUserInputEnabled(boolean z) {
        this.WakelockPlusApiCodec = z;
        this.ColorUtilsCompanion.ToggleMessage();
    }

    public final void setOffscreenPageLimit(int i) {
        if (i <= 0 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.Messages_gKt = i;
        this.WakelockPlusApi.requestLayout();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.WakelockPlusApi.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.WakelockPlusApi.canScrollVertically(i);
    }

    public final void setPageTransformer(PageTransformer pageTransformer) {
        if (pageTransformer != null) {
            if (!this._CREATION) {
                this.ICustomTabsCallback = this.WakelockPlusApi.getItemAnimator();
                this._CREATION = true;
            }
            this.WakelockPlusApi.setItemAnimator(null);
        } else if (this._CREATION) {
            this.WakelockPlusApi.setItemAnimator(this.ICustomTabsCallback);
            this.ICustomTabsCallback = null;
            this._CREATION = false;
        }
        if (pageTransformer == this.WakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            return;
        }
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage = pageTransformer;
        if (this.WakelockPlusApiCompanioncodec2.IsEnabledMessage != null) {
            ScrollEventAdapter scrollEventAdapter = this.ToggleMessageCompanion;
            scrollEventAdapter.IsEnabledMessageCompanion();
            double d = ((double) scrollEventAdapter.IsEnabledMessage.IsEnabledMessageCompanion) + ((double) scrollEventAdapter.IsEnabledMessage.IsEnabledMessage);
            int i = (int) d;
            float f = (float) (d - ((double) i));
            this.WakelockPlusApiCompanioncodec2.onPageScrolled(i, f, Math.round(ColorUtils() * f));
        }
    }

    @Override // android.view.View
    public final void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.ColorUtilsCompanion.WakelockPlusApi();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.ColorUtilsCompanion.FlutterError(accessibilityNodeInfo);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (this.ColorUtilsCompanion.IsEnabledMessageCompanion(i)) {
            return this.ColorUtilsCompanion.IsEnabledMessage(i);
        }
        return super.performAccessibilityAction(i, bundle);
    }

    /* JADX INFO: loaded from: classes6.dex */
    class RecyclerViewImpl extends RecyclerView {
        RecyclerViewImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            if (ViewPager2.this.ColorUtilsCompanion.IsEnabledMessage()) {
                return ViewPager2.this.ColorUtilsCompanion.ColorUtilsCompanion();
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.IsEnabledMessage);
            accessibilityEvent.setToIndex(ViewPager2.this.IsEnabledMessage);
            ViewPager2.this.ColorUtilsCompanion.ColorUtilsCompanion(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.WakelockPlusApiCodec && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.WakelockPlusApiCodec && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    class LinearLayoutManagerImpl extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        LinearLayoutManagerImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean performAccessibilityAction(RecyclerView.Recycler recycler, RecyclerView.State state, int i, Bundle bundle) {
            if (ViewPager2.this.ColorUtilsCompanion.ColorUtilsCompanion(i)) {
                return ViewPager2.this.ColorUtilsCompanion.ColorUtils(i);
            }
            return super.performAccessibilityAction(recycler, state, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
            ViewPager2.this.ColorUtilsCompanion.IsEnabledMessageCompanion(accessibilityNodeInfoCompat);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
            int i = ViewPager2.this.Messages_gKt;
            if (i == -1) {
                super.calculateExtraLayoutSpace(state, iArr);
                return;
            }
            int iColorUtils = ViewPager2.this.ColorUtils() * i;
            iArr[0] = iColorUtils;
            iArr[1] = iColorUtils;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    class PagerSnapHelperImpl extends PagerSnapHelper {
        PagerSnapHelperImpl() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public final View IsEnabledMessage(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.ToggleMessage.FlutterError.ColorUtilsCompanion) {
                return null;
            }
            return super.IsEnabledMessage(layoutManager);
        }
    }

    static class SmoothScrollToPosition implements Runnable {
        private final int ColorUtils;
        private final RecyclerView IsEnabledMessage;

        SmoothScrollToPosition(int i, RecyclerView recyclerView) {
            this.ColorUtils = i;
            this.IsEnabledMessage = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessage.smoothScrollToPosition(this.ColorUtils);
        }
    }

    abstract class AccessibilityProvider {
        void ColorUtils(RecyclerView.Adapter<?> adapter) {
        }

        void ColorUtils(RecyclerView recyclerView) {
        }

        void ColorUtilsCompanion(AccessibilityEvent accessibilityEvent) {
        }

        void ColorUtilsCompanion(RecyclerView.Adapter<?> adapter) {
        }

        boolean ColorUtilsCompanion(int i) {
            return false;
        }

        void FlutterError(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        boolean FlutterError() {
            return false;
        }

        boolean IsEnabledMessage() {
            return false;
        }

        void IsEnabledMessageCompanion() {
        }

        void IsEnabledMessageCompanion(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        boolean IsEnabledMessageCompanion(int i) {
            return false;
        }

        void Messages_gKt() {
        }

        void ToggleMessage() {
        }

        void ToggleMessageCompanion() {
        }

        void WakelockPlusApi() {
        }

        private AccessibilityProvider() {
        }

        /* synthetic */ AccessibilityProvider(ViewPager2 viewPager2, byte b) {
            this();
        }

        String ColorUtils() {
            throw new IllegalStateException("Not implemented.");
        }

        boolean IsEnabledMessage(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean ColorUtils(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        CharSequence ColorUtilsCompanion() {
            throw new IllegalStateException("Not implemented.");
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    class BasicAccessibilityProvider extends AccessibilityProvider {
        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final boolean IsEnabledMessage() {
            return true;
        }

        BasicAccessibilityProvider() {
            super(ViewPager2.this, (byte) 0);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final boolean ColorUtils(int i) {
            if (ColorUtilsCompanion(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final CharSequence ColorUtilsCompanion() {
            return "androidx.viewpager.widget.ViewPager";
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final boolean ColorUtilsCompanion(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.WakelockPlusApiCodec;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void IsEnabledMessageCompanion(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (ViewPager2.this.WakelockPlusApiCodec) {
                return;
            }
            accessibilityNodeInfoCompat.IsEnabledMessageCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.IEngagementSignalsCallback);
            accessibilityNodeInfoCompat.IsEnabledMessageCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.IEngagementSignalsCallbackStubProxy);
            accessibilityNodeInfoCompat._CREATION(false);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    class PageAwareAccessibilityProvider extends AccessibilityProvider {
        private final AccessibilityViewCommand ColorUtils;
        private RecyclerView.AdapterDataObserver ColorUtilsCompanion;
        private final AccessibilityViewCommand FlutterError;

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final boolean FlutterError() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final boolean IsEnabledMessageCompanion(int i) {
            return i == 8192 || i == 4096;
        }

        PageAwareAccessibilityProvider() {
            super(ViewPager2.this, (byte) 0);
            this.FlutterError = new AccessibilityViewCommand() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.1
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                    PageAwareAccessibilityProvider pageAwareAccessibilityProvider = PageAwareAccessibilityProvider.this;
                    int i = ((ViewPager2) view).IsEnabledMessage + 1;
                    if (ViewPager2.this.WakelockPlusApiCodec) {
                        ViewPager2.this.FlutterError(i, true);
                    }
                    return true;
                }
            };
            this.ColorUtils = new AccessibilityViewCommand() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.2
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                    PageAwareAccessibilityProvider pageAwareAccessibilityProvider = PageAwareAccessibilityProvider.this;
                    int i = ((ViewPager2) view).IsEnabledMessage - 1;
                    if (ViewPager2.this.WakelockPlusApiCodec) {
                        ViewPager2.this.FlutterError(i, true);
                    }
                    return true;
                }
            };
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void ColorUtils(RecyclerView recyclerView) {
            ViewCompat.WakelockPlusApi(recyclerView, 2);
            this.ColorUtilsCompanion = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.3
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public void onChanged() {
                    PageAwareAccessibilityProvider.this.WakelockPlusApiCompanion();
                }
            };
            if (ViewCompat.ArtificialStackFrames(ViewPager2.this) == 0) {
                ViewCompat.WakelockPlusApi(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final String ColorUtils() {
            return "androidx.viewpager.widget.ViewPager";
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void IsEnabledMessageCompanion() {
            WakelockPlusApiCompanion();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void ColorUtilsCompanion(RecyclerView.Adapter<?> adapter) {
            WakelockPlusApiCompanion();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.ColorUtilsCompanion);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void ColorUtils(RecyclerView.Adapter<?> adapter) {
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.ColorUtilsCompanion);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void Messages_gKt() {
            WakelockPlusApiCompanion();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void ToggleMessageCompanion() {
            WakelockPlusApiCompanion();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void ToggleMessage() {
            WakelockPlusApiCompanion();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void WakelockPlusApi() {
            WakelockPlusApiCompanion();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void FlutterError(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            int itemCount2;
            int itemCount3;
            if (ViewPager2.this.WakelockPlusApi.getAdapter() == null) {
                itemCount = 0;
                itemCount2 = 0;
            } else if (ViewPager2.this.WakelockPlusApiCompanion.getOrientation() == 1) {
                itemCount = ViewPager2.this.WakelockPlusApi.getAdapter().getItemCount();
                itemCount2 = 0;
            } else {
                itemCount2 = ViewPager2.this.WakelockPlusApi.getAdapter().getItemCount();
                itemCount = 0;
            }
            AccessibilityNodeInfoCompat.ColorUtils(accessibilityNodeInfo).ColorUtils(AccessibilityNodeInfoCompat.CollectionInfoCompat.IsEnabledMessage(itemCount, itemCount2, false, 0));
            RecyclerView.Adapter adapter = ViewPager2.this.WakelockPlusApi.getAdapter();
            if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !ViewPager2.this.WakelockPlusApiCodec) {
                return;
            }
            if (ViewPager2.this.IsEnabledMessage > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.IsEnabledMessage < itemCount3 - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final boolean IsEnabledMessage(int i) {
            int i2;
            if (i != 8192 && i != 4096) {
                throw new IllegalStateException();
            }
            if (i == 8192) {
                i2 = ViewPager2.this.IsEnabledMessage - 1;
            } else {
                i2 = ViewPager2.this.IsEnabledMessage + 1;
            }
            if (ViewPager2.this.WakelockPlusApiCodec) {
                ViewPager2.this.FlutterError(i2, true);
            }
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public final void ColorUtilsCompanion(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        final void WakelockPlusApiCompanion() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = android.R.id.accessibilityActionPageLeft;
            ViewCompat.ColorUtilsCompanion(viewPager2, android.R.id.accessibilityActionPageLeft);
            ViewCompat.ColorUtilsCompanion(viewPager2, android.R.id.accessibilityActionPageRight);
            ViewCompat.ColorUtilsCompanion(viewPager2, android.R.id.accessibilityActionPageUp);
            ViewCompat.ColorUtilsCompanion(viewPager2, android.R.id.accessibilityActionPageDown);
            if (ViewPager2.this.WakelockPlusApi.getAdapter() == null || (itemCount = ViewPager2.this.WakelockPlusApi.getAdapter().getItemCount()) == 0 || !ViewPager2.this.WakelockPlusApiCodec) {
                return;
            }
            if (ViewPager2.this.WakelockPlusApiCompanion.getOrientation() != 0) {
                if (ViewPager2.this.IsEnabledMessage < itemCount - 1) {
                    ViewCompat.ColorUtilsCompanion(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageDown, null), null, this.FlutterError);
                }
                if (ViewPager2.this.IsEnabledMessage > 0) {
                    ViewCompat.ColorUtilsCompanion(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageUp, null), null, this.ColorUtils);
                    return;
                }
                return;
            }
            boolean z = ViewPager2.this.WakelockPlusApiCompanion.getLayoutDirection() == 1;
            int i2 = z ? 16908360 : 16908361;
            if (z) {
                i = 16908361;
            }
            if (ViewPager2.this.IsEnabledMessage < itemCount - 1) {
                ViewCompat.ColorUtilsCompanion(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, null), null, this.FlutterError);
            }
            if (ViewPager2.this.IsEnabledMessage > 0) {
                ViewCompat.ColorUtilsCompanion(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, null), null, this.ColorUtils);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        private DataSetChangeObserver() {
        }

        /* synthetic */ DataSetChangeObserver(byte b) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }
    }
}
