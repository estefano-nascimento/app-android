package br.com.xpinc.acquisition.checkout.fixedincome.term.di;

import br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes7.dex */
@Module
public abstract class WLFixedIncomeTermModule_ProvideFragment {

    @FragmentScope
    @Subcomponent
    public interface FixedIncomeTermFragmentSubcomponent extends AndroidInjector<FixedIncomeTermFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FixedIncomeTermFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(FixedIncomeTermFragmentSubcomponent.Factory factory);

    private WLFixedIncomeTermModule_ProvideFragment() {
    }
}
