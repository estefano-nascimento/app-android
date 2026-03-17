package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewXpbuttonStockBinding extends ViewDataBinding {
    public final XPButtonStock ColorUtils;

    @Bindable
    protected ButtonVO FlutterError;

    public abstract void ColorUtilsCompanion(ButtonVO buttonVO);

    protected ViewXpbuttonStockBinding(Object obj, View view, XPButtonStock xPButtonStock) {
        super(obj, view, 0);
        this.ColorUtils = xPButtonStock;
    }
}
