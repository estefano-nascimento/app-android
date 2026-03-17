package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_BindStockTurboTradingActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockTurboTradingActivitySubcomponent extends AndroidInjector<StockTurboTradingActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTurboTradingActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTurboTradingActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_BindStockTurboTradingActivity() {
    }
}
