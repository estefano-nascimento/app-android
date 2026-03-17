package br.com.xpinc.stock.di;

import br.com.xpinc.stock.presentation.StockMarketFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockMarketFragmentModuleBuilder_StockMarketFragment {

    @Subcomponent
    public interface StockMarketFragmentSubcomponent extends AndroidInjector<StockMarketFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockMarketFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StockMarketFragmentSubcomponent.Factory factory);

    private StockMarketFragmentModuleBuilder_StockMarketFragment() {
    }
}
