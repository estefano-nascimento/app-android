package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeFragment;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class CustomerAdditionalQuestionsModule_BindQuestionsWelcomeFragment {

    /* JADX INFO: loaded from: classes.dex */
    @FragmentScope
    @Subcomponent
    public interface QuestionsWelcomeFragmentSubcomponent extends AndroidInjector<QuestionsWelcomeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<QuestionsWelcomeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(QuestionsWelcomeFragmentSubcomponent.Factory factory);

    private CustomerAdditionalQuestionsModule_BindQuestionsWelcomeFragment() {
    }
}
