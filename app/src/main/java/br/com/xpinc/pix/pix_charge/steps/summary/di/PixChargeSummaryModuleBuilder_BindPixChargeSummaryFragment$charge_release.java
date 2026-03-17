package br.com.xpinc.pix.pix_charge.steps.summary.di;

import br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixChargeSummaryModuleBuilder_BindPixChargeSummaryFragment$charge_release {

    @Subcomponent
    public interface PixChargeSummaryFragmentSubcomponent extends AndroidInjector<PixChargeSummaryFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixChargeSummaryFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(PixChargeSummaryFragmentSubcomponent.Factory factory);

    private PixChargeSummaryModuleBuilder_BindPixChargeSummaryFragment$charge_release() {
    }
}
