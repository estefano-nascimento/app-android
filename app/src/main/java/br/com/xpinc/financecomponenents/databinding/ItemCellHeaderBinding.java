package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemCellHeaderBinding extends ViewDataBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final TextView ColorUtilsCompanion;
    public final TextView IsEnabledMessageCompanion;

    protected ItemCellHeaderBinding(Object obj, View view, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtilsCompanion = textView2;
    }

    public static ItemCellHeaderBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static ItemCellHeaderBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ItemCellHeaderBinding itemCellHeaderBinding = (ItemCellHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ICustomTabsServiceStub, viewGroup, false, obj);
        int i4 = ColorUtils + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return itemCellHeaderBinding;
    }
}
