package br.com.xp.productoperations.flow.quantitySelector.di;

import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class QuantitySelectorModuleBuilder_BindQuantitySelectorFragment {

    @Subcomponent
    public interface QuantitySelectorFragmentSubcomponent extends AndroidInjector<QuantitySelectorFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<QuantitySelectorFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(QuantitySelectorFragmentSubcomponent.Factory factory);

    private QuantitySelectorModuleBuilder_BindQuantitySelectorFragment() {
    }
}
