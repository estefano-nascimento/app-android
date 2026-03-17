package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingOrderDetailModuleBuilder_BindStockTradingOrderDetailFragment {

    @Subcomponent
    public interface StockTradingDetailFragmentSubcomponent extends AndroidInjector<StockTradingDetailFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingDetailFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockTradingDetailFragmentSubcomponent.Factory factory);

    private StockTradingOrderDetailModuleBuilder_BindStockTradingOrderDetailFragment() {
    }
}
