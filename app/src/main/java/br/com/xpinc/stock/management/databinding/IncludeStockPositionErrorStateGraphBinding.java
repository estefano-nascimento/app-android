package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IncludeStockPositionErrorStateGraphBinding extends ViewDataBinding {

    @Bindable
    protected StockPositionGraphFragmentViewModel ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;

    public abstract void FlutterError(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel);

    protected IncludeStockPositionErrorStateGraphBinding(Object obj, View view, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTextView;
    }
}
