package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StepInputTransferenceDataFragmentModuleBuilder_BindStepInputTransferenceDataFragment$ted_release {

    @Subcomponent
    public interface StepInputTransferenceDataFragmentSubcomponent extends AndroidInjector<StepInputTransferenceDataFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepInputTransferenceDataFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StepInputTransferenceDataFragmentSubcomponent.Factory factory);

    private StepInputTransferenceDataFragmentModuleBuilder_BindStepInputTransferenceDataFragment$ted_release() {
    }
}
