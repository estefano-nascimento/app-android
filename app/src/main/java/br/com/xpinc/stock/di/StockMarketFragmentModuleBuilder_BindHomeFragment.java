package br.com.xpinc.stock.di;

import br.com.xpinc.stock.home.presentation.view.HomeFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockMarketFragmentModuleBuilder_BindHomeFragment {

    @Subcomponent
    public interface HomeFragmentSubcomponent extends AndroidInjector<HomeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<HomeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(HomeFragmentSubcomponent.Factory factory);

    private StockMarketFragmentModuleBuilder_BindHomeFragment() {
    }
}
