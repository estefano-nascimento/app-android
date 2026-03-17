package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;
import com.dynatrace.android.callback.Callback;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class MenuItemWrapperICS extends BaseMenuWrapper implements MenuItem {
    private Method ColorUtils;
    private final SupportMenuItem IsEnabledMessage;

    public MenuItemWrapperICS(Context context, SupportMenuItem supportMenuItem) {
        super(context);
        if (supportMenuItem == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.IsEnabledMessage = supportMenuItem;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.IsEnabledMessage.getItemId();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.IsEnabledMessage.getGroupId();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.IsEnabledMessage.getOrder();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.IsEnabledMessage.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.IsEnabledMessage.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.IsEnabledMessage.getTitle();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.IsEnabledMessage.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.IsEnabledMessage.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.IsEnabledMessage.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.IsEnabledMessage.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.IsEnabledMessage.getIcon();
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.IsEnabledMessage.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.IsEnabledMessage.getIntent();
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.IsEnabledMessage.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.IsEnabledMessage.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.IsEnabledMessage.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.IsEnabledMessage.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.IsEnabledMessage.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.IsEnabledMessage.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.IsEnabledMessage.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.IsEnabledMessage.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.IsEnabledMessage.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.IsEnabledMessage.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.IsEnabledMessage.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.IsEnabledMessage.isCheckable();
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.IsEnabledMessage.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.IsEnabledMessage.isChecked();
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.IsEnabledMessage.setVisible(z);
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.IsEnabledMessage.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.IsEnabledMessage.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.IsEnabledMessage.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.IsEnabledMessage.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return IsEnabledMessage(this.IsEnabledMessage.getSubMenu());
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.IsEnabledMessage.setOnMenuItemClickListener(onMenuItemClickListener != null ? new OnMenuItemClickListenerWrapper(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.IsEnabledMessage.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.IsEnabledMessage.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.IsEnabledMessage.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new CollapsibleActionViewWrapper(view);
        }
        this.IsEnabledMessage.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.IsEnabledMessage.setActionView(i);
        View actionView = this.IsEnabledMessage.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.IsEnabledMessage.setActionView(new CollapsibleActionViewWrapper(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.IsEnabledMessage.getActionView();
        return actionView instanceof CollapsibleActionViewWrapper ? (View) ((CollapsibleActionViewWrapper) actionView).IsEnabledMessage : actionView;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        ActionProviderWrapper actionProviderWrapper = new ActionProviderWrapper(this.IsEnabledMessageCompanion, actionProvider);
        SupportMenuItem supportMenuItem = this.IsEnabledMessage;
        if (actionProvider == null) {
            actionProviderWrapper = null;
        }
        supportMenuItem.ColorUtils(actionProviderWrapper);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        androidx.core.view.ActionProvider actionProviderIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        if (actionProviderIsEnabledMessage instanceof ActionProviderWrapper) {
            return ((ActionProviderWrapper) actionProviderIsEnabledMessage).IsEnabledMessageCompanion;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.IsEnabledMessage.expandActionView();
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.IsEnabledMessage.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.IsEnabledMessage.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.IsEnabledMessage.setOnActionExpandListener(onActionExpandListener != null ? new OnActionExpandListenerWrapper(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.IsEnabledMessage.ColorUtilsCompanion(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.IsEnabledMessage.getContentDescription();
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.IsEnabledMessage.ColorUtils(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.IsEnabledMessage.getTooltipText();
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.IsEnabledMessage.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.IsEnabledMessage.getIconTintList();
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.IsEnabledMessage.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.IsEnabledMessage.getIconTintMode();
    }

    public final void IsEnabledMessageCompanion() {
        try {
            if (this.ColorUtils == null) {
                this.ColorUtils = this.IsEnabledMessage.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.ColorUtils.invoke(this.IsEnabledMessage, Boolean.TRUE);
        } catch (Exception unused) {
        }
    }

    class OnMenuItemClickListenerWrapper implements MenuItem.OnMenuItemClickListener {
        private final MenuItem.OnMenuItemClickListener IsEnabledMessageCompanion;

        OnMenuItemClickListenerWrapper(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.IsEnabledMessageCompanion = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            Callback.onMenuItemClick_enter(menuItem);
            try {
                return this.IsEnabledMessageCompanion.onMenuItemClick(MenuItemWrapperICS.this.IsEnabledMessage(menuItem));
            } finally {
                Callback.onMenuItemClick_exit();
            }
        }
    }

    class OnActionExpandListenerWrapper implements MenuItem.OnActionExpandListener {
        private final MenuItem.OnActionExpandListener ColorUtilsCompanion;

        OnActionExpandListenerWrapper(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.ColorUtilsCompanion = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.ColorUtilsCompanion.onMenuItemActionExpand(MenuItemWrapperICS.this.IsEnabledMessage(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.ColorUtilsCompanion.onMenuItemActionCollapse(MenuItemWrapperICS.this.IsEnabledMessage(menuItem));
        }
    }

    class ActionProviderWrapper extends androidx.core.view.ActionProvider implements ActionProvider.VisibilityListener {
        private ActionProvider.VisibilityListener ColorUtils;
        private final android.view.ActionProvider IsEnabledMessageCompanion;

        ActionProviderWrapper(Context context, android.view.ActionProvider actionProvider) {
            super(context);
            this.IsEnabledMessageCompanion = actionProvider;
        }

        @Override // androidx.core.view.ActionProvider
        public final View FlutterError(MenuItem menuItem) {
            return this.IsEnabledMessageCompanion.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.ActionProvider
        public final boolean ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.overridesItemVisibility();
        }

        @Override // androidx.core.view.ActionProvider
        public final boolean IsEnabledMessage() {
            return this.IsEnabledMessageCompanion.isVisible();
        }

        @Override // androidx.core.view.ActionProvider
        public final void ColorUtilsCompanion(ActionProvider.VisibilityListener visibilityListener) {
            this.ColorUtils = visibilityListener;
            this.IsEnabledMessageCompanion.setVisibilityListener(this);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            ActionProvider.VisibilityListener visibilityListener = this.ColorUtils;
            if (visibilityListener != null) {
                visibilityListener.FlutterError();
            }
        }

        @Override // androidx.core.view.ActionProvider
        public final boolean ColorUtils() {
            return this.IsEnabledMessageCompanion.onPerformDefaultAction();
        }

        @Override // androidx.core.view.ActionProvider
        public final View IsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion.onCreateActionView();
        }

        @Override // androidx.core.view.ActionProvider
        public final boolean FlutterError() {
            return this.IsEnabledMessageCompanion.hasSubMenu();
        }

        @Override // androidx.core.view.ActionProvider
        public final void IsEnabledMessageCompanion(SubMenu subMenu) {
            this.IsEnabledMessageCompanion.onPrepareSubMenu(MenuItemWrapperICS.this.IsEnabledMessage(subMenu));
        }
    }

    static class CollapsibleActionViewWrapper extends FrameLayout implements androidx.appcompat.view.CollapsibleActionView {
        final CollapsibleActionView IsEnabledMessage;

        /* JADX WARN: Multi-variable type inference failed */
        CollapsibleActionViewWrapper(View view) {
            super(view.getContext());
            this.IsEnabledMessage = (CollapsibleActionView) view;
            addView(view);
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        public void onActionViewExpanded() {
            this.IsEnabledMessage.onActionViewExpanded();
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        public void onActionViewCollapsed() {
            this.IsEnabledMessage.onActionViewCollapsed();
        }
    }
}
