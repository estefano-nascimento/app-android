package br.com.xpinc.stock.di;

import br.com.xpinc.stock.tabbar.tabs.StockTabBarWatchlistFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAppMenuFragmentsModule_StockTabBarWatchlistFlutterFragment {

    @Subcomponent
    public interface StockTabBarWatchlistFlutterFragmentSubcomponent extends AndroidInjector<StockTabBarWatchlistFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTabBarWatchlistFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTabBarWatchlistFlutterFragmentSubcomponent.Factory factory);

    private StockAppMenuFragmentsModule_StockTabBarWatchlistFlutterFragment() {
    }
}
