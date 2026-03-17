package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.di;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class SymbolTradelistModuleBuilder_SymbolTradeFragment {

    @Subcomponent
    public interface SymbolSearchFragmentSubcomponent extends AndroidInjector<SymbolSearchFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SymbolSearchFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(SymbolSearchFragmentSubcomponent.Factory factory);

    private SymbolTradelistModuleBuilder_SymbolTradeFragment() {
    }
}
