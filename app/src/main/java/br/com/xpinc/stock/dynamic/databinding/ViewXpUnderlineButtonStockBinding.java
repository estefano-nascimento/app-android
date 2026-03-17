package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewXpUnderlineButtonStockBinding extends ViewDataBinding {

    @Bindable
    protected ButtonVO ColorUtils;
    public final XPUnderButtonStock IsEnabledMessageCompanion;

    public abstract void IsEnabledMessage(ButtonVO buttonVO);

    protected ViewXpUnderlineButtonStockBinding(Object obj, View view, XPUnderButtonStock xPUnderButtonStock) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = xPUnderButtonStock;
    }
}
