package br.com.xpinc.stock.analysis.watchlist.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAnalysisWatchlistModuleBuilder_BindStockWatchlistActivity$watchlist_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockAnalysisWatchlistActivitySubcomponent extends AndroidInjector<StockAnalysisWatchlistActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockAnalysisWatchlistActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockAnalysisWatchlistActivitySubcomponent.Factory factory);

    private StockAnalysisWatchlistModuleBuilder_BindStockWatchlistActivity$watchlist_release() {
    }
}
