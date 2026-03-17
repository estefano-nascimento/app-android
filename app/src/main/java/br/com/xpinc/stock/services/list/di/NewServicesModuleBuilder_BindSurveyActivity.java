package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class NewServicesModuleBuilder_BindSurveyActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface SurveyActivitySubcomponent extends AndroidInjector<SurveyActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SurveyActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(SurveyActivitySubcomponent.Factory factory);

    private NewServicesModuleBuilder_BindSurveyActivity() {
    }
}
