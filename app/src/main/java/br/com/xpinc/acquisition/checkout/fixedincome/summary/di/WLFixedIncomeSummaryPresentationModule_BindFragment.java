package br.com.xpinc.acquisition.checkout.fixedincome.summary.di;

import br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes7.dex */
@Module
public abstract class WLFixedIncomeSummaryPresentationModule_BindFragment {

    @Subcomponent
    public interface FixedIncomeSummaryFragmentSubcomponent extends AndroidInjector<FixedIncomeSummaryFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FixedIncomeSummaryFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(FixedIncomeSummaryFragmentSubcomponent.Factory factory);

    private WLFixedIncomeSummaryPresentationModule_BindFragment() {
    }
}
