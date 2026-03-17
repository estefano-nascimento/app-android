package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.DifferentialMotionFlingController;
import androidx.core.view.DifferentialMotionFlingTarget;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {
    private boolean ArtificialStackFrames;
    public EdgeEffect ColorUtilsCompanion;
    private long CoroutineDebuggingKt;
    final DifferentialMotionFlingTargetImpl FlutterError;
    private int ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private OnScrollChangeListener ICustomTabsCallbackStub;
    private final float ICustomTabsCallbackStubProxy;
    private SavedState ICustomTabsCallback_Parcel;
    private final int[] ICustomTabsService;
    private final NestedScrollingParentHelper ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private final Rect ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private final int[] IEngagementSignalsCallback;
    private OverScroller IEngagementSignalsCallbackDefault;
    private VelocityTracker IEngagementSignalsCallbackStub;
    private float IEngagementSignalsCallback_Parcel;
    public EdgeEffect IsEnabledMessage;
    DifferentialMotionFlingController IsEnabledMessageCompanion;
    private View Messages_gKt;
    private int ToggleMessageCompanion;
    private final NestedScrollingChildHelper WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;
    private int _CREATION;
    private static final float WakelockPlusApiCompanion = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final AccessibilityDelegate ColorUtils = new AccessibilityDelegate();
    private static final int[] ToggleMessage = {R.attr.fillViewport};

    public interface OnScrollChangeListener {
        void FlutterError(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.core.R.attr.IsEnabledMessageCompanion);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ICustomTabsServiceStubProxy = new Rect();
        this.ArtificialStackFrames = true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.Messages_gKt = null;
        this.WakelockPlusApiCodec = false;
        this.ICustomTabsService_Parcel = true;
        this.ToggleMessageCompanion = -1;
        this.IEngagementSignalsCallback = new int[2];
        this.ICustomTabsService = new int[2];
        DifferentialMotionFlingTargetImpl differentialMotionFlingTargetImpl = new DifferentialMotionFlingTargetImpl();
        this.FlutterError = differentialMotionFlingTargetImpl;
        this.IsEnabledMessageCompanion = new DifferentialMotionFlingController(getContext(), differentialMotionFlingTargetImpl);
        this.ColorUtilsCompanion = EdgeEffectCompat.FlutterError(context, attributeSet);
        this.IsEnabledMessage = EdgeEffectCompat.FlutterError(context, attributeSet);
        this.ICustomTabsCallbackStubProxy = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.IEngagementSignalsCallbackDefault = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.ICustomTabsServiceStub = viewConfiguration.getScaledTouchSlop();
        this.ICustomTabsCallbackDefault = viewConfiguration.getScaledMinimumFlingVelocity();
        this._BOUNDARY = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ToggleMessage, i, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.ICustomTabsServiceDefault = new NestedScrollingParentHelper();
        this.WakelockPlusApi = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.ColorUtils(this, ColorUtils);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        NestedScrollingChildHelper nestedScrollingChildHelper = this.WakelockPlusApi;
        if (nestedScrollingChildHelper.ColorUtilsCompanion) {
            ViewCompat.ITrustedWebActivityCallback(nestedScrollingChildHelper.IsEnabledMessageCompanion);
        }
        nestedScrollingChildHelper.ColorUtilsCompanion = z;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.WakelockPlusApi.IsEnabledMessage(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.WakelockPlusApi.FlutterError(0);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.WakelockPlusApi.ColorUtilsCompanion(0);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.WakelockPlusApi.IsEnabledMessage(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.WakelockPlusApi.ColorUtils(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.WakelockPlusApi.IsEnabledMessage(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ColorUtilsCompanion(i4, i5, iArr);
    }

    private void ColorUtilsCompanion(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.WakelockPlusApi.IsEnabledMessageCompanion(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        ColorUtilsCompanion(i4, i5, (int[]) null);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        this.WakelockPlusApi.IsEnabledMessage(i, i2, iArr, null, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ColorUtilsCompanion(i4, 0, (int[]) null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        IsEnabledMessage((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i, layoutParams);
    }

    private boolean FlutterError() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public void setFillViewport(boolean z) {
        if (z != this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        OnScrollChangeListener onScrollChangeListener = this.ICustomTabsCallbackStub;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.FlutterError(this, i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = layoutParams.leftMargin;
                childAt.measure(getChildMeasureSpec(i, paddingLeft + paddingRight + i3 + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || ColorUtilsCompanion(keyEvent);
    }

    public final boolean ColorUtilsCompanion(KeyEvent keyEvent) {
        this.ICustomTabsServiceStubProxy.setEmpty();
        boolean zFlutterError = FlutterError();
        int i = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
        if (!zFlutterError) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            if (keyEvent.isAltPressed()) {
                return IsEnabledMessageCompanion(33);
            }
            return ColorUtilsCompanion(33);
        }
        if (keyCode == 20) {
            if (keyEvent.isAltPressed()) {
                return IsEnabledMessageCompanion(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
            }
            return ColorUtilsCompanion(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        if (keyCode == 62) {
            if (keyEvent.isShiftPressed()) {
                i = 33;
            }
            FlutterError(i);
            return false;
        }
        if (keyCode == 92) {
            return IsEnabledMessageCompanion(33);
        }
        if (keyCode == 93) {
            return IsEnabledMessageCompanion(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        if (keyCode == 122) {
            FlutterError(33);
            return false;
        }
        if (keyCode != 123) {
            return false;
        }
        FlutterError(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.IEngagementSignalsCallbackStub) != null) {
            velocityTracker.recycle();
            this.IEngagementSignalsCallbackStub = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0118  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void ColorUtilsCompanion() {
        this.ToggleMessageCompanion = -1;
        this.WakelockPlusApiCodec = false;
        VelocityTracker velocityTracker = this.IEngagementSignalsCallbackStub;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.IEngagementSignalsCallbackStub = null;
        }
        this.WakelockPlusApi.FlutterError(0);
        this.ColorUtilsCompanion.onRelease();
        this.IsEnabledMessage.onRelease();
    }

    private int ColorUtilsCompanion(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        VelocityTracker velocityTracker;
        if (i3 == 1) {
            this.WakelockPlusApi.IsEnabledMessage(2, i3);
        }
        if (this.WakelockPlusApi.IsEnabledMessage(0, i, this.ICustomTabsService, this.IEngagementSignalsCallback, i3)) {
            i4 = i - this.ICustomTabsService[1];
            i5 = this.IEngagementSignalsCallback[1];
        } else {
            i4 = i;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int iIsEnabledMessage = IsEnabledMessage();
        int overScrollMode = getOverScrollMode();
        boolean z2 = (overScrollMode == 0 || (overScrollMode == 1 && IsEnabledMessage() > 0)) && !z;
        boolean z3 = FlutterError(i4, 0, scrollY, iIsEnabledMessage) && !this.WakelockPlusApi.ColorUtilsCompanion(i3);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.ICustomTabsService;
        iArr[1] = 0;
        this.WakelockPlusApi.IsEnabledMessageCompanion(0, scrollY2, 0, i4 - scrollY2, this.IEngagementSignalsCallback, i3, iArr);
        int i6 = this.IEngagementSignalsCallback[1];
        int i7 = i4 - this.ICustomTabsService[1];
        int i8 = scrollY + i7;
        if (i8 < 0) {
            if (z2) {
                EdgeEffectCompat.FlutterError(this.ColorUtilsCompanion, (-i7) / getHeight(), i2 / getWidth());
                if (!this.IsEnabledMessage.isFinished()) {
                    this.IsEnabledMessage.onRelease();
                }
            }
        } else if (i8 > iIsEnabledMessage && z2) {
            EdgeEffectCompat.FlutterError(this.IsEnabledMessage, i7 / getHeight(), 1.0f - (i2 / getWidth()));
            if (!this.ColorUtilsCompanion.isFinished()) {
                this.ColorUtilsCompanion.onRelease();
            }
        }
        if (!this.ColorUtilsCompanion.isFinished() || !this.IsEnabledMessage.isFinished()) {
            postInvalidateOnAnimation();
        } else if (z3 && i3 == 0 && (velocityTracker = this.IEngagementSignalsCallbackStub) != null) {
            velocityTracker.clear();
        }
        if (i3 == 1) {
            this.WakelockPlusApi.FlutterError(i3);
            this.ColorUtilsCompanion.onRelease();
            this.IsEnabledMessage.onRelease();
        }
        return i5 + i6;
    }

    private boolean ColorUtils(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float fIsEnabledMessage = EdgeEffectCompat.IsEnabledMessage(edgeEffect);
        float height = getHeight();
        double dLog = Math.log((Math.abs(-i) * 0.35f) / (this.ICustomTabsCallbackStubProxy * 0.015f));
        double d = WakelockPlusApiCompanion;
        return ((float) (((double) (this.ICustomTabsCallbackStubProxy * 0.015f)) * Math.exp((d / (d - 1.0d)) * dLog))) < fIsEnabledMessage * height;
    }

    private boolean IsEnabledMessage(MotionEvent motionEvent) {
        boolean z;
        if (EdgeEffectCompat.IsEnabledMessage(this.ColorUtilsCompanion) != 0.0f) {
            EdgeEffectCompat.FlutterError(this.ColorUtilsCompanion, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        if (EdgeEffectCompat.IsEnabledMessage(this.IsEnabledMessage) == 0.0f) {
            return z;
        }
        EdgeEffectCompat.FlutterError(this.IsEnabledMessage, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void IsEnabledMessageCompanion(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.ToggleMessageCompanion) {
            int i = actionIndex == 0 ? 1 : 0;
            this.WakelockPlusApiCompanioncodec2 = (int) motionEvent.getY(i);
            this.ToggleMessageCompanion = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.IEngagementSignalsCallbackStub;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        int width;
        float axisValue;
        boolean z;
        if (motionEvent.getAction() == 8 && !this.WakelockPlusApiCodec) {
            if (MotionEventCompat.IsEnabledMessage(motionEvent, 2)) {
                i = 9;
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if (MotionEventCompat.IsEnabledMessage(motionEvent, ErrorCode.YT_SDK_VERIFY_ERROR)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i = 26;
                axisValue = axisValue2;
            } else {
                i = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                ColorUtilsCompanion(-((int) (axisValue * IsEnabledMessageCompanion())), width, 1, MotionEventCompat.IsEnabledMessage(motionEvent, 8194));
                DifferentialMotionFlingController differentialMotionFlingController = this.IsEnabledMessageCompanion;
                int source = motionEvent.getSource();
                int deviceId = motionEvent.getDeviceId();
                if (differentialMotionFlingController.WakelockPlusApi == source && differentialMotionFlingController.IsEnabledMessage == deviceId && differentialMotionFlingController.ColorUtilsCompanion == i) {
                    z = false;
                } else {
                    differentialMotionFlingController.Messages_gKt.ColorUtils(differentialMotionFlingController.ColorUtils, differentialMotionFlingController.FlutterError, motionEvent, i);
                    differentialMotionFlingController.WakelockPlusApi = source;
                    differentialMotionFlingController.IsEnabledMessage = deviceId;
                    differentialMotionFlingController.ColorUtilsCompanion = i;
                    z = true;
                }
                if (differentialMotionFlingController.FlutterError[0] == Integer.MAX_VALUE) {
                    VelocityTracker velocityTracker = differentialMotionFlingController.ToggleMessage;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        differentialMotionFlingController.ToggleMessage = null;
                    }
                } else {
                    if (differentialMotionFlingController.ToggleMessage == null) {
                        differentialMotionFlingController.ToggleMessage = VelocityTracker.obtain();
                    }
                    float fColorUtilsCompanion = differentialMotionFlingController.WakelockPlusApiCompanion.ColorUtilsCompanion(differentialMotionFlingController.ToggleMessage, motionEvent, i) * differentialMotionFlingController.ToggleMessageCompanion.ColorUtils();
                    float fSignum = Math.signum(fColorUtilsCompanion);
                    if (z || (fSignum != Math.signum(differentialMotionFlingController.IsEnabledMessageCompanion) && fSignum != 0.0f)) {
                        differentialMotionFlingController.ToggleMessageCompanion.FlutterError();
                    }
                    float fAbs = Math.abs(fColorUtilsCompanion);
                    int[] iArr = differentialMotionFlingController.FlutterError;
                    if (fAbs >= iArr[0]) {
                        float fMax = Math.max(-r0, Math.min(fColorUtilsCompanion, iArr[1]));
                        differentialMotionFlingController.IsEnabledMessageCompanion = differentialMotionFlingController.ToggleMessageCompanion.FlutterError(fMax) ? fMax : 0.0f;
                    }
                }
                return true;
            }
        }
        return false;
    }

    final float IsEnabledMessageCompanion() {
        if (this.IEngagementSignalsCallback_Parcel == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.IEngagementSignalsCallback_Parcel = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.IEngagementSignalsCallback_Parcel;
    }

    @Override // android.view.View
    protected void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    private boolean FlutterError(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i5 = i3 + i;
        if (i2 <= 0 && i2 >= 0) {
            z = false;
        } else {
            z = true;
            i2 = 0;
        }
        if (i5 > i4) {
            z2 = true;
        } else if (i5 < 0) {
            z2 = true;
            i4 = 0;
        } else {
            i4 = i5;
            z2 = false;
        }
        if (z2 && !this.WakelockPlusApi.ColorUtilsCompanion(1)) {
            this.IEngagementSignalsCallbackDefault.springBack(i2, i4, 0, 0, 0, IsEnabledMessage());
        }
        onOverScrolled(i2, i4, z, z2);
        return z || z2;
    }

    final int IsEnabledMessage() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int height = childAt.getHeight();
        int i = layoutParams.topMargin;
        return Math.max(0, ((height + i) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    private boolean FlutterError(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.ICustomTabsServiceStubProxy.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                if (this.ICustomTabsServiceStubProxy.top + height > bottom) {
                    this.ICustomTabsServiceStubProxy.top = bottom - height;
                }
            }
        } else {
            this.ICustomTabsServiceStubProxy.top = getScrollY() - height;
            if (this.ICustomTabsServiceStubProxy.top < 0) {
                this.ICustomTabsServiceStubProxy.top = 0;
            }
        }
        Rect rect = this.ICustomTabsServiceStubProxy;
        rect.bottom = rect.top + height;
        return ColorUtilsCompanion(i, this.ICustomTabsServiceStubProxy.top, this.ICustomTabsServiceStubProxy.bottom);
    }

    public final boolean IsEnabledMessageCompanion(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        this.ICustomTabsServiceStubProxy.top = 0;
        this.ICustomTabsServiceStubProxy.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.ICustomTabsServiceStubProxy.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect = this.ICustomTabsServiceStubProxy;
            rect.top = rect.bottom - height;
        }
        return ColorUtilsCompanion(i, this.ICustomTabsServiceStubProxy.top, this.ICustomTabsServiceStubProxy.bottom);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean ColorUtilsCompanion(int r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            int r4 = r17.getHeight()
            int r5 = r17.getScrollY()
            int r4 = r4 + r5
            r6 = 33
            if (r1 != r6) goto L17
            r6 = 1
            goto L18
        L17:
            r6 = 0
        L18:
            r9 = 2
            java.util.ArrayList r9 = r0.getFocusables(r9)
            int r10 = r9.size()
            r11 = 0
            r12 = 0
            r13 = 0
        L24:
            if (r12 >= r10) goto L6c
            java.lang.Object r14 = r9.get(r12)
            android.view.View r14 = (android.view.View) r14
            int r15 = r14.getTop()
            int r7 = r14.getBottom()
            if (r2 >= r7) goto L69
            if (r15 >= r3) goto L69
            if (r2 >= r15) goto L3f
            if (r7 >= r3) goto L3f
            r16 = 1
            goto L41
        L3f:
            r16 = 0
        L41:
            if (r11 != 0) goto L47
            r11 = r14
            r13 = r16
            goto L69
        L47:
            if (r6 == 0) goto L4f
            int r8 = r11.getTop()
            if (r15 < r8) goto L57
        L4f:
            if (r6 != 0) goto L59
            int r8 = r11.getBottom()
            if (r7 <= r8) goto L59
        L57:
            r7 = 1
            goto L5a
        L59:
            r7 = 0
        L5a:
            if (r13 == 0) goto L61
            if (r16 == 0) goto L69
            if (r7 == 0) goto L69
            goto L68
        L61:
            if (r16 == 0) goto L66
            r11 = r14
            r13 = 1
            goto L69
        L66:
            if (r7 == 0) goto L69
        L68:
            r11 = r14
        L69:
            int r12 = r12 + 1
            goto L24
        L6c:
            if (r11 != 0) goto L6f
            r11 = r0
        L6f:
            if (r2 < r5) goto L75
            if (r3 > r4) goto L75
            r7 = 0
            goto L81
        L75:
            if (r6 == 0) goto L79
            int r2 = r2 - r5
            goto L7b
        L79:
            int r2 = r3 - r4
        L7b:
            r3 = 0
            r4 = 1
            r0.ColorUtilsCompanion(r2, r3, r4, r4)
            r7 = r4
        L81:
            android.view.View r2 = r17.findFocus()
            if (r11 == r2) goto L8a
            r11.requestFocus(r1)
        L8a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.ColorUtilsCompanion(int, int, int):boolean");
    }

    private boolean ColorUtilsCompanion(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int height = (int) (getHeight() * 0.5f);
        if (viewFindNextFocus != null && ColorUtils(viewFindNextFocus, height, getHeight())) {
            viewFindNextFocus.getDrawingRect(this.ICustomTabsServiceStubProxy);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.ICustomTabsServiceStubProxy);
            ColorUtilsCompanion(ColorUtils(this.ICustomTabsServiceStubProxy), 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        } else {
            if (i == 33 && getScrollY() < height) {
                height = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                height = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), height);
            }
            if (height == 0) {
                return false;
            }
            if (i != 130) {
                height = -height;
            }
            ColorUtilsCompanion(height, 0, 1, true);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!ColorUtils(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    private boolean ColorUtils(View view, int i, int i2) {
        view.getDrawingRect(this.ICustomTabsServiceStubProxy);
        offsetDescendantRectToMyCoords(view, this.ICustomTabsServiceStubProxy);
        return this.ICustomTabsServiceStubProxy.bottom + i >= getScrollY() && this.ICustomTabsServiceStubProxy.top - i <= getScrollY() + i2;
    }

    public void ColorUtils(int i, int i2, int i3, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.CoroutineDebuggingKt > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight();
            int i4 = layoutParams.topMargin;
            int i5 = layoutParams.bottomMargin;
            int height2 = getHeight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int scrollY = getScrollY();
            this.IEngagementSignalsCallbackDefault.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, ((height + i4) + i5) - ((height2 - paddingTop) - paddingBottom)))) - scrollY, 250);
            ColorUtilsCompanion(z);
        } else {
            if (!this.IEngagementSignalsCallbackDefault.isFinished()) {
                this.IEngagementSignalsCallbackDefault.abortAnimation();
                this.WakelockPlusApi.FlutterError(1);
            }
            scrollBy(i, i2);
        }
        this.CoroutineDebuggingKt = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = marginLayoutParams.leftMargin;
        view.measure(getChildMeasureSpec(i, paddingLeft + paddingRight + i5 + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0101  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void computeScroll() {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    private void ColorUtilsCompanion(boolean z) {
        if (z) {
            this.WakelockPlusApi.IsEnabledMessage(2, 1);
        } else {
            this.WakelockPlusApi.FlutterError(1);
        }
        this._CREATION = getScrollY();
        postInvalidateOnAnimation();
    }

    private void FlutterError(View view) {
        view.getDrawingRect(this.ICustomTabsServiceStubProxy);
        offsetDescendantRectToMyCoords(view, this.ICustomTabsServiceStubProxy);
        int iColorUtils = ColorUtils(this.ICustomTabsServiceStubProxy);
        if (iColorUtils != 0) {
            scrollBy(0, iColorUtils);
        }
    }

    private int ColorUtils(Rect rect) {
        int i;
        int i2;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i4 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        if (rect.bottom > i4 && rect.top > scrollY) {
            if (rect.height() > height) {
                i2 = rect.top - scrollY;
            } else {
                i2 = rect.bottom - i4;
            }
            return Math.min(i2, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        }
        if (rect.top >= scrollY || rect.bottom >= i4) {
            return 0;
        }
        if (rect.height() > height) {
            i = 0 - (i4 - rect.bottom);
        } else {
            i = 0 - (scrollY - rect.top);
        }
        return Math.max(i, -getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.ArtificialStackFrames) {
            this.Messages_gKt = view2;
        } else {
            FlutterError(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        View viewFindNextFocusFromRect;
        if (i == 2) {
            i = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
        } else if (i == 1) {
            i = 33;
        }
        if (rect == null) {
            viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocus(this, null, i);
        } else {
            viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        }
        if (viewFindNextFocusFromRect == null || (true ^ ColorUtils(viewFindNextFocusFromRect, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocusFromRect.requestFocus(i, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iColorUtils = ColorUtils(rect);
        boolean z2 = iColorUtils != 0;
        if (z2) {
            if (!z) {
                ColorUtils(0, iColorUtils, 250, false);
            } else {
                scrollBy(0, iColorUtils);
            }
        }
        return z2;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.ArtificialStackFrames = true;
        super.requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.ArtificialStackFrames = false;
        View view = this.Messages_gKt;
        if (view != null && FlutterError(view, this)) {
            FlutterError(this.Messages_gKt);
        }
        this.Messages_gKt = null;
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            if (this.ICustomTabsCallback_Parcel != null) {
                scrollTo(getScrollX(), this.ICustomTabsCallback_Parcel.scrollPosition);
                this.ICustomTabsCallback_Parcel = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int scrollY = getScrollY();
            int i6 = ((i4 - i2) - paddingTop) - paddingBottom;
            if (i6 < measuredHeight && scrollY >= 0) {
                i5 = i6 + scrollY > measuredHeight ? measuredHeight - i6 : scrollY;
            }
            if (i5 != scrollY) {
                scrollTo(getScrollX(), i5);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !ColorUtils(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.ICustomTabsServiceStubProxy);
        offsetDescendantRectToMyCoords(viewFindFocus, this.ICustomTabsServiceStubProxy);
        int iColorUtils = ColorUtils(this.ICustomTabsServiceStubProxy);
        if (iColorUtils != 0) {
            if (!this.ICustomTabsService_Parcel) {
                scrollBy(0, iColorUtils);
            } else {
                ColorUtils(0, iColorUtils, 250, false);
            }
        }
    }

    private static boolean FlutterError(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && FlutterError((View) parent, view2);
    }

    public final void IsEnabledMessage(int i) {
        if (getChildCount() > 0) {
            this.IEngagementSignalsCallbackDefault.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            ColorUtilsCompanion(true);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = getWidth();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = childAt.getWidth();
            int i3 = layoutParams.leftMargin;
            int i4 = layoutParams.rightMargin;
            int height = getHeight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int height2 = childAt.getHeight();
            int i5 = layoutParams.topMargin;
            int i6 = layoutParams.bottomMargin;
            int i7 = (width - paddingLeft) - paddingRight;
            int i8 = width2 + i3 + i4;
            if (i7 >= i8 || i < 0) {
                i = 0;
            } else if (i7 + i > i8) {
                i = i8 - i7;
            }
            int i9 = (height - paddingTop) - paddingBottom;
            int i10 = height2 + i5 + i6;
            if (i9 >= i10 || i2 < 0) {
                i2 = 0;
            } else if (i9 + i2 > i10) {
                i2 = i10 - i9;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.ColorUtilsCompanion.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (Api21Impl.IsEnabledMessage(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (Api21Impl.IsEnabledMessage(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.ColorUtilsCompanion.setSize(width, height);
            if (this.ColorUtilsCompanion.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.IsEnabledMessage.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(IsEnabledMessage(), scrollY) + height2;
        if (Api21Impl.IsEnabledMessage(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (Api21Impl.IsEnabledMessage(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.IsEnabledMessage.setSize(width2, height2);
        if (this.IsEnabledMessage.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.ICustomTabsCallback_Parcel = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.scrollPosition = getScrollY();
        return savedState;
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.core.widget.NestedScrollView.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        public int scrollPosition;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.scrollPosition = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.scrollPosition);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            sb.append(this.scrollPosition);
            sb.append("}");
            return sb.toString();
        }
    }

    static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i != 4096) {
                if (i == 8192 || i == 16908344) {
                    int paddingBottom = nestedScrollView.getPaddingBottom();
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - paddingBottom) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.ColorUtils(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), 250, true);
                    return true;
                }
                if (i != 16908346) {
                    return false;
                }
            }
            int paddingBottom2 = nestedScrollView.getPaddingBottom();
            int paddingTop = nestedScrollView.getPaddingTop();
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - paddingBottom2) - paddingTop), nestedScrollView.IsEnabledMessage());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.ColorUtils(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), 250, true);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int iIsEnabledMessage;
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityNodeInfoCompat.IsEnabledMessage(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (iIsEnabledMessage = nestedScrollView.IsEnabledMessage()) <= 0) {
                return;
            }
            accessibilityNodeInfoCompat._CREATION(true);
            if (nestedScrollView.getScrollY() > 0) {
                accessibilityNodeInfoCompat.ColorUtilsCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.IEngagementSignalsCallback);
                accessibilityNodeInfoCompat.ColorUtilsCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ITrustedWebActivityCallback);
            }
            if (nestedScrollView.getScrollY() < iIsEnabledMessage) {
                accessibilityNodeInfoCompat.ColorUtilsCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.IEngagementSignalsCallbackStubProxy);
                accessibilityNodeInfoCompat.ColorUtilsCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.IPostMessageService);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.IsEnabledMessage() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AccessibilityRecordCompat.IsEnabledMessageCompanion(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.ColorUtilsCompanion(accessibilityEvent, nestedScrollView.IsEnabledMessage());
        }
    }

    class DifferentialMotionFlingTargetImpl implements DifferentialMotionFlingTarget {
        DifferentialMotionFlingTargetImpl() {
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public final boolean FlutterError(float f) {
            if (f == 0.0f) {
                return false;
            }
            NestedScrollView.this.IEngagementSignalsCallbackDefault.abortAnimation();
            NestedScrollView.this.IsEnabledMessage((int) f);
            return true;
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public final void FlutterError() {
            NestedScrollView.this.IEngagementSignalsCallbackDefault.abortAnimation();
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public final float ColorUtils() {
            return -NestedScrollView.this.IsEnabledMessageCompanion();
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean IsEnabledMessage(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.WakelockPlusApi.IsEnabledMessageCompanion(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        NestedScrollingParentHelper nestedScrollingParentHelper = this.ICustomTabsServiceDefault;
        return nestedScrollingParentHelper.IsEnabledMessageCompanion | nestedScrollingParentHelper.ColorUtilsCompanion;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.WakelockPlusApi.ColorUtilsCompanion;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        NestedScrollingParentHelper nestedScrollingParentHelper = this.ICustomTabsServiceDefault;
        if (i2 == 1) {
            nestedScrollingParentHelper.IsEnabledMessageCompanion = i;
        } else {
            nestedScrollingParentHelper.ColorUtilsCompanion = i;
        }
        this.WakelockPlusApi.IsEnabledMessage(2, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        NestedScrollingParentHelper nestedScrollingParentHelper = this.ICustomTabsServiceDefault;
        if (i == 1) {
            nestedScrollingParentHelper.IsEnabledMessageCompanion = 0;
        } else {
            nestedScrollingParentHelper.ColorUtilsCompanion = 0;
        }
        this.WakelockPlusApi.FlutterError(i);
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.ICustomTabsService_Parcel = z;
    }

    public void setOnScrollChangeListener(OnScrollChangeListener onScrollChangeListener) {
        this.ICustomTabsCallbackStub = onScrollChangeListener;
    }
}
