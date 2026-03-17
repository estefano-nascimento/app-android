package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_BindStockTradeBaseActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockBaseTradeActivitySubcomponent extends AndroidInjector<StockBaseTradeActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockBaseTradeActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockBaseTradeActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_BindStockTradeBaseActivity() {
    }
}
