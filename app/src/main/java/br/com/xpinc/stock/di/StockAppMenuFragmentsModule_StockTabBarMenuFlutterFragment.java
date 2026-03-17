package br.com.xpinc.stock.di;

import br.com.xpinc.stock.tabbar.tabs.StockTabBarMenuFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAppMenuFragmentsModule_StockTabBarMenuFlutterFragment {

    @Subcomponent
    public interface StockTabBarMenuFlutterFragmentSubcomponent extends AndroidInjector<StockTabBarMenuFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTabBarMenuFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockTabBarMenuFlutterFragmentSubcomponent.Factory factory);

    private StockAppMenuFragmentsModule_StockTabBarMenuFlutterFragment() {
    }
}
