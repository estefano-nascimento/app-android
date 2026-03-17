package br.com.xpinc.finance.transference.ted.di;

import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class TransferenceUsingAgencyAndAccountModuleBuilder_BindStepTransferenceSummaryFlutterActivity$ted_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StepTransferenceSummaryFlutterActivitySubcomponent extends AndroidInjector<StepTransferenceSummaryFlutterActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepTransferenceSummaryFlutterActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(StepTransferenceSummaryFlutterActivitySubcomponent.Factory factory);

    private TransferenceUsingAgencyAndAccountModuleBuilder_BindStepTransferenceSummaryFlutterActivity$ted_release() {
    }
}
