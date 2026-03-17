package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.GravityCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class CascadingMenuPopup extends MenuPopup implements MenuPresenter, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int Messages_gKt = R.layout.Messages_gKt;
    boolean ColorUtils;
    View ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    final Handler FlutterError;
    private final boolean ICustomTabsCallbackDefault;
    private final int ICustomTabsCallbackStub;
    private MenuPresenter.Callback ICustomTabsCallbackStubProxy;
    private final int ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private boolean ICustomTabsService_Parcel;
    private int IEngagementSignalsCallback;
    ViewTreeObserver ToggleMessageCompanion;
    private final Context WakelockPlusApiCodec;
    private View WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;
    private final int _BOUNDARY;
    private PopupWindow.OnDismissListener _CREATION;
    private final List<MenuBuilder> ICustomTabsService = new ArrayList();
    final List<CascadingMenuInfo> IsEnabledMessage = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener IsEnabledMessageCompanion = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!CascadingMenuPopup.this.FlutterError() || CascadingMenuPopup.this.IsEnabledMessage.size() <= 0 || CascadingMenuPopup.this.IsEnabledMessage.get(0).ColorUtilsCompanion._BOUNDARY()) {
                return;
            }
            View view = CascadingMenuPopup.this.ColorUtilsCompanion;
            if (view == null || !view.isShown()) {
                CascadingMenuPopup.this.ColorUtils();
                return;
            }
            Iterator<CascadingMenuInfo> it = CascadingMenuPopup.this.IsEnabledMessage.iterator();
            while (it.hasNext()) {
                it.next().ColorUtilsCompanion.g_();
            }
        }
    };
    private final View.OnAttachStateChangeListener ToggleMessage = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (CascadingMenuPopup.this.ToggleMessageCompanion != null) {
                if (!CascadingMenuPopup.this.ToggleMessageCompanion.isAlive()) {
                    CascadingMenuPopup.this.ToggleMessageCompanion = view.getViewTreeObserver();
                }
                CascadingMenuPopup.this.ToggleMessageCompanion.removeGlobalOnLayoutListener(CascadingMenuPopup.this.IsEnabledMessageCompanion);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };
    private final MenuItemHoverListener ICustomTabsCallback = new MenuItemHoverListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3
        @Override // androidx.appcompat.widget.MenuItemHoverListener
        public final void IsEnabledMessage(MenuBuilder menuBuilder, MenuItem menuItem) {
            CascadingMenuPopup.this.FlutterError.removeCallbacksAndMessages(menuBuilder);
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        public final void ColorUtilsCompanion(final MenuBuilder menuBuilder, final MenuItem menuItem) {
            CascadingMenuPopup.this.FlutterError.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.IsEnabledMessage.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (menuBuilder == CascadingMenuPopup.this.IsEnabledMessage.get(i).IsEnabledMessage) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            final CascadingMenuInfo cascadingMenuInfo = i2 < CascadingMenuPopup.this.IsEnabledMessage.size() ? CascadingMenuPopup.this.IsEnabledMessage.get(i2) : null;
            CascadingMenuPopup.this.FlutterError.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (cascadingMenuInfo != null) {
                        CascadingMenuPopup.this.ColorUtils = true;
                        cascadingMenuInfo.IsEnabledMessage.close(false);
                        CascadingMenuPopup.this.ColorUtils = false;
                    }
                    if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                        menuBuilder.performItemAction(menuItem, 4);
                    }
                }
            }, menuBuilder, SystemClock.uptimeMillis() + 200);
        }
    };
    private int ICustomTabsCallback_Parcel = 0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private boolean ArtificialStackFrames = false;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HorizPosition {
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    protected final boolean IsEnabledMessageCompanion() {
        return false;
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

    public CascadingMenuPopup(Context context, View view, int i, int i2, boolean z) {
        this.WakelockPlusApiCodec = context;
        this.WakelockPlusApiCompanion = view;
        this.ICustomTabsCallbackStub = i;
        this.ICustomTabsServiceDefault = i2;
        this.ICustomTabsCallbackDefault = z;
        this.CoroutineDebuggingKt = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this._BOUNDARY = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.ColorUtilsCompanion));
        this.FlutterError = new Handler();
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void g_() {
        if (FlutterError()) {
            return;
        }
        Iterator<MenuBuilder> it = this.ICustomTabsService.iterator();
        while (it.hasNext()) {
            FlutterError(it.next());
        }
        this.ICustomTabsService.clear();
        View view = this.WakelockPlusApiCompanion;
        this.ColorUtilsCompanion = view;
        if (view != null) {
            boolean z = this.ToggleMessageCompanion == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.ToggleMessageCompanion = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.IsEnabledMessageCompanion);
            }
            this.ColorUtilsCompanion.addOnAttachStateChangeListener(this.ToggleMessage);
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void ColorUtils() {
        int size = this.IsEnabledMessage.size();
        if (size <= 0) {
            return;
        }
        CascadingMenuInfo[] cascadingMenuInfoArr = (CascadingMenuInfo[]) this.IsEnabledMessage.toArray(new CascadingMenuInfo[size]);
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            CascadingMenuInfo cascadingMenuInfo = cascadingMenuInfoArr[size];
            if (cascadingMenuInfo.ColorUtilsCompanion.FlutterError()) {
                cascadingMenuInfo.ColorUtilsCompanion.ColorUtils();
            }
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

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtilsCompanion(MenuBuilder menuBuilder) {
        menuBuilder.addMenuPresenter(this, this.WakelockPlusApiCodec);
        if (FlutterError()) {
            FlutterError(menuBuilder);
        } else {
            this.ICustomTabsService.add(menuBuilder);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(androidx.appcompat.view.menu.MenuBuilder r17) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.CascadingMenuPopup.FlutterError(androidx.appcompat.view.menu.MenuBuilder):void");
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final boolean FlutterError() {
        return this.IsEnabledMessage.size() > 0 && this.IsEnabledMessage.get(0).ColorUtilsCompanion.FlutterError();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        CascadingMenuInfo cascadingMenuInfo;
        int size = this.IsEnabledMessage.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                cascadingMenuInfo = null;
                break;
            }
            cascadingMenuInfo = this.IsEnabledMessage.get(i);
            if (!cascadingMenuInfo.ColorUtilsCompanion.FlutterError()) {
                break;
            } else {
                i++;
            }
        }
        if (cascadingMenuInfo != null) {
            cascadingMenuInfo.IsEnabledMessage.close(false);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void updateMenuView(boolean z) {
        Iterator<CascadingMenuInfo> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = it.next().ColorUtilsCompanion.f_().getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((MenuAdapter) adapter).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        for (CascadingMenuInfo cascadingMenuInfo : this.IsEnabledMessage) {
            if (subMenuBuilder == cascadingMenuInfo.IsEnabledMessage) {
                cascadingMenuInfo.ColorUtilsCompanion.f_().requestFocus();
                return true;
            }
        }
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        ColorUtilsCompanion(subMenuBuilder);
        MenuPresenter.Callback callback = this.ICustomTabsCallbackStubProxy;
        if (callback != null) {
            callback.IsEnabledMessage(subMenuBuilder);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        int size = this.IsEnabledMessage.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuBuilder == this.IsEnabledMessage.get(i).IsEnabledMessage) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < this.IsEnabledMessage.size()) {
            this.IsEnabledMessage.get(i2).IsEnabledMessage.close(false);
        }
        CascadingMenuInfo cascadingMenuInfoRemove = this.IsEnabledMessage.remove(i);
        cascadingMenuInfoRemove.IsEnabledMessage.removeMenuPresenter(this);
        if (this.ColorUtils) {
            MenuPopupWindow.Api23Impl.FlutterError(cascadingMenuInfoRemove.ColorUtilsCompanion.Messages_gKt, null);
            cascadingMenuInfoRemove.ColorUtilsCompanion.IsEnabledMessage(0);
        }
        cascadingMenuInfoRemove.ColorUtilsCompanion.ColorUtils();
        int size2 = this.IsEnabledMessage.size();
        if (size2 > 0) {
            this.CoroutineDebuggingKt = this.IsEnabledMessage.get(size2 - 1).FlutterError;
        } else {
            this.CoroutineDebuggingKt = this.WakelockPlusApiCompanion.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                this.IsEnabledMessage.get(0).IsEnabledMessage.close(false);
                return;
            }
            return;
        }
        ColorUtils();
        MenuPresenter.Callback callback = this.ICustomTabsCallbackStubProxy;
        if (callback != null) {
            callback.IsEnabledMessage(menuBuilder, true);
        }
        ViewTreeObserver viewTreeObserver = this.ToggleMessageCompanion;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.ToggleMessageCompanion.removeGlobalOnLayoutListener(this.IsEnabledMessageCompanion);
            }
            this.ToggleMessageCompanion = null;
        }
        this.ColorUtilsCompanion.removeOnAttachStateChangeListener(this.ToggleMessage);
        this._CREATION.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void IsEnabledMessage(int i) {
        if (this.ICustomTabsCallback_Parcel != i) {
            this.ICustomTabsCallback_Parcel = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = GravityCompat.ColorUtils(i, this.WakelockPlusApiCompanion.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtils(View view) {
        if (this.WakelockPlusApiCompanion != view) {
            this.WakelockPlusApiCompanion = view;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = GravityCompat.ColorUtils(this.ICustomTabsCallback_Parcel, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final ListView f_() {
        if (this.IsEnabledMessage.isEmpty()) {
            return null;
        }
        return this.IsEnabledMessage.get(r0.size() - 1).ColorUtilsCompanion.f_();
    }

    static class CascadingMenuInfo {
        public final MenuPopupWindow ColorUtilsCompanion;
        public final int FlutterError;
        public final MenuBuilder IsEnabledMessage;

        public CascadingMenuInfo(MenuPopupWindow menuPopupWindow, MenuBuilder menuBuilder, int i) {
            this.ColorUtilsCompanion = menuPopupWindow;
            this.IsEnabledMessage = menuBuilder;
            this.FlutterError = i;
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void FlutterError(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        this.IEngagementSignalsCallback = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtils(boolean z) {
        this.ICustomTabsService_Parcel = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtilsCompanion(PopupWindow.OnDismissListener onDismissListener) {
        this._CREATION = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void ColorUtilsCompanion(int i) {
        this.WakelockPlusApiCompanioncodec2 = true;
        this.ICustomTabsServiceStub = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    public final void IsEnabledMessageCompanion(boolean z) {
        this.ArtificialStackFrames = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void setCallback(MenuPresenter.Callback callback) {
        this.ICustomTabsCallbackStubProxy = callback;
    }
}
