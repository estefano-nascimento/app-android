package br.com.xpinc.stock.analysis.watchlist.list.di;

import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class WatchlistFragmentModuleBuilder_WatchlistFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface WatchlistFragmentSubcomponent extends AndroidInjector<WatchlistFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WatchlistFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(WatchlistFragmentSubcomponent.Factory factory);

    private WatchlistFragmentModuleBuilder_WatchlistFragment() {
    }
}
