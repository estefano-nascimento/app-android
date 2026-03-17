package br.com.xpinc.stock.di;

import br.com.xpinc.stock.tabbar.tabs.StockTabBarOrderHistoryFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAppMenuFragmentsModule_StockTabBarOrderHistoryFlutterFragment {

    @Subcomponent
    public interface StockTabBarOrderHistoryFlutterFragmentSubcomponent extends AndroidInjector<StockTabBarOrderHistoryFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTabBarOrderHistoryFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTabBarOrderHistoryFlutterFragmentSubcomponent.Factory factory);

    private StockAppMenuFragmentsModule_StockTabBarOrderHistoryFlutterFragment() {
    }
}
