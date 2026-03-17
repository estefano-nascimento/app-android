package br.com.xpinc.stock.services.survey.di;

import br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class SurveyModule_ProvideSurveyQuestionFragment {

    @Subcomponent
    public interface SurveyQuestionFragmentSubcomponent extends AndroidInjector<SurveyQuestionFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SurveyQuestionFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(SurveyQuestionFragmentSubcomponent.Factory factory);

    private SurveyModule_ProvideSurveyQuestionFragment() {
    }
}
