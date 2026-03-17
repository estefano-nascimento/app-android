package br.com.xpinc.finance.di;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FinanceHomeModuleBuilder_BindDigitalAccountHomeFragment {

    @Subcomponent
    public interface DigitalAccountHomeFragmentSubcomponent extends AndroidInjector<DigitalAccountHomeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DigitalAccountHomeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(DigitalAccountHomeFragmentSubcomponent.Factory factory);

    private FinanceHomeModuleBuilder_BindDigitalAccountHomeFragment() {
    }
}
