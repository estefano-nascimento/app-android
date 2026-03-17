package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistCreateNameFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAnalysisWatchlistCreateModule_CreateNameFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface StockAnalysisWatchlistCreateNameFragmentSubcomponent extends AndroidInjector<StockAnalysisWatchlistCreateNameFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockAnalysisWatchlistCreateNameFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockAnalysisWatchlistCreateNameFragmentSubcomponent.Factory factory);

    private StockAnalysisWatchlistCreateModule_CreateNameFragment() {
    }
}
