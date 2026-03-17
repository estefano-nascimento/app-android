package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel;
import com.evrencoskun.tableview.TableView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStockPositionTableBinding extends ViewDataBinding {

    @Bindable
    protected StockPositionTableFragmentViewModel ColorUtils;
    public final TableView FlutterError;
    public final IncludeStockPositionEmptyStateBinding IsEnabledMessage;

    public abstract void FlutterError(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel);

    protected FragmentStockPositionTableBinding(Object obj, View view, IncludeStockPositionEmptyStateBinding includeStockPositionEmptyStateBinding, TableView tableView) {
        super(obj, view, 4);
        this.IsEnabledMessage = includeStockPositionEmptyStateBinding;
        this.FlutterError = tableView;
    }
}
