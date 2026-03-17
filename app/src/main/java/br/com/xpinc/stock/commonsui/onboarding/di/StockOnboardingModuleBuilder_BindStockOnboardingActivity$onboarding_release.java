package br.com.xpinc.stock.commonsui.onboarding.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockOnboardingModuleBuilder_BindStockOnboardingActivity$onboarding_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockOnboardingActivitySubcomponent extends AndroidInjector<StockOnboardingActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockOnboardingActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StockOnboardingActivitySubcomponent.Factory factory);

    private StockOnboardingModuleBuilder_BindStockOnboardingActivity$onboarding_release() {
    }
}
