package br.com.xpinc.stock.commonsui.header.di;

import br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockHeaderFragmentModule_ProvideStockHeaderFragmentModule {

    @Subcomponent
    public interface StockHeaderFragmentSubcomponent extends AndroidInjector<StockHeaderFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockHeaderFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockHeaderFragmentSubcomponent.Factory factory);

    private StockHeaderFragmentModule_ProvideStockHeaderFragmentModule() {
    }
}
