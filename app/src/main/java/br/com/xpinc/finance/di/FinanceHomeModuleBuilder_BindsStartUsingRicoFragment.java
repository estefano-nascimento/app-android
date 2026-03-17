package br.com.xpinc.finance.di;

import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingRicoDigitalAccountFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FinanceHomeModuleBuilder_BindsStartUsingRicoFragment {

    @Subcomponent
    public interface StartUsingRicoDigitalAccountFragmentSubcomponent extends AndroidInjector<StartUsingRicoDigitalAccountFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StartUsingRicoDigitalAccountFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StartUsingRicoDigitalAccountFragmentSubcomponent.Factory factory);

    private FinanceHomeModuleBuilder_BindsStartUsingRicoFragment() {
    }
}
