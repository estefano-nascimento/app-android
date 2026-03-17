package br.com.xpinc.stock.management.position.graph.di;

import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockPositionGraphFragmentModuleBuilder_StockStockPositionGraphFragmentModule {

    @Subcomponent
    public interface StockPositionGraphFragmentSubcomponent extends AndroidInjector<StockPositionGraphFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockPositionGraphFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StockPositionGraphFragmentSubcomponent.Factory factory);

    private StockPositionGraphFragmentModuleBuilder_StockStockPositionGraphFragmentModule() {
    }
}
