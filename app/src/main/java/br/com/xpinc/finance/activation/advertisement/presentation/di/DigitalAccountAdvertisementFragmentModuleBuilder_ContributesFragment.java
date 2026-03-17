package br.com.xpinc.finance.activation.advertisement.presentation.di;

import br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class DigitalAccountAdvertisementFragmentModuleBuilder_ContributesFragment {

    @Subcomponent
    public interface DigitalAccountAdvertisementFragmentSubcomponent extends AndroidInjector<DigitalAccountAdvertisementFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DigitalAccountAdvertisementFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(DigitalAccountAdvertisementFragmentSubcomponent.Factory factory);

    private DigitalAccountAdvertisementFragmentModuleBuilder_ContributesFragment() {
    }
}
