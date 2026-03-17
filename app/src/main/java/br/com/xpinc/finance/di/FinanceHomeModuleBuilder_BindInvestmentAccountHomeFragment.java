package br.com.xpinc.finance.di;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FinanceHomeModuleBuilder_BindInvestmentAccountHomeFragment {

    @Subcomponent
    public interface InvestmentAccountHomeWithoutActivationFragmentSubcomponent extends AndroidInjector<InvestmentAccountHomeWithoutActivationFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<InvestmentAccountHomeWithoutActivationFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationFragmentSubcomponent.Factory factory);

    private FinanceHomeModuleBuilder_BindInvestmentAccountHomeFragment() {
    }
}
