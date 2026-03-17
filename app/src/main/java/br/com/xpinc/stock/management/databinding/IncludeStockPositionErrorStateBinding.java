package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IncludeStockPositionErrorStateBinding extends ViewDataBinding {

    @Bindable
    protected StockPositionTableFragmentViewModel ColorUtils;
    public final SomaTextView FlutterError;

    public abstract void ColorUtilsCompanion(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel);

    protected IncludeStockPositionErrorStateBinding(Object obj, View view, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.FlutterError = somaTextView;
    }
}
