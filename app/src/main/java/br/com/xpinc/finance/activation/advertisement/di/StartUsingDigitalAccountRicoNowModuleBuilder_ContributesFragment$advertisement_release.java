package br.com.xpinc.finance.activation.advertisement.di;

import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingRicoDigitalAccountFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StartUsingDigitalAccountRicoNowModuleBuilder_ContributesFragment$advertisement_release {

    @Subcomponent
    public interface StartUsingRicoDigitalAccountFragmentSubcomponent extends AndroidInjector<StartUsingRicoDigitalAccountFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StartUsingRicoDigitalAccountFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StartUsingRicoDigitalAccountFragmentSubcomponent.Factory factory);

    private StartUsingDigitalAccountRicoNowModuleBuilder_ContributesFragment$advertisement_release() {
    }
}
