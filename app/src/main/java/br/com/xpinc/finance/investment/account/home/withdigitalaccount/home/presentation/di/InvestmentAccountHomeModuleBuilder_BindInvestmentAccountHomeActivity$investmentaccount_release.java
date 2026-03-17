package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class InvestmentAccountHomeModuleBuilder_BindInvestmentAccountHomeActivity$investmentaccount_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface InvestmentAccountHomeActivitySubcomponent extends AndroidInjector<InvestmentAccountHomeActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<InvestmentAccountHomeActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(InvestmentAccountHomeActivitySubcomponent.Factory factory);

    private InvestmentAccountHomeModuleBuilder_BindInvestmentAccountHomeActivity$investmentaccount_release() {
    }
}
