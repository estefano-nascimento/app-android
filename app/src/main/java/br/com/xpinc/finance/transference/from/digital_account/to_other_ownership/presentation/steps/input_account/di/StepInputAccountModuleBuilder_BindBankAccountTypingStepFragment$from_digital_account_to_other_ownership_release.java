package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.di;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StepInputAccountModuleBuilder_BindBankAccountTypingStepFragment$from_digital_account_to_other_ownership_release {

    @Subcomponent
    public interface StepInputAccountFragmentSubcomponent extends AndroidInjector<StepInputAccountFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepInputAccountFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(StepInputAccountFragmentSubcomponent.Factory factory);

    private StepInputAccountModuleBuilder_BindBankAccountTypingStepFragment$from_digital_account_to_other_ownership_release() {
    }
}
