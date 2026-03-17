package br.com.xpinc.stock.trading.termtrading.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingTermTradeFragmentModuleBuilder_StockTradingTermTradeFragmentModule {

    @FragmentScope
    @Subcomponent
    public interface StockTradingTermTradeFragmentSubcomponent extends AndroidInjector<StockTradingTermTradeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingTermTradeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StockTradingTermTradeFragmentSubcomponent.Factory factory);

    private StockTradingTermTradeFragmentModuleBuilder_StockTradingTermTradeFragmentModule() {
    }
}
