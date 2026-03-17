package br.com.xpinc.stock.trading.warranty.di;

import br.com.xpinc.stock.trading.warranty.presentation.view.StockTradingWarrantyFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingWarrantyModuleBuilder_BindStockTradingWarrantyModule {

    @Subcomponent
    public interface StockTradingWarrantyFragmentSubcomponent extends AndroidInjector<StockTradingWarrantyFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingWarrantyFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTradingWarrantyFragmentSubcomponent.Factory factory);

    private StockTradingWarrantyModuleBuilder_BindStockTradingWarrantyModule() {
    }
}
