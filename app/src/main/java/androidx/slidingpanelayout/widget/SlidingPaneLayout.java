package androidx.slidingpanelayout.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import androidx.customview.widget.ViewDragHelper;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
public class SlidingPaneLayout extends ViewGroup implements Openable {
    private static boolean WakelockPlusApiCompanioncodec2;
    private int ArtificialStackFrames;
    public boolean ColorUtils;
    boolean ColorUtilsCompanion;
    private float CoroutineDebuggingKt;
    FoldingFeature FlutterError;
    private PanelSlideListener ICustomTabsCallback;
    private FoldingFeatureObserver.OnFoldingFeatureChangeListener ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStub;
    private final Rect ICustomTabsCallbackStubProxy;
    private Drawable ICustomTabsCallback_Parcel;
    private float ICustomTabsService;
    private Drawable ICustomTabsServiceDefault;
    int IsEnabledMessage;
    final ViewDragHelper IsEnabledMessageCompanion;
    int Messages_gKt;
    boolean ToggleMessage;
    final ArrayList<DisableLayerRunnable> ToggleMessageCompanion;
    public final List<PanelSlideListener> WakelockPlusApi;
    int WakelockPlusApiCodec;
    public float WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    View WakelockPlusApiCompanionExternalSyntheticLambda1;
    private FoldingFeatureObserver _BOUNDARY;
    private float _CREATION;

    public interface PanelSlideListener {
        void ColorUtils(View view);

        void ColorUtilsCompanion(View view, float f);

        void FlutterError(View view);
    }

    public static class SimplePanelSlideListener implements PanelSlideListener {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public void ColorUtils(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public void ColorUtilsCompanion(View view, float f) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public void FlutterError(View view) {
        }
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ICustomTabsCallbackStub = 0;
        this.WakelockPlusApiCompanion = 1.0f;
        this.WakelockPlusApi = new CopyOnWriteArrayList();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        this.ICustomTabsCallbackStubProxy = new Rect();
        this.ToggleMessageCompanion = new ArrayList<>();
        this.ICustomTabsCallbackDefault = new FoldingFeatureObserver.OnFoldingFeatureChangeListener() { // from class: androidx.slidingpanelayout.widget.SlidingPaneLayout.1
            @Override // androidx.slidingpanelayout.widget.FoldingFeatureObserver.OnFoldingFeatureChangeListener
            public final void IsEnabledMessageCompanion(FoldingFeature foldingFeature) {
                SlidingPaneLayout.this.FlutterError = foldingFeature;
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(300L);
                changeBounds.setInterpolator(PathInterpolatorCompat.FlutterError(0.2f, 0.0f, 0.0f, 1.0f));
                TransitionManager.ColorUtils(SlidingPaneLayout.this, changeBounds);
                SlidingPaneLayout.this.requestLayout();
            }
        };
        float f = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        ViewCompat.ColorUtils(this, new AccessibilityDelegate());
        ViewCompat.WakelockPlusApi(this, 1);
        ViewDragHelper viewDragHelperFlutterError = ViewDragHelper.FlutterError(this, 0.5f, new DragHelperCallback());
        this.IsEnabledMessageCompanion = viewDragHelperFlutterError;
        viewDragHelperFlutterError.WakelockPlusApi = f * 400.0f;
        FoldingFeatureObserver foldingFeatureObserver = new FoldingFeatureObserver(WindowInfoTracker.CC.getOrCreate(context), ContextCompat.getMainExecutor(context));
        this._BOUNDARY = foldingFeatureObserver;
        FoldingFeatureObserver.OnFoldingFeatureChangeListener onFoldingFeatureChangeListener = this.ICustomTabsCallbackDefault;
        Intrinsics.checkNotNullParameter(onFoldingFeatureChangeListener, "");
        foldingFeatureObserver.ColorUtilsCompanion = onFoldingFeatureChangeListener;
    }

    public void setParallaxDistance(int i) {
        this.Messages_gKt = i;
        requestLayout();
    }

