package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_BindStockTradingOrderActivity$trading_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockTradingOrderActivitySubcomponent extends AndroidInjector<StockTradingOrderActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingOrderActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockTradingOrderActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_BindStockTradingOrderActivity$trading_release() {
    }
}
