package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.di;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StepTransferenceSummaryModuleBuilder_BindFragment$from_digital_account_to_other_ownership_release {

    @Subcomponent
    public interface StepTransferenceSummaryFragmentSubcomponent extends AndroidInjector<StepTransferenceSummaryFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StepTransferenceSummaryFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StepTransferenceSummaryFragmentSubcomponent.Factory factory);

    private StepTransferenceSummaryModuleBuilder_BindFragment$from_digital_account_to_other_ownership_release() {
    }
}
