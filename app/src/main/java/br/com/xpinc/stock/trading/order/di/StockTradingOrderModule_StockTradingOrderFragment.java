package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingOrderModule_StockTradingOrderFragment {

    @Subcomponent
    public interface StockTradingOrderFragmentSubcomponent extends AndroidInjector<StockTradingOrderFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingOrderFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTradingOrderFragmentSubcomponent.Factory factory);

    private StockTradingOrderModule_StockTradingOrderFragment() {
    }
}
