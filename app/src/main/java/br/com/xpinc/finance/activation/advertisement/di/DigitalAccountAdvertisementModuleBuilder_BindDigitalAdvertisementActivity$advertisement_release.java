package br.com.xpinc.finance.activation.advertisement.di;

import br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class DigitalAccountAdvertisementModuleBuilder_BindDigitalAdvertisementActivity$advertisement_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface DigitalAccountAdvertisementActivitySubcomponent extends AndroidInjector<DigitalAccountAdvertisementActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DigitalAccountAdvertisementActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(DigitalAccountAdvertisementActivitySubcomponent.Factory factory);

    private DigitalAccountAdvertisementModuleBuilder_BindDigitalAdvertisementActivity$advertisement_release() {
    }
}
