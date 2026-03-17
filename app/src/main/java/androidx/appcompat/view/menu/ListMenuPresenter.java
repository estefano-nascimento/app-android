package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ListMenuPresenter implements MenuPresenter, AdapterView.OnItemClickListener {
    Context ColorUtils;
    int ColorUtilsCompanion;
    public MenuAdapter FlutterError;
    public LayoutInflater IsEnabledMessage;
    int IsEnabledMessageCompanion;
    int Messages_gKt;
    private int ToggleMessage;
    MenuBuilder ToggleMessageCompanion;
    public ExpandedMenuView WakelockPlusApi;
    private MenuPresenter.Callback WakelockPlusApiCompanion;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
        return false;
    }

    public ListMenuPresenter(Context context, int i) {
        this(i);
        this.ColorUtils = context;
        this.IsEnabledMessage = LayoutInflater.from(context);
    }

    private ListMenuPresenter(int i) {
        this.IsEnabledMessageCompanion = i;
        this.Messages_gKt = 0;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void initForMenu(Context context, MenuBuilder menuBuilder) {
        if (this.Messages_gKt != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.Messages_gKt);
            this.ColorUtils = contextThemeWrapper;
            this.IsEnabledMessage = LayoutInflater.from(contextThemeWrapper);
        } else if (this.ColorUtils != null) {
            this.ColorUtils = context;
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = LayoutInflater.from(context);
            }
        }
        this.ToggleMessageCompanion = menuBuilder;
        MenuAdapter menuAdapter = this.FlutterError;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
        MenuAdapter menuAdapter = this.FlutterError;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        MenuDialogHelper menuDialogHelper = new MenuDialogHelper(subMenuBuilder);
        MenuBuilder menuBuilder = menuDialogHelper.FlutterError;
        AlertDialog.Builder builder = new AlertDialog.Builder(menuBuilder.getContext());
        ListMenuPresenter listMenuPresenter = new ListMenuPresenter(builder.getContext(), R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0);
        menuDialogHelper.ColorUtils = listMenuPresenter;
        listMenuPresenter.setCallback(menuDialogHelper);
        menuDialogHelper.FlutterError.addMenuPresenter(menuDialogHelper.ColorUtils);
        ListMenuPresenter listMenuPresenter2 = menuDialogHelper.ColorUtils;
        if (listMenuPresenter2.FlutterError == null) {
            listMenuPresenter2.FlutterError = listMenuPresenter2.new MenuAdapter();
        }
        builder.setAdapter(listMenuPresenter2.FlutterError, menuDialogHelper);
        View headerView = menuBuilder.getHeaderView();
        if (headerView != null) {
            builder.setCustomTitle(headerView);
        } else {
            builder.setIcon(menuBuilder.getHeaderIcon()).setTitle(menuBuilder.getHeaderTitle());
        }
        builder.setOnKeyListener(menuDialogHelper);
        AlertDialog alertDialogCreate = builder.create();
        menuDialogHelper.IsEnabledMessage = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(menuDialogHelper);
        WindowManager.LayoutParams attributes = menuDialogHelper.IsEnabledMessage.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        menuDialogHelper.IsEnabledMessage.show();
        MenuPresenter.Callback callback = this.WakelockPlusApiCompanion;
        if (callback == null) {
            return true;
        }
        callback.IsEnabledMessage(subMenuBuilder);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        MenuPresenter.Callback callback = this.WakelockPlusApiCompanion;
        if (callback != null) {
            callback.IsEnabledMessage(menuBuilder, z);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Callback.onItemClick_enter(view, i);
        try {
            this.ToggleMessageCompanion.performItemAction(this.FlutterError.getItem(i), this, 0);
        } finally {
            Callback.onItemClick_exit();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
        if (this.WakelockPlusApi == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.WakelockPlusApi;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.WakelockPlusApi.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public class MenuAdapter extends BaseAdapter {
        private int IsEnabledMessageCompanion = -1;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public MenuAdapter() {
            ColorUtils();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = ListMenuPresenter.this.ToggleMessageCompanion.getNonActionItems().size() - ListMenuPresenter.this.ColorUtilsCompanion;
            return this.IsEnabledMessageCompanion < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final MenuItemImpl getItem(int i) {
            ArrayList<MenuItemImpl> nonActionItems = ListMenuPresenter.this.ToggleMessageCompanion.getNonActionItems();
            int i2 = i + ListMenuPresenter.this.ColorUtilsCompanion;
            int i3 = this.IsEnabledMessageCompanion;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return nonActionItems.get(i2);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ListMenuPresenter.this.IsEnabledMessage.inflate(ListMenuPresenter.this.IsEnabledMessageCompanion, viewGroup, false);
            }
            ((MenuView.ItemView) view).initialize(getItem(i), 0);
            return view;
        }

        private void ColorUtils() {
            MenuItemImpl expandedItem = ListMenuPresenter.this.ToggleMessageCompanion.getExpandedItem();
            if (expandedItem != null) {
                ArrayList<MenuItemImpl> nonActionItems = ListMenuPresenter.this.ToggleMessageCompanion.getNonActionItems();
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
            ColorUtils();
            super.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(MenuPresenter.Callback callback) {
        this.WakelockPlusApiCompanion = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.ToggleMessage;
    }
}
