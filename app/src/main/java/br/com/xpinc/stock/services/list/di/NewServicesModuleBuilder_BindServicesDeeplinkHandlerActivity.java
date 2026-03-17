package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.view.ServicesDeeplinkHandlerActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class NewServicesModuleBuilder_BindServicesDeeplinkHandlerActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface ServicesDeeplinkHandlerActivitySubcomponent extends AndroidInjector<ServicesDeeplinkHandlerActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ServicesDeeplinkHandlerActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(ServicesDeeplinkHandlerActivitySubcomponent.Factory factory);

    private NewServicesModuleBuilder_BindServicesDeeplinkHandlerActivity() {
    }
}
