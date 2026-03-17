package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class NewServicesModuleBuilder_BindNewServicesTabLandingPageActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface NewServicesTabLandingPageActivitySubcomponent extends AndroidInjector<NewServicesTabLandingPageActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<NewServicesTabLandingPageActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(NewServicesTabLandingPageActivitySubcomponent.Factory factory);

    private NewServicesModuleBuilder_BindNewServicesTabLandingPageActivity() {
    }
}
