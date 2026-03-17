package br.com.xpinc.stock.home.investment.di;

import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class HomeInvestmentModule_ProvideFragment {

    @Subcomponent
    public interface InvestmentFragmentSubcomponent extends AndroidInjector<InvestmentFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<InvestmentFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(InvestmentFragmentSubcomponent.Factory factory);

    private HomeInvestmentModule_ProvideFragment() {
    }
}
