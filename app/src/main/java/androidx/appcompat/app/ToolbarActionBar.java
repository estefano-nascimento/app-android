package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ToolbarWidgetWrapper;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class ToolbarActionBar extends ActionBar {
    final Window.Callback ColorUtils;
    private boolean ColorUtilsCompanion;
    boolean FlutterError;
    final AppCompatDelegateImpl.ActionBarMenuCallback IsEnabledMessage;
    final DecorToolbar IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private final Toolbar.OnMenuItemClickListener ToggleMessage;
    private ArrayList<ActionBar.OnMenuVisibilityListener> WakelockPlusApiCompanion = new ArrayList<>();
    private final Runnable ToggleMessageCompanion = new Runnable() { // from class: androidx.appcompat.app.ToolbarActionBar.1
        @Override // java.lang.Runnable
        public void run() {
            ToolbarActionBar toolbarActionBar = ToolbarActionBar.this;
            Menu menuWakelockPlusApiCompanionExternalSyntheticLambda1 = toolbarActionBar.WakelockPlusApiCompanionExternalSyntheticLambda1();
            MenuBuilder menuBuilder = menuWakelockPlusApiCompanionExternalSyntheticLambda1 instanceof MenuBuilder ? (MenuBuilder) menuWakelockPlusApiCompanionExternalSyntheticLambda1 : null;
            if (menuBuilder != null) {
                menuBuilder.stopDispatchingItemsChanged();
            }
            try {
                menuWakelockPlusApiCompanionExternalSyntheticLambda1.clear();
                if (!toolbarActionBar.ColorUtils.onCreatePanelMenu(0, menuWakelockPlusApiCompanionExternalSyntheticLambda1) || !toolbarActionBar.ColorUtils.onPreparePanel(0, null, menuWakelockPlusApiCompanionExternalSyntheticLambda1)) {
                    menuWakelockPlusApiCompanionExternalSyntheticLambda1.clear();
                }
            } finally {
                if (menuBuilder != null) {
                    menuBuilder.startDispatchingItemsChanged();
                }
            }
        }
    };

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtils(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(boolean z) {
    }

    ToolbarActionBar(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        Toolbar.OnMenuItemClickListener onMenuItemClickListener = new Toolbar.OnMenuItemClickListener() { // from class: androidx.appcompat.app.ToolbarActionBar.2
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean ColorUtils(MenuItem menuItem) {
                return ToolbarActionBar.this.ColorUtils.onMenuItemSelected(0, menuItem);
            }
        };
        this.ToggleMessage = onMenuItemClickListener;
        Preconditions.IsEnabledMessage(toolbar);
        ToolbarWidgetWrapper toolbarWidgetWrapper = new ToolbarWidgetWrapper(toolbar, false);
        this.IsEnabledMessageCompanion = toolbarWidgetWrapper;
        this.ColorUtils = (Window.Callback) Preconditions.IsEnabledMessage(callback);
        toolbarWidgetWrapper.IsEnabledMessage(callback);
        toolbar.setOnMenuItemClickListener(onMenuItemClickListener);
        toolbarWidgetWrapper.ColorUtils(charSequence);
        this.IsEnabledMessage = new ToolbarMenuCallback();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(float f) {
        ViewCompat.ColorUtils((View) this.IsEnabledMessageCompanion.Messages_gKt(), 0.0f);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final Context FlutterError() {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtils(Drawable drawable) {
        this.IsEnabledMessageCompanion.ColorUtils(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtilsCompanion(int i) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(CharSequence charSequence) {
        this.IsEnabledMessageCompanion.FlutterError(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void FlutterError(int i) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void FlutterError(Configuration configuration) {
        super.FlutterError(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessage(CharSequence charSequence) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtilsCompanion(CharSequence charSequence) {
        this.IsEnabledMessageCompanion.ColorUtils(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void WakelockPlusApi() {
        this.IsEnabledMessageCompanion.FlutterError((this.IsEnabledMessageCompanion.IsEnabledMessage() & (-3)) | 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtilsCompanion(boolean z) {
        this.IsEnabledMessageCompanion.FlutterError(((z ? 4 : 0) & 4) | ((-5) & this.IsEnabledMessageCompanion.IsEnabledMessage()));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void FlutterError(boolean z) {
        this.IsEnabledMessageCompanion.FlutterError(((z ? 8 : 0) & 8) | ((-9) & this.IsEnabledMessageCompanion.IsEnabledMessage()));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(Drawable drawable) {
        this.IsEnabledMessageCompanion.FlutterError(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int ColorUtils() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void WakelockPlusApiCompanioncodec2() {
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean Messages_gKt() {
        return this.IsEnabledMessageCompanion.ToggleMessageCompanion() == 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean ToggleMessageCompanion() {
        return this.IsEnabledMessageCompanion.ArtificialStackFrames();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean IsEnabledMessage() {
        return this.IsEnabledMessageCompanion.WakelockPlusApiCodec();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean WakelockPlusApiCompanion() {
        this.IsEnabledMessageCompanion.Messages_gKt().removeCallbacks(this.ToggleMessageCompanion);
        ViewCompat.ColorUtils(this.IsEnabledMessageCompanion.Messages_gKt(), this.ToggleMessageCompanion);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean ColorUtilsCompanion() {
        if (!this.IsEnabledMessageCompanion.ToggleMessage()) {
            return false;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean IsEnabledMessageCompanion(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            this.IsEnabledMessageCompanion.ArtificialStackFrames();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean IsEnabledMessageCompanion(int i, KeyEvent keyEvent) {
        Menu menuWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (menuWakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            return false;
        }
        menuWakelockPlusApiCompanionExternalSyntheticLambda1.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuWakelockPlusApiCompanionExternalSyntheticLambda1.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    final void ToggleMessage() {
        this.IsEnabledMessageCompanion.Messages_gKt().removeCallbacks(this.ToggleMessageCompanion);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessage(boolean z) {
        if (z == this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtilsCompanion = z;
        int size = this.WakelockPlusApiCompanion.size();
        for (int i = 0; i < size; i++) {
            this.WakelockPlusApiCompanion.get(i);
        }
    }

    class ToolbarMenuCallback implements AppCompatDelegateImpl.ActionBarMenuCallback {
        ToolbarMenuCallback() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        public boolean ColorUtilsCompanion(int i) {
            if (i != 0 || ToolbarActionBar.this.FlutterError) {
                return false;
            }
            ToolbarActionBar.this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2();
            ToolbarActionBar.this.FlutterError = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        public View IsEnabledMessageCompanion(int i) {
            if (i == 0) {
                return new View(ToolbarActionBar.this.IsEnabledMessageCompanion.ColorUtilsCompanion());
            }
            return null;
        }
    }

    final Menu WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (!this.Messages_gKt) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(new ActionMenuPresenterCallback(), new MenuBuilderCallback());
            this.Messages_gKt = true;
        }
        return this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
    }

    final class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        private boolean ColorUtilsCompanion;

        ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final boolean IsEnabledMessage(MenuBuilder menuBuilder) {
            ToolbarActionBar.this.ColorUtils.onMenuOpened(108, menuBuilder);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final void IsEnabledMessage(MenuBuilder menuBuilder, boolean z) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            ToolbarActionBar.this.IsEnabledMessageCompanion.ColorUtils();
            ToolbarActionBar.this.ColorUtils.onPanelClosed(108, menuBuilder);
            this.ColorUtilsCompanion = false;
        }
    }

    final class MenuBuilderCallback implements MenuBuilder.Callback {
        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            return false;
        }

        MenuBuilderCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public final void onMenuModeChange(MenuBuilder menuBuilder) {
            if (ToolbarActionBar.this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                ToolbarActionBar.this.ColorUtils.onPanelClosed(108, menuBuilder);
            } else if (ToolbarActionBar.this.ColorUtils.onPreparePanel(0, null, menuBuilder)) {
                ToolbarActionBar.this.ColorUtils.onMenuOpened(108, menuBuilder);
            }
        }
    }
}
