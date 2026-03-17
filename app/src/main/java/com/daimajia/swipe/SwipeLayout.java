package com.daimajia.swipe;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeLayout extends FrameLayout {
    private static final DragEdge ColorUtils = DragEdge.Right;
    private LinkedHashMap<DragEdge, View> ArtificialStackFrames;
    View.OnLongClickListener ColorUtilsCompanion;
    private ShowMode CoroutineDebuggingKt;
    public List<OnLayout> FlutterError;
    private Map<View, ArrayList<OnRevealListener>> ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private int ICustomTabsCallbackStubProxy;
    private float ICustomTabsCallback_Parcel;
    private List<SwipeDenier> ICustomTabsService;
    private boolean[] ICustomTabsServiceDefault;
    private float ICustomTabsServiceStubProxy;
    public List<SwipeListener> IsEnabledMessage;
    View.OnClickListener IsEnabledMessageCompanion;
    private DragEdge Messages_gKt;
    private boolean ToggleMessage;
    private Rect ToggleMessageCompanion;
    private DoubleClickListener WakelockPlusApi;
    private float[] WakelockPlusApiCodec;
    private GestureDetector WakelockPlusApiCompanion;
    private ViewDragHelper WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private ViewDragHelper.Callback WakelockPlusApiCompanioncodec2;
    private boolean _BOUNDARY;
    private Map<View, Boolean> _CREATION;

    /* JADX INFO: loaded from: classes9.dex */
    public interface DoubleClickListener {
    }

    public enum DragEdge {
        Left,
        Top,
        Right,
        Bottom
    }

    public interface OnLayout {
        void IsEnabledMessage(SwipeLayout swipeLayout);
    }

    public interface OnRevealListener {
    }

    public enum ShowMode {
        LayDown,
        PullOut
    }

    public enum Status {
        Middle,
        Open,
        Close
    }

    public interface SwipeDenier {
        boolean FlutterError();
    }

    public interface SwipeListener {
        void IsEnabledMessage();

        void IsEnabledMessage(SwipeLayout swipeLayout);

        void IsEnabledMessageCompanion(SwipeLayout swipeLayout);
    }

    public SwipeLayout(Context context) {
        this(context, null);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Messages_gKt = ColorUtils;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.ArtificialStackFrames = new LinkedHashMap<>();
        this.WakelockPlusApiCodec = new float[4];
        this.IsEnabledMessage = new ArrayList();
        this.ICustomTabsService = new ArrayList();
        this.ICustomTabsCallback = new HashMap();
        this._CREATION = new HashMap();
        this.ICustomTabsCallbackStub = true;
        this.ICustomTabsServiceDefault = new boolean[]{true, true, true, true};
        this.ToggleMessage = false;
        this.WakelockPlusApiCompanioncodec2 = new ViewDragHelper.Callback() { // from class: com.daimajia.swipe.SwipeLayout.1
            boolean ColorUtils = true;

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int getViewHorizontalDragRange(View view) {
                return SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int getViewVerticalDragRange(View view) {
                return SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public void onViewReleased(View view, float f, float f2) {
                super.onViewReleased(view, f, f2);
                for (SwipeListener swipeListener : SwipeLayout.this.IsEnabledMessage) {
                }
                SwipeLayout.this.FlutterError(f, f2, this.ColorUtils);
                SwipeLayout.this.invalidate();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(View view, int i2, int i3) {
                SwipeLayout swipeLayout = SwipeLayout.this;
                if (view == (swipeLayout.getChildCount() == 0 ? null : swipeLayout.getChildAt(swipeLayout.getChildCount() - 1))) {
                    int i4 = AnonymousClass4.FlutterError[SwipeLayout.this.Messages_gKt.ordinal()];
                    if (i4 == 1 || i4 == 2) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                    if (i4 != 3) {
                        if (i4 == 4) {
                            if (i2 > SwipeLayout.this.getPaddingLeft()) {
                                return SwipeLayout.this.getPaddingLeft();
                            }
                            if (i2 < SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                                return SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            }
                        }
                    } else {
                        if (i2 < SwipeLayout.this.getPaddingLeft()) {
                            return SwipeLayout.this.getPaddingLeft();
                        }
                        if (i2 > SwipeLayout.this.getPaddingLeft() + SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                            return SwipeLayout.this.getPaddingLeft() + SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        }
                    }
                } else if (SwipeLayout.this.IsEnabledMessage() == view) {
                    int i5 = AnonymousClass4.FlutterError[SwipeLayout.this.Messages_gKt.ordinal()];
                    if (i5 == 1 || i5 == 2) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                    if (i5 != 3) {
                        if (i5 == 4 && SwipeLayout.this.CoroutineDebuggingKt == ShowMode.PullOut && i2 < SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                            return SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        }
                    } else if (SwipeLayout.this.CoroutineDebuggingKt == ShowMode.PullOut && i2 > SwipeLayout.this.getPaddingLeft()) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                }
                return i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionVertical(View view, int i2, int i3) {
                SwipeLayout swipeLayout = SwipeLayout.this;
                if (view == (swipeLayout.getChildCount() == 0 ? null : swipeLayout.getChildAt(swipeLayout.getChildCount() - 1))) {
                    int i4 = AnonymousClass4.FlutterError[SwipeLayout.this.Messages_gKt.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3 || i4 == 4) {
                                return SwipeLayout.this.getPaddingTop();
                            }
                        } else {
                            if (i2 < SwipeLayout.this.getPaddingTop() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                                return SwipeLayout.this.getPaddingTop() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            }
                            if (i2 > SwipeLayout.this.getPaddingTop()) {
                                return SwipeLayout.this.getPaddingTop();
                            }
                        }
                    } else {
                        if (i2 < SwipeLayout.this.getPaddingTop()) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                        if (i2 > SwipeLayout.this.getPaddingTop() + SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                            return SwipeLayout.this.getPaddingTop() + SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        }
                    }
                } else {
                    SwipeLayout swipeLayout2 = SwipeLayout.this;
                    View childAt = swipeLayout2.getChildCount() != 0 ? swipeLayout2.getChildAt(swipeLayout2.getChildCount() - 1) : null;
                    int top = childAt == null ? 0 : childAt.getTop();
                    int i5 = AnonymousClass4.FlutterError[SwipeLayout.this.Messages_gKt.ordinal()];
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 == 3 || i5 == 4) {
                                return SwipeLayout.this.getPaddingTop();
                            }
                        } else if (SwipeLayout.this.CoroutineDebuggingKt == ShowMode.PullOut) {
                            if (i2 < SwipeLayout.this.getMeasuredHeight() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                                return SwipeLayout.this.getMeasuredHeight() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            }
                        } else {
                            int i6 = top + i3;
                            if (i6 < SwipeLayout.this.getPaddingTop()) {
                                if (i6 <= SwipeLayout.this.getPaddingTop() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                                    return SwipeLayout.this.getPaddingTop() - SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                }
                            } else {
                                return SwipeLayout.this.getPaddingTop();
                            }
                        }
                    } else if (SwipeLayout.this.CoroutineDebuggingKt == ShowMode.PullOut) {
                        if (i2 > SwipeLayout.this.getPaddingTop()) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                    } else {
                        int i7 = top + i3;
                        if (i7 >= SwipeLayout.this.getPaddingTop()) {
                            if (i7 > SwipeLayout.this.getPaddingTop() + SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                                return SwipeLayout.this.getPaddingTop() + SwipeLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            }
                        } else {
                            return SwipeLayout.this.getPaddingTop();
                        }
                    }
                }
                return i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
                SwipeLayout swipeLayout = SwipeLayout.this;
                View childAt = swipeLayout.getChildCount() == 0 ? null : swipeLayout.getChildAt(swipeLayout.getChildCount() - 1);
                if (childAt == null) {
                    return;
                }
                View viewIsEnabledMessage = SwipeLayout.this.IsEnabledMessage();
                int left = childAt.getLeft();
                int right = childAt.getRight();
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                if (view == childAt) {
                    if (SwipeLayout.this.CoroutineDebuggingKt == ShowMode.PullOut && viewIsEnabledMessage != null) {
                        if (SwipeLayout.this.Messages_gKt == DragEdge.Left || SwipeLayout.this.Messages_gKt == DragEdge.Right) {
                            viewIsEnabledMessage.offsetLeftAndRight(i4);
                        } else {
                            viewIsEnabledMessage.offsetTopAndBottom(i5);
                        }
                    }
                } else if (SwipeLayout.this.IsEnabledMessageCompanion().contains(view)) {
                    if (SwipeLayout.this.CoroutineDebuggingKt != ShowMode.PullOut) {
                        SwipeLayout swipeLayout2 = SwipeLayout.this;
                        Rect rectIsEnabledMessageCompanion = SwipeLayout.IsEnabledMessageCompanion(swipeLayout2, swipeLayout2.Messages_gKt);
                        if (viewIsEnabledMessage != null) {
                            viewIsEnabledMessage.layout(rectIsEnabledMessageCompanion.left, rectIsEnabledMessageCompanion.top, rectIsEnabledMessageCompanion.right, rectIsEnabledMessageCompanion.bottom);
                        }
                        int left2 = childAt.getLeft() + i4;
                        int top2 = childAt.getTop() + i5;
                        if (SwipeLayout.this.Messages_gKt != DragEdge.Left || left2 >= SwipeLayout.this.getPaddingLeft()) {
                            if (SwipeLayout.this.Messages_gKt != DragEdge.Right || left2 <= SwipeLayout.this.getPaddingLeft()) {
                                if (SwipeLayout.this.Messages_gKt != DragEdge.Top || top2 >= SwipeLayout.this.getPaddingTop()) {
                                    if (SwipeLayout.this.Messages_gKt == DragEdge.Bottom && top2 > SwipeLayout.this.getPaddingTop()) {
                                        top2 = SwipeLayout.this.getPaddingTop();
                                    }
                                } else {
                                    top2 = SwipeLayout.this.getPaddingTop();
                                }
                            } else {
                                left2 = SwipeLayout.this.getPaddingLeft();
                            }
                        } else {
                            left2 = SwipeLayout.this.getPaddingLeft();
                        }
                        childAt.layout(left2, top2, SwipeLayout.this.getMeasuredWidth() + left2, SwipeLayout.this.getMeasuredHeight() + top2);
                    } else {
                        childAt.offsetLeftAndRight(i4);
                        childAt.offsetTopAndBottom(i5);
                    }
                }
                SwipeLayout.this.IsEnabledMessage(left, top, right, bottom);
                SwipeLayout.this.IsEnabledMessageCompanion(left, top, i4, i5);
                SwipeLayout.this.invalidate();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(View view, int i2) {
                SwipeLayout swipeLayout = SwipeLayout.this;
                boolean z = view == (swipeLayout.getChildCount() == 0 ? null : swipeLayout.getChildAt(swipeLayout.getChildCount() - 1)) || SwipeLayout.this.IsEnabledMessageCompanion().contains(view);
                if (z) {
                    this.ColorUtils = SwipeLayout.this.ColorUtilsCompanion() == Status.Close;
                }
                return z;
            }
        };
        this.ICustomTabsCallbackDefault = 0;
        this.ICustomTabsCallback_Parcel = -1.0f;
        this.ICustomTabsServiceStubProxy = -1.0f;
        this.WakelockPlusApiCompanion = new GestureDetector(getContext(), new SwipeDetector());
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = ViewDragHelper.IsEnabledMessage(this, this.WakelockPlusApiCompanioncodec2);
        this.ICustomTabsCallbackStubProxy = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlutterError);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.ColorUtilsCompanion, 2);
        this.WakelockPlusApiCodec[DragEdge.Left.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.ColorUtils, 0.0f);
        this.WakelockPlusApiCodec[DragEdge.Right.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.ToggleMessageCompanion, 0.0f);
        this.WakelockPlusApiCodec[DragEdge.Top.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.ToggleMessage, 0.0f);
        this.WakelockPlusApiCodec[DragEdge.Bottom.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.IsEnabledMessage, 0.0f);
        setClickToClose(typedArrayObtainStyledAttributes.getBoolean(R.styleable.IsEnabledMessageCompanion, this.ToggleMessage));
        if ((i2 & 1) == 1) {
            this.ArtificialStackFrames.put(DragEdge.Left, null);
        }
        if ((i2 & 4) == 4) {
            this.ArtificialStackFrames.put(DragEdge.Top, null);
        }
        if ((i2 & 2) == 2) {
            this.ArtificialStackFrames.put(DragEdge.Right, null);
        }
        if ((i2 & 8) == 8) {
            this.ArtificialStackFrames.put(DragEdge.Bottom, null);
        }
        this.CoroutineDebuggingKt = ShowMode.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.Messages_gKt, ShowMode.PullOut.ordinal())];
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: com.daimajia.swipe.SwipeLayout$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[DragEdge.values().length];
            FlutterError = iArr;
            try {
                iArr[DragEdge.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[DragEdge.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[DragEdge.Left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[DragEdge.Right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private boolean FlutterError(View view, Rect rect, DragEdge dragEdge, int i, int i2, int i3, int i4) {
        if (this._CREATION.get(view).booleanValue()) {
            return false;
        }
        int i5 = rect.left;
        int i6 = rect.right;
        int i7 = rect.top;
        int i8 = rect.bottom;
        if (this.CoroutineDebuggingKt == ShowMode.LayDown) {
            if ((dragEdge != DragEdge.Right || i3 > i5) && ((dragEdge != DragEdge.Left || i < i6) && ((dragEdge != DragEdge.Top || i2 < i8) && (dragEdge != DragEdge.Bottom || i4 > i7)))) {
                return false;
            }
        } else {
            if (this.CoroutineDebuggingKt != ShowMode.PullOut) {
                return false;
            }
            if ((dragEdge != DragEdge.Right || i6 > getWidth()) && ((dragEdge != DragEdge.Left || i5 < getPaddingLeft()) && ((dragEdge != DragEdge.Top || i7 < getPaddingTop()) && (dragEdge != DragEdge.Bottom || i8 > getHeight())))) {
                return false;
            }
        }
        return true;
    }

    private boolean ColorUtils(Rect rect, DragEdge dragEdge, int i, int i2, int i3, int i4) {
        int i5 = rect.left;
        int i6 = rect.right;
        int i7 = rect.top;
        int i8 = rect.bottom;
        if (this.CoroutineDebuggingKt == ShowMode.LayDown) {
            int i9 = AnonymousClass4.FlutterError[dragEdge.ordinal()];
            return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 == 4 && i3 > i5 && i3 <= i6 : i < i6 && i >= i5 : i4 > i7 && i4 <= i8 : i2 >= i7 && i2 < i8;
        }
        if (this.CoroutineDebuggingKt != ShowMode.PullOut) {
            return false;
        }
        int i10 = AnonymousClass4.FlutterError[dragEdge.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 == 4 && i5 <= getWidth() && i6 > getWidth() : i6 >= getPaddingLeft() && i5 < getPaddingLeft() : i7 < getHeight() && i7 >= getPaddingTop() : i7 < getPaddingTop() && i8 >= getPaddingTop();
    }

    private Rect ColorUtilsCompanion(View view) {
        Rect rect = new Rect(view.getLeft(), view.getTop(), 0, 0);
        View view2 = view;
        while (view2.getParent() != null && view2 != getRootView() && (view2 = (View) view2.getParent()) != this) {
            rect.left += view2.getLeft();
            rect.top += view2.getTop();
        }
        rect.right = rect.left + view.getMeasuredWidth();
        rect.bottom = rect.top + view.getMeasuredHeight();
        return rect;
    }

    private void ColorUtilsCompanion(boolean z) {
        WakelockPlusApi();
        Status statusColorUtilsCompanion = ColorUtilsCompanion();
        if (this.IsEnabledMessage.isEmpty()) {
            return;
        }
        this.ICustomTabsCallbackDefault++;
        for (SwipeListener swipeListener : this.IsEnabledMessage) {
            if (this.ICustomTabsCallbackDefault == 1 && z) {
                swipeListener.IsEnabledMessageCompanion(this);
            }
            getPaddingLeft();
            getPaddingTop();
        }
        if (statusColorUtilsCompanion == Status.Close) {
            Iterator<SwipeListener> it = this.IsEnabledMessage.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessage();
            }
            this.ICustomTabsCallbackDefault = 0;
        }
        if (statusColorUtilsCompanion == Status.Open) {
            View viewIsEnabledMessage = IsEnabledMessage();
            if (viewIsEnabledMessage != null) {
                viewIsEnabledMessage.setEnabled(true);
            }
            Iterator<SwipeListener> it2 = this.IsEnabledMessage.iterator();
            while (it2.hasNext()) {
                it2.next().IsEnabledMessage(this);
            }
            this.ICustomTabsCallbackDefault = 0;
        }
    }

    private void WakelockPlusApi() {
        Status statusColorUtilsCompanion = ColorUtilsCompanion();
        List<View> listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (statusColorUtilsCompanion == Status.Close) {
            for (View view : listIsEnabledMessageCompanion) {
                if (view != null && view.getVisibility() != 4) {
                    view.setVisibility(4);
                }
            }
            return;
        }
        View viewIsEnabledMessage = IsEnabledMessage();
        if (viewIsEnabledMessage == null || viewIsEnabledMessage.getVisibility() == 0) {
            return;
        }
        viewIsEnabledMessage.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void IsEnabledMessage(int r12, int r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daimajia.swipe.SwipeLayout.IsEnabledMessage(int, int, int, int):void");
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils()) {
            ViewCompat.IPostMessageServiceStubProxy(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        int iIntValue;
        try {
            iIntValue = ((Integer) layoutParams.getClass().getField("gravity").get(layoutParams)).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            int iColorUtils = GravityCompat.ColorUtils(iIntValue, ViewCompat.WakelockPlusApiCompanioncodec2(this));
            if ((iColorUtils & 3) == 3) {
                this.ArtificialStackFrames.put(DragEdge.Left, view);
            }
            if ((iColorUtils & 5) == 5) {
                this.ArtificialStackFrames.put(DragEdge.Right, view);
            }
            if ((iColorUtils & 48) == 48) {
                this.ArtificialStackFrames.put(DragEdge.Top, view);
            }
            if ((iColorUtils & 80) == 80) {
                this.ArtificialStackFrames.put(DragEdge.Bottom, view);
            }
        } else {
            Iterator<Map.Entry<DragEdge, View>> it = this.ArtificialStackFrames.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<DragEdge, View> next = it.next();
                if (next.getValue() == null) {
                    this.ArtificialStackFrames.put(next.getKey(), view);
                    break;
                }
            }
        }
        if (view == null || view.getParent() == this) {
            return;
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WakelockPlusApiCompanion();
        if (this.FlutterError != null) {
            for (int i5 = 0; i5 < this.FlutterError.size(); i5++) {
                this.FlutterError.get(i5).IsEnabledMessage(this);
            }
        }
    }

    private void ArtificialStackFrames() {
        Rect rectIsEnabledMessage = IsEnabledMessage(false);
        View childAt = getChildCount() == 0 ? null : getChildAt(getChildCount() - 1);
        if (childAt != null) {
            childAt.layout(rectIsEnabledMessage.left, rectIsEnabledMessage.top, rectIsEnabledMessage.right, rectIsEnabledMessage.bottom);
            bringChildToFront(childAt);
        }
        Rect rectIsEnabledMessageCompanion = IsEnabledMessageCompanion(ShowMode.PullOut, rectIsEnabledMessage);
        View viewIsEnabledMessage = IsEnabledMessage();
        if (viewIsEnabledMessage != null) {
            viewIsEnabledMessage.layout(rectIsEnabledMessageCompanion.left, rectIsEnabledMessageCompanion.top, rectIsEnabledMessageCompanion.right, rectIsEnabledMessageCompanion.bottom);
        }
    }

    private void ToggleMessage() {
        Rect rectIsEnabledMessage = IsEnabledMessage(false);
        View childAt = getChildCount() == 0 ? null : getChildAt(getChildCount() - 1);
        if (childAt != null) {
            childAt.layout(rectIsEnabledMessage.left, rectIsEnabledMessage.top, rectIsEnabledMessage.right, rectIsEnabledMessage.bottom);
            bringChildToFront(childAt);
        }
        Rect rectIsEnabledMessageCompanion = IsEnabledMessageCompanion(ShowMode.LayDown, rectIsEnabledMessage);
        View viewIsEnabledMessage = IsEnabledMessage();
        if (viewIsEnabledMessage != null) {
            viewIsEnabledMessage.layout(rectIsEnabledMessageCompanion.left, rectIsEnabledMessageCompanion.top, rectIsEnabledMessageCompanion.right, rectIsEnabledMessageCompanion.bottom);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daimajia.swipe.SwipeLayout.FlutterError(android.view.MotionEvent):void");
    }

    public void setLeftSwipeEnabled(boolean z) {
        this.ICustomTabsServiceDefault[DragEdge.Left.ordinal()] = z;
    }

    public void setRightSwipeEnabled(boolean z) {
        this.ICustomTabsServiceDefault[DragEdge.Right.ordinal()] = z;
    }

    public void setTopSwipeEnabled(boolean z) {
        this.ICustomTabsServiceDefault[DragEdge.Top.ordinal()] = z;
    }

    public void setBottomSwipeEnabled(boolean z) {
        this.ICustomTabsServiceDefault[DragEdge.Bottom.ordinal()] = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        r0 = (android.widget.AdapterView) r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Messages_gKt() {
        /*
            r11 = this;
            com.daimajia.swipe.SwipeLayout$Status r0 = r11.ColorUtilsCompanion()
            com.daimajia.swipe.SwipeLayout$Status r1 = com.daimajia.swipe.SwipeLayout.Status.Close
            r2 = 0
            if (r0 == r1) goto La
            return r2
        La:
            android.view.ViewParent r0 = r11.getParent()
            boolean r1 = r0 instanceof android.widget.AdapterView
            if (r1 == 0) goto L74
            android.widget.AdapterView r0 = (android.widget.AdapterView) r0
            int r6 = r0.getPositionForView(r11)
            r1 = -1
            if (r6 != r1) goto L1c
            return r2
        L1c:
            long r7 = r0.getItemIdAtPosition(r6)
            r1 = 3
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L57
            java.lang.Class<android.view.View> r4 = android.view.View.class
            r3[r2] = r4     // Catch: java.lang.Exception -> L57
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L57
            r5 = 1
            r3[r5] = r4     // Catch: java.lang.Exception -> L57
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L57
            r9 = 2
            r3[r9] = r4     // Catch: java.lang.Exception -> L57
            java.lang.Class<android.widget.AbsListView> r4 = android.widget.AbsListView.class
            java.lang.String r10 = "performLongPress"
            java.lang.reflect.Method r3 = r4.getDeclaredMethod(r10, r3)     // Catch: java.lang.Exception -> L57
            r3.setAccessible(r5)     // Catch: java.lang.Exception -> L57
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L57
            r1[r2] = r11     // Catch: java.lang.Exception -> L57
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L57
            r1[r5] = r4     // Catch: java.lang.Exception -> L57
            java.lang.Long r4 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> L57
            r1[r9] = r4     // Catch: java.lang.Exception -> L57
            java.lang.Object r1 = r3.invoke(r0, r1)     // Catch: java.lang.Exception -> L57
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L57
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Exception -> L57
            goto L73
        L57:
            r1 = move-exception
            r1.printStackTrace()
            android.widget.AdapterView$OnItemLongClickListener r1 = r0.getOnItemLongClickListener()
            if (r1 == 0) goto L6c
            android.widget.AdapterView$OnItemLongClickListener r3 = r0.getOnItemLongClickListener()
            r4 = r0
            r5 = r11
            boolean r1 = r3.onItemLongClick(r4, r5, r6, r7)
            goto L6d
        L6c:
            r1 = r2
        L6d:
            if (r1 == 0) goto L72
            r0.performHapticFeedback(r2)
        L72:
            r0 = r1
        L73:
            return r0
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daimajia.swipe.SwipeLayout.Messages_gKt():boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if ((parent instanceof AdapterView ? (AdapterView) parent : null) != null) {
            if (this.IsEnabledMessageCompanion == null) {
                setOnClickListener(new View.OnClickListener() { // from class: com.daimajia.swipe.SwipeLayout.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Callback.onClick_enter(view);
                        try {
                            SwipeLayout.FlutterError(SwipeLayout.this);
                        } finally {
                            Callback.onClick_exit();
                        }
                    }
                });
            }
            if (this.ColorUtilsCompanion == null) {
                setOnLongClickListener(new View.OnLongClickListener() { // from class: com.daimajia.swipe.SwipeLayout.3
                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view) {
                        SwipeLayout.this.Messages_gKt();
                        return true;
                    }
                });
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.IsEnabledMessageCompanion = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.ColorUtilsCompanion = onLongClickListener;
    }

    /* JADX INFO: loaded from: classes9.dex */
    class SwipeDetector extends GestureDetector.SimpleOnGestureListener {
        SwipeDetector() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (SwipeLayout.this.ToggleMessage && SwipeLayout.this.IsEnabledMessage(motionEvent)) {
                SwipeLayout.this.FlutterError();
            }
            return super.onSingleTapUp(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (SwipeLayout.this.WakelockPlusApi != null) {
                View viewIsEnabledMessage = SwipeLayout.this.IsEnabledMessage();
                SwipeLayout swipeLayout = SwipeLayout.this;
                if (swipeLayout.getChildCount() != 0) {
                    swipeLayout.getChildAt(swipeLayout.getChildCount() - 1);
                }
                if (viewIsEnabledMessage != null && motionEvent.getX() > viewIsEnabledMessage.getLeft() && motionEvent.getX() < viewIsEnabledMessage.getRight() && motionEvent.getY() > viewIsEnabledMessage.getTop()) {
                    motionEvent.getY();
                    viewIsEnabledMessage.getBottom();
                }
                DoubleClickListener unused = SwipeLayout.this.WakelockPlusApi;
            }
            return true;
        }
    }

    public void setShowMode(ShowMode showMode) {
        this.CoroutineDebuggingKt = showMode;
        requestLayout();
    }

    public final View IsEnabledMessage() {
        List<View> listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (this.Messages_gKt.ordinal() < listIsEnabledMessageCompanion.size()) {
            return listIsEnabledMessageCompanion.get(this.Messages_gKt.ordinal());
        }
        return null;
    }

    public final List<View> IsEnabledMessageCompanion() {
        ArrayList arrayList = new ArrayList();
        for (DragEdge dragEdge : DragEdge.values()) {
            arrayList.add(this.ArtificialStackFrames.get(dragEdge));
        }
        return arrayList;
    }

    public final void ToggleMessageCompanion() {
        IsEnabledMessage(true, true);
    }

    public final void FlutterError() {
        IsEnabledMessageCompanion(true, true);
    }

    public final void ColorUtils() {
        IsEnabledMessageCompanion(true, true);
    }

    private Rect IsEnabledMessage(boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (z) {
            if (this.Messages_gKt == DragEdge.Left) {
                paddingLeft = this.WakelockPlusApiCompanionExternalSyntheticLambda1 + getPaddingLeft();
            } else if (this.Messages_gKt == DragEdge.Right) {
                paddingLeft = getPaddingLeft() - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            } else if (this.Messages_gKt == DragEdge.Top) {
                paddingTop = this.WakelockPlusApiCompanionExternalSyntheticLambda1 + getPaddingTop();
            } else {
                paddingTop = getPaddingTop() - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        }
        return new Rect(paddingLeft, paddingTop, getMeasuredWidth() + paddingLeft, getMeasuredHeight() + paddingTop);
    }

    private Rect IsEnabledMessageCompanion(ShowMode showMode, Rect rect) {
        View viewIsEnabledMessage = IsEnabledMessage();
        int i = rect.left;
        int i2 = rect.top;
        int measuredWidth = rect.right;
        int measuredHeight = rect.bottom;
        if (showMode == ShowMode.PullOut) {
            if (this.Messages_gKt == DragEdge.Left) {
                i = rect.left - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            } else if (this.Messages_gKt == DragEdge.Right) {
                i = rect.right;
            } else if (this.Messages_gKt == DragEdge.Top) {
                i2 = rect.top - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            } else {
                i2 = rect.bottom;
            }
            if (this.Messages_gKt == DragEdge.Left || this.Messages_gKt == DragEdge.Right) {
                int i3 = rect.bottom;
                measuredWidth = i + (viewIsEnabledMessage != null ? viewIsEnabledMessage.getMeasuredWidth() : 0);
                measuredHeight = i3;
            } else {
                measuredHeight = (viewIsEnabledMessage != null ? viewIsEnabledMessage.getMeasuredHeight() : 0) + i2;
                measuredWidth = rect.right;
            }
        } else if (showMode == ShowMode.LayDown) {
            if (this.Messages_gKt == DragEdge.Left) {
                measuredWidth = i + this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            } else if (this.Messages_gKt == DragEdge.Right) {
                i = measuredWidth - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            } else if (this.Messages_gKt == DragEdge.Top) {
                measuredHeight = i2 + this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            } else {
                i2 = measuredHeight - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        }
        return new Rect(i, i2, measuredWidth, measuredHeight);
    }

    @Deprecated
    public void setDragEdge(DragEdge dragEdge) {
        if (getChildCount() >= 2) {
            this.ArtificialStackFrames.put(dragEdge, getChildAt(getChildCount() - 2));
        }
        if (this.Messages_gKt != dragEdge) {
            this.Messages_gKt = dragEdge;
            WakelockPlusApiCompanion();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        for (Map.Entry entry : new HashMap(this.ArtificialStackFrames).entrySet()) {
            if (entry.getValue() == view) {
                this.ArtificialStackFrames.remove(entry.getKey());
            }
        }
    }

    @Deprecated
    public void setDragEdges(List<DragEdge> list) {
        int iMin = Math.min(list.size(), getChildCount() - 1);
        for (int i = 0; i < iMin; i++) {
            this.ArtificialStackFrames.put(list.get(i), getChildAt(i));
        }
        if (list.size() == 0 || list.contains(ColorUtils)) {
            DragEdge dragEdge = ColorUtils;
            if (this.Messages_gKt != dragEdge) {
                this.Messages_gKt = dragEdge;
                WakelockPlusApiCompanion();
                return;
            }
            return;
        }
        DragEdge dragEdge2 = list.get(0);
        if (this.Messages_gKt != dragEdge2) {
            this.Messages_gKt = dragEdge2;
            WakelockPlusApiCompanion();
        }
    }

    @Deprecated
    public void setDragEdges(DragEdge... dragEdgeArr) {
        setDragEdges(Arrays.asList(dragEdgeArr));
    }

    @Deprecated
    public void setBottomViewIds(int i, int i2, int i3, int i4) {
        IsEnabledMessageCompanion(DragEdge.Left, findViewById(i));
        IsEnabledMessageCompanion(DragEdge.Right, findViewById(i2));
        IsEnabledMessageCompanion(DragEdge.Top, findViewById(i3));
        IsEnabledMessageCompanion(DragEdge.Bottom, findViewById(i4));
    }

    private void WakelockPlusApiCompanion() {
        View viewIsEnabledMessage = IsEnabledMessage();
        if (viewIsEnabledMessage != null) {
            if (this.Messages_gKt == DragEdge.Left || this.Messages_gKt == DragEdge.Right) {
                int measuredWidth = viewIsEnabledMessage.getMeasuredWidth();
                DragEdge dragEdge = this.Messages_gKt;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = measuredWidth - ((int) (((dragEdge != null ? this.WakelockPlusApiCodec[dragEdge.ordinal()] : 0.0f) * getContext().getResources().getDisplayMetrics().density) + 0.5f));
            } else {
                int measuredHeight = viewIsEnabledMessage.getMeasuredHeight();
                DragEdge dragEdge2 = this.Messages_gKt;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = measuredHeight - ((int) (((dragEdge2 != null ? this.WakelockPlusApiCodec[dragEdge2.ordinal()] : 0.0f) * getContext().getResources().getDisplayMetrics().density) + 0.5f));
            }
        }
        if (this.CoroutineDebuggingKt == ShowMode.PullOut) {
            ArtificialStackFrames();
        } else if (this.CoroutineDebuggingKt == ShowMode.LayDown) {
            ToggleMessage();
        }
        WakelockPlusApi();
    }

    static /* synthetic */ Rect IsEnabledMessageCompanion(SwipeLayout swipeLayout, DragEdge dragEdge) {
        int measuredWidth;
        int measuredHeight;
        int paddingLeft = swipeLayout.getPaddingLeft();
        int paddingTop = swipeLayout.getPaddingTop();
        if (dragEdge == DragEdge.Right) {
            paddingLeft = swipeLayout.getMeasuredWidth() - swipeLayout.WakelockPlusApiCompanionExternalSyntheticLambda1;
        } else if (dragEdge == DragEdge.Bottom) {
            paddingTop = swipeLayout.getMeasuredHeight() - swipeLayout.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        if (dragEdge == DragEdge.Left || dragEdge == DragEdge.Right) {
            measuredWidth = swipeLayout.WakelockPlusApiCompanionExternalSyntheticLambda1 + paddingLeft;
            measuredHeight = swipeLayout.getMeasuredHeight();
        } else {
            measuredWidth = swipeLayout.getMeasuredWidth() + paddingLeft;
            measuredHeight = swipeLayout.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        return new Rect(paddingLeft, paddingTop, measuredWidth, measuredHeight + paddingTop);
    }

    static /* synthetic */ void FlutterError(SwipeLayout swipeLayout) {
        AdapterView adapterView;
        int positionForView;
        if (swipeLayout.ColorUtilsCompanion() == Status.Close) {
            ViewParent parent = swipeLayout.getParent();
            if (!(parent instanceof AdapterView) || (positionForView = (adapterView = (AdapterView) parent).getPositionForView(swipeLayout)) == -1) {
                return;
            }
            adapterView.performItemClick(adapterView.getChildAt(positionForView - adapterView.getFirstVisiblePosition()), positionForView, adapterView.getAdapter().getItemId(positionForView));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IsEnabledMessage(MotionEvent motionEvent) {
        View childAt = getChildCount() == 0 ? null : getChildAt(getChildCount() - 1);
        if (childAt == null) {
            return false;
        }
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = new Rect();
        }
        childAt.getHitRect(this.ToggleMessageCompanion);
        return this.ToggleMessageCompanion.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private void IsEnabledMessageCompanion(DragEdge dragEdge, View view) {
        int i;
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        if (!checkLayoutParams(layoutParamsGenerateDefaultLayoutParams)) {
            layoutParamsGenerateDefaultLayoutParams = generateLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        }
        int i2 = AnonymousClass4.FlutterError[dragEdge.ordinal()];
        if (i2 == 1) {
            i = 48;
        } else if (i2 != 2) {
            i = 3;
            if (i2 != 3) {
                i = i2 != 4 ? -1 : 5;
            }
        } else {
            i = 80;
        }
        if (layoutParamsGenerateDefaultLayoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParamsGenerateDefaultLayoutParams).gravity = i;
        }
        addView(view, 0, layoutParamsGenerateDefaultLayoutParams);
    }

    public final void IsEnabledMessageCompanion(boolean z, boolean z2) {
        View childAt = getChildCount() == 0 ? null : getChildAt(getChildCount() - 1);
        if (childAt == null) {
            return;
        }
        if (z) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(getChildCount() != 0 ? getChildAt(getChildCount() - 1) : null, getPaddingLeft(), getPaddingTop());
        } else {
            Rect rectIsEnabledMessage = IsEnabledMessage(false);
            int i = rectIsEnabledMessage.left;
            int left = childAt.getLeft();
            int i2 = rectIsEnabledMessage.top;
            int top = childAt.getTop();
            childAt.layout(rectIsEnabledMessage.left, rectIsEnabledMessage.top, rectIsEnabledMessage.right, rectIsEnabledMessage.bottom);
            if (z2) {
                IsEnabledMessage(rectIsEnabledMessage.left, rectIsEnabledMessage.top, rectIsEnabledMessage.right, rectIsEnabledMessage.bottom);
                IsEnabledMessageCompanion(rectIsEnabledMessage.left, rectIsEnabledMessage.top, i - left, i2 - top);
            } else {
                WakelockPlusApi();
            }
        }
        invalidate();
    }

    protected final void IsEnabledMessageCompanion(int i, int i2, int i3, int i4) {
        DragEdge dragEdge = this.Messages_gKt;
        ColorUtilsCompanion(dragEdge != DragEdge.Left ? dragEdge != DragEdge.Right ? dragEdge != DragEdge.Top ? dragEdge != DragEdge.Bottom || i4 <= 0 : i4 >= 0 : i3 <= 0 : i3 >= 0);
    }

    public final Status ColorUtilsCompanion() {
        View childAt = getChildCount() == 0 ? null : getChildAt(getChildCount() - 1);
        if (childAt == null) {
            return Status.Close;
        }
        int left = childAt.getLeft();
        int top = childAt.getTop();
        if (left == getPaddingLeft() && top == getPaddingTop()) {
            return Status.Close;
        }
        if (left == getPaddingLeft() - this.WakelockPlusApiCompanionExternalSyntheticLambda1 || left == getPaddingLeft() + this.WakelockPlusApiCompanionExternalSyntheticLambda1 || top == getPaddingTop() - this.WakelockPlusApiCompanionExternalSyntheticLambda1 || top == getPaddingTop() + this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return Status.Open;
        }
        return Status.Middle;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.ICustomTabsCallbackStub
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r4.ToggleMessage
            r2 = 1
            if (r0 == 0) goto L1a
            com.daimajia.swipe.SwipeLayout$Status r0 = r4.ColorUtilsCompanion()
            com.daimajia.swipe.SwipeLayout$Status r3 = com.daimajia.swipe.SwipeLayout.Status.Open
            if (r0 != r3) goto L1a
            boolean r0 = r4.IsEnabledMessage(r5)
            if (r0 == 0) goto L1a
            return r2
        L1a:
            java.util.List<com.daimajia.swipe.SwipeLayout$SwipeDenier> r0 = r4.ICustomTabsService
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L35
            java.lang.Object r3 = r0.next()
            com.daimajia.swipe.SwipeLayout$SwipeDenier r3 = (com.daimajia.swipe.SwipeLayout.SwipeDenier) r3
            if (r3 == 0) goto L20
            boolean r3 = r3.FlutterError()
            if (r3 == 0) goto L20
            return r1
        L35:
            int r0 = r5.getAction()
            if (r0 == 0) goto L6a
            if (r0 == r2) goto L62
            r3 = 2
            if (r0 == r3) goto L49
            r2 = 3
            if (r0 == r2) goto L62
            androidx.customview.widget.ViewDragHelper r0 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0
            r0.ColorUtilsCompanion(r5)
            goto L87
        L49:
            boolean r0 = r4._BOUNDARY
            r4.FlutterError(r5)
            boolean r5 = r4._BOUNDARY
            if (r5 == 0) goto L5b
            android.view.ViewParent r5 = r4.getParent()
            if (r5 == 0) goto L5b
            r5.requestDisallowInterceptTouchEvent(r2)
        L5b:
            if (r0 != 0) goto L87
            boolean r5 = r4._BOUNDARY
            if (r5 == 0) goto L87
            return r1
        L62:
            r4._BOUNDARY = r1
            androidx.customview.widget.ViewDragHelper r0 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0
            r0.ColorUtilsCompanion(r5)
            goto L87
        L6a:
            androidx.customview.widget.ViewDragHelper r0 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0
            r0.ColorUtilsCompanion(r5)
            r4._BOUNDARY = r1
            float r0 = r5.getRawX()
            r4.ICustomTabsCallback_Parcel = r0
            float r5 = r5.getRawY()
            r4.ICustomTabsServiceStubProxy = r5
            com.daimajia.swipe.SwipeLayout$Status r5 = r4.ColorUtilsCompanion()
            com.daimajia.swipe.SwipeLayout$Status r0 = com.daimajia.swipe.SwipeLayout.Status.Middle
            if (r5 != r0) goto L87
            r4._BOUNDARY = r2
        L87:
            boolean r5 = r4._BOUNDARY
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daimajia.swipe.SwipeLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.ICustomTabsCallbackStub
            if (r0 != 0) goto L9
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L9:
            int r0 = r5.getActionMasked()
            android.view.GestureDetector r1 = r4.WakelockPlusApiCompanion
            r1.onTouchEvent(r5)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2c
            if (r0 == r2) goto L24
            r3 = 2
            if (r0 == r3) goto L3d
            r3 = 3
            if (r0 == r3) goto L24
            androidx.customview.widget.ViewDragHelper r3 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3.ColorUtilsCompanion(r5)
            goto L50
        L24:
            r4._BOUNDARY = r1
            androidx.customview.widget.ViewDragHelper r3 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3.ColorUtilsCompanion(r5)
            goto L50
        L2c:
            androidx.customview.widget.ViewDragHelper r3 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3.ColorUtilsCompanion(r5)
            float r3 = r5.getRawX()
            r4.ICustomTabsCallback_Parcel = r3
            float r3 = r5.getRawY()
            r4.ICustomTabsServiceStubProxy = r3
        L3d:
            r4.FlutterError(r5)
            boolean r3 = r4._BOUNDARY
            if (r3 == 0) goto L50
            android.view.ViewParent r3 = r4.getParent()
            r3.requestDisallowInterceptTouchEvent(r2)
            androidx.customview.widget.ViewDragHelper r3 = r4.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3.ColorUtilsCompanion(r5)
        L50:
            boolean r5 = super.onTouchEvent(r5)
            if (r5 != 0) goto L5c
            boolean r5 = r4._BOUNDARY
            if (r5 != 0) goto L5c
            if (r0 != 0) goto L5d
        L5c:
            r1 = r2
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daimajia.swipe.SwipeLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void IsEnabledMessage(boolean z, boolean z2) {
        View childAt = getChildCount() == 0 ? null : getChildAt(getChildCount() - 1);
        View viewIsEnabledMessage = IsEnabledMessage();
        if (childAt == null) {
            return;
        }
        Rect rectIsEnabledMessage = IsEnabledMessage(true);
        if (z) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(childAt, rectIsEnabledMessage.left, rectIsEnabledMessage.top);
        } else {
            int i = rectIsEnabledMessage.left;
            int left = childAt.getLeft();
            int i2 = rectIsEnabledMessage.top;
            int top = childAt.getTop();
            childAt.layout(rectIsEnabledMessage.left, rectIsEnabledMessage.top, rectIsEnabledMessage.right, rectIsEnabledMessage.bottom);
            if (this.CoroutineDebuggingKt == ShowMode.PullOut) {
                Rect rectIsEnabledMessageCompanion = IsEnabledMessageCompanion(ShowMode.PullOut, rectIsEnabledMessage);
                if (viewIsEnabledMessage != null) {
                    viewIsEnabledMessage.layout(rectIsEnabledMessageCompanion.left, rectIsEnabledMessageCompanion.top, rectIsEnabledMessageCompanion.right, rectIsEnabledMessageCompanion.bottom);
                }
            }
            if (z2) {
                IsEnabledMessage(rectIsEnabledMessage.left, rectIsEnabledMessage.top, rectIsEnabledMessage.right, rectIsEnabledMessage.bottom);
                IsEnabledMessageCompanion(rectIsEnabledMessage.left, rectIsEnabledMessage.top, i - left, i2 - top);
            } else {
                WakelockPlusApi();
            }
        }
        invalidate();
    }

    protected final void FlutterError(float f, float f2, boolean z) {
        float f3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi;
        View childAt = getChildCount() == 0 ? null : getChildAt(getChildCount() - 1);
        DragEdge dragEdge = this.Messages_gKt;
        if (dragEdge == null || childAt == null) {
            return;
        }
        float f4 = z ? 0.25f : 0.75f;
        if (dragEdge == DragEdge.Left) {
            if (f > f3) {
                IsEnabledMessage(true, true);
                return;
            } else if (f >= (-f3)) {
                if (((getChildCount() != 0 ? getChildAt(getChildCount() - 1) : null).getLeft() * 1.0f) / this.WakelockPlusApiCompanionExternalSyntheticLambda1 > f4) {
                    IsEnabledMessage(true, true);
                    return;
                } else {
                    IsEnabledMessageCompanion(true, true);
                    return;
                }
            }
        } else if (dragEdge == DragEdge.Right) {
            if (f <= f3) {
                if (f < (-f3)) {
                    IsEnabledMessage(true, true);
                    return;
                }
                if (((-(getChildCount() != 0 ? getChildAt(getChildCount() - 1) : null).getLeft()) * 1.0f) / this.WakelockPlusApiCompanionExternalSyntheticLambda1 > f4) {
                    IsEnabledMessage(true, true);
                    return;
                } else {
                    IsEnabledMessageCompanion(true, true);
                    return;
                }
            }
        } else if (dragEdge == DragEdge.Top) {
            if (f2 > f3) {
                IsEnabledMessage(true, true);
                return;
            } else if (f2 >= (-f3)) {
                if (((getChildCount() != 0 ? getChildAt(getChildCount() - 1) : null).getTop() * 1.0f) / this.WakelockPlusApiCompanionExternalSyntheticLambda1 > f4) {
                    IsEnabledMessage(true, true);
                    return;
                } else {
                    IsEnabledMessageCompanion(true, true);
                    return;
                }
            }
        } else {
            if (dragEdge != DragEdge.Bottom) {
                return;
            }
            if (f2 <= f3) {
                if (f2 < (-f3)) {
                    IsEnabledMessage(true, true);
                    return;
                } else {
                    if (((-(getChildCount() != 0 ? getChildAt(getChildCount() - 1) : null).getTop()) * 1.0f) / this.WakelockPlusApiCompanionExternalSyntheticLambda1 > f4) {
                        IsEnabledMessage(true, true);
                        return;
                    }
                }
            }
        }
        IsEnabledMessageCompanion(true, true);
    }

    public void setDragDistance(int i) {
        if (i < 0) {
            i = 0;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (int) ((i * getContext().getResources().getDisplayMetrics().density) + 0.5f);
        requestLayout();
    }

    public void setSwipeEnabled(boolean z) {
        this.ICustomTabsCallbackStub = z;
    }

    public void setOnDoubleClickListener(DoubleClickListener doubleClickListener) {
        this.WakelockPlusApi = doubleClickListener;
    }

    public void setClickToClose(boolean z) {
        this.ToggleMessage = z;
    }
}
