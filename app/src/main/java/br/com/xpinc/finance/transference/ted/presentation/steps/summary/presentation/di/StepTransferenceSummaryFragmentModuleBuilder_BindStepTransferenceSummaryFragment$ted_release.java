package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StepTransferenceSummaryFragmentModuleBuilder_BindStepTransferenceSummaryFragment$ted_release {

    @Subcomponent
    public interface StepTransferenceSummaryFragmentSubcomponent extends AndroidInjector<StepTransferenceSummaryFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepTransferenceSummaryFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StepTransferenceSummaryFragmentSubcomponent.Factory factory);

    private StepTransferenceSummaryFragmentModuleBuilder_BindStepTransferenceSummaryFragment$ted_release() {
    }
}
