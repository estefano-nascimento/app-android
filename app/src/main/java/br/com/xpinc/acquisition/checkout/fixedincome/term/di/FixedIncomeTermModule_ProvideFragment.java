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
public abstract class FixedIncomeTermModule_ProvideFragment {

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
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(FixedIncomeTermFragmentSubcomponent.Factory factory);

    private FixedIncomeTermModule_ProvideFragment() {
    }
}
