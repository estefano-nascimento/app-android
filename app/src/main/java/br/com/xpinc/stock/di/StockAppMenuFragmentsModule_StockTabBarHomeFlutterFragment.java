package br.com.xpinc.stock.di;

import br.com.xpinc.stock.tabbar.tabs.StockTabBarHomeFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAppMenuFragmentsModule_StockTabBarHomeFlutterFragment {

    @Subcomponent
    public interface StockTabBarHomeFlutterFragmentSubcomponent extends AndroidInjector<StockTabBarHomeFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTabBarHomeFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(StockTabBarHomeFlutterFragmentSubcomponent.Factory factory);

    private StockAppMenuFragmentsModule_StockTabBarHomeFlutterFragment() {
    }
}
