package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockCharacteristicFragmentModuleBuilder_BindStockCharacteristicFragment {

    @FragmentScope
    @Subcomponent
    public interface StockCharacteristicFragmentSubcomponent extends AndroidInjector<StockCharacteristicFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockCharacteristicFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StockCharacteristicFragmentSubcomponent.Factory factory);

    private StockCharacteristicFragmentModuleBuilder_BindStockCharacteristicFragment() {
    }
}
