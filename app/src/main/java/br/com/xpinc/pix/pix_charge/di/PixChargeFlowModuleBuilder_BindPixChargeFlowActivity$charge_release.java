package br.com.xpinc.pix.pix_charge.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixChargeFlowModuleBuilder_BindPixChargeFlowActivity$charge_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface PixChargeFlowActivitySubcomponent extends AndroidInjector<PixChargeFlowActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixChargeFlowActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(PixChargeFlowActivitySubcomponent.Factory factory);

    private PixChargeFlowModuleBuilder_BindPixChargeFlowActivity$charge_release() {
    }
}
