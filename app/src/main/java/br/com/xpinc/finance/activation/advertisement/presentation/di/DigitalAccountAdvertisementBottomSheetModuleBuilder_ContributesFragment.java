package br.com.xpinc.finance.activation.advertisement.presentation.di;

import br.com.xpinc.finance.activation.advertisement.presentation.modal.DigitalAccountAdvertisementBottomSheetFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class DigitalAccountAdvertisementBottomSheetModuleBuilder_ContributesFragment {

    @Subcomponent
    public interface DigitalAccountAdvertisementBottomSheetFragmentSubcomponent extends AndroidInjector<DigitalAccountAdvertisementBottomSheetFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DigitalAccountAdvertisementBottomSheetFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(DigitalAccountAdvertisementBottomSheetFragmentSubcomponent.Factory factory);

    private DigitalAccountAdvertisementBottomSheetModuleBuilder_ContributesFragment() {
    }
}
