package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuItem implements SupportMenuItem {
    private MenuItem.OnMenuItemClickListener ColorUtils;
    private Context ColorUtilsCompanion;
    private CharSequence ICustomTabsCallback;
    private CharSequence ICustomTabsCallbackDefault;
    private CharSequence IsEnabledMessage;
    private Drawable Messages_gKt;
    private char WakelockPlusApiCompanionExternalSyntheticLambda0;
    private Intent WakelockPlusApiCompanionExternalSyntheticLambda1;
    private char _BOUNDARY;
    private CharSequence _CREATION;
    private int CoroutineDebuggingKt = 4096;
    private int ArtificialStackFrames = 4096;
    private ColorStateList WakelockPlusApiCompanion = null;
    private PorterDuff.Mode WakelockPlusApi = null;
    private boolean ToggleMessageCompanion = false;
    private boolean ToggleMessage = false;
    private int IsEnabledMessageCompanion = 16;
    private final int WakelockPlusApiCompanioncodec2 = R.id.home;
    private final int FlutterError = 0;
    private final int WakelockPlusApiCodec = 0;

    @Override // androidx.core.internal.view.SupportMenuItem
    public final ActionProvider IsEnabledMessage() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    public ActionMenuItem(Context context, CharSequence charSequence) {
        this.ColorUtilsCompanion = context;
        this.ICustomTabsCallbackDefault = charSequence;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Character.toLowerCase(c);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Character.toLowerCase(c);
        this.ArtificialStackFrames = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.Messages_gKt = drawable;
        ColorUtilsCompanion();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.Messages_gKt = ContextCompat.getDrawable(this.ColorUtilsCompanion, i);
        ColorUtilsCompanion();
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this._BOUNDARY = c;
        this.CoroutineDebuggingKt = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this._BOUNDARY = c;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Character.toLowerCase(c2);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this._BOUNDARY = c;
        this.CoroutineDebuggingKt = KeyEvent.normalizeMetaState(i);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Character.toLowerCase(c2);
        this.ArtificialStackFrames = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.ICustomTabsCallbackDefault = this.ColorUtilsCompanion.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final SupportMenuItem ColorUtils(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.WakelockPlusApiCompanion = colorStateList;
        this.ToggleMessageCompanion = true;
        ColorUtilsCompanion();
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.WakelockPlusApi = mode;
        this.ToggleMessage = true;
        ColorUtilsCompanion();
        return this;
    }

    private void ColorUtilsCompanion() {
        Drawable drawable = this.Messages_gKt;
        if (drawable != null) {
            if (this.ToggleMessageCompanion || this.ToggleMessage) {
                Drawable drawableWakelockPlusApi = DrawableCompat.WakelockPlusApi(drawable);
                this.Messages_gKt = drawableWakelockPlusApi;
                Drawable drawableMutate = drawableWakelockPlusApi.mutate();
                this.Messages_gKt = drawableMutate;
                if (this.ToggleMessageCompanion) {
                    DrawableCompat.ColorUtils(drawableMutate, this.WakelockPlusApiCompanion);
                }
                if (this.ToggleMessage) {
                    DrawableCompat.FlutterError(this.Messages_gKt, this.WakelockPlusApi);
                }
            }
        }
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public /* synthetic */ MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public /* synthetic */ MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        this.IsEnabledMessage = charSequence;
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public /* synthetic */ MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        this._CREATION = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        this.IsEnabledMessageCompanion = (z ? 0 : 8) | (this.IsEnabledMessageCompanion & 8);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final SupportMenuItem ColorUtils(CharSequence charSequence) {
        this._CREATION = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.ICustomTabsCallback = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.ICustomTabsCallbackDefault = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.ColorUtils = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this._BOUNDARY = c;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.IsEnabledMessageCompanion = (z ? 16 : 0) | (this.IsEnabledMessageCompanion & (-17));
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final SupportMenuItem ColorUtilsCompanion(CharSequence charSequence) {
        this.IsEnabledMessage = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.IsEnabledMessageCompanion = (z ? 2 : 0) | (this.IsEnabledMessageCompanion & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.IsEnabledMessageCompanion = (z ? 1 : 0) | (this.IsEnabledMessageCompanion & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.IsEnabledMessageCompanion & 8) == 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.IsEnabledMessageCompanion & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.IsEnabledMessageCompanion & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.IsEnabledMessageCompanion & 1) != 0;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this._CREATION;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.ICustomTabsCallback;
        return charSequence == null ? this.ICustomTabsCallbackDefault : charSequence;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.WakelockPlusApiCodec;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this._BOUNDARY;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.CoroutineDebuggingKt;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.Messages_gKt;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.FlutterError;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.IsEnabledMessage;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.ArtificialStackFrames;
    }
}
