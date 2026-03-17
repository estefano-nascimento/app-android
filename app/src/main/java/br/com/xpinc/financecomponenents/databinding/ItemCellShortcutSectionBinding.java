package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemCellShortcutSectionBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final RecyclerView ColorUtils;

    protected ItemCellShortcutSectionBinding(Object obj, View view, RecyclerView recyclerView) {
        super(obj, view, 0);
        this.ColorUtils = recyclerView;
    }

    public static ItemCellShortcutSectionBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        return IsEnabledMessage(layoutInflater, viewGroup, i2 % 2 == 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static ItemCellShortcutSectionBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ItemCellShortcutSectionBinding itemCellShortcutSectionBinding = (ItemCellShortcutSectionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ICustomTabsServiceStubProxy, viewGroup, false, obj);
        int i4 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return itemCellShortcutSectionBinding;
        }
        throw null;
    }
}
