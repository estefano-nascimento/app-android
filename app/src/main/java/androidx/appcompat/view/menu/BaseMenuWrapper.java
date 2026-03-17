package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseMenuWrapper {
    private SimpleArrayMap<SupportMenuItem, MenuItem> ColorUtils;
    private SimpleArrayMap<SupportSubMenu, SubMenu> FlutterError;
    final Context IsEnabledMessageCompanion;

    BaseMenuWrapper(Context context) {
        this.IsEnabledMessageCompanion = context;
    }

    final MenuItem IsEnabledMessage(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem supportMenuItem = (SupportMenuItem) menuItem;
        if (this.ColorUtils == null) {
            this.ColorUtils = new SimpleArrayMap<>();
        }
        MenuItem menuItem2 = this.ColorUtils.get(supportMenuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.IsEnabledMessageCompanion, supportMenuItem);
        this.ColorUtils.put(supportMenuItem, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    final SubMenu IsEnabledMessage(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu supportSubMenu = (SupportSubMenu) subMenu;
        if (this.FlutterError == null) {
            this.FlutterError = new SimpleArrayMap<>();
        }
        SubMenu subMenu2 = this.FlutterError.get(supportSubMenu);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS subMenuWrapperICS = new SubMenuWrapperICS(this.IsEnabledMessageCompanion, supportSubMenu);
        this.FlutterError.put(supportSubMenu, subMenuWrapperICS);
        return subMenuWrapperICS;
    }

    final void IsEnabledMessage() {
        SimpleArrayMap<SupportMenuItem, MenuItem> simpleArrayMap = this.ColorUtils;
        if (simpleArrayMap != null) {
            simpleArrayMap.clear();
        }
        SimpleArrayMap<SupportSubMenu, SubMenu> simpleArrayMap2 = this.FlutterError;
        if (simpleArrayMap2 != null) {
            simpleArrayMap2.clear();
        }
    }

    final void ColorUtilsCompanion(int i) {
        if (this.ColorUtils == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.ColorUtils.getSize()) {
            if (this.ColorUtils.keyAt(i2).getGroupId() == i) {
                this.ColorUtils.removeAt(i2);
                i2--;
            }
            i2++;
        }
    }

    final void IsEnabledMessageCompanion(int i) {
        if (this.ColorUtils == null) {
            return;
        }
        for (int i2 = 0; i2 < this.ColorUtils.getSize(); i2++) {
            if (this.ColorUtils.keyAt(i2).getItemId() == i) {
                this.ColorUtils.removeAt(i2);
                return;
            }
        }
    }
}
