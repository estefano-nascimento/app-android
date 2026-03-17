package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseMenuPresenter implements MenuPresenter {
    public MenuPresenter.Callback ColorUtils;
    protected Context ColorUtilsCompanion;
    public int FlutterError;
    protected LayoutInflater IsEnabledMessage;
    public MenuBuilder IsEnabledMessageCompanion;
    protected Context Messages_gKt;
    private int ToggleMessage;
    protected LayoutInflater ToggleMessageCompanion;
    public MenuView WakelockPlusApi;
    private int WakelockPlusApiCompanion;

    public boolean ColorUtilsCompanion(MenuItemImpl menuItemImpl) {
        return true;
    }

    public abstract void IsEnabledMessageCompanion(MenuItemImpl menuItemImpl, MenuView.ItemView itemView);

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

    public BaseMenuPresenter(Context context, int i, int i2) {
        this.Messages_gKt = context;
        this.ToggleMessageCompanion = LayoutInflater.from(context);
        this.WakelockPlusApiCompanion = i;
        this.ToggleMessage = i2;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.ColorUtilsCompanion = context;
        this.IsEnabledMessage = LayoutInflater.from(context);
        this.IsEnabledMessageCompanion = menuBuilder;
    }

    public MenuView ColorUtilsCompanion(ViewGroup viewGroup) {
        if (this.WakelockPlusApi == null) {
            MenuView menuView = (MenuView) this.ToggleMessageCompanion.inflate(this.WakelockPlusApiCompanion, viewGroup, false);
            this.WakelockPlusApi = menuView;
            menuView.initialize(this.IsEnabledMessageCompanion);
            updateMenuView(true);
        }
        return this.WakelockPlusApi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.WakelockPlusApi;
        if (viewGroup == null) {
            return;
        }
        MenuBuilder menuBuilder = this.IsEnabledMessageCompanion;
        int i = 0;
        if (menuBuilder != null) {
            menuBuilder.flagActionItems();
            ArrayList<MenuItemImpl> visibleItems = this.IsEnabledMessageCompanion.getVisibleItems();
            int size = visibleItems.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                MenuItemImpl menuItemImpl = visibleItems.get(i3);
                if (ColorUtilsCompanion(menuItemImpl)) {
                    View childAt = viewGroup.getChildAt(i2);
                    MenuItemImpl itemData = childAt instanceof MenuView.ItemView ? ((MenuView.ItemView) childAt).getItemData() : null;
                    View viewColorUtilsCompanion = ColorUtilsCompanion(menuItemImpl, childAt, viewGroup);
                    if (menuItemImpl != itemData) {
                        viewColorUtilsCompanion.setPressed(false);
                        viewColorUtilsCompanion.jumpDrawablesToCurrentState();
                    }
                    if (viewColorUtilsCompanion != childAt) {
                        ViewGroup viewGroup2 = (ViewGroup) viewColorUtilsCompanion.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewColorUtilsCompanion);
                        }
                        ((ViewGroup) this.WakelockPlusApi).addView(viewColorUtilsCompanion, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!ColorUtilsCompanion(viewGroup, i)) {
                i++;
            }
        }
    }

    public boolean ColorUtilsCompanion(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View ColorUtilsCompanion(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        MenuView.ItemView itemView;
        if (view instanceof MenuView.ItemView) {
            itemView = (MenuView.ItemView) view;
        } else {
            itemView = (MenuView.ItemView) this.ToggleMessageCompanion.inflate(this.ToggleMessage, viewGroup, false);
        }
        IsEnabledMessageCompanion(menuItemImpl, itemView);
        return (View) itemView;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        MenuPresenter.Callback callback = this.ColorUtils;
        if (callback != null) {
            callback.IsEnabledMessage(menuBuilder, z);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        MenuPresenter.Callback callback = this.ColorUtils;
        MenuBuilder menuBuilder = subMenuBuilder;
        if (callback == null) {
            return false;
        }
        if (subMenuBuilder == null) {
            menuBuilder = this.IsEnabledMessageCompanion;
        }
        return callback.IsEnabledMessage(menuBuilder);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(MenuPresenter.Callback callback) {
        this.ColorUtils = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.FlutterError;
    }
}
