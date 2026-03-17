package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.ActionMenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class ToolbarWidgetWrapper implements DecorToolbar {
    private Drawable ArtificialStackFrames;
    Toolbar ColorUtils;
    Window.Callback ColorUtilsCompanion;
    private ActionMenuPresenter FlutterError;
    private View ICustomTabsCallback;
    CharSequence IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private int Messages_gKt;
    private Drawable ToggleMessage;
    private int ToggleMessageCompanion;
    private View WakelockPlusApi;
    private Drawable WakelockPlusApiCodec;
    private CharSequence WakelockPlusApiCompanion;
    private Drawable WakelockPlusApiCompanionExternalSyntheticLambda0;
    private CharSequence WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private boolean _BOUNDARY;

    /* JADX WARN: Illegal instructions before constructor call */
    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z) {
        int i = R.string.ColorUtils;
        int i2 = R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this(toolbar, z, i);
    }

    private ToolbarWidgetWrapper(Toolbar toolbar, boolean z, int i) {
        int i2;
        Drawable drawable;
        this.WakelockPlusApiCompanioncodec2 = 0;
        this.ToggleMessageCompanion = 0;
        this.ColorUtils = toolbar;
        this.IsEnabledMessage = toolbar.getIsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = toolbar.getSubtitle();
        this._BOUNDARY = this.IsEnabledMessage != null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = toolbar.getNavigationIcon();
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(toolbar.getContext(), null, R.styleable.ColorUtils, R.attr.ColorUtils, 0);
        this.ToggleMessage = tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0);
        if (z) {
            CharSequence text = tintTypedArrayColorUtils.ColorUtilsCompanion.getText(R.styleable.ICustomTabsCallbackDefault);
            if (!TextUtils.isEmpty(text)) {
                this._BOUNDARY = true;
                IsEnabledMessageCompanion(text);
            }
            CharSequence text2 = tintTypedArrayColorUtils.ColorUtilsCompanion.getText(R.styleable.ICustomTabsCallback);
            if (!TextUtils.isEmpty(text2)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = text2;
                if ((this.Messages_gKt & 8) != 0) {
                    this.ColorUtils.setSubtitle(text2);
                }
            }
            Drawable drawableColorUtilsCompanion = tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable._CREATION);
            if (drawableColorUtilsCompanion != null) {
                this.ArtificialStackFrames = drawableColorUtilsCompanion;
                CoroutineDebuggingKt();
            }
            Drawable drawableColorUtilsCompanion2 = tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1);
            if (drawableColorUtilsCompanion2 != null) {
                this.WakelockPlusApiCodec = drawableColorUtilsCompanion2;
                CoroutineDebuggingKt();
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null && (drawable = this.ToggleMessage) != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = drawable;
                ICustomTabsCallbackDefault();
            }
            FlutterError(tintTypedArrayColorUtils.ColorUtilsCompanion.getInt(R.styleable.Messages_gKt, 0));
            int resourceId = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.ToggleMessage, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(this.ColorUtils.getContext()).inflate(resourceId, (ViewGroup) this.ColorUtils, false);
                View view = this.WakelockPlusApi;
                if (view != null && (this.Messages_gKt & 16) != 0) {
                    this.ColorUtils.removeView(view);
                }
                this.WakelockPlusApi = viewInflate;
                if (viewInflate != null && (this.Messages_gKt & 16) != 0) {
                    this.ColorUtils.addView(viewInflate);
                }
                FlutterError(this.Messages_gKt | 16);
            }
            int layoutDimension = tintTypedArrayColorUtils.ColorUtilsCompanion.getLayoutDimension(R.styleable.ArtificialStackFrames, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = this.ColorUtils.getLayoutParams();
                layoutParams.height = layoutDimension;
                this.ColorUtils.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = tintTypedArrayColorUtils.ColorUtilsCompanion.getDimensionPixelOffset(R.styleable.WakelockPlusApi, -1);
            int dimensionPixelOffset2 = tintTypedArrayColorUtils.ColorUtilsCompanion.getDimensionPixelOffset(R.styleable.WakelockPlusApiCompanion, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                this.ColorUtils.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.ICustomTabsCallbackStub, 0);
            if (resourceId2 != 0) {
                Toolbar toolbar2 = this.ColorUtils;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), resourceId2);
            }
            int resourceId3 = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable._BOUNDARY, 0);
            if (resourceId3 != 0) {
                Toolbar toolbar3 = this.ColorUtils;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), resourceId3);
            }
            int resourceId4 = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.CoroutineDebuggingKt, 0);
            if (resourceId4 != 0) {
                this.ColorUtils.setPopupTheme(resourceId4);
            }
        } else {
            if (this.ColorUtils.getNavigationIcon() != null) {
                this.ToggleMessage = this.ColorUtils.getNavigationIcon();
                i2 = 15;
            } else {
                i2 = 11;
            }
            this.Messages_gKt = i2;
        }
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
        if (i != this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = i;
            if (TextUtils.isEmpty(this.ColorUtils.getNavigationContentDescription())) {
                int i3 = this.ToggleMessageCompanion;
                this.WakelockPlusApiCompanion = i3 != 0 ? this.ColorUtils.getContext().getString(i3) : null;
                _BOUNDARY();
            }
        }
        this.WakelockPlusApiCompanion = this.ColorUtils.getNavigationContentDescription();
        this.ColorUtils.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.1
            final ActionMenuItem IsEnabledMessage;

            {
                this.IsEnabledMessage = new ActionMenuItem(ToolbarWidgetWrapper.this.ColorUtils.getContext(), ToolbarWidgetWrapper.this.IsEnabledMessage);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Callback.onClick_enter(view2);
                try {
                    if (ToolbarWidgetWrapper.this.ColorUtilsCompanion != null && ToolbarWidgetWrapper.this.IsEnabledMessageCompanion) {
                        ToolbarWidgetWrapper.this.ColorUtilsCompanion.onMenuItemSelected(0, this.IsEnabledMessage);
                    }
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final Context ColorUtilsCompanion() {
        return this.ColorUtils.getContext();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final boolean ToggleMessage() {
        return this.ColorUtils.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessageCompanion() {
        this.ColorUtils.collapseActionView();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void ColorUtils(CharSequence charSequence) {
        if (this._BOUNDARY) {
            return;
        }
        IsEnabledMessageCompanion(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessage(CharSequence charSequence) {
        this._BOUNDARY = true;
        IsEnabledMessageCompanion(charSequence);
    }

    private void IsEnabledMessageCompanion(CharSequence charSequence) {
        this.IsEnabledMessage = charSequence;
        if ((this.Messages_gKt & 8) != 0) {
            this.ColorUtils.setTitle(charSequence);
            if (this._BOUNDARY) {
                ViewCompat.IsEnabledMessageCompanion(this.ColorUtils.getRootView(), charSequence);
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void ColorUtils(int i) {
        this.WakelockPlusApiCodec = i != 0 ? AppCompatResources.ColorUtilsCompanion(this.ColorUtils.getContext(), i) : null;
        CoroutineDebuggingKt();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessageCompanion(Drawable drawable) {
        this.WakelockPlusApiCodec = drawable;
        CoroutineDebuggingKt();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessage(int i) {
        this.ArtificialStackFrames = i != 0 ? AppCompatResources.ColorUtilsCompanion(this.ColorUtils.getContext(), i) : null;
        CoroutineDebuggingKt();
    }

    private void CoroutineDebuggingKt() {
        Drawable drawable;
        int i = this.Messages_gKt;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.ArtificialStackFrames) == null) {
            drawable = this.WakelockPlusApiCodec;
        }
        this.ColorUtils.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final boolean FlutterError() {
        return this.ColorUtils.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.ColorUtils.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.ColorUtils.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final boolean ArtificialStackFrames() {
        return this.ColorUtils.showOverflowMenu();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final boolean WakelockPlusApiCodec() {
        return this.ColorUtils.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessage(Menu menu, MenuPresenter.Callback callback) {
        if (this.FlutterError == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.ColorUtils.getContext());
            this.FlutterError = actionMenuPresenter;
            actionMenuPresenter.FlutterError = R.id.WakelockPlusApiCompanion;
        }
        this.FlutterError.setCallback(callback);
        this.ColorUtils.setMenu((MenuBuilder) menu, this.FlutterError);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void ColorUtils() {
        this.ColorUtils.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void FlutterError(int i) {
        View view;
        int i2 = this.Messages_gKt ^ i;
        this.Messages_gKt = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    _BOUNDARY();
                }
                ICustomTabsCallbackDefault();
            }
            if ((i2 & 3) != 0) {
                CoroutineDebuggingKt();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.ColorUtils.setTitle(this.IsEnabledMessage);
                    this.ColorUtils.setSubtitle(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                } else {
                    this.ColorUtils.setTitle((CharSequence) null);
                    this.ColorUtils.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.WakelockPlusApi) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.ColorUtils.addView(view);
            } else {
                this.ColorUtils.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void ColorUtilsCompanion(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.ICustomTabsCallback;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.ColorUtils;
            if (parent == toolbar) {
                toolbar.removeView(this.ICustomTabsCallback);
            }
        }
        this.ICustomTabsCallback = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.WakelockPlusApiCompanioncodec2 != 2) {
            return;
        }
        this.ColorUtils.addView(scrollingTabContainerView, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.ICustomTabsCallback.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.FlutterError = BadgeDrawable.BOTTOM_START;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessage(boolean z) {
        this.ColorUtils.setCollapsible(z);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final ViewPropertyAnimatorCompat IsEnabledMessage(final int i, long j) {
        return ViewCompat.ColorUtilsCompanion(this.ColorUtils).ColorUtilsCompanion(i == 0 ? 1.0f : 0.0f).ColorUtils(j).IsEnabledMessageCompanion(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.2
            private boolean ColorUtilsCompanion = false;

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            public void ColorUtils(View view) {
                ToolbarWidgetWrapper.this.ColorUtils.setVisibility(0);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            public void ColorUtilsCompanion(View view) {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                ToolbarWidgetWrapper.this.ColorUtils.setVisibility(i);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            public void FlutterError(View view) {
                this.ColorUtilsCompanion = true;
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void ColorUtils(Drawable drawable) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = drawable;
        ICustomTabsCallbackDefault();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessageCompanion(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i != 0 ? AppCompatResources.ColorUtilsCompanion(this.ColorUtils.getContext(), i) : null;
        ICustomTabsCallbackDefault();
    }

    private void ICustomTabsCallbackDefault() {
        if ((this.Messages_gKt & 4) != 0) {
            Toolbar toolbar = this.ColorUtils;
            Drawable drawable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (drawable == null) {
                drawable = this.ToggleMessage;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.ColorUtils.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void FlutterError(CharSequence charSequence) {
        this.WakelockPlusApiCompanion = charSequence;
        _BOUNDARY();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void ColorUtilsCompanion(int i) {
        this.WakelockPlusApiCompanion = i == 0 ? null : this.ColorUtils.getContext().getString(i);
        _BOUNDARY();
    }

    private void _BOUNDARY() {
        if ((this.Messages_gKt & 4) != 0) {
            if (TextUtils.isEmpty(this.WakelockPlusApiCompanion)) {
                this.ColorUtils.setNavigationContentDescription(this.ToggleMessageCompanion);
            } else {
                this.ColorUtils.setNavigationContentDescription(this.WakelockPlusApiCompanion);
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void FlutterError(Drawable drawable) {
        this.ColorUtils.setBackground(drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void WakelockPlusApiCompanion(int i) {
        this.ColorUtils.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final int ToggleMessageCompanion() {
        return this.ColorUtils.getVisibility();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void ColorUtilsCompanion(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.ColorUtils.setMenuCallbacks(callback, callback2);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final Menu WakelockPlusApiCompanion() {
        return this.ColorUtils.getMenu();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void IsEnabledMessage(Window.Callback callback) {
        this.ColorUtilsCompanion = callback;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final void WakelockPlusApiCompanioncodec2() {
        this.IsEnabledMessageCompanion = true;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final ViewGroup Messages_gKt() {
        return this.ColorUtils;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final int WakelockPlusApi() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public final int IsEnabledMessage() {
        return this.Messages_gKt;
    }
}
