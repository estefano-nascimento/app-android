package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.MenuPopupWindow;

/* JADX INFO: loaded from: classes2.dex */
final class StandardMenuPopup extends MenuPopup implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, MenuPresenter, View.OnKeyListener {
    private static final int ColorUtils = R.layout.ArtificialStackFrames;
    private final Context ArtificialStackFrames;
    ViewTreeObserver ColorUtilsCompanion;
    private MenuPresenter.Callback CoroutineDebuggingKt;
    View FlutterError;
    private final int ICustomTabsCallback;
    private final int ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsCallback_Parcel;
    final MenuPopupWindow IsEnabledMessageCompanion;
    private int Messages_gKt;
    private final MenuAdapter ToggleMessage;
    private View ToggleMessageCompanion;
    private boolean WakelockPlusApiCodec;
    private PopupWindow.OnDismissListener WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final MenuBuilder WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final boolean _BOUNDARY;
    private final int _CREATION;
    final ViewTreeObserver.OnGlobalLayoutListener IsEnabledMessage = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!StandardMenuPopup.this.FlutterError() || StandardMenuPopup.this.IsEnabledMessageCompanion._BOUNDARY()) {
                return;
            }
            View view = StandardMenuPopup.this.FlutterError;
            if (view == null || !view.isShown()) {
                StandardMenuPopup.this.ColorUtils();
            } else {
                StandardMenuPopup.this.IsEnabledMessageCompanion.g_();
            }
        }
    };
    private final View.OnAttachStateChangeListener WakelockPlusApiCompanion = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (StandardMenuPopup.this.ColorUtilsCompanion != null) {
                if (!StandardMenuPopup.this.ColorUtilsCompanion.isAlive()) {
                    StandardMenuPopup.this.ColorUtilsCompanion = view.getViewTreeObserver();
                }
                StandardMenuPopup.this.ColorUtilsCompanion.removeGlobalOnLayoutListener(StandardMenuPopup.this.IsEnabledMessage);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };
    private int WakelockPlusApiCompanioncodec2 = 0;

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtilsCompanion(MenuBuilder menuBuilder) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final Parcelable onSaveInstanceState() {
        return null;
    }

    public StandardMenuPopup(Context context, MenuBuilder menuBuilder, View view, int i, int i2, boolean z) {
        this.ArtificialStackFrames = context;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = menuBuilder;
        this._BOUNDARY = z;
        this.ToggleMessage = new MenuAdapter(menuBuilder, LayoutInflater.from(context), z, ColorUtils);
        this.ICustomTabsCallback = i;
        this._CREATION = i2;
        Resources resources = context.getResources();
        this.ICustomTabsCallbackDefault = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.ColorUtilsCompanion));
        this.ToggleMessageCompanion = view;
        this.IsEnabledMessageCompanion = new MenuPopupWindow(context, i, i2);
        menuBuilder.addMenuPresenter(this, context);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void ColorUtils() {
        if (FlutterError()) {
            this.IsEnabledMessageCompanion.ColorUtils();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final boolean FlutterError() {
        return !this.ICustomTabsCallbackStubProxy && this.IsEnabledMessageCompanion.FlutterError();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.ICustomTabsCallbackStubProxy = true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.close();
        ViewTreeObserver viewTreeObserver = this.ColorUtilsCompanion;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.ColorUtilsCompanion = this.FlutterError.getViewTreeObserver();
            }
            this.ColorUtilsCompanion.removeGlobalOnLayoutListener(this.IsEnabledMessage);
            this.ColorUtilsCompanion = null;
        }
        this.FlutterError.removeOnAttachStateChangeListener(this.WakelockPlusApiCompanion);
        PopupWindow.OnDismissListener onDismissListener = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void updateMenuView(boolean z) {
        this.WakelockPlusApiCodec = false;
        MenuAdapter menuAdapter = this.ToggleMessage;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        if (subMenuBuilder.hasVisibleItems()) {
            MenuPopupHelper menuPopupHelper = new MenuPopupHelper(this.ArtificialStackFrames, subMenuBuilder, this.FlutterError, this._BOUNDARY, this.ICustomTabsCallback, this._CREATION);
            MenuPresenter.Callback callback = this.CoroutineDebuggingKt;
            menuPopupHelper.FlutterError = callback;
            MenuPopup menuPopup = menuPopupHelper.ColorUtilsCompanion;
            if (menuPopup != null) {
                menuPopup.setCallback(callback);
            }
            boolean zIsEnabledMessageCompanion = MenuPopup.IsEnabledMessageCompanion(subMenuBuilder);
            menuPopupHelper.IsEnabledMessageCompanion = zIsEnabledMessageCompanion;
            MenuPopup menuPopup2 = menuPopupHelper.ColorUtilsCompanion;
            if (menuPopup2 != null) {
                menuPopup2.IsEnabledMessageCompanion(zIsEnabledMessageCompanion);
            }
            menuPopupHelper.IsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.close(false);
            int iIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            int iWakelockPlusApi = this.IsEnabledMessageCompanion.WakelockPlusApi();
            if ((Gravity.getAbsoluteGravity(this.WakelockPlusApiCompanioncodec2, this.ToggleMessageCompanion.getLayoutDirection()) & 7) == 5) {
                iIsEnabledMessageCompanion += this.ToggleMessageCompanion.getWidth();
            }
            MenuPopup menuPopup3 = menuPopupHelper.ColorUtilsCompanion;
            if (menuPopup3 == null || !menuPopup3.FlutterError()) {
                if (menuPopupHelper.ColorUtils != null) {
                    menuPopupHelper.ColorUtils(iIsEnabledMessageCompanion, iWakelockPlusApi, true, true);
                }
            }
            MenuPresenter.Callback callback2 = this.CoroutineDebuggingKt;
            if (callback2 != null) {
                callback2.IsEnabledMessage(subMenuBuilder);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        if (menuBuilder != this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return;
        }
        ColorUtils();
        MenuPresenter.Callback callback = this.CoroutineDebuggingKt;
        if (callback != null) {
            callback.IsEnabledMessage(menuBuilder, z);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        ColorUtils();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final ListView f_() {
        return this.IsEnabledMessageCompanion.f_();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtilsCompanion(int i) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void FlutterError(int i) {
        this.IsEnabledMessageCompanion.FlutterError(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void IsEnabledMessageCompanion(boolean z) {
        this.ToggleMessage.IsEnabledMessage = z;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void g_() {
        View view;
        if (FlutterError()) {
            return;
        }
        if (this.ICustomTabsCallbackStubProxy || (view = this.ToggleMessageCompanion) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.FlutterError = view;
        this.IsEnabledMessageCompanion.IsEnabledMessage(this);
        this.IsEnabledMessageCompanion.ColorUtils(this);
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(true);
        View view2 = this.FlutterError;
        boolean z = this.ColorUtilsCompanion == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.ColorUtilsCompanion = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.IsEnabledMessage);
        }
        view2.addOnAttachStateChangeListener(this.WakelockPlusApiCompanion);
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(view2);
        this.IsEnabledMessageCompanion.ToggleMessageCompanion(this.WakelockPlusApiCompanioncodec2);
        if (!this.WakelockPlusApiCodec) {
            this.Messages_gKt = FlutterError(this.ToggleMessage, this.ArtificialStackFrames, this.ICustomTabsCallbackDefault);
            this.WakelockPlusApiCodec = true;
        }
        this.IsEnabledMessageCompanion.ColorUtils(this.Messages_gKt);
        this.IsEnabledMessageCompanion.ToggleMessage(2);
        this.IsEnabledMessageCompanion.FlutterError(this.WakelockPlusApi);
        this.IsEnabledMessageCompanion.g_();
        ListView listViewF_ = this.IsEnabledMessageCompanion.f_();
        listViewF_.setOnKeyListener(this);
        if (this.ICustomTabsCallback_Parcel && this.WakelockPlusApiCompanionExternalSyntheticLambda1.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.ArtificialStackFrames).inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, (ViewGroup) listViewF_, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            if (textView != null) {
                textView.setText(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getHeaderTitle());
            }
            frameLayout.setEnabled(false);
            listViewF_.addHeaderView(frameLayout, null, false);
        }
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ToggleMessage);
        this.IsEnabledMessageCompanion.g_();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtils(boolean z) {
        this.ICustomTabsCallback_Parcel = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtilsCompanion(PopupWindow.OnDismissListener onDismissListener) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void IsEnabledMessage(int i) {
        this.WakelockPlusApiCompanioncodec2 = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void setCallback(MenuPresenter.Callback callback) {
        this.CoroutineDebuggingKt = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtils(View view) {
        this.ToggleMessageCompanion = view;
    }
}
