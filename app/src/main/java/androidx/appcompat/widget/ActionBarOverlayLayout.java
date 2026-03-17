package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.graphics.Insets;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {
    private WindowInsetsCompat ArtificialStackFrames;
    public boolean ColorUtils;
    private DecorToolbar CoroutineDebuggingKt;
    public ActionBarContainer FlutterError;
    private boolean ICustomTabsCallback;
    private final Rect ICustomTabsCallbackDefault;
    private WindowInsetsCompat ICustomTabsCallbackStub;
    private WindowInsetsCompat ICustomTabsCallbackStubProxy;
    private int ICustomTabsCallback_Parcel;
    private final Rect ICustomTabsService;
    private final Rect ICustomTabsServiceDefault;
    private final Rect ICustomTabsServiceStub;
    private WindowInsetsCompat ICustomTabsServiceStubProxy;
    private final NoSystemUiLayoutFlagView ICustomTabsService_Parcel;
    private int IEngagementSignalsCallback;
    private final Rect IEngagementSignalsCallbackDefault;
    private int IEngagementSignalsCallbackStub;
    private final Rect IEngagementSignalsCallbackStubProxy;
    private final NestedScrollingParentHelper IEngagementSignalsCallback_Parcel;
    private Drawable IPostMessageService;
    private final Runnable IPostMessageServiceDefault;
    ViewPropertyAnimator IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private ActionBarVisibilityCallback ToggleMessage;
    private int WakelockPlusApi;
    private final Rect WakelockPlusApiCodec;
    final AnimatorListenerAdapter WakelockPlusApiCompanion;
    private final Runnable WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Rect WakelockPlusApiCompanionExternalSyntheticLambda1;
    private ContentFrameLayout WakelockPlusApiCompanioncodec2;
    private OverScroller _BOUNDARY;
    private boolean _CREATION;
    static final int[] ColorUtilsCompanion = {R.attr.IsEnabledMessageCompanion, android.R.attr.windowContentOverlay};
    private static final WindowInsetsCompat ToggleMessageCompanion = new WindowInsetsCompat.Builder().IsEnabledMessageCompanion(Insets.ColorUtils(0, 1, 0, 1)).IsEnabledMessageCompanion();
    private static final Rect Messages_gKt = new Rect();

    public interface ActionBarVisibilityCallback {
        void ArtificialStackFrames();

        void IsEnabledMessage(int i);

        void ToggleMessageCompanion(boolean z);

        void WakelockPlusApiCodec();

        void WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    static final class NoSystemUiLayoutFlagView extends View {
        @Override // android.view.View
        public final int getWindowSystemUiVisibility() {
            return 0;
        }

        NoSystemUiLayoutFlagView(Context context) {
            super(context);
            setWillNotDraw(true);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IEngagementSignalsCallbackStub = 0;
        this.WakelockPlusApiCodec = new Rect();
        this.ICustomTabsServiceDefault = new Rect();
        this.ICustomTabsCallbackDefault = new Rect();
        this.IEngagementSignalsCallbackStubProxy = new Rect();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Rect();
        this.ICustomTabsServiceStub = new Rect();
        this.ICustomTabsService = new Rect();
        this.IEngagementSignalsCallbackDefault = new Rect();
        this.ArtificialStackFrames = WindowInsetsCompat.ColorUtils;
        this.ICustomTabsCallbackStubProxy = WindowInsetsCompat.ColorUtils;
        this.ICustomTabsCallbackStub = WindowInsetsCompat.ColorUtils;
        this.ICustomTabsServiceStubProxy = WindowInsetsCompat.ColorUtils;
        this.WakelockPlusApiCompanion = new AnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ActionBarOverlayLayout.this.IsEnabledMessage = null;
                ActionBarOverlayLayout.this.IsEnabledMessageCompanion = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ActionBarOverlayLayout.this.IsEnabledMessage = null;
                ActionBarOverlayLayout.this.IsEnabledMessageCompanion = false;
            }
        };
        this.IPostMessageServiceDefault = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.2
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.IsEnabledMessageCompanion();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.IsEnabledMessage = actionBarOverlayLayout.FlutterError.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.WakelockPlusApiCompanion);
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.3
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.IsEnabledMessageCompanion();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.IsEnabledMessage = actionBarOverlayLayout.FlutterError.animate().translationY(-ActionBarOverlayLayout.this.FlutterError.getHeight()).setListener(ActionBarOverlayLayout.this.WakelockPlusApiCompanion);
            }
        };
        FlutterError(context);
        this.IEngagementSignalsCallback_Parcel = new NestedScrollingParentHelper();
        NoSystemUiLayoutFlagView noSystemUiLayoutFlagView = new NoSystemUiLayoutFlagView(context);
        this.ICustomTabsService_Parcel = noSystemUiLayoutFlagView;
        addView(noSystemUiLayoutFlagView);
    }

    private void FlutterError(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(ColorUtilsCompanion);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.IPostMessageService = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this._BOUNDARY = new OverScroller(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IsEnabledMessageCompanion();
    }

    public void setActionBarVisibilityCallback(ActionBarVisibilityCallback actionBarVisibilityCallback) {
        this.ToggleMessage = actionBarVisibilityCallback;
        if (getWindowToken() != null) {
            this.ToggleMessage.IsEnabledMessage(this.IEngagementSignalsCallbackStub);
            int i = this.IEngagementSignalsCallback;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                ViewCompat.ITrustedWebActivityCallbackDefault(this);
            }
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        FlutterError(getContext());
        ViewCompat.ITrustedWebActivityCallbackDefault(this);
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        ToggleMessageCompanion();
        int i2 = this.IEngagementSignalsCallback;
        this.IEngagementSignalsCallback = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.ToggleMessage;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.ToggleMessageCompanion(!z2);
            if (z || !z2) {
                this.ToggleMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
            } else {
                this.ToggleMessage.ArtificialStackFrames();
            }
        }
        if (((i ^ i2) & 256) == 0 || this.ToggleMessage == null) {
            return;
        }
        ViewCompat.ITrustedWebActivityCallbackDefault(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.IEngagementSignalsCallbackStub = i;
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.ToggleMessage;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.IsEnabledMessage(i);
        }
    }

    private static boolean ColorUtilsCompanion(View view, Rect rect, boolean z) {
        boolean z2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.leftMargin != rect.left) {
            layoutParams.leftMargin = rect.left;
            z2 = true;
        } else {
            z2 = false;
        }
        if (layoutParams.topMargin != rect.top) {
            layoutParams.topMargin = rect.top;
            z2 = true;
        }
        if (layoutParams.rightMargin != rect.right) {
            layoutParams.rightMargin = rect.right;
            z2 = true;
        }
        if (!z || layoutParams.bottomMargin == rect.bottom) {
            return z2;
        }
        layoutParams.bottomMargin = rect.bottom;
        return true;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        ToggleMessageCompanion();
        WindowInsetsCompat windowInsetsCompatColorUtilsCompanion = WindowInsetsCompat.ColorUtilsCompanion(windowInsets, this);
        boolean zColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, new Rect(windowInsetsCompatColorUtilsCompanion.Messages_gKt(), windowInsetsCompatColorUtilsCompanion.WakelockPlusApiCodec(), windowInsetsCompatColorUtilsCompanion.WakelockPlusApi(), windowInsetsCompatColorUtilsCompanion.ToggleMessageCompanion()), false);
        ViewCompat.FlutterError(this, windowInsetsCompatColorUtilsCompanion, this.WakelockPlusApiCodec);
        WindowInsetsCompat windowInsetsCompatIsEnabledMessageCompanion = windowInsetsCompatColorUtilsCompanion.IsEnabledMessageCompanion(this.WakelockPlusApiCodec.left, this.WakelockPlusApiCodec.top, this.WakelockPlusApiCodec.right, this.WakelockPlusApiCodec.bottom);
        this.ArtificialStackFrames = windowInsetsCompatIsEnabledMessageCompanion;
        if (!this.ICustomTabsCallbackStubProxy.equals(windowInsetsCompatIsEnabledMessageCompanion)) {
            this.ICustomTabsCallbackStubProxy = this.ArtificialStackFrames;
            zColorUtilsCompanion = true;
        }
        if (!this.ICustomTabsServiceDefault.equals(this.WakelockPlusApiCodec)) {
            this.ICustomTabsServiceDefault.set(this.WakelockPlusApiCodec);
        } else {
            if (zColorUtilsCompanion) {
            }
            return windowInsetsCompatColorUtilsCompanion.ColorUtils().IsEnabledMessage().IsEnabledMessageCompanion().ArtificialStackFrames();
        }
        requestLayout();
        return windowInsetsCompatColorUtilsCompanion.ColorUtils().IsEnabledMessage().IsEnabledMessageCompanion().ArtificialStackFrames();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = layoutParams.leftMargin + paddingLeft;
                int i7 = layoutParams.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.IPostMessageService != null) {
            int bottom = this.FlutterError.getVisibility() == 0 ? (int) (this.FlutterError.getBottom() + this.FlutterError.getTranslationY() + 0.5f) : 0;
            this.IPostMessageService.setBounds(0, bottom, getWidth(), this.IPostMessageService.getIntrinsicHeight() + bottom);
            this.IPostMessageService.draw(canvas);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        onNestedScroll(view, i, i2, i3, i4, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.FlutterError.getVisibility() != 0) {
            return false;
        }
        return this.ICustomTabsCallback;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.ICustomTabsCallback_Parcel + i2;
        this.ICustomTabsCallback_Parcel = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (!this.ICustomTabsCallback || this.IsEnabledMessageCompanion) {
            return;
        }
        if (this.ICustomTabsCallback_Parcel <= this.FlutterError.getHeight()) {
            IsEnabledMessageCompanion();
            postDelayed(this.IPostMessageServiceDefault, 600L);
        } else {
            IsEnabledMessageCompanion();
            postDelayed(this.WakelockPlusApiCompanionExternalSyntheticLambda0, 600L);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.ICustomTabsCallback || !z) {
            return false;
        }
        this._BOUNDARY.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this._BOUNDARY.getFinalY() > this.FlutterError.getHeight()) {
            IsEnabledMessageCompanion();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.run();
        } else {
            IsEnabledMessageCompanion();
            this.IPostMessageServiceDefault.run();
        }
        this.IsEnabledMessageCompanion = true;
        return true;
    }

    private void ToggleMessageCompanion() {
        if (this.WakelockPlusApiCompanioncodec2 == null) {
            this.WakelockPlusApiCompanioncodec2 = (ContentFrameLayout) findViewById(R.id.FlutterError);
            this.FlutterError = (ActionBarContainer) findViewById(R.id.IsEnabledMessage);
            this.CoroutineDebuggingKt = ColorUtils(findViewById(R.id.ColorUtils));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static DecorToolbar ColorUtils(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder("Can't make a decor toolbar out of ");
        sb.append(view.getClass().getSimpleName());
        throw new IllegalStateException(sb.toString());
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.ICustomTabsCallback) {
            this.ICustomTabsCallback = z;
            if (z) {
                return;
            }
            IsEnabledMessageCompanion();
            setActionBarHideOffset(0);
        }
    }

    public void setActionBarHideOffset(int i) {
        IsEnabledMessageCompanion();
        this.FlutterError.setTranslationY(-Math.max(0, Math.min(i, this.FlutterError.getHeight())));
    }

    final void IsEnabledMessageCompanion() {
        removeCallbacks(this.IPostMessageServiceDefault);
        removeCallbacks(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        ViewPropertyAnimator viewPropertyAnimator = this.IsEnabledMessage;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.IsEnabledMessage(callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.ColorUtils(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public final void FlutterError(int i) {
        ToggleMessageCompanion();
        if (i == 2 || i == 5 || i != 109) {
            return;
        }
        setOverlayMode(true);
    }

    public void setIcon(int i) {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.ColorUtils(i);
    }

    public void setIcon(Drawable drawable) {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.IsEnabledMessageCompanion(drawable);
    }

    public void setLogo(int i) {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.IsEnabledMessage(i);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public final boolean ColorUtilsCompanion() {
        ToggleMessageCompanion();
        return this.CoroutineDebuggingKt.FlutterError();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public final boolean WakelockPlusApiCompanion() {
        ToggleMessageCompanion();
        return this.CoroutineDebuggingKt.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public final boolean ColorUtils() {
        ToggleMessageCompanion();
        return this.CoroutineDebuggingKt.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public final boolean ToggleMessage() {
        ToggleMessageCompanion();
        return this.CoroutineDebuggingKt.ArtificialStackFrames();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public final boolean FlutterError() {
        ToggleMessageCompanion();
        return this.CoroutineDebuggingKt.WakelockPlusApiCodec();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setMenuPrepared() {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setMenu(Menu menu, MenuPresenter.Callback callback) {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.IsEnabledMessage(menu, callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public final void IsEnabledMessage() {
        ToggleMessageCompanion();
        this.CoroutineDebuggingKt.ColorUtils();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @Override // android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        NestedScrollingParentHelper nestedScrollingParentHelper = this.IEngagementSignalsCallback_Parcel;
        return nestedScrollingParentHelper.IsEnabledMessageCompanion | nestedScrollingParentHelper.ColorUtilsCompanion;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.IEngagementSignalsCallback_Parcel.ColorUtilsCompanion = i;
        ActionBarContainer actionBarContainer = this.FlutterError;
        this.ICustomTabsCallback_Parcel = actionBarContainer != null ? -((int) actionBarContainer.getTranslationY()) : 0;
        IsEnabledMessageCompanion();
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.ToggleMessage;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.WakelockPlusApiCodec();
        }
    }

    public void setOverlayMode(boolean z) {
        this.ColorUtils = z;
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this._CREATION = z;
    }
}
