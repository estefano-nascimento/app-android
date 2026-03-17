package br.com.xpinc.stock.trading.tradinginformation.di;

import br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingInformationModuleBuilder_StockSimpleInformationFragmentModule {

    @Subcomponent
    public interface StockTradingInformationFragmentSubcomponent extends AndroidInjector<StockTradingInformationFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingInformationFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StockTradingInformationFragmentSubcomponent.Factory factory);

    private StockTradingInformationModuleBuilder_StockSimpleInformationFragmentModule() {
    }
}
