package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAnalysisWatchlistCreateModule_SymbolSearchFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface StockAnalysisWatchlistSymbolSearchFragmentSubcomponent extends AndroidInjector<StockAnalysisWatchlistSymbolSearchFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockAnalysisWatchlistSymbolSearchFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StockAnalysisWatchlistSymbolSearchFragmentSubcomponent.Factory factory);

    private StockAnalysisWatchlistCreateModule_SymbolSearchFragment() {
    }
}
