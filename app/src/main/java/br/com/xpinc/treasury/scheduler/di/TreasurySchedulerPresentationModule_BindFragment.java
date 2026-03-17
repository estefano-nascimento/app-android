package br.com.xpinc.treasury.scheduler.di;

import br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes9.dex */
@Module
public abstract class TreasurySchedulerPresentationModule_BindFragment {

    @Subcomponent
    public interface TreasurySchedulerFragmentSubcomponent extends AndroidInjector<TreasurySchedulerFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TreasurySchedulerFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(TreasurySchedulerFragmentSubcomponent.Factory factory);

    private TreasurySchedulerPresentationModule_BindFragment() {
    }
}
