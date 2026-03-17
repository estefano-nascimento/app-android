package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StepInputTransferenceValueFragmentModuleBuilder_BindStepInputTransferenceValueFragment$ted_release {

    @Subcomponent
    public interface StepInputTransferenceValueFragmentSubcomponent extends AndroidInjector<StepInputTransferenceValueFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepInputTransferenceValueFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(StepInputTransferenceValueFragmentSubcomponent.Factory factory);

    private StepInputTransferenceValueFragmentModuleBuilder_BindStepInputTransferenceValueFragment$ted_release() {
    }
}
