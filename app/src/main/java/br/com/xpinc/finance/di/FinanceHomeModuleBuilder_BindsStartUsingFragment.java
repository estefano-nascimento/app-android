package br.com.xpinc.finance.di;

import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingTheDigitalAccountNowPageFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FinanceHomeModuleBuilder_BindsStartUsingFragment {

    @Subcomponent
    public interface StartUsingTheDigitalAccountNowPageFragmentSubcomponent extends AndroidInjector<StartUsingTheDigitalAccountNowPageFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StartUsingTheDigitalAccountNowPageFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StartUsingTheDigitalAccountNowPageFragmentSubcomponent.Factory factory);

    private FinanceHomeModuleBuilder_BindsStartUsingFragment() {
    }
}
