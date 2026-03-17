package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_BindStockTradingFaqActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockTradingFaqActivitySubcomponent extends AndroidInjector<StockTradingFaqActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTradingFaqActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StockTradingFaqActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_BindStockTradingFaqActivity() {
    }
}