    @Deprecated
    public void setPanelSlideListener(PanelSlideListener panelSlideListener) {
        PanelSlideListener panelSlideListener2 = this.ICustomTabsCallback;
        if (panelSlideListener2 != null) {
            this.WakelockPlusApi.remove(panelSlideListener2);
        }
        if (panelSlideListener != null) {
            this.WakelockPlusApi.add(panelSlideListener);
        }
        this.ICustomTabsCallback = panelSlideListener;
    }

    final void ColorUtilsCompanion() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new TouchBlocker(view), i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view.getParent() instanceof TouchBlocker) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Activity activity;
        super.onAttachedToWindow();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        if (this._BOUNDARY != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity != null) {
                FoldingFeatureObserver foldingFeatureObserver = this._BOUNDARY;
                Intrinsics.checkNotNullParameter(activity, "");
                Job job = foldingFeatureObserver.ColorUtils;
                if (job != null) {
                    job.cancel((CancellationException) null);
                }
                foldingFeatureObserver.ColorUtils = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(ExecutorsKt.IsEnabledMessageCompanion(foldingFeatureObserver.IsEnabledMessage)), null, null, new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(foldingFeatureObserver, activity, null), 3, null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Job job;
        super.onDetachedFromWindow();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        FoldingFeatureObserver foldingFeatureObserver = this._BOUNDARY;
        if (foldingFeatureObserver != null && (job = foldingFeatureObserver.ColorUtils) != null) {
            job.cancel((CancellationException) null);
        }
        int size = this.ToggleMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.ToggleMessageCompanion.get(i).run();
        }
        this.ToggleMessageCompanion.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025f  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v21 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.ColorUtils) {
            return;
        }
        this.ToggleMessage = view == this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.ColorUtils && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.ToggleMessage = ViewDragHelper.IsEnabledMessage(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.ColorUtils || (this.ColorUtilsCompanion && actionMasked != 0)) {
            ViewDragHelper viewDragHelper = this.IsEnabledMessageCompanion;
            viewDragHelper.ColorUtils = -1;
            viewDragHelper.FlutterError();
            VelocityTracker velocityTracker = viewDragHelper.WakelockPlusApiCodec;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                viewDragHelper.WakelockPlusApiCodec = null;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            ViewDragHelper viewDragHelper2 = this.IsEnabledMessageCompanion;
            viewDragHelper2.ColorUtils = -1;
            viewDragHelper2.FlutterError();
            VelocityTracker velocityTracker2 = viewDragHelper2.WakelockPlusApiCodec;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                viewDragHelper2.WakelockPlusApiCodec = null;
            }
            return false;
        }
        if (actionMasked == 0) {
            this.ColorUtilsCompanion = false;
            float x2 = motionEvent.getX();
            float y = motionEvent.getY();
            this._CREATION = x2;
            this.CoroutineDebuggingKt = y;
            if (ViewDragHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, (int) x2, (int) y) && ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
                z = true;
            }
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(motionEvent) || z;
        }
        if (actionMasked == 2) {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float fAbs = Math.abs(x3 - this._CREATION);
            float fAbs2 = Math.abs(y2 - this.CoroutineDebuggingKt);
            if (fAbs > this.IsEnabledMessageCompanion.ArtificialStackFrames && fAbs2 > fAbs) {
                ViewDragHelper viewDragHelper3 = this.IsEnabledMessageCompanion;
                viewDragHelper3.ColorUtils = -1;
                viewDragHelper3.FlutterError();
                VelocityTracker velocityTracker3 = viewDragHelper3.WakelockPlusApiCodec;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    viewDragHelper3.WakelockPlusApiCodec = null;
                }
                this.ColorUtilsCompanion = true;
                return false;
            }
        }
        z = false;
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(motionEvent)) {
            return true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.ColorUtils) {
            return super.onTouchEvent(motionEvent);
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y = motionEvent.getY();
            this._CREATION = x2;
            this.CoroutineDebuggingKt = y;
        } else if (actionMasked == 1 && ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x3 - this._CREATION;
            float f2 = y2 - this.CoroutineDebuggingKt;
            int i = this.IsEnabledMessageCompanion.ArtificialStackFrames;
            if ((f * f) + (f2 * f2) < i * i && ViewDragHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, (int) x3, (int) y2)) {
                ColorUtils();
            }
        }
        return true;
    }

    public final boolean ColorUtils() {
        if (!this.ColorUtils) {
            this.ToggleMessage = false;
        }
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0 && !IsEnabledMessage(1.0f)) {
            return false;
        }
        this.ToggleMessage = false;
        return true;
    }

    public final boolean IsEnabledMessage() {
        if (!this.ColorUtils) {
            this.ToggleMessage = true;
        }
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0 && !IsEnabledMessage(0.0f)) {
            return false;
        }
        this.ToggleMessage = true;
        return true;
    }

    static void FlutterError(View view) {
        ViewCompat.IsEnabledMessage(view, ((LayoutParams) view.getLayoutParams()).ColorUtils);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.IsEnabledMessageCompanion.ColorUtils()) {
            if (!this.ColorUtils) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            } else {
                ViewCompat.IPostMessageServiceStubProxy(this);
            }
        }
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    @Deprecated
    public void setShadowResource(int i) {
        setShadowDrawableLeft(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), i));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int right;
        int left;
        super.draw(canvas);
        Drawable drawable = ViewCompat.WakelockPlusApiCompanioncodec2(this) != 1 ? this.ICustomTabsCallback_Parcel : this.ICustomTabsServiceDefault;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (ViewCompat.WakelockPlusApiCompanioncodec2(this) == 1) {
            right = childAt.getRight();
            left = intrinsicWidth + right;
        } else {
            left = childAt.getLeft();
            right = left - intrinsicWidth;
        }
        drawable.setBounds(right, top, left, bottom);
        drawable.draw(canvas);
    }

    final boolean ColorUtils(View view) {
        if (view == null) {
            return false;
        }
        return this.ColorUtils && ((LayoutParams) view.getLayoutParams()).ColorUtilsCompanion && this.WakelockPlusApiCompanion > 0.0f;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        boolean z2 = this.ColorUtils;
        if (z2) {
            z = !z2 || this.WakelockPlusApiCompanion == 0.0f;
        } else {
            z = this.ToggleMessage;
        }
        savedState.isOpen = z;
        savedState.mLockMode = this.IsEnabledMessage;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.isOpen) {
            IsEnabledMessage();
        } else {
            ColorUtils();
        }
        this.ToggleMessage = savedState.isOpen;
        setLockMode(savedState.mLockMode);
    }

    class DragHelperCallback extends ViewDragHelper.Callback {
        DragHelperCallback() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            if (IsEnabledMessage()) {
                return ((LayoutParams) view.getLayoutParams()).IsEnabledMessage;
            }
            return false;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            if (SlidingPaneLayout.this.IsEnabledMessageCompanion.IsEnabledMessage == 0) {
                if (SlidingPaneLayout.this.WakelockPlusApiCompanion == 1.0f) {
                    SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                    slidingPaneLayout.IsEnabledMessageCompanion(slidingPaneLayout.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    View view = slidingPaneLayout2.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    Iterator<PanelSlideListener> it = slidingPaneLayout2.WakelockPlusApi.iterator();
                    while (it.hasNext()) {
                        it.next().FlutterError(view);
                    }
                    slidingPaneLayout2.sendAccessibilityEvent(32);
                    SlidingPaneLayout.this.ToggleMessage = false;
                    return;
                }
                SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
                View view2 = slidingPaneLayout3.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Iterator<PanelSlideListener> it2 = slidingPaneLayout3.WakelockPlusApi.iterator();
                while (it2.hasNext()) {
                    it2.next().ColorUtils(view2);
                }
                slidingPaneLayout3.sendAccessibilityEvent(32);
                SlidingPaneLayout.this.ToggleMessage = true;
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewCaptured(View view, int i) {
            SlidingPaneLayout.this.ColorUtilsCompanion();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                slidingPaneLayout.WakelockPlusApiCompanion = 0.0f;
            } else {
                boolean z = ViewCompat.WakelockPlusApiCompanioncodec2(slidingPaneLayout) == 1;
                LayoutParams layoutParams = (LayoutParams) slidingPaneLayout.WakelockPlusApiCompanionExternalSyntheticLambda1.getLayoutParams();
                int width = slidingPaneLayout.WakelockPlusApiCompanionExternalSyntheticLambda1.getWidth();
                if (z) {
                    i = (slidingPaneLayout.getWidth() - i) - width;
                }
                float paddingRight = (i - ((z ? slidingPaneLayout.getPaddingRight() : slidingPaneLayout.getPaddingLeft()) + (z ? layoutParams.rightMargin : layoutParams.leftMargin))) / slidingPaneLayout.WakelockPlusApiCodec;
                slidingPaneLayout.WakelockPlusApiCompanion = paddingRight;
                if (slidingPaneLayout.Messages_gKt != 0) {
                    slidingPaneLayout.IsEnabledMessageCompanion(paddingRight);
                }
                View view2 = slidingPaneLayout.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Iterator<PanelSlideListener> it = slidingPaneLayout.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    it.next().ColorUtilsCompanion(view2, slidingPaneLayout.WakelockPlusApiCompanion);
                }
            }
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            int width;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (ViewCompat.WakelockPlusApiCompanioncodec2(SlidingPaneLayout.this) == 1) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.WakelockPlusApiCompanion > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.WakelockPlusApiCodec;
                }
                width = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1.getWidth();
            } else {
                width = layoutParams.leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f > 0.0f || (f == 0.0f && SlidingPaneLayout.this.WakelockPlusApiCompanion > 0.5f)) {
                    width += SlidingPaneLayout.this.WakelockPlusApiCodec;
                }
            }
            SlidingPaneLayout.this.IsEnabledMessageCompanion.ColorUtils(width, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return SlidingPaneLayout.this.WakelockPlusApiCodec;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1.getLayoutParams();
            if (ViewCompat.WakelockPlusApiCompanioncodec2(SlidingPaneLayout.this) == 1) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin) + SlidingPaneLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.WakelockPlusApiCodec);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + layoutParams.leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.WakelockPlusApiCodec + paddingLeft);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeTouched(int i, int i2) {
            if (IsEnabledMessage()) {
                SlidingPaneLayout.this.IsEnabledMessageCompanion.IsEnabledMessage(SlidingPaneLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1, i2);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeDragStarted(int i, int i2) {
            if (IsEnabledMessage()) {
                SlidingPaneLayout.this.IsEnabledMessageCompanion.IsEnabledMessage(SlidingPaneLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1, i2);
            }
        }

        private boolean IsEnabledMessage() {
            if (SlidingPaneLayout.this.ColorUtilsCompanion || SlidingPaneLayout.this.IsEnabledMessage == 3) {
                return false;
            }
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if ((!slidingPaneLayout.ColorUtils || slidingPaneLayout.WakelockPlusApiCompanion == 0.0f) && SlidingPaneLayout.this.IsEnabledMessage == 1) {
                return false;
            }
            SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
            return (slidingPaneLayout2.ColorUtils && slidingPaneLayout2.WakelockPlusApiCompanion != 0.0f && SlidingPaneLayout.this.IsEnabledMessage == 2) ? false : true;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int[] IsEnabledMessageCompanion = {R.attr.layout_weight};
        Paint ColorUtils;
        boolean ColorUtilsCompanion;
        public float FlutterError;
        boolean IsEnabledMessage;

        public LayoutParams() {
            super(-1, -1);
            this.FlutterError = 0.0f;
        }

        public LayoutParams(int i) {
            super(i, -1);
            this.FlutterError = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.FlutterError = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.FlutterError = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.FlutterError = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, IsEnabledMessageCompanion);
            this.FlutterError = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.slidingpanelayout.widget.SlidingPaneLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean isOpen;
        int mLockMode;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.isOpen = parcel.readInt() != 0;
            this.mLockMode = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.isOpen ? 1 : 0);
            parcel.writeInt(this.mLockMode);
        }
    }

    class AccessibilityDelegate extends AccessibilityDelegateCompat {
        private final Rect ColorUtils = new Rect();

        AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatColorUtils = AccessibilityNodeInfoCompat.ColorUtils(accessibilityNodeInfoCompat);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompatColorUtils);
            Rect rect = this.ColorUtils;
            accessibilityNodeInfoCompatColorUtils.FlutterError(rect);
            accessibilityNodeInfoCompat.IsEnabledMessage(rect);
            accessibilityNodeInfoCompat.ICustomTabsCallback(accessibilityNodeInfoCompatColorUtils.IEngagementSignalsCallbackStub());
            accessibilityNodeInfoCompat.ToggleMessageCompanion(accessibilityNodeInfoCompatColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0());
            accessibilityNodeInfoCompat.IsEnabledMessage(accessibilityNodeInfoCompatColorUtils.FlutterError());
            accessibilityNodeInfoCompat.ColorUtilsCompanion(accessibilityNodeInfoCompatColorUtils.ToggleMessage());
            accessibilityNodeInfoCompat.ToggleMessage(accessibilityNodeInfoCompatColorUtils.ICustomTabsCallbackStub());
            accessibilityNodeInfoCompat.IsEnabledMessageCompanion(accessibilityNodeInfoCompatColorUtils.ICustomTabsService());
            accessibilityNodeInfoCompat.ToggleMessageCompanion(accessibilityNodeInfoCompatColorUtils.ICustomTabsCallback_Parcel());
            accessibilityNodeInfoCompat.WakelockPlusApiCompanionExternalSyntheticLambda0(accessibilityNodeInfoCompatColorUtils.ICustomTabsServiceStub());
            accessibilityNodeInfoCompat.IsEnabledMessage(accessibilityNodeInfoCompatColorUtils.ICustomTabsCallback());
            accessibilityNodeInfoCompat.ICustomTabsCallbackDefault(accessibilityNodeInfoCompatColorUtils.IPostMessageServiceDefault());
            accessibilityNodeInfoCompat.WakelockPlusApiCodec(accessibilityNodeInfoCompatColorUtils.IEngagementSignalsCallback());
            accessibilityNodeInfoCompat.ColorUtils(accessibilityNodeInfoCompatColorUtils.ColorUtils());
            accessibilityNodeInfoCompat.FlutterError(accessibilityNodeInfoCompatColorUtils.ArtificialStackFrames());
            accessibilityNodeInfoCompatColorUtils.IPostMessageServiceStubProxy();
            accessibilityNodeInfoCompat.IsEnabledMessage("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            accessibilityNodeInfoCompat.ColorUtils(view);
            Object objCoroutineDebuggingKt = ViewCompat.CoroutineDebuggingKt(view);
            if (objCoroutineDebuggingKt instanceof View) {
                accessibilityNodeInfoCompat.FlutterError((View) objCoroutineDebuggingKt);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!SlidingPaneLayout.this.ColorUtils(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.WakelockPlusApi(childAt, 1);
                    accessibilityNodeInfoCompat.IsEnabledMessageCompanion(childAt);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (SlidingPaneLayout.this.ColorUtils(view)) {
                return false;
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    static class TouchBlocker extends FrameLayout {
        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }

        TouchBlocker(View view) {
            super(view.getContext());
            addView(view);
        }
    }

    class DisableLayerRunnable implements Runnable {
        final /* synthetic */ SlidingPaneLayout ColorUtils;
        final View IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            if (this.IsEnabledMessageCompanion.getParent() == this.ColorUtils) {
                this.IsEnabledMessageCompanion.setLayerType(0, null);
                SlidingPaneLayout.FlutterError(this.IsEnabledMessageCompanion);
            }
            this.ColorUtils.ToggleMessageCompanion.remove(this);
        }
    }

    final void IsEnabledMessageCompanion(float f) {
        boolean z = ViewCompat.WakelockPlusApiCompanioncodec2(this) == 1;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                float f2 = this.ICustomTabsService;
                float f3 = this.Messages_gKt;
                this.ICustomTabsService = f;
                int i2 = ((int) ((1.0f - f2) * f3)) - ((int) ((1.0f - f) * f3));
                if (z) {
                    i2 = -i2;
                }
                childAt.offsetLeftAndRight(i2);
            }
        }
    }

    @Override // androidx.customview.widget.Openable
    public final void FlutterError() {
        ColorUtils();
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        WindowInsetsCompat windowInsetsCompatICustomTabsCallbackStubProxy;
        WindowInsetsCompat windowInsetsCompatICustomTabsCallbackStubProxy2;
        Insets insetsWakelockPlusApiCompanion = null;
        if ((ViewCompat.WakelockPlusApiCompanioncodec2(this) == 1) ^ (!this.ColorUtils || this.WakelockPlusApiCompanion == 0.0f)) {
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
            if (WakelockPlusApiCompanioncodec2 && (windowInsetsCompatICustomTabsCallbackStubProxy2 = ViewCompat.ICustomTabsCallbackStubProxy(this)) != null) {
                insetsWakelockPlusApiCompanion = windowInsetsCompatICustomTabsCallbackStubProxy2.WakelockPlusApiCompanion();
            }
            if (insetsWakelockPlusApiCompanion != null) {
                ViewDragHelper viewDragHelper = this.IsEnabledMessageCompanion;
                viewDragHelper.ColorUtilsCompanion = Math.max(viewDragHelper.IsEnabledMessageCompanion, insetsWakelockPlusApiCompanion.IsEnabledMessageCompanion);
            }
        } else {
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2;
            if (WakelockPlusApiCompanioncodec2 && (windowInsetsCompatICustomTabsCallbackStubProxy = ViewCompat.ICustomTabsCallbackStubProxy(this)) != null) {
                insetsWakelockPlusApiCompanion = windowInsetsCompatICustomTabsCallbackStubProxy.WakelockPlusApiCompanion();
            }
            if (insetsWakelockPlusApiCompanion != null) {
                ViewDragHelper viewDragHelper2 = this.IsEnabledMessageCompanion;
                viewDragHelper2.ColorUtilsCompanion = Math.max(viewDragHelper2.IsEnabledMessageCompanion, insetsWakelockPlusApiCompanion.FlutterError);
            }
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.ColorUtils && !layoutParams.IsEnabledMessage && this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            canvas.getClipBounds(this.ICustomTabsCallbackStubProxy);
            if (ViewCompat.WakelockPlusApiCompanioncodec2(this) == 1) {
                Rect rect = this.ICustomTabsCallbackStubProxy;
                rect.left = Math.max(rect.left, this.WakelockPlusApiCompanionExternalSyntheticLambda1.getRight());
            } else {
                Rect rect2 = this.ICustomTabsCallbackStubProxy;
                rect2.right = Math.min(rect2.right, this.WakelockPlusApiCompanionExternalSyntheticLambda1.getLeft());
            }
            canvas.clipRect(this.ICustomTabsCallbackStubProxy);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2 = ViewCompat.WakelockPlusApiCompanioncodec2(this) == 1;
        int i9 = i3 - i;
        int paddingRight = z2 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z2 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            this.WakelockPlusApiCompanion = (this.ColorUtils && this.ToggleMessage) ? 0.0f : 1.0f;
        }
        int i10 = paddingRight;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.IsEnabledMessage) {
                    int i12 = i9 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i12) - i10) - (layoutParams.leftMargin + layoutParams.rightMargin);
                    this.WakelockPlusApiCodec = iMin;
                    int i13 = z2 ? layoutParams.rightMargin : layoutParams.leftMargin;
                    layoutParams.ColorUtilsCompanion = ((i10 + i13) + iMin) + (measuredWidth / 2) > i12;
                    int i14 = (int) (iMin * this.WakelockPlusApiCompanion);
                    this.WakelockPlusApiCompanion = i14 / this.WakelockPlusApiCodec;
                    i10 += i13 + i14;
                    i5 = 0;
                } else if (!this.ColorUtils || (i6 = this.Messages_gKt) == 0) {
                    i10 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.WakelockPlusApiCompanion) * i6);
                    i10 = paddingRight;
                }
                if (z2) {
                    i8 = (i9 - i10) + i5;
                    i7 = i8 - measuredWidth;
                } else {
                    i7 = i10 - i5;
                    i8 = i7 + measuredWidth;
                }
                childAt.layout(i7, paddingTop, i8, childAt.getMeasuredHeight() + paddingTop);
                FoldingFeature foldingFeature = this.FlutterError;
                paddingRight += childAt.getWidth() + Math.abs((foldingFeature != null && foldingFeature.getOrientation() == FoldingFeature.Orientation.VERTICAL && this.FlutterError.isSeparating()) ? this.FlutterError.getBounds().width() : 0);
            }
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            if (this.ColorUtils && this.Messages_gKt != 0) {
                IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
            }
            IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
    }

    @Override // androidx.customview.widget.Openable
    public final void IsEnabledMessageCompanion() {
        IsEnabledMessage();
    }

    private boolean IsEnabledMessage(float f) {
        int paddingLeft;
        if (!this.ColorUtils) {
            return false;
        }
        boolean z = ViewCompat.WakelockPlusApiCompanioncodec2(this) == 1;
        LayoutParams layoutParams = (LayoutParams) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getLayoutParams();
        if (z) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + layoutParams.rightMargin) + (f * this.WakelockPlusApiCodec)) + this.WakelockPlusApiCompanionExternalSyntheticLambda1.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + layoutParams.leftMargin + (f * this.WakelockPlusApiCodec));
        }
        ViewDragHelper viewDragHelper = this.IsEnabledMessageCompanion;
        View view = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (!viewDragHelper.ColorUtilsCompanion(view, paddingLeft, view.getTop())) {
            return false;
        }
        ColorUtilsCompanion();
        ViewCompat.IPostMessageServiceStubProxy(this);
        return true;
    }

    final void IsEnabledMessageCompanion(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        int i;
        boolean z;
        int i2;
        View view2 = view;
        boolean z2 = ViewCompat.WakelockPlusApiCompanioncodec2(this) == 1;
        int width = z2 ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = z2 ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight();
        int paddingBottom = getPaddingBottom();
        if (view2 == null || !view.isOpaque()) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        }
        int childCount = getChildCount();
        int i3 = 0;
        while (i3 < childCount && (childAt = getChildAt(i3)) != view2) {
            if (childAt.getVisibility() != 8) {
                int iMax = Math.max(z2 ? paddingLeft : width, childAt.getLeft());
                int iMax2 = Math.max(paddingTop, childAt.getTop());
                i = width;
                z = z2;
                if (!z2) {
                    width = paddingLeft;
                }
                i2 = paddingLeft;
                childAt.setVisibility((iMax < left || iMax2 < top || Math.min(width, childAt.getRight()) > right || Math.min(height - paddingBottom, childAt.getBottom()) > bottom) ? 0 : 4);
            } else {
                i = width;
                z = z2;
                i2 = paddingLeft;
            }
            i3++;
            view2 = view;
            width = i;
            z2 = z;
            paddingLeft = i2;
        }
    }

    @Deprecated
    public void setSliderFadeColor(int i) {
        this.ICustomTabsCallbackStub = i;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.ICustomTabsServiceDefault = drawable;
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.ICustomTabsCallback_Parcel = drawable;
    }

    public final void setLockMode(int i) {
        this.IsEnabledMessage = i;
    }

    @Deprecated
    public void setCoveredFadeColor(int i) {
        this.ArtificialStackFrames = i;
    }

    static {
        WakelockPlusApiCompanioncodec2 = Build.VERSION.SDK_INT >= 29;
    }
}
