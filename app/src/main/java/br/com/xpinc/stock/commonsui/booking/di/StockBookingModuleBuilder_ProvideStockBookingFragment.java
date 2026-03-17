package br.com.xpinc.stock.commonsui.booking.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockBookingModuleBuilder_ProvideStockBookingFragment {

    @FragmentScope
    @Subcomponent
    public interface StockBookingFragmentSubcomponent extends AndroidInjector<StockBookingFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockBookingFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockBookingFragmentSubcomponent.Factory factory);

    private StockBookingModuleBuilder_ProvideStockBookingFragment() {
    }
}
