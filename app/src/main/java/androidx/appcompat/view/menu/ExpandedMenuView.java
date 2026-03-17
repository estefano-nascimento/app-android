package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.TintTypedArray;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes2.dex */
public final class ExpandedMenuView extends ListView implements MenuBuilder.ItemInvoker, MenuView, AdapterView.OnItemClickListener {
    private static final int[] IsEnabledMessageCompanion = {R.attr.background, R.attr.divider};
    private MenuBuilder IsEnabledMessage;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(context, attributeSet, IsEnabledMessageCompanion, i, 0);
        if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(0)) {
            setBackgroundDrawable(tintTypedArrayColorUtils.ColorUtilsCompanion(0));
        }
        if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(1)) {
            setDivider(tintTypedArrayColorUtils.ColorUtilsCompanion(1));
        }
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    public final boolean IsEnabledMessage(MenuItemImpl menuItemImpl) {
        return this.IsEnabledMessage.performItemAction(menuItemImpl, 0);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Callback.onItemClick_enter(view, i);
        try {
            this.IsEnabledMessage.performItemAction((MenuItemImpl) getAdapter().getItem(i), 0);
        } finally {
            Callback.onItemClick_exit();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public final void initialize(MenuBuilder menuBuilder) {
        this.IsEnabledMessage = menuBuilder;
    }
}
