package br.com.xpinc.riskgenius.summary.di;

import br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidget;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PortfolioRiskSummaryWidgetModule_BindPortfolioRiskSummaryWidget {

    @Subcomponent
    public interface PortfolioRiskSummaryWidgetSubcomponent extends AndroidInjector<PortfolioRiskSummaryWidget> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PortfolioRiskSummaryWidget> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(PortfolioRiskSummaryWidgetSubcomponent.Factory factory);

    private PortfolioRiskSummaryWidgetModule_BindPortfolioRiskSummaryWidget() {
    }
}
