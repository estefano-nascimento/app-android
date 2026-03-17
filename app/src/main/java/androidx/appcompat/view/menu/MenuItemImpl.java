package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemImpl implements SupportMenuItem {
    public SubMenuBuilder ArtificialStackFrames;
    public ActionProvider ColorUtils;
    ContextMenu.ContextMenuInfo ColorUtilsCompanion;
    private CharSequence ICustomTabsCallback;
    private Drawable ICustomTabsCallbackDefault;
    private final int ICustomTabsCallbackStub;
    private Intent ICustomTabsServiceDefault;
    private MenuItem.OnActionExpandListener ICustomTabsServiceStubProxy;
    private CharSequence ICustomTabsService_Parcel;
    private Runnable IEngagementSignalsCallback;
    private CharSequence IEngagementSignalsCallbackDefault;
    private CharSequence IEngagementSignalsCallback_Parcel;
    public MenuBuilder IsEnabledMessage;
    char Messages_gKt;
    final int ToggleMessage;
    char WakelockPlusApi;
    private View WakelockPlusApiCodec;
    private MenuItem.OnMenuItemClickListener WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public int WakelockPlusApiCompanioncodec2;
    private final int _BOUNDARY;
    int ToggleMessageCompanion = 4096;
    int WakelockPlusApiCompanion = 4096;
    private int ICustomTabsCallback_Parcel = 0;
    private ColorStateList ICustomTabsService = null;
    private PorterDuff.Mode ICustomTabsCallbackStubProxy = null;
    private boolean _CREATION = false;
    private boolean CoroutineDebuggingKt = false;
    private boolean ICustomTabsServiceStub = false;
    public int FlutterError = 16;
    public boolean IsEnabledMessageCompanion = false;

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final /* synthetic */ MenuItem setActionView(int i) {
        Context context = this.IsEnabledMessage.getContext();
        setActionView(LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    @Override // android.view.MenuItem
    public final /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        this.ICustomTabsCallback = charSequence;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        this.IEngagementSignalsCallback_Parcel = charSequence;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    MenuItemImpl(MenuBuilder menuBuilder, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.IsEnabledMessage = menuBuilder;
        this.ICustomTabsCallbackStub = i2;
        this._BOUNDARY = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        this.ToggleMessage = i4;
        this.IEngagementSignalsCallbackDefault = charSequence;
        this.WakelockPlusApiCompanioncodec2 = i5;
    }

    public final boolean ColorUtils() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder menuBuilder = this.IsEnabledMessage;
        if (menuBuilder.dispatchMenuItemSelected(menuBuilder, this)) {
            return true;
        }
        Runnable runnable = this.IEngagementSignalsCallback;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.ICustomTabsServiceDefault != null) {
            try {
                this.IsEnabledMessage.getContext().startActivity(this.ICustomTabsServiceDefault);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        ActionProvider actionProvider = this.ColorUtils;
        return actionProvider != null && actionProvider.ColorUtils();
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.FlutterError = z ? this.FlutterError | 16 : this.FlutterError & (-17);
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.Messages_gKt == c) {
            return this;
        }
        this.Messages_gKt = Character.toLowerCase(c);
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.Messages_gKt == c && this.WakelockPlusApiCompanion == i) {
            return this;
        }
        this.Messages_gKt = Character.toLowerCase(c);
        this.WakelockPlusApiCompanion = KeyEvent.normalizeMetaState(i);
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.WakelockPlusApi == c) {
            return this;
        }
        this.WakelockPlusApi = c;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.WakelockPlusApi == c && this.ToggleMessageCompanion == i) {
            return this;
        }
        this.WakelockPlusApi = c;
        this.ToggleMessageCompanion = KeyEvent.normalizeMetaState(i);
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.WakelockPlusApi = c;
        this.Messages_gKt = Character.toLowerCase(c2);
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.WakelockPlusApi = c;
        this.ToggleMessageCompanion = KeyEvent.normalizeMetaState(i);
        this.Messages_gKt = Character.toLowerCase(c2);
        this.WakelockPlusApiCompanion = KeyEvent.normalizeMetaState(i2);
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    static void IsEnabledMessageCompanion(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.IEngagementSignalsCallbackDefault = charSequence;
        this.IsEnabledMessage.onItemsChanged(false);
        SubMenuBuilder subMenuBuilder = this.ArtificialStackFrames;
        if (subMenuBuilder != null) {
            subMenuBuilder.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        return setTitle(this.IsEnabledMessage.getContext().getString(i));
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.ICustomTabsService_Parcel = charSequence;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.ICustomTabsCallbackDefault;
        if (drawable != null) {
            return IsEnabledMessageCompanion(drawable);
        }
        if (this.ICustomTabsCallback_Parcel == 0) {
            return null;
        }
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(this.IsEnabledMessage.getContext(), this.ICustomTabsCallback_Parcel);
        this.ICustomTabsCallback_Parcel = 0;
        this.ICustomTabsCallbackDefault = drawableColorUtilsCompanion;
        return IsEnabledMessageCompanion(drawableColorUtilsCompanion);
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.ICustomTabsCallback_Parcel = 0;
        this.ICustomTabsCallbackDefault = drawable;
        this.ICustomTabsServiceStub = true;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.ICustomTabsCallbackDefault = null;
        this.ICustomTabsCallback_Parcel = i;
        this.ICustomTabsServiceStub = true;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.ICustomTabsService = colorStateList;
        this._CREATION = true;
        this.ICustomTabsServiceStub = true;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.ICustomTabsCallbackStubProxy = mode;
        this.CoroutineDebuggingKt = true;
        this.ICustomTabsServiceStub = true;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    private Drawable IsEnabledMessageCompanion(Drawable drawable) {
        if (drawable != null && this.ICustomTabsServiceStub && (this._CREATION || this.CoroutineDebuggingKt)) {
            drawable = DrawableCompat.WakelockPlusApi(drawable).mutate();
            if (this._CREATION) {
                DrawableCompat.ColorUtils(drawable, this.ICustomTabsService);
            }
            if (this.CoroutineDebuggingKt) {
                DrawableCompat.FlutterError(drawable, this.ICustomTabsCallbackStubProxy);
            }
            this.ICustomTabsServiceStub = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.FlutterError;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.FlutterError = i2;
        if (i != i2) {
            this.IsEnabledMessage.onItemsChanged(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        if ((this.FlutterError & 4) != 0) {
            this.IsEnabledMessage.setExclusiveItemChecked(this);
        } else {
            IsEnabledMessageCompanion(z);
        }
        return this;
    }

    final void IsEnabledMessageCompanion(boolean z) {
        int i = this.FlutterError;
        int i2 = (z ? 2 : 0) | (i & (-3));
        this.FlutterError = i2;
        if (i != i2) {
            this.IsEnabledMessage.onItemsChanged(false);
        }
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProvider actionProvider = this.ColorUtils;
        return (actionProvider == null || !actionProvider.ColorUtilsCompanion()) ? (this.FlutterError & 8) == 0 : (this.FlutterError & 8) == 0 && this.ColorUtils.IsEnabledMessage();
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        if (ColorUtils(z)) {
            this.IsEnabledMessage.onItemVisibleChanged(this);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.IEngagementSignalsCallbackDefault;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.WakelockPlusApiCompanioncodec2 = i;
        this.IsEnabledMessage.onItemActionRequestChanged(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(View view) {
        int i;
        this.WakelockPlusApiCodec = view;
        this.ColorUtils = null;
        if (view != null && view.getId() == -1 && (i = this.ICustomTabsCallbackStub) > 0) {
            view.setId(i);
        }
        this.IsEnabledMessage.onItemActionRequestChanged(this);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final View getActionView() {
        View view = this.WakelockPlusApiCodec;
        if (view != null) {
            return view;
        }
        ActionProvider actionProvider = this.ColorUtils;
        if (actionProvider == null) {
            return null;
        }
        View viewFlutterError = actionProvider.FlutterError(this);
        this.WakelockPlusApiCodec = viewFlutterError;
        return viewFlutterError;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final boolean expandActionView() {
        if (!ColorUtilsCompanion()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.ICustomTabsServiceStubProxy;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.IsEnabledMessage.expandItemActionView(this);
        }
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.WakelockPlusApiCompanioncodec2 & 8) == 0) {
            return false;
        }
        if (this.WakelockPlusApiCodec == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.ICustomTabsServiceStubProxy;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.IsEnabledMessage.collapseItemActionView(this);
        }
        return false;
    }

    public final boolean ColorUtilsCompanion() {
        ActionProvider actionProvider;
        if ((this.WakelockPlusApiCompanioncodec2 & 8) == 0) {
            return false;
        }
        if (this.WakelockPlusApiCodec == null && (actionProvider = this.ColorUtils) != null) {
            this.WakelockPlusApiCodec = actionProvider.FlutterError(this);
        }
        return this.WakelockPlusApiCodec != null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final SupportMenuItem ColorUtilsCompanion(CharSequence charSequence) {
        this.ICustomTabsCallback = charSequence;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final SupportMenuItem ColorUtils(CharSequence charSequence) {
        this.IEngagementSignalsCallback_Parcel = charSequence;
        this.IsEnabledMessage.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final /* synthetic */ MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final SupportMenuItem ColorUtils(ActionProvider actionProvider) {
        ActionProvider actionProvider2 = this.ColorUtils;
        if (actionProvider2 != null) {
            actionProvider2.FlutterError = null;
            actionProvider2.IsEnabledMessage = null;
        }
        this.WakelockPlusApiCodec = null;
        this.ColorUtils = actionProvider;
        this.IsEnabledMessage.onItemsChanged(true);
        ActionProvider actionProvider3 = this.ColorUtils;
        if (actionProvider3 != null) {
            actionProvider3.ColorUtilsCompanion(new ActionProvider.VisibilityListener() { // from class: androidx.appcompat.view.menu.MenuItemImpl.1
                @Override // androidx.core.view.ActionProvider.VisibilityListener
                public final void FlutterError() {
                    MenuItemImpl.this.IsEnabledMessage.onItemVisibleChanged(MenuItemImpl.this);
                }
            });
        }
        return this;
    }

    final boolean ColorUtils(boolean z) {
        int i = this.FlutterError;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.FlutterError = i2;
        return i != i2;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.ICustomTabsServiceStubProxy = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.ICustomTabsServiceDefault = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.FlutterError & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.FlutterError & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.FlutterError & 1) == 1;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.ArtificialStackFrames != null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.IEngagementSignalsCallback_Parcel;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.ICustomTabsService_Parcel;
        return charSequence == null ? this.IEngagementSignalsCallbackDefault : charSequence;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.IEngagementSignalsCallbackDefault;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final ActionProvider IsEnabledMessage() {
        return this.ColorUtils;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.ArtificialStackFrames;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.ToggleMessageCompanion;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.ColorUtilsCompanion;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.ICustomTabsCallbackStub;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.ICustomTabsServiceDefault;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.ICustomTabsCallbackStubProxy;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.ICustomTabsService;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this._BOUNDARY;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.ICustomTabsCallback;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.Messages_gKt;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.WakelockPlusApiCompanion;
    }
}
