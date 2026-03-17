package br.com.xpinc.pix.pix_charge.di;

import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixChargeFlowModuleBuilder_BindPixChargeQrCodeActivity$charge_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PixChargeQrCodeActivitySubcomponent extends AndroidInjector<PixChargeQrCodeActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixChargeQrCodeActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(PixChargeQrCodeActivitySubcomponent.Factory factory);

    private PixChargeFlowModuleBuilder_BindPixChargeQrCodeActivity$charge_release() {
    }
}
