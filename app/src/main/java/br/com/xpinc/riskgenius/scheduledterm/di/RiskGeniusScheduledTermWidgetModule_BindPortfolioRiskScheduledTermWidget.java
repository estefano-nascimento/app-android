package br.com.xpinc.riskgenius.scheduledterm.di;

import br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RiskGeniusScheduledTermWidgetModule_BindPortfolioRiskScheduledTermWidget {

    @Subcomponent
    public interface PortfolioRiskScheduledTermWidgetFragmentSubcomponent extends AndroidInjector<PortfolioRiskScheduledTermWidgetFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PortfolioRiskScheduledTermWidgetFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(PortfolioRiskScheduledTermWidgetFragmentSubcomponent.Factory factory);

    private RiskGeniusScheduledTermWidgetModule_BindPortfolioRiskScheduledTermWidget() {
    }
}
