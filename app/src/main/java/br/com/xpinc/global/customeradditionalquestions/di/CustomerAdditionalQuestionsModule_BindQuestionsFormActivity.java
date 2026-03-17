package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class CustomerAdditionalQuestionsModule_BindQuestionsFormActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface QuestionsFormActivitySubcomponent extends AndroidInjector<QuestionsFormActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<QuestionsFormActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(QuestionsFormActivitySubcomponent.Factory factory);

    private CustomerAdditionalQuestionsModule_BindQuestionsFormActivity() {
    }
}
