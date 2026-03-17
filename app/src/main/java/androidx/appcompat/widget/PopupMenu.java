package androidx.appcompat.widget;

import android.view.MenuItem;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes6.dex */
public class PopupMenu {
    public OnMenuItemClickListener ColorUtils;
    public OnDismissListener FlutterError;
    final MenuPopupHelper IsEnabledMessage;

    public interface OnDismissListener {
        void FlutterError();
    }

    public interface OnMenuItemClickListener {
        boolean ColorUtilsCompanion(MenuItem menuItem);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.PopupMenu$1, reason: invalid class name */
    class AnonymousClass1 implements MenuBuilder.Callback {
        final /* synthetic */ PopupMenu ColorUtilsCompanion;

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void onMenuModeChange(MenuBuilder menuBuilder) {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            if (this.ColorUtilsCompanion.ColorUtils != null) {
                return this.ColorUtilsCompanion.ColorUtils.ColorUtilsCompanion(menuItem);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.PopupMenu$2, reason: invalid class name */
    class AnonymousClass2 implements PopupWindow.OnDismissListener {
        final /* synthetic */ PopupMenu FlutterError;

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (this.FlutterError.FlutterError != null) {
                this.FlutterError.FlutterError.FlutterError();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.PopupMenu$3, reason: invalid class name */
    class AnonymousClass3 extends ForwardingListener {
        final /* synthetic */ PopupMenu IsEnabledMessageCompanion;

        @Override // androidx.appcompat.widget.ForwardingListener
        protected boolean FlutterError() {
            this.IsEnabledMessageCompanion.IsEnabledMessage.ColorUtilsCompanion();
            return true;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        protected boolean IsEnabledMessage() {
            this.IsEnabledMessageCompanion.IsEnabledMessage.IsEnabledMessageCompanion();
            return true;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        public ShowableListMenu IsEnabledMessageCompanion() {
            MenuPopupHelper menuPopupHelper = this.IsEnabledMessageCompanion.IsEnabledMessage;
            if (menuPopupHelper.ColorUtilsCompanion == null) {
                menuPopupHelper.ColorUtilsCompanion = menuPopupHelper.ColorUtils();
            }
            return menuPopupHelper.ColorUtilsCompanion;
        }
    }
}
