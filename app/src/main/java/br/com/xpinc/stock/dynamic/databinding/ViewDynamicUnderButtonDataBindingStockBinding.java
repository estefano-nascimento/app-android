package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.ClickControl;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicUnderButtonDataBindingStockBinding extends ViewDataBinding {
    public final XPUnderButtonStock ColorUtils;

    @Bindable
    protected ClickControl ColorUtilsCompanion;

    @Bindable
    protected SimpleVO IsEnabledMessageCompanion;

    public abstract void ColorUtils(ClickControl clickControl);

    public abstract void FlutterError(SimpleVO simpleVO);

    protected ViewDynamicUnderButtonDataBindingStockBinding(Object obj, View view, XPUnderButtonStock xPUnderButtonStock) {
        super(obj, view, 0);
        this.ColorUtils = xPUnderButtonStock;
    }
}
