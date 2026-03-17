package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di;

import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes7.dex */
@Module
public abstract class FixedIncomeConfirmationModule_ProvideFragment {

    @Subcomponent
    public interface FixedIncomeConfirmationFragmentSubcomponent extends AndroidInjector<FixedIncomeConfirmationFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FixedIncomeConfirmationFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(FixedIncomeConfirmationFragmentSubcomponent.Factory factory);

    private FixedIncomeConfirmationModule_ProvideFragment() {
    }
}
