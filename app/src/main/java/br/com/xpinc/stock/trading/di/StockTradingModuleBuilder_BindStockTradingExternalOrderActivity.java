package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_BindStockTradingExternalOrderActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockTradingExternalOrderActivitySubcomponent extends AndroidInjector<StockTradingExternalOrderActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingExternalOrderActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTradingExternalOrderActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_BindStockTradingExternalOrderActivity() {
    }
}
