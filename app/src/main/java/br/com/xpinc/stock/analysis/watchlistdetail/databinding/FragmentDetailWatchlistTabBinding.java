package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager;
import com.xpinc.soma.tablayout.SomaTabLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentDetailWatchlistTabBinding extends ViewDataBinding {

    @Bindable
    protected WatchlistDetailTabViewModel ColorUtilsCompanion;
    public final XPViewPager FlutterError;
    public final SomaTabLayout IsEnabledMessage;

    public abstract void ColorUtilsCompanion(WatchlistDetailTabViewModel watchlistDetailTabViewModel);

    protected FragmentDetailWatchlistTabBinding(Object obj, View view, SomaTabLayout somaTabLayout, XPViewPager xPViewPager) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTabLayout;
        this.FlutterError = xPViewPager;
    }
}
