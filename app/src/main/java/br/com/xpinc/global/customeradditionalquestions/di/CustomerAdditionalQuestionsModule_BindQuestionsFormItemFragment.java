package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class CustomerAdditionalQuestionsModule_BindQuestionsFormItemFragment {

    /* JADX INFO: loaded from: classes.dex */
    @FragmentScope
    @Subcomponent
    public interface QuestionsFormItemFragmentSubcomponent extends AndroidInjector<QuestionsFormItemFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<QuestionsFormItemFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(QuestionsFormItemFragmentSubcomponent.Factory factory);

    private CustomerAdditionalQuestionsModule_BindQuestionsFormItemFragment() {
    }
}
