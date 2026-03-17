package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class MenuAdapter extends BaseAdapter {
    public MenuBuilder ColorUtils;
    private final LayoutInflater ColorUtilsCompanion;
    private final int FlutterError;
    boolean IsEnabledMessage;
    private int IsEnabledMessageCompanion = -1;
    private final boolean ToggleMessage;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public MenuAdapter(MenuBuilder menuBuilder, LayoutInflater layoutInflater, boolean z, int i) {
        this.ToggleMessage = z;
        this.ColorUtilsCompanion = layoutInflater;
        this.ColorUtils = menuBuilder;
        this.FlutterError = i;
        ColorUtilsCompanion();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> nonActionItems = this.ToggleMessage ? this.ColorUtils.getNonActionItems() : this.ColorUtils.getVisibleItems();
        if (this.IsEnabledMessageCompanion < 0) {
            return nonActionItems.size();
        }
        return nonActionItems.size() - 1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final MenuItemImpl getItem(int i) {
        ArrayList<MenuItemImpl> nonActionItems = this.ToggleMessage ? this.ColorUtils.getNonActionItems() : this.ColorUtils.getVisibleItems();
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return nonActionItems.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.ColorUtilsCompanion.inflate(this.FlutterError, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.ColorUtils.isGroupDividerEnabled() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        MenuView.ItemView itemView = (MenuView.ItemView) view;
        if (this.IsEnabledMessage) {
            listMenuItemView.setForceShowIcon(true);
        }
        itemView.initialize(getItem(i), 0);
        return view;
    }

    private void ColorUtilsCompanion() {
        MenuItemImpl expandedItem = this.ColorUtils.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<MenuItemImpl> nonActionItems = this.ColorUtils.getNonActionItems();
            int size = nonActionItems.size();
            for (int i = 0; i < size; i++) {
                if (nonActionItems.get(i) == expandedItem) {
                    this.IsEnabledMessageCompanion = i;
                    return;
                }
            }
        }
        this.IsEnabledMessageCompanion = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        ColorUtilsCompanion();
        super.notifyDataSetChanged();
    }
}
