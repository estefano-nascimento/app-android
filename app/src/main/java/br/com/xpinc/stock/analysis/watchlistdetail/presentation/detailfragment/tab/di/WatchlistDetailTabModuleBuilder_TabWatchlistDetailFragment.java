package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.di;

import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class WatchlistDetailTabModuleBuilder_TabWatchlistDetailFragment {

    @Subcomponent
    public interface WatchlistDetailTabFragmentSubcomponent extends AndroidInjector<WatchlistDetailTabFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WatchlistDetailTabFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(WatchlistDetailTabFragmentSubcomponent.Factory factory);

    private WatchlistDetailTabModuleBuilder_TabWatchlistDetailFragment() {
    }
}
