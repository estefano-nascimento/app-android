package br.com.xpinc.pix.pix_charge.di;

import br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixChargeFlowModuleBuilder_BindPixChargeEmptyKeysErrorActivity$charge_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PixChargeEmptyKeysErrorActivitySubcomponent extends AndroidInjector<PixChargeEmptyKeysErrorActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixChargeEmptyKeysErrorActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(PixChargeEmptyKeysErrorActivitySubcomponent.Factory factory);

    private PixChargeFlowModuleBuilder_BindPixChargeEmptyKeysErrorActivity$charge_release() {
    }
}
