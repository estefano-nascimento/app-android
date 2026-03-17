package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingStopTradeFragmentModuleBuilder_StockStopTradingFragmentModule {

    @FragmentScope
    @Subcomponent
    public interface StockTradingStopTradeFragmentSubcomponent extends AndroidInjector<StockTradingStopTradeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingStopTradeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StockTradingStopTradeFragmentSubcomponent.Factory factory);

    private StockTradingStopTradeFragmentModuleBuilder_StockStopTradingFragmentModule() {
    }
}
