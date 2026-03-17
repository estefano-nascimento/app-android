package br.com.xpinc.finance.activation.termsandcondition.di;

import br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class DigitalAccountTermsAndConditionsModuleBuilder_BindsDigitalAccountTermsAndConditionsActivity$activation_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface DigitalAccountTermsAndConditionsActivitySubcomponent extends AndroidInjector<DigitalAccountTermsAndConditionsActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DigitalAccountTermsAndConditionsActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(DigitalAccountTermsAndConditionsActivitySubcomponent.Factory factory);

    private DigitalAccountTermsAndConditionsModuleBuilder_BindsDigitalAccountTermsAndConditionsActivity$activation_release() {
    }
}
