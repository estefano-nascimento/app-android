package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStockPositionGraphBinding extends ViewDataBinding {
    public final RecyclerView ColorUtils;

    @Bindable
    protected StockPositionGraphFragmentViewModel FlutterError;

    public abstract void ColorUtils(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel);

    protected FragmentStockPositionGraphBinding(Object obj, View view, RecyclerView recyclerView) {
        super(obj, view, 3);
        this.ColorUtils = recyclerView;
    }
}
