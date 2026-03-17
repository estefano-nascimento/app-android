package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.MenuItem;
import androidx.core.internal.view.SupportMenuItem;

/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemCompat {

    /* JADX INFO: loaded from: classes6.dex */
    @Deprecated
    public interface OnActionExpandListener {
        boolean ColorUtils(MenuItem menuItem);

        boolean ColorUtilsCompanion(MenuItem menuItem);
    }

    public static MenuItem IsEnabledMessage(MenuItem menuItem, ActionProvider actionProvider) {
        return menuItem instanceof SupportMenuItem ? ((SupportMenuItem) menuItem).ColorUtils(actionProvider) : menuItem;
    }

    /* JADX INFO: renamed from: androidx.core.view.MenuItemCompat$1, reason: invalid class name */
    class AnonymousClass1 implements MenuItem.OnActionExpandListener {
        final /* synthetic */ OnActionExpandListener IsEnabledMessage;

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.IsEnabledMessage.ColorUtils(menuItem);
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.IsEnabledMessage.ColorUtilsCompanion(menuItem);
        }
    }

    public static void FlutterError(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).ColorUtilsCompanion(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.IsEnabledMessage(menuItem, charSequence);
        }
    }

    public static void IsEnabledMessageCompanion(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).ColorUtils(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.FlutterError(menuItem, charSequence);
        }
    }

    public static void FlutterError(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.ColorUtilsCompanion(menuItem, c, i);
        }
    }

    public static void ColorUtils(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.IsEnabledMessageCompanion(menuItem, c, i);
        }
    }

    public static void ColorUtilsCompanion(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.FlutterError(menuItem, colorStateList);
        }
    }

    public static void ColorUtils(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.IsEnabledMessageCompanion(menuItem, mode);
        }
    }

    private MenuItemCompat() {
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static MenuItem IsEnabledMessage(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        static MenuItem FlutterError(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }

        static MenuItem ColorUtilsCompanion(MenuItem menuItem, char c, int i) {
            return menuItem.setNumericShortcut(c, i);
        }

        static MenuItem IsEnabledMessageCompanion(MenuItem menuItem, char c, int i) {
            return menuItem.setAlphabeticShortcut(c, i);
        }

        static MenuItem FlutterError(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        static MenuItem IsEnabledMessageCompanion(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }
    }
}
