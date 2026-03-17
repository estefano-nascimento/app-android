package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingOrderDetailModuleBuilder_BindStockTradingOrderEditFragment {

    @Subcomponent
    public interface StockTradingEditOrderFragmentSubcomponent extends AndroidInjector<StockTradingEditOrderFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingEditOrderFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTradingEditOrderFragmentSubcomponent.Factory factory);

    private StockTradingOrderDetailModuleBuilder_BindStockTradingOrderEditFragment() {
    }
}
