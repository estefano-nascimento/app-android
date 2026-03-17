package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_BindStockTurboTradingTermActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockTurboTradingTermActivitySubcomponent extends AndroidInjector<StockTurboTradingTermActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTurboTradingTermActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockTurboTradingTermActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_BindStockTurboTradingTermActivity() {
    }
}
