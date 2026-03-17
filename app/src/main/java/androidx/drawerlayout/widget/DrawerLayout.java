package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.flexbox.FlexItem;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DrawerLayout extends ViewGroup implements Openable {
    private static boolean WakelockPlusApiCodec;
    private final AccessibilityViewCommand ArtificialStackFrames;
    final ViewDragHelper ColorUtils;
    private boolean CoroutineDebuggingKt;
    int FlutterError;
    private boolean ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private final ViewDragCallback ICustomTabsCallbackStub;
    private Object ICustomTabsCallbackStubProxy;
    private float ICustomTabsCallback_Parcel;
    private float ICustomTabsService;
    private DrawerListener ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private int ICustomTabsServiceStubProxy;
    private int ICustomTabsService_Parcel;
    private int IEngagementSignalsCallback;
    private int IEngagementSignalsCallbackDefault;
    private final ArrayList<View> IEngagementSignalsCallbackStub;
    private int IEngagementSignalsCallbackStubProxy;
    private final ViewDragCallback IEngagementSignalsCallback_Parcel;
    private Paint IPostMessageService;
    private float IPostMessageServiceDefault;
    private Drawable IPostMessageServiceStub;
    private Drawable IPostMessageServiceStubProxy;
    private Drawable IPostMessageService_Parcel;
    private Drawable ITrustedWebActivityCallback;
    private Drawable ITrustedWebActivityCallbackDefault;
    private Drawable ITrustedWebActivityService;
    private Drawable ITrustedWebActivityServiceDefault;
    boolean IsEnabledMessageCompanion;
    public List<DrawerListener> Messages_gKt;
    final ViewDragHelper ToggleMessage;
    CharSequence ToggleMessageCompanion;
    CharSequence WakelockPlusApi;
    private final ChildAccessibilityDelegate WakelockPlusApiCompanionExternalSyntheticLambda0;
    private Rect WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Matrix _BOUNDARY;
    private float _CREATION;
    private static final int[] WakelockPlusApiCompanioncodec2 = {R.attr.colorPrimaryDark};
    static final int[] IsEnabledMessage = {R.attr.layout_gravity};
    static final boolean ColorUtilsCompanion = true;
    private static final boolean WakelockPlusApiCompanion = true;

    public interface DrawerListener {
        void ColorUtils(View view);

        void ColorUtilsCompanion(View view);

        void IsEnabledMessage(float f);
    }

    public static abstract class SimpleDrawerListener implements DrawerListener {
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.drawerlayout.R.attr.IsEnabledMessage);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ChildAccessibilityDelegate();
        this.IEngagementSignalsCallbackStubProxy = -1728053248;
        this.IPostMessageService = new Paint();
        this.ICustomTabsCallbackDefault = true;
        this.IEngagementSignalsCallback = 3;
        this.ICustomTabsService_Parcel = 3;
        this.ICustomTabsServiceStubProxy = 3;
        this.IEngagementSignalsCallbackDefault = 3;
        this.ITrustedWebActivityService = null;
        this.ITrustedWebActivityCallback = null;
        this.IPostMessageService_Parcel = null;
        this.IPostMessageServiceStubProxy = null;
        this.ArtificialStackFrames = new AccessibilityViewCommand() { // from class: androidx.drawerlayout.widget.DrawerLayout.1
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                if (!DrawerLayout.IsEnabledMessageCompanion(view) || DrawerLayout.this.FlutterError(view) == 2) {
                    return false;
                }
                DrawerLayout.this.IsEnabledMessage(view, true);
                return true;
            }
        };
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.ICustomTabsServiceStub = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        ViewDragCallback viewDragCallback = new ViewDragCallback(3);
        this.ICustomTabsCallbackStub = viewDragCallback;
        ViewDragCallback viewDragCallback2 = new ViewDragCallback(5);
        this.IEngagementSignalsCallback_Parcel = viewDragCallback2;
        ViewDragHelper viewDragHelperFlutterError = ViewDragHelper.FlutterError(this, 1.0f, viewDragCallback);
        this.ColorUtils = viewDragHelperFlutterError;
        viewDragHelperFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
        viewDragHelperFlutterError.WakelockPlusApi = f2;
        viewDragCallback.FlutterError = viewDragHelperFlutterError;
        ViewDragHelper viewDragHelperFlutterError2 = ViewDragHelper.FlutterError(this, 1.0f, viewDragCallback2);
        this.ToggleMessage = viewDragHelperFlutterError2;
        viewDragHelperFlutterError2.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2;
        viewDragHelperFlutterError2.WakelockPlusApi = f2;
        viewDragCallback2.FlutterError = viewDragHelperFlutterError2;
        setFocusableInTouchMode(true);
        ViewCompat.WakelockPlusApi(this, 1);
        ViewCompat.ColorUtils(this, new AccessibilityDelegate());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.ToggleMessageCompanion(this)) {
            setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.drawerlayout.widget.DrawerLayout.2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
                    return windowInsets.consumeSystemWindowInsets();
                }
            });
            setSystemUiVisibility(PlatformPlugin.DEFAULT_SYSTEM_UI);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(WakelockPlusApiCompanioncodec2);
            try {
                this.ITrustedWebActivityServiceDefault = typedArrayObtainStyledAttributes.getDrawable(0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.drawerlayout.R.styleable.FlutterError, i, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(androidx.drawerlayout.R.styleable.ColorUtilsCompanion)) {
                this._CREATION = typedArrayObtainStyledAttributes2.getDimension(androidx.drawerlayout.R.styleable.ColorUtilsCompanion, 0.0f);
            } else {
                this._CREATION = getResources().getDimension(androidx.drawerlayout.R.dimen.IsEnabledMessage);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.IEngagementSignalsCallbackStub = new ArrayList<>();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public void setDrawerElevation(float f) {
        this._CREATION = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (Messages_gKt(childAt)) {
                ViewCompat.ColorUtils(childAt, this._CREATION);
            }
        }
    }

    public void setChildInsets(Object obj, boolean z) {
        this.ICustomTabsCallbackStubProxy = obj;
        this.CoroutineDebuggingKt = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    public void setDrawerShadow(Drawable drawable, int i) {
        if (WakelockPlusApiCompanion) {
            return;
        }
        if ((i & 8388611) == 8388611) {
            this.ITrustedWebActivityService = drawable;
        } else if ((i & 8388613) == 8388613) {
            this.ITrustedWebActivityCallback = drawable;
        } else if ((i & 3) == 3) {
            this.IPostMessageService_Parcel = drawable;
        } else if ((i & 5) != 5) {
            return;
        } else {
            this.IPostMessageServiceStubProxy = drawable;
        }
        ColorUtils();
        invalidate();
    }

    public void setDrawerShadow(int i, int i2) {
        setDrawerShadow(ContextCompat.getDrawable(getContext(), i), i2);
    }

    public void setScrimColor(int i) {
        this.IEngagementSignalsCallbackStubProxy = i;
        invalidate();
    }

    @Deprecated
    public void setDrawerListener(DrawerListener drawerListener) {
        List<DrawerListener> list;
        DrawerListener drawerListener2 = this.ICustomTabsServiceDefault;
        if (drawerListener2 != null && drawerListener2 != null && (list = this.Messages_gKt) != null) {
            list.remove(drawerListener2);
        }
        if (drawerListener != null) {
            ColorUtilsCompanion(drawerListener);
        }
        this.ICustomTabsServiceDefault = drawerListener;
    }

    public final void ColorUtilsCompanion(DrawerListener drawerListener) {
        if (drawerListener == null) {
            return;
        }
        if (this.Messages_gKt == null) {
            this.Messages_gKt = new ArrayList();
        }
        this.Messages_gKt.add(drawerListener);
    }

    public void setDrawerLockMode(int i) {
        setDrawerLockMode(i, 3);
        setDrawerLockMode(i, 5);
    }

    public void setDrawerLockMode(int i, int i2) {
        View viewFlutterError;
        int iColorUtils = GravityCompat.ColorUtils(i2, ViewCompat.WakelockPlusApiCompanioncodec2(this));
        if (i2 == 3) {
            this.IEngagementSignalsCallback = i;
        } else if (i2 == 5) {
            this.ICustomTabsService_Parcel = i;
        } else if (i2 == 8388611) {
            this.ICustomTabsServiceStubProxy = i;
        } else if (i2 == 8388613) {
            this.IEngagementSignalsCallbackDefault = i;
        }
        if (i != 0) {
            ViewDragHelper viewDragHelper = iColorUtils == 3 ? this.ColorUtils : this.ToggleMessage;
            viewDragHelper.ColorUtils = -1;
            viewDragHelper.FlutterError();
            VelocityTracker velocityTracker = viewDragHelper.WakelockPlusApiCodec;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                viewDragHelper.WakelockPlusApiCodec = null;
            }
        }
        if (i != 1) {
            if (i != 2 || (viewFlutterError = FlutterError(iColorUtils)) == null) {
                return;
            }
            ColorUtils(viewFlutterError, true);
            return;
        }
        View viewFlutterError2 = FlutterError(iColorUtils);
        if (viewFlutterError2 != null) {
            IsEnabledMessage(viewFlutterError2, true);
        }
    }

    public void setDrawerLockMode(int i, View view) {
        if (!Messages_gKt(view)) {
            StringBuilder sb = new StringBuilder("View ");
            sb.append(view);
            sb.append(" is not a drawer with appropriate layout_gravity");
            throw new IllegalArgumentException(sb.toString());
        }
        setDrawerLockMode(i, ((LayoutParams) view.getLayoutParams()).ColorUtilsCompanion);
    }

    public final int IsEnabledMessage(int i) {
        int iWakelockPlusApiCompanioncodec2 = ViewCompat.WakelockPlusApiCompanioncodec2(this);
        if (i == 3) {
            int i2 = this.IEngagementSignalsCallback;
            if (i2 != 3) {
                return i2;
            }
            int i3 = iWakelockPlusApiCompanioncodec2 == 0 ? this.ICustomTabsServiceStubProxy : this.IEngagementSignalsCallbackDefault;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.ICustomTabsService_Parcel;
            if (i4 != 3) {
                return i4;
            }
            int i5 = iWakelockPlusApiCompanioncodec2 == 0 ? this.IEngagementSignalsCallbackDefault : this.ICustomTabsServiceStubProxy;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.ICustomTabsServiceStubProxy;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iWakelockPlusApiCompanioncodec2 == 0 ? this.IEngagementSignalsCallback : this.ICustomTabsService_Parcel;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.IEngagementSignalsCallbackDefault;
        if (i8 != 3) {
            return i8;
        }
        int i9 = iWakelockPlusApiCompanioncodec2 == 0 ? this.ICustomTabsService_Parcel : this.IEngagementSignalsCallback;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    public final int FlutterError(View view) {
        if (!Messages_gKt(view)) {
            StringBuilder sb = new StringBuilder("View ");
            sb.append(view);
            sb.append(" is not a drawer");
            throw new IllegalArgumentException(sb.toString());
        }
        return IsEnabledMessage(((LayoutParams) view.getLayoutParams()).ColorUtilsCompanion);
    }

    public void setDrawerTitle(int i, CharSequence charSequence) {
        int iColorUtils = GravityCompat.ColorUtils(i, ViewCompat.WakelockPlusApiCompanioncodec2(this));
        if (iColorUtils == 3) {
            this.WakelockPlusApi = charSequence;
        } else if (iColorUtils == 5) {
            this.ToggleMessageCompanion = charSequence;
        }
    }

    void IsEnabledMessageCompanion(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((!z && !Messages_gKt(childAt)) || (z && childAt == view)) {
                ViewCompat.WakelockPlusApi(childAt, 1);
            } else {
                ViewCompat.WakelockPlusApi(childAt, 4);
            }
        }
    }

    void IsEnabledMessage(View view) {
        ViewCompat.ColorUtilsCompanion(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ToggleMessage.FlutterError());
        if (!IsEnabledMessageCompanion(view) || FlutterError(view) == 2) {
            return;
        }
        ViewCompat.ColorUtilsCompanion(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ToggleMessage, null, this.ArtificialStackFrames);
    }

    final void ColorUtilsCompanion(float f) {
        List<DrawerListener> list = this.Messages_gKt;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.Messages_gKt.get(size).IsEnabledMessage(f);
            }
        }
    }

    static float ColorUtilsCompanion(View view) {
        return ((LayoutParams) view.getLayoutParams()).ColorUtils;
    }

    private View ColorUtilsCompanion() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).IsEnabledMessage & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View FlutterError(int i) {
        int iColorUtils = GravityCompat.ColorUtils(i, ViewCompat.WakelockPlusApiCompanioncodec2(this));
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((GravityCompat.ColorUtils(((LayoutParams) childAt.getLayoutParams()).ColorUtilsCompanion, ViewCompat.WakelockPlusApiCompanioncodec2(this)) & 7) == (iColorUtils & 7)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.ICustomTabsCallbackDefault = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ICustomTabsCallbackDefault = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        String hexString;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z = this.ICustomTabsCallbackStubProxy != null && ViewCompat.ToggleMessageCompanion(this);
        int iWakelockPlusApiCompanioncodec2 = ViewCompat.WakelockPlusApiCompanioncodec2(this);
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int iColorUtils = GravityCompat.ColorUtils(layoutParams.ColorUtilsCompanion, iWakelockPlusApiCompanioncodec2);
                    if (ViewCompat.ToggleMessageCompanion(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.ICustomTabsCallbackStubProxy;
                        if (iColorUtils == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iColorUtils == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.ICustomTabsCallbackStubProxy;
                        if (iColorUtils == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iColorUtils == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        layoutParams.leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        layoutParams.topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        layoutParams.rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        layoutParams.bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (((LayoutParams) childAt.getLayoutParams()).ColorUtilsCompanion == 0) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - layoutParams.leftMargin) - layoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - layoutParams.topMargin) - layoutParams.bottomMargin, 1073741824));
                } else {
                    if (!Messages_gKt(childAt)) {
                        StringBuilder sb = new StringBuilder("Child ");
                        sb.append(childAt);
                        sb.append(" at index ");
                        sb.append(i3);
                        sb.append(" does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (WakelockPlusApiCompanion) {
                        float fWakelockPlusApi = ViewCompat.WakelockPlusApi(childAt);
                        float f = this._CREATION;
                        if (fWakelockPlusApi != f) {
                            ViewCompat.ColorUtils(childAt, f);
                        }
                    }
                    int iColorUtils2 = GravityCompat.ColorUtils(((LayoutParams) childAt.getLayoutParams()).ColorUtilsCompanion, ViewCompat.WakelockPlusApiCompanioncodec2(this));
                    int i4 = iColorUtils2 & 7;
                    boolean z4 = i4 == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        StringBuilder sb2 = new StringBuilder("Child drawer has absolute gravity ");
                        if ((iColorUtils2 & 3) == 3) {
                            hexString = "LEFT";
                        } else {
                            hexString = (iColorUtils2 & 5) == 5 ? "RIGHT" : Integer.toHexString(i4);
                        }
                        sb2.append(hexString);
                        sb2.append(" but this DrawerLayout already has a drawer view along that edge");
                        throw new IllegalStateException(sb2.toString());
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(getChildMeasureSpec(i, this.ICustomTabsServiceStub + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), getChildMeasureSpec(i2, layoutParams.topMargin + layoutParams.bottomMargin, layoutParams.height));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        boolean z2 = true;
        this.ICustomTabsCallback = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (((LayoutParams) childAt.getLayoutParams()).ColorUtilsCompanion == 0) {
                    childAt.layout(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.leftMargin + childAt.getMeasuredWidth(), layoutParams.topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (FlutterError(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.ColorUtils * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i6 - r11) / f3;
                        i5 = i6 - ((int) (layoutParams.ColorUtils * f3));
                    }
                    boolean z3 = f != layoutParams.ColorUtils ? z2 : false;
                    int i8 = layoutParams.ColorUtilsCompanion & 112;
                    if (i8 == 16) {
                        int i9 = i4 - i2;
                        int i10 = (i9 - measuredHeight) / 2;
                        if (i10 < layoutParams.topMargin) {
                            i10 = layoutParams.topMargin;
                        } else if (i10 + measuredHeight > i9 - layoutParams.bottomMargin) {
                            i10 = (i9 - layoutParams.bottomMargin) - measuredHeight;
                        }
                        childAt.layout(i5, i10, measuredWidth + i5, measuredHeight + i10);
                    } else if (i8 != 80) {
                        childAt.layout(i5, layoutParams.topMargin, measuredWidth + i5, layoutParams.topMargin + measuredHeight);
                    } else {
                        int i11 = i4 - i2;
                        childAt.layout(i5, (i11 - layoutParams.bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i11 - layoutParams.bottomMargin);
                    }
                    if (z3) {
                        LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                        if (f != layoutParams2.ColorUtils) {
                            layoutParams2.ColorUtils = f;
                            ColorUtilsCompanion(f);
                        }
                    }
                    int i12 = layoutParams.ColorUtils > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i12) {
                        childAt.setVisibility(i12);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (WakelockPlusApiCodec && (rootWindowInsets = getRootWindowInsets()) != null) {
            Insets insetsWakelockPlusApiCompanion = WindowInsetsCompat.ColorUtilsCompanion(rootWindowInsets).WakelockPlusApiCompanion();
            ViewDragHelper viewDragHelper = this.ColorUtils;
            viewDragHelper.ColorUtilsCompanion = Math.max(viewDragHelper.IsEnabledMessageCompanion, insetsWakelockPlusApiCompanion.IsEnabledMessageCompanion);
            ViewDragHelper viewDragHelper2 = this.ToggleMessage;
            viewDragHelper2.ColorUtilsCompanion = Math.max(viewDragHelper2.IsEnabledMessageCompanion, insetsWakelockPlusApiCompanion.FlutterError);
        }
        this.ICustomTabsCallback = false;
        this.ICustomTabsCallbackDefault = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.ICustomTabsCallback) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i).getLayoutParams()).ColorUtils);
        }
        this.IPostMessageServiceDefault = fMax;
        boolean zColorUtils = this.ColorUtils.ColorUtils();
        boolean zColorUtils2 = this.ToggleMessage.ColorUtils();
        if (zColorUtils || zColorUtils2) {
            ViewCompat.IPostMessageServiceStubProxy(this);
        }
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.ITrustedWebActivityServiceDefault = drawable;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.ITrustedWebActivityServiceDefault = i != 0 ? ContextCompat.getDrawable(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.ITrustedWebActivityServiceDefault = new ColorDrawable(i);
        invalidate();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        ColorUtils();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.CoroutineDebuggingKt || this.ITrustedWebActivityServiceDefault == null) {
            return;
        }
        Object obj = this.ICustomTabsCallbackStubProxy;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.ITrustedWebActivityServiceDefault.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.ITrustedWebActivityServiceDefault.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        int i = 0;
        boolean z = ((LayoutParams) view.getLayoutParams()).ColorUtilsCompanion == 0;
        int width = getWidth();
        int iSave = canvas.save();
        if (z) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && Messages_gKt(childAt) && childAt.getHeight() >= height) {
                    if (FlutterError(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.IPostMessageServiceDefault;
        if (f > 0.0f && z) {
            this.IPostMessageService.setColor((this.IEngagementSignalsCallbackStubProxy & FlexItem.MAX_SIZE) | (((int) ((((-16777216) & r2) >>> 24) * f)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.IPostMessageService);
        } else if (this.ITrustedWebActivityCallbackDefault != null && FlutterError(view, 3)) {
            int intrinsicWidth = this.ITrustedWebActivityCallbackDefault.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.ColorUtils.ColorUtilsCompanion, 1.0f));
            this.ITrustedWebActivityCallbackDefault.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.ITrustedWebActivityCallbackDefault.setAlpha((int) (fMax * 255.0f));
            this.ITrustedWebActivityCallbackDefault.draw(canvas);
        } else if (this.IPostMessageServiceStub != null && FlutterError(view, 5)) {
            int intrinsicWidth2 = this.IPostMessageServiceStub.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.ToggleMessage.ColorUtilsCompanion, 1.0f));
            this.IPostMessageServiceStub.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.IPostMessageServiceStub.setAlpha((int) (fMax2 * 255.0f));
            this.IPostMessageServiceStub.draw(canvas);
        }
        return zDrawChild;
    }

    static boolean Messages_gKt(View view) {
        int iColorUtils = GravityCompat.ColorUtils(((LayoutParams) view.getLayoutParams()).ColorUtilsCompanion, ViewCompat.WakelockPlusApiCompanioncodec2(view));
        return ((iColorUtils & 3) == 0 && (iColorUtils & 5) == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r0 = r10.getActionMasked()
            androidx.customview.widget.ViewDragHelper r1 = r9.ColorUtils
            boolean r1 = r1.IsEnabledMessageCompanion(r10)
            androidx.customview.widget.ViewDragHelper r2 = r9.ToggleMessage
            boolean r2 = r2.IsEnabledMessageCompanion(r10)
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L6c
            if (r0 == r4) goto L65
            r10 = 2
            if (r0 == r10) goto L1d
            r10 = 3
            if (r0 == r10) goto L65
            goto L6a
        L1d:
            androidx.customview.widget.ViewDragHelper r10 = r9.ColorUtils
            float[] r0 = r10.Messages_gKt
            int r0 = r0.length
            r5 = r3
        L23:
            if (r5 >= r0) goto L6a
            int r6 = r10.WakelockPlusApiCompanioncodec2
            int r7 = r4 << r5
            r6 = r6 & r7
            if (r6 != 0) goto L2e
            r6 = r3
            goto L2f
        L2e:
            r6 = r4
        L2f:
            if (r6 != 0) goto L32
            goto L62
        L32:
            float[] r6 = r10.ToggleMessageCompanion
            r6 = r6[r5]
            float[] r7 = r10.Messages_gKt
            r7 = r7[r5]
            float r6 = r6 - r7
            float[] r7 = r10.ToggleMessage
            r7 = r7[r5]
            float[] r8 = r10.WakelockPlusApiCompanion
            r8 = r8[r5]
            float r7 = r7 - r8
            int r8 = r10.ArtificialStackFrames
            float r6 = r6 * r6
            float r7 = r7 * r7
            float r6 = r6 + r7
            int r8 = r8 * r8
            float r7 = (float) r8
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L62
            androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback r10 = r9.ICustomTabsCallbackStub
            androidx.drawerlayout.widget.DrawerLayout r0 = androidx.drawerlayout.widget.DrawerLayout.this
            java.lang.Runnable r10 = r10.IsEnabledMessage
            r0.removeCallbacks(r10)
            androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback r10 = r9.IEngagementSignalsCallback_Parcel
            androidx.drawerlayout.widget.DrawerLayout r0 = androidx.drawerlayout.widget.DrawerLayout.this
            java.lang.Runnable r10 = r10.IsEnabledMessage
            r0.removeCallbacks(r10)
            goto L6a
        L62:
            int r5 = r5 + 1
            goto L23
        L65:
            r9.FlutterError(r4)
            r9.IsEnabledMessageCompanion = r3
        L6a:
            r10 = r3
            goto L98
        L6c:
            float r0 = r10.getX()
            float r10 = r10.getY()
            r9.ICustomTabsService = r0
            r9.ICustomTabsCallback_Parcel = r10
            float r5 = r9.IPostMessageServiceDefault
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L95
            androidx.customview.widget.ViewDragHelper r5 = r9.ColorUtils
            int r0 = (int) r0
            int r10 = (int) r10
            android.view.View r10 = r5.ColorUtilsCompanion(r0, r10)
            if (r10 == 0) goto L95
            android.view.ViewGroup$LayoutParams r10 = r10.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$LayoutParams r10 = (androidx.drawerlayout.widget.DrawerLayout.LayoutParams) r10
            int r10 = r10.ColorUtilsCompanion
            if (r10 != 0) goto L95
            r10 = r4
            goto L96
        L95:
            r10 = r3
        L96:
            r9.IsEnabledMessageCompanion = r3
        L98:
            r0 = r1 | r2
            if (r0 != 0) goto Lbb
            if (r10 != 0) goto Lbb
            int r10 = r9.getChildCount()
            r0 = r3
        La3:
            if (r0 >= r10) goto Lb7
            android.view.View r1 = r9.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$LayoutParams r1 = (androidx.drawerlayout.widget.DrawerLayout.LayoutParams) r1
            boolean r1 = r1.FlutterError
            if (r1 == 0) goto Lb4
            goto Lbb
        Lb4:
            int r0 = r0 + 1
            goto La3
        Lb7:
            boolean r10 = r9.IsEnabledMessageCompanion
            if (r10 == 0) goto Lbc
        Lbb:
            r3 = r4
        Lbc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.IPostMessageServiceDefault <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x2 = motionEvent.getX();
        float y = motionEvent.getY();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return false;
            }
            View childAt = getChildAt(childCount);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Rect();
            }
            childAt.getHitRect(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains((int) x2, (int) y) && ((LayoutParams) childAt.getLayoutParams()).ColorUtilsCompanion != 0) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this._BOUNDARY == null) {
                            this._BOUNDARY = new Matrix();
                        }
                        matrix.invert(this._BOUNDARY);
                        motionEventObtain.transform(this._BOUNDARY);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.customview.widget.ViewDragHelper r0 = r6.ColorUtils
            r0.ColorUtilsCompanion(r7)
            androidx.customview.widget.ViewDragHelper r0 = r6.ToggleMessage
            r0.ColorUtilsCompanion(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L60
            if (r0 == r1) goto L1f
            r7 = 3
            if (r0 != r7) goto L6e
            r6.FlutterError(r1)
            r6.IsEnabledMessageCompanion = r2
            goto L6e
        L1f:
            float r0 = r7.getX()
            float r7 = r7.getY()
            androidx.customview.widget.ViewDragHelper r3 = r6.ColorUtils
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.ColorUtilsCompanion(r4, r5)
            if (r3 == 0) goto L5b
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$LayoutParams r3 = (androidx.drawerlayout.widget.DrawerLayout.LayoutParams) r3
            int r3 = r3.ColorUtilsCompanion
            if (r3 != 0) goto L5b
            float r3 = r6.ICustomTabsService
            float r0 = r0 - r3
            float r3 = r6.ICustomTabsCallback_Parcel
            float r7 = r7 - r3
            androidx.customview.widget.ViewDragHelper r3 = r6.ColorUtils
            int r3 = r3.ArtificialStackFrames
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5b
            android.view.View r7 = r6.ColorUtilsCompanion()
            if (r7 == 0) goto L5b
            int r7 = r6.FlutterError(r7)
            r0 = 2
            if (r7 != r0) goto L5c
        L5b:
            r2 = r1
        L5c:
            r6.FlutterError(r2)
            goto L6e
        L60:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.ICustomTabsService = r0
            r6.ICustomTabsCallback_Parcel = r7
            r6.IsEnabledMessageCompanion = r2
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            FlutterError(true);
        }
    }

    private void FlutterError(boolean z) {
        boolean zColorUtilsCompanion;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (Messages_gKt(childAt) && (!z || layoutParams.FlutterError)) {
                int width = childAt.getWidth();
                if (FlutterError(childAt, 3)) {
                    zColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(childAt, -width, childAt.getTop());
                } else {
                    zColorUtilsCompanion = this.ToggleMessage.ColorUtilsCompanion(childAt, getWidth(), childAt.getTop());
                }
                z2 |= zColorUtilsCompanion;
                layoutParams.FlutterError = false;
            }
        }
        ViewDragCallback viewDragCallback = this.ICustomTabsCallbackStub;
        DrawerLayout.this.removeCallbacks(viewDragCallback.IsEnabledMessage);
        ViewDragCallback viewDragCallback2 = this.IEngagementSignalsCallback_Parcel;
        DrawerLayout.this.removeCallbacks(viewDragCallback2.IsEnabledMessage);
        if (z2) {
            invalidate();
        }
    }

    private void ColorUtils(View view, boolean z) {
        if (!Messages_gKt(view)) {
            StringBuilder sb = new StringBuilder("View ");
            sb.append(view);
            sb.append(" is not a sliding drawer");
            throw new IllegalArgumentException(sb.toString());
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.ICustomTabsCallbackDefault) {
            layoutParams.ColorUtils = 1.0f;
            layoutParams.IsEnabledMessage = 1;
            IsEnabledMessageCompanion(view, true);
            IsEnabledMessage(view);
        } else {
            layoutParams.IsEnabledMessage |= 2;
            if (FlutterError(view, 3)) {
                this.ColorUtils.ColorUtilsCompanion(view, 0, view.getTop());
            } else {
                this.ToggleMessage.ColorUtilsCompanion(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void ColorUtils(int i) {
        String hexString;
        View viewFlutterError = FlutterError(i);
        if (viewFlutterError == null) {
            StringBuilder sb = new StringBuilder("No drawer view found with gravity ");
            if ((i & 3) == 3) {
                hexString = "LEFT";
            } else {
                hexString = (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
            }
            sb.append(hexString);
            throw new IllegalArgumentException(sb.toString());
        }
        ColorUtils(viewFlutterError, true);
    }

    public final void IsEnabledMessage(View view, boolean z) {
        if (!Messages_gKt(view)) {
            StringBuilder sb = new StringBuilder("View ");
            sb.append(view);
            sb.append(" is not a sliding drawer");
            throw new IllegalArgumentException(sb.toString());
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.ICustomTabsCallbackDefault) {
            layoutParams.ColorUtils = 0.0f;
            layoutParams.IsEnabledMessage = 0;
        } else {
            layoutParams.IsEnabledMessage |= 4;
            if (FlutterError(view, 3)) {
                this.ColorUtils.ColorUtilsCompanion(view, -view.getWidth(), view.getTop());
            } else {
                this.ToggleMessage.ColorUtilsCompanion(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void IsEnabledMessageCompanion(int i) {
        String hexString;
        View viewFlutterError = FlutterError(i);
        if (viewFlutterError == null) {
            StringBuilder sb = new StringBuilder("No drawer view found with gravity ");
            if ((i & 3) == 3) {
                hexString = "LEFT";
            } else {
                hexString = (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
            }
            sb.append(hexString);
            throw new IllegalArgumentException(sb.toString());
        }
        IsEnabledMessage(viewFlutterError, true);
    }

    public static boolean IsEnabledMessageCompanion(View view) {
        if (Messages_gKt(view)) {
            return (((LayoutParams) view.getLayoutParams()).IsEnabledMessage & 1) == 1;
        }
        StringBuilder sb = new StringBuilder("View ");
        sb.append(view);
        sb.append(" is not a drawer");
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean ToggleMessage(View view) {
        if (Messages_gKt(view)) {
            return ((LayoutParams) view.getLayoutParams()).ColorUtils > 0.0f;
        }
        StringBuilder sb = new StringBuilder("View ");
        sb.append(view);
        sb.append(" is not a drawer");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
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

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (Messages_gKt(childAt)) {
                if (IsEnabledMessageCompanion(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            } else {
                this.IEngagementSignalsCallbackStub.add(childAt);
            }
        }
        if (!z) {
            int size = this.IEngagementSignalsCallbackStub.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = this.IEngagementSignalsCallbackStub.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.IEngagementSignalsCallbackStub.clear();
    }

    final View IsEnabledMessage() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (Messages_gKt(childAt) && ToggleMessage(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            View viewIsEnabledMessage = IsEnabledMessage();
            if (viewIsEnabledMessage != null && FlutterError(viewIsEnabledMessage) == 0) {
                FlutterError(false);
            }
            return viewIsEnabledMessage != null;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewFlutterError;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.openDrawerGravity != 0 && (viewFlutterError = FlutterError(savedState.openDrawerGravity)) != null) {
            ColorUtils(viewFlutterError, true);
        }
        if (savedState.lockModeLeft != 3) {
            setDrawerLockMode(savedState.lockModeLeft, 3);
        }
        if (savedState.lockModeRight != 3) {
            setDrawerLockMode(savedState.lockModeRight, 5);
        }
        if (savedState.lockModeStart != 3) {
            setDrawerLockMode(savedState.lockModeStart, 8388611);
        }
        if (savedState.lockModeEnd != 3) {
            setDrawerLockMode(savedState.lockModeEnd, 8388613);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            boolean z = layoutParams.IsEnabledMessage == 1;
            boolean z2 = layoutParams.IsEnabledMessage == 2;
            if (z || z2) {
                savedState.openDrawerGravity = layoutParams.ColorUtilsCompanion;
                break;
            }
        }
        savedState.lockModeLeft = this.IEngagementSignalsCallback;
        savedState.lockModeRight = this.ICustomTabsService_Parcel;
        savedState.lockModeStart = this.ICustomTabsServiceStubProxy;
        savedState.lockModeEnd = this.IEngagementSignalsCallbackDefault;
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (ColorUtilsCompanion() != null || Messages_gKt(view)) {
            ViewCompat.WakelockPlusApi(view, 4);
        } else {
            ViewCompat.WakelockPlusApi(view, 1);
        }
        if (ColorUtilsCompanion) {
            return;
        }
        ViewCompat.ColorUtils(view, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    static boolean ColorUtils(View view) {
        return (ViewCompat.ArtificialStackFrames(view) == 4 || ViewCompat.ArtificialStackFrames(view) == 2) ? false : true;
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.drawerlayout.widget.DrawerLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int lockModeEnd;
        int lockModeLeft;
        int lockModeRight;
        int lockModeStart;
        int openDrawerGravity;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.openDrawerGravity = 0;
            this.openDrawerGravity = parcel.readInt();
            this.lockModeLeft = parcel.readInt();
            this.lockModeRight = parcel.readInt();
            this.lockModeStart = parcel.readInt();
            this.lockModeEnd = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.openDrawerGravity = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.openDrawerGravity);
            parcel.writeInt(this.lockModeLeft);
            parcel.writeInt(this.lockModeRight);
            parcel.writeInt(this.lockModeStart);
            parcel.writeInt(this.lockModeEnd);
        }
    }

    class ViewDragCallback extends ViewDragHelper.Callback {
        final int ColorUtils;
        ViewDragHelper FlutterError;
        final Runnable IsEnabledMessage = new Runnable() { // from class: androidx.drawerlayout.widget.DrawerLayout.ViewDragCallback.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFlutterError;
                int width;
                ViewDragCallback viewDragCallback = ViewDragCallback.this;
                int i = viewDragCallback.FlutterError.ColorUtilsCompanion;
                boolean z = viewDragCallback.ColorUtils == 3;
                if (z) {
                    viewFlutterError = DrawerLayout.this.FlutterError(3);
                    width = (viewFlutterError != null ? -viewFlutterError.getWidth() : 0) + i;
                } else {
                    viewFlutterError = DrawerLayout.this.FlutterError(5);
                    width = DrawerLayout.this.getWidth() - i;
                }
                if (viewFlutterError != null) {
                    if (((!z || viewFlutterError.getLeft() >= width) && (z || viewFlutterError.getLeft() <= width)) || DrawerLayout.this.FlutterError(viewFlutterError) != 0) {
                        return;
                    }
                    LayoutParams layoutParams = (LayoutParams) viewFlutterError.getLayoutParams();
                    viewDragCallback.FlutterError.ColorUtilsCompanion(viewFlutterError, width, viewFlutterError.getTop());
                    layoutParams.FlutterError = true;
                    DrawerLayout.this.invalidate();
                    viewDragCallback.ColorUtilsCompanion();
                    DrawerLayout drawerLayout = DrawerLayout.this;
                    if (drawerLayout.IsEnabledMessageCompanion) {
                        return;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        drawerLayout.getChildAt(i2).dispatchTouchEvent(motionEventObtain);
                    }
                    motionEventObtain.recycle();
                    drawerLayout.IsEnabledMessageCompanion = true;
                }
            }
        };

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean onEdgeLock(int i) {
            return false;
        }

        ViewDragCallback(int i) {
            this.ColorUtils = i;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            return DrawerLayout.Messages_gKt(view) && DrawerLayout.this.FlutterError(view, this.ColorUtils) && DrawerLayout.this.FlutterError(view) == 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            float width = (DrawerLayout.this.FlutterError(view, 3) ? i + r3 : DrawerLayout.this.getWidth() - i) / view.getWidth();
            DrawerLayout drawerLayout = DrawerLayout.this;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (width != layoutParams.ColorUtils) {
                layoutParams.ColorUtils = width;
                drawerLayout.ColorUtilsCompanion(width);
            }
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewCaptured(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).FlutterError = false;
            ColorUtilsCompanion();
        }

        final void ColorUtilsCompanion() {
            View viewFlutterError = DrawerLayout.this.FlutterError(this.ColorUtils == 3 ? 5 : 3);
            if (viewFlutterError != null) {
                DrawerLayout.this.IsEnabledMessage(viewFlutterError, true);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            int i;
            float fColorUtilsCompanion = DrawerLayout.ColorUtilsCompanion(view);
            int width = view.getWidth();
            if (DrawerLayout.this.FlutterError(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && fColorUtilsCompanion > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                i = (f < 0.0f || (f == 0.0f && fColorUtilsCompanion > 0.5f)) ? width2 - width : width2;
            }
            this.FlutterError.ColorUtils(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeTouched(int i, int i2) {
            DrawerLayout.this.postDelayed(this.IsEnabledMessage, 160L);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeDragStarted(int i, int i2) {
            View viewFlutterError;
            if ((i & 1) == 1) {
                viewFlutterError = DrawerLayout.this.FlutterError(3);
            } else {
                viewFlutterError = DrawerLayout.this.FlutterError(5);
            }
            if (viewFlutterError == null || DrawerLayout.this.FlutterError(viewFlutterError) != 0) {
                return;
            }
            this.FlutterError.IsEnabledMessage(viewFlutterError, i2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            if (DrawerLayout.Messages_gKt(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            if (DrawerLayout.this.FlutterError(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            int i2;
            View rootView;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View view = this.FlutterError.FlutterError;
            int i3 = drawerLayout.ColorUtils.IsEnabledMessage;
            int i4 = drawerLayout.ToggleMessage.IsEnabledMessage;
            if (i3 == 1 || i4 == 1) {
                i2 = 1;
            } else {
                i2 = 2;
                if (i3 != 2 && i4 != 2) {
                    i2 = 0;
                }
            }
            if (view != null && i == 0) {
                LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                if (layoutParams.ColorUtils == 0.0f) {
                    LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                    if ((layoutParams2.IsEnabledMessage & 1) == 1) {
                        layoutParams2.IsEnabledMessage = 0;
                        List<DrawerListener> list = drawerLayout.Messages_gKt;
                        if (list != null) {
                            for (int size = list.size() - 1; size >= 0; size--) {
                                drawerLayout.Messages_gKt.get(size).ColorUtilsCompanion(view);
                            }
                        }
                        drawerLayout.IsEnabledMessageCompanion(view, false);
                        drawerLayout.IsEnabledMessage(view);
                        if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                            rootView.sendAccessibilityEvent(32);
                        }
                    }
                } else if (layoutParams.ColorUtils == 1.0f) {
                    LayoutParams layoutParams3 = (LayoutParams) view.getLayoutParams();
                    if ((layoutParams3.IsEnabledMessage & 1) == 0) {
                        layoutParams3.IsEnabledMessage = 1;
                        List<DrawerListener> list2 = drawerLayout.Messages_gKt;
                        if (list2 != null) {
                            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                                drawerLayout.Messages_gKt.get(size2).ColorUtils(view);
                            }
                        }
                        drawerLayout.IsEnabledMessageCompanion(view, true);
                        drawerLayout.IsEnabledMessage(view);
                        if (drawerLayout.hasWindowFocus()) {
                            drawerLayout.sendAccessibilityEvent(32);
                        }
                    }
                }
            }
            if (i2 != drawerLayout.FlutterError) {
                drawerLayout.FlutterError = i2;
                List<DrawerListener> list3 = drawerLayout.Messages_gKt;
                if (list3 != null) {
                    for (int size3 = list3.size() - 1; size3 >= 0; size3--) {
                        drawerLayout.Messages_gKt.get(size3);
                    }
                }
            }
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        float ColorUtils;
        public int ColorUtilsCompanion;
        boolean FlutterError;
        int IsEnabledMessage;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ColorUtilsCompanion = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.IsEnabledMessage);
            this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams() {
            super(-1, -1);
            this.ColorUtilsCompanion = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.ColorUtilsCompanion = 0;
            this.ColorUtilsCompanion = layoutParams.ColorUtilsCompanion;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ColorUtilsCompanion = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.ColorUtilsCompanion = 0;
        }
    }

    class AccessibilityDelegate extends AccessibilityDelegateCompat {
        private final Rect IsEnabledMessageCompanion = new Rect();

        AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (DrawerLayout.ColorUtilsCompanion) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            } else {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatColorUtils = AccessibilityNodeInfoCompat.ColorUtils(accessibilityNodeInfoCompat);
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompatColorUtils);
                accessibilityNodeInfoCompat.ColorUtils(view);
                Object objCoroutineDebuggingKt = ViewCompat.CoroutineDebuggingKt(view);
                if (objCoroutineDebuggingKt instanceof View) {
                    accessibilityNodeInfoCompat.FlutterError((View) objCoroutineDebuggingKt);
                }
                Rect rect = this.IsEnabledMessageCompanion;
                accessibilityNodeInfoCompatColorUtils.FlutterError(rect);
                accessibilityNodeInfoCompat.IsEnabledMessage(rect);
                accessibilityNodeInfoCompat.ICustomTabsCallback(accessibilityNodeInfoCompatColorUtils.IEngagementSignalsCallbackStub());
                accessibilityNodeInfoCompat.ToggleMessageCompanion(accessibilityNodeInfoCompatColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0());
                accessibilityNodeInfoCompat.IsEnabledMessage(accessibilityNodeInfoCompatColorUtils.FlutterError());
                accessibilityNodeInfoCompat.ColorUtilsCompanion(accessibilityNodeInfoCompatColorUtils.ToggleMessage());
                accessibilityNodeInfoCompat.ToggleMessage(accessibilityNodeInfoCompatColorUtils.ICustomTabsCallbackStub());
                accessibilityNodeInfoCompat.WakelockPlusApiCompanionExternalSyntheticLambda0(accessibilityNodeInfoCompatColorUtils.ICustomTabsServiceStub());
                accessibilityNodeInfoCompat.IsEnabledMessage(accessibilityNodeInfoCompatColorUtils.ICustomTabsCallback());
                accessibilityNodeInfoCompat.ICustomTabsCallbackDefault(accessibilityNodeInfoCompatColorUtils.IPostMessageServiceDefault());
                accessibilityNodeInfoCompat.ColorUtils(accessibilityNodeInfoCompatColorUtils.ColorUtils());
                accessibilityNodeInfoCompatColorUtils.IPostMessageServiceStubProxy();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (DrawerLayout.ColorUtils(childAt)) {
                        accessibilityNodeInfoCompat.IsEnabledMessageCompanion(childAt);
                    }
                }
            }
            accessibilityNodeInfoCompat.IsEnabledMessage("androidx.drawerlayout.widget.DrawerLayout");
            accessibilityNodeInfoCompat.ToggleMessageCompanion(false);
            accessibilityNodeInfoCompat.WakelockPlusApiCompanionExternalSyntheticLambda0(false);
            accessibilityNodeInfoCompat.IsEnabledMessageCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ArtificialStackFrames);
            accessibilityNodeInfoCompat.IsEnabledMessageCompanion(AccessibilityNodeInfoCompat.AccessibilityActionCompat.IsEnabledMessageCompanion);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32) {
                List<CharSequence> text = accessibilityEvent.getText();
                View viewIsEnabledMessage = DrawerLayout.this.IsEnabledMessage();
                if (viewIsEnabledMessage == null) {
                    return true;
                }
                int iColorUtils = GravityCompat.ColorUtils(((LayoutParams) viewIsEnabledMessage.getLayoutParams()).ColorUtilsCompanion, ViewCompat.WakelockPlusApiCompanioncodec2(DrawerLayout.this));
                DrawerLayout drawerLayout = DrawerLayout.this;
                int iColorUtils2 = GravityCompat.ColorUtils(iColorUtils, ViewCompat.WakelockPlusApiCompanioncodec2(drawerLayout));
                CharSequence charSequence = iColorUtils2 == 3 ? drawerLayout.WakelockPlusApi : iColorUtils2 == 5 ? drawerLayout.ToggleMessageCompanion : null;
                if (charSequence == null) {
                    return true;
                }
                text.add(charSequence);
                return true;
            }
            return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.ColorUtilsCompanion || DrawerLayout.ColorUtils(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    static final class ChildAccessibilityDelegate extends AccessibilityDelegateCompat {
        ChildAccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            if (DrawerLayout.ColorUtils(view)) {
                return;
            }
            accessibilityNodeInfoCompat.FlutterError((View) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtils() {
        /*
            r3 = this;
            boolean r0 = androidx.drawerlayout.widget.DrawerLayout.WakelockPlusApiCompanion
            if (r0 == 0) goto L5
            return
        L5:
            int r0 = androidx.core.view.ViewCompat.WakelockPlusApiCompanioncodec2(r3)
            if (r0 != 0) goto L1d
            android.graphics.drawable.Drawable r1 = r3.ITrustedWebActivityService
            if (r1 == 0) goto L2f
            if (r1 == 0) goto L1a
            boolean r2 = androidx.core.graphics.drawable.DrawableCompat.WakelockPlusApiCompanion(r1)
            if (r2 == 0) goto L1a
            androidx.core.graphics.drawable.DrawableCompat.IsEnabledMessageCompanion(r1, r0)
        L1a:
            android.graphics.drawable.Drawable r0 = r3.ITrustedWebActivityService
            goto L31
        L1d:
            android.graphics.drawable.Drawable r1 = r3.ITrustedWebActivityCallback
            if (r1 == 0) goto L2f
            if (r1 == 0) goto L2c
            boolean r2 = androidx.core.graphics.drawable.DrawableCompat.WakelockPlusApiCompanion(r1)
            if (r2 == 0) goto L2c
            androidx.core.graphics.drawable.DrawableCompat.IsEnabledMessageCompanion(r1, r0)
        L2c:
            android.graphics.drawable.Drawable r0 = r3.ITrustedWebActivityCallback
            goto L31
        L2f:
            android.graphics.drawable.Drawable r0 = r3.IPostMessageService_Parcel
        L31:
            r3.ITrustedWebActivityCallbackDefault = r0
            int r0 = androidx.core.view.ViewCompat.WakelockPlusApiCompanioncodec2(r3)
            if (r0 != 0) goto L4b
            android.graphics.drawable.Drawable r1 = r3.ITrustedWebActivityCallback
            if (r1 == 0) goto L5d
            if (r1 == 0) goto L48
            boolean r2 = androidx.core.graphics.drawable.DrawableCompat.WakelockPlusApiCompanion(r1)
            if (r2 == 0) goto L48
            androidx.core.graphics.drawable.DrawableCompat.IsEnabledMessageCompanion(r1, r0)
        L48:
            android.graphics.drawable.Drawable r0 = r3.ITrustedWebActivityCallback
            goto L5f
        L4b:
            android.graphics.drawable.Drawable r1 = r3.ITrustedWebActivityService
            if (r1 == 0) goto L5d
            if (r1 == 0) goto L5a
            boolean r2 = androidx.core.graphics.drawable.DrawableCompat.WakelockPlusApiCompanion(r1)
            if (r2 == 0) goto L5a
            androidx.core.graphics.drawable.DrawableCompat.IsEnabledMessageCompanion(r1, r0)
        L5a:
            android.graphics.drawable.Drawable r0 = r3.ITrustedWebActivityService
            goto L5f
        L5d:
            android.graphics.drawable.Drawable r0 = r3.IPostMessageServiceStubProxy
        L5f:
            r3.IPostMessageServiceStub = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.ColorUtils():void");
    }

    final boolean FlutterError(View view, int i) {
        return (GravityCompat.ColorUtils(((LayoutParams) view.getLayoutParams()).ColorUtilsCompanion, ViewCompat.WakelockPlusApiCompanioncodec2(this)) & i) == i;
    }

    @Override // androidx.customview.widget.Openable
    public final void FlutterError() {
        IsEnabledMessageCompanion(8388611);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && IsEnabledMessage() != null) {
            keyEvent.startTracking();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.customview.widget.Openable
    public final void IsEnabledMessageCompanion() {
        ColorUtils(8388611);
    }

    static {
        WakelockPlusApiCodec = Build.VERSION.SDK_INT >= 29;
    }
}
