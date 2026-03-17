package br.com.xpinc.stock.management.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSimpleFilter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IncludeStockPositionHeaderBinding extends ViewDataBinding {
    public final ImageView ColorUtils;
    public final XPSimpleFilter ColorUtilsCompanion;

    @Bindable
    protected StockPositionFragmentViewModel FlutterError;
    public final ImageView IsEnabledMessage;

    public abstract void FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel);

    protected IncludeStockPositionHeaderBinding(Object obj, View view, ImageView imageView, ImageView imageView2, XPSimpleFilter xPSimpleFilter) {
        super(obj, view, 3);
        this.IsEnabledMessage = imageView;
        this.ColorUtils = imageView2;
        this.ColorUtilsCompanion = xPSimpleFilter;
    }
}
