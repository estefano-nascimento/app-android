package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_ProvideStockTradingOrderDetailActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockTradingOrderDetailActivitySubcomponent extends AndroidInjector<StockTradingOrderDetailActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingOrderDetailActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(StockTradingOrderDetailActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_ProvideStockTradingOrderDetailActivity() {
    }
}
