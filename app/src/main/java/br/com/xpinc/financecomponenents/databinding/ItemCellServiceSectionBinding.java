package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemCellServiceSectionBinding extends ViewDataBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final RecyclerView ColorUtils;

    protected ItemCellServiceSectionBinding(Object obj, View view, RecyclerView recyclerView) {
        super(obj, view, 0);
        this.ColorUtils = recyclerView;
    }

    public static ItemCellServiceSectionBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        ItemCellServiceSectionBinding itemCellServiceSectionBindingColorUtils = i2 % 2 != 0 ? ColorUtils(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent()) : ColorUtils(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return itemCellServiceSectionBindingColorUtils;
        }
        throw null;
    }

    @Deprecated
    private static ItemCellServiceSectionBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        ItemCellServiceSectionBinding itemCellServiceSectionBinding = (ItemCellServiceSectionBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.IEngagementSignalsCallbackDefault : R.layout.IEngagementSignalsCallbackDefault, viewGroup, false, obj);
        int i3 = IsEnabledMessageCompanion + 9;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 99 / 0;
        }
        return itemCellServiceSectionBinding;
    }
}
