package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes8.dex */
@Module
public abstract class StockAnalysisSymbolSearchModuleBuilder_SymbolTradeFragment {

    @Subcomponent
    public interface StockAnalysisWatchlistSymbolSearchFragmentSubcomponent extends AndroidInjector<StockAnalysisWatchlistSymbolSearchFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockAnalysisWatchlistSymbolSearchFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StockAnalysisWatchlistSymbolSearchFragmentSubcomponent.Factory factory);

    private StockAnalysisSymbolSearchModuleBuilder_SymbolTradeFragment() {
    }
}
