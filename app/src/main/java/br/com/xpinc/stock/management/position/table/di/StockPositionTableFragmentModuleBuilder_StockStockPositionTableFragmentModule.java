package br.com.xpinc.stock.management.position.table.di;

import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockPositionTableFragmentModuleBuilder_StockStockPositionTableFragmentModule {

    @Subcomponent
    public interface StockPositionTableFragmentSubcomponent extends AndroidInjector<StockPositionTableFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockPositionTableFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StockPositionTableFragmentSubcomponent.Factory factory);

    private StockPositionTableFragmentModuleBuilder_StockStockPositionTableFragmentModule() {
    }
}
