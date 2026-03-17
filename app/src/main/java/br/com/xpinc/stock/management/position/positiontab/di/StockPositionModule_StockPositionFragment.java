package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockPositionModule_StockPositionFragment {

    @Subcomponent
    public interface StockPositionFragmentSubcomponent extends AndroidInjector<StockPositionFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockPositionFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StockPositionFragmentSubcomponent.Factory factory);

    private StockPositionModule_StockPositionFragment() {
    }
}
