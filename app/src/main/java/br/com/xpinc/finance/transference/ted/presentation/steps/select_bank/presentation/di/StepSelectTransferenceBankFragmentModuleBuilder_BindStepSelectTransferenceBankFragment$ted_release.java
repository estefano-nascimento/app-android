package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StepSelectTransferenceBankFragmentModuleBuilder_BindStepSelectTransferenceBankFragment$ted_release {

    @Subcomponent
    public interface StepSelectTransferenceBankFragmentSubcomponent extends AndroidInjector<StepSelectTransferenceBankFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepSelectTransferenceBankFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(StepSelectTransferenceBankFragmentSubcomponent.Factory factory);

    private StepSelectTransferenceBankFragmentModuleBuilder_BindStepSelectTransferenceBankFragment$ted_release() {
    }
}
