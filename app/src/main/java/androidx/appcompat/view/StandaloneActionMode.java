package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class StandaloneActionMode extends ActionMode implements MenuBuilder.Callback {
    private ActionBarContextView ColorUtilsCompanion;
    private Context IsEnabledMessage;
    private ActionMode.Callback IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private boolean ToggleMessageCompanion;
    private WeakReference<View> WakelockPlusApi;
    private MenuBuilder WakelockPlusApiCompanion;

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.Callback callback, boolean z) {
        this.IsEnabledMessage = context;
        this.ColorUtilsCompanion = actionBarContextView;
        this.IsEnabledMessageCompanion = callback;
        MenuBuilder defaultShowAsAction = new MenuBuilder(actionBarContextView.getContext()).setDefaultShowAsAction(1);
        this.WakelockPlusApiCompanion = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
        this.Messages_gKt = z;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void IsEnabledMessageCompanion(CharSequence charSequence) {
        this.ColorUtilsCompanion.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void ColorUtils(CharSequence charSequence) {
        this.ColorUtilsCompanion.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void IsEnabledMessage(int i) {
        this.ColorUtilsCompanion.setTitle(this.IsEnabledMessage.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void IsEnabledMessageCompanion(int i) {
        this.ColorUtilsCompanion.setSubtitle(this.IsEnabledMessage.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void IsEnabledMessageCompanion(boolean z) {
        super.IsEnabledMessageCompanion(z);
        this.ColorUtilsCompanion.setTitleOptional(z);
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void IsEnabledMessage(View view) {
        this.ColorUtilsCompanion.setCustomView(view);
        this.WakelockPlusApi = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void ToggleMessageCompanion() {
        this.IsEnabledMessageCompanion.FlutterError(this, this.WakelockPlusApiCompanion);
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void IsEnabledMessageCompanion() {
        if (this.ToggleMessageCompanion) {
            return;
        }
        this.ToggleMessageCompanion = true;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(this);
    }

    @Override // androidx.appcompat.view.ActionMode
    public final View IsEnabledMessage() {
        WeakReference<View> weakReference = this.WakelockPlusApi;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final MenuInflater FlutterError() {
        return new SupportMenuInflater(this.ColorUtilsCompanion.getContext());
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public void onMenuModeChange(MenuBuilder menuBuilder) {
        this.IsEnabledMessageCompanion.FlutterError(this, this.WakelockPlusApiCompanion);
        this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.appcompat.view.ActionMode
    public final CharSequence WakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion.ToggleMessage;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final CharSequence WakelockPlusApi() {
        return this.ColorUtilsCompanion.WakelockPlusApiCompanion;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final boolean Messages_gKt() {
        return this.ColorUtilsCompanion.WakelockPlusApi;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final Menu ColorUtilsCompanion() {
        return this.WakelockPlusApiCompanion;
    }
}
