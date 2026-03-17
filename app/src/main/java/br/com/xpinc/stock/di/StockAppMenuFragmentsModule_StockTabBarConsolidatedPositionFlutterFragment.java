package br.com.xpinc.stock.di;

import br.com.xpinc.stock.tabbar.tabs.StockTabBarConsolidatedPositionFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAppMenuFragmentsModule_StockTabBarConsolidatedPositionFlutterFragment {

    @Subcomponent
    public interface StockTabBarConsolidatedPositionFlutterFragmentSubcomponent extends AndroidInjector<StockTabBarConsolidatedPositionFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTabBarConsolidatedPositionFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StockTabBarConsolidatedPositionFlutterFragmentSubcomponent.Factory factory);

    private StockAppMenuFragmentsModule_StockTabBarConsolidatedPositionFlutterFragment() {
    }
}
