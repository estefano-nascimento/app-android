package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InsightsFragmentBinding extends ViewDataBinding {

    @Bindable
    protected InsightsViewModel FlutterError;

    public abstract void FlutterError(InsightsViewModel insightsViewModel);

    protected InsightsFragmentBinding(Object obj, View view) {
        super(obj, view, 2);
    }
}
