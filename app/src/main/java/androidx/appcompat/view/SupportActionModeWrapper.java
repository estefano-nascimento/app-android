package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenu;
import androidx.core.internal.view.SupportMenuItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class SupportActionModeWrapper extends android.view.ActionMode {
    final Context ColorUtils;
    final ActionMode IsEnabledMessageCompanion;

    public SupportActionModeWrapper(Context context, ActionMode actionMode) {
        this.ColorUtils = context;
        this.IsEnabledMessageCompanion = actionMode;
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(charSequence);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.IsEnabledMessageCompanion.ColorUtils(charSequence);
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.IsEnabledMessageCompanion.ToggleMessageCompanion();
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuWrapperICS(this.ColorUtils, (SupportMenu) this.IsEnabledMessageCompanion.ColorUtilsCompanion());
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.IsEnabledMessageCompanion.WakelockPlusApi();
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(i);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i);
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(view);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(z);
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.IsEnabledMessageCompanion.Messages_gKt();
    }

    public static class CallbackWrapper implements ActionMode.Callback {
        final ActionMode.Callback FlutterError;
        final Context IsEnabledMessage;
        final ArrayList<SupportActionModeWrapper> ColorUtilsCompanion = new ArrayList<>();
        final SimpleArrayMap<Menu, Menu> IsEnabledMessageCompanion = new SimpleArrayMap<>();

        public CallbackWrapper(Context context, ActionMode.Callback callback) {
            this.IsEnabledMessage = context;
            this.FlutterError = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean ColorUtilsCompanion(ActionMode actionMode, Menu menu) {
            return this.FlutterError.onCreateActionMode(ColorUtils(actionMode), IsEnabledMessageCompanion(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean FlutterError(ActionMode actionMode, Menu menu) {
            return this.FlutterError.onPrepareActionMode(ColorUtils(actionMode), IsEnabledMessageCompanion(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean IsEnabledMessageCompanion(ActionMode actionMode, MenuItem menuItem) {
            return this.FlutterError.onActionItemClicked(ColorUtils(actionMode), new MenuItemWrapperICS(this.IsEnabledMessage, (SupportMenuItem) menuItem));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public void ColorUtilsCompanion(ActionMode actionMode) {
            this.FlutterError.onDestroyActionMode(ColorUtils(actionMode));
        }

        private Menu IsEnabledMessageCompanion(Menu menu) {
            Menu menu2 = this.IsEnabledMessageCompanion.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuWrapperICS menuWrapperICS = new MenuWrapperICS(this.IsEnabledMessage, (SupportMenu) menu);
            this.IsEnabledMessageCompanion.put(menu, menuWrapperICS);
            return menuWrapperICS;
        }

        public final android.view.ActionMode ColorUtils(ActionMode actionMode) {
            int size = this.ColorUtilsCompanion.size();
            for (int i = 0; i < size; i++) {
                SupportActionModeWrapper supportActionModeWrapper = this.ColorUtilsCompanion.get(i);
                if (supportActionModeWrapper != null && supportActionModeWrapper.IsEnabledMessageCompanion == actionMode) {
                    return supportActionModeWrapper;
                }
            }
            SupportActionModeWrapper supportActionModeWrapper2 = new SupportActionModeWrapper(this.IsEnabledMessage, actionMode);
            this.ColorUtilsCompanion.add(supportActionModeWrapper2);
            return supportActionModeWrapper2;
        }
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.IsEnabledMessageCompanion.FlutterError;
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.IsEnabledMessageCompanion.ColorUtils;
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.IsEnabledMessageCompanion.FlutterError = obj;
    }
}
