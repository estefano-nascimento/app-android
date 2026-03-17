package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.name.di;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.name.presentation.NameWatchlistFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class NameTradeListFragmentModuleBuilder_NameTradeFragment {

    @Subcomponent
    public interface NameWatchlistFragmentSubcomponent extends AndroidInjector<NameWatchlistFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<NameWatchlistFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(NameWatchlistFragmentSubcomponent.Factory factory);

    private NameTradeListFragmentModuleBuilder_NameTradeFragment() {
    }
}
