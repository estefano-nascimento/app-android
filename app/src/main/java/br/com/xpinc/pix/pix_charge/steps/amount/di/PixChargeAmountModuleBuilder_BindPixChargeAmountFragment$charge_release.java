package br.com.xpinc.pix.pix_charge.steps.amount.di;

import br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixChargeAmountModuleBuilder_BindPixChargeAmountFragment$charge_release {

    @Subcomponent
    public interface PixChargeAmountFragmentSubcomponent extends AndroidInjector<PixChargeAmountFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixChargeAmountFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(PixChargeAmountFragmentSubcomponent.Factory factory);

    private PixChargeAmountModuleBuilder_BindPixChargeAmountFragment$charge_release() {
    }
}
