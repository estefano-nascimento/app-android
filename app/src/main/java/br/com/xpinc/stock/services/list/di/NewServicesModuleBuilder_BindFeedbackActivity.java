package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class NewServicesModuleBuilder_BindFeedbackActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface ServicesFeedbackActivitySubcomponent extends AndroidInjector<ServicesFeedbackActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ServicesFeedbackActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(ServicesFeedbackActivitySubcomponent.Factory factory);

    private NewServicesModuleBuilder_BindFeedbackActivity() {
    }
}
