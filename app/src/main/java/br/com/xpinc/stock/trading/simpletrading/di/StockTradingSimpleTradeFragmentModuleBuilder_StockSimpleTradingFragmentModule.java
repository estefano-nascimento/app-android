package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingSimpleTradeFragmentModuleBuilder_StockSimpleTradingFragmentModule {

    @FragmentScope
    @Subcomponent
    public interface StockTradingSimpleTradeFragmentSubcomponent extends AndroidInjector<StockTradingSimpleTradeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingSimpleTradeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockTradingSimpleTradeFragmentSubcomponent.Factory factory);

    private StockTradingSimpleTradeFragmentModuleBuilder_StockSimpleTradingFragmentModule() {
    }
}
