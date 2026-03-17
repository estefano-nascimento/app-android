package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.di;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StepInputTransferenceValueModuleBuilder_BindStepInputTransferenceValueFragment$from_digital_account_to_other_ownership_release {

    @Subcomponent
    public interface StepInputTransferenceValueFragmentSubcomponent extends AndroidInjector<StepInputTransferenceValueFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepInputTransferenceValueFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StepInputTransferenceValueFragmentSubcomponent.Factory factory);

    private StepInputTransferenceValueModuleBuilder_BindStepInputTransferenceValueFragment$from_digital_account_to_other_ownership_release() {
    }
}
