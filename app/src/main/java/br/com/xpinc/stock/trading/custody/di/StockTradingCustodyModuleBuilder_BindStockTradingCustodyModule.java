package br.com.xpinc.stock.trading.custody.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.trading.custody.presentation.view.StockTradingCustodyFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingCustodyModuleBuilder_BindStockTradingCustodyModule {

    @FragmentScope
    @Subcomponent
    public interface StockTradingCustodyFragmentSubcomponent extends AndroidInjector<StockTradingCustodyFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingCustodyFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTradingCustodyFragmentSubcomponent.Factory factory);

    private StockTradingCustodyModuleBuilder_BindStockTradingCustodyModule() {
    }
}
