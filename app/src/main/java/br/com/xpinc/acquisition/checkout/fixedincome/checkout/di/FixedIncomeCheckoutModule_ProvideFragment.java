package br.com.xpinc.acquisition.checkout.fixedincome.checkout.di;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes7.dex */
@Module
public abstract class FixedIncomeCheckoutModule_ProvideFragment {

    @FragmentScope
    @Subcomponent
    public interface FixedIncomeCheckoutFragmentSubcomponent extends AndroidInjector<FixedIncomeCheckoutFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FixedIncomeCheckoutFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(FixedIncomeCheckoutFragmentSubcomponent.Factory factory);

    private FixedIncomeCheckoutModule_ProvideFragment() {
    }
}
