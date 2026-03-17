package br.com.xpinc.stock.services.serviceswidget.di;

import br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class ServicesWidgetModule_ProvideFragment {

    @Subcomponent
    public interface ServicesWidgetFragmentSubcomponent extends AndroidInjector<ServicesWidgetFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ServicesWidgetFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(ServicesWidgetFragmentSubcomponent.Factory factory);

    private ServicesWidgetModule_ProvideFragment() {
    }
}
