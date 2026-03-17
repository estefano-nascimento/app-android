package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAnalysisWatchlistCreateModuleBuilder_BindStockAnalysisWatchlistCreateActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface StockAnalysisWatchlistCreateActivitySubcomponent extends AndroidInjector<StockAnalysisWatchlistCreateActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockAnalysisWatchlistCreateActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockAnalysisWatchlistCreateActivitySubcomponent.Factory factory);

    private StockAnalysisWatchlistCreateModuleBuilder_BindStockAnalysisWatchlistCreateActivity() {
    }
}
