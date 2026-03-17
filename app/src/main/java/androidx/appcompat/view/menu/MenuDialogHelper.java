package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.ListMenuPresenter.MenuAdapter;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes2.dex */
class MenuDialogHelper implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, MenuPresenter.Callback {
    ListMenuPresenter ColorUtils;
    MenuBuilder FlutterError;
    AlertDialog IsEnabledMessage;
    private MenuPresenter.Callback IsEnabledMessageCompanion;

    public MenuDialogHelper(MenuBuilder menuBuilder) {
        this.FlutterError = menuBuilder;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.IsEnabledMessage.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.IsEnabledMessage.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.FlutterError.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.FlutterError.performShortcut(i, keyEvent, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.ColorUtils.onCloseMenu(this.FlutterError, true);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public void IsEnabledMessage(MenuBuilder menuBuilder, boolean z) {
        AlertDialog alertDialog;
        if ((z || menuBuilder == this.FlutterError) && (alertDialog = this.IsEnabledMessage) != null) {
            alertDialog.dismiss();
        }
        MenuPresenter.Callback callback = this.IsEnabledMessageCompanion;
        if (callback != null) {
            callback.IsEnabledMessage(menuBuilder, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public boolean IsEnabledMessage(MenuBuilder menuBuilder) {
        MenuPresenter.Callback callback = this.IsEnabledMessageCompanion;
        if (callback != null) {
            return callback.IsEnabledMessage(menuBuilder);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MenuBuilder menuBuilder = this.FlutterError;
        ListMenuPresenter listMenuPresenter = this.ColorUtils;
        if (listMenuPresenter.FlutterError == null) {
            listMenuPresenter.FlutterError = listMenuPresenter.new MenuAdapter();
        }
        menuBuilder.performItemAction((MenuItemImpl) listMenuPresenter.FlutterError.getItem(i), 0);
    }
}
