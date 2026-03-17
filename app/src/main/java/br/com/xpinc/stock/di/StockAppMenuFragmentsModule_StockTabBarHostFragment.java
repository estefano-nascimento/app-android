package br.com.xpinc.stock.di;

import br.com.xpinc.stock.tabbar.StockTabBarHostFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAppMenuFragmentsModule_StockTabBarHostFragment {

    @Subcomponent
    public interface StockTabBarHostFragmentSubcomponent extends AndroidInjector<StockTabBarHostFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockTabBarHostFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(StockTabBarHostFragmentSubcomponent.Factory factory);

    private StockAppMenuFragmentsModule_StockTabBarHostFragment() {
    }
}
