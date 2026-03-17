package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeFragment;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/di/CustomerAdditionalQuestionsModule;", "", "<init>", "()V", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormActivity;", "ColorUtils", "()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormActivity;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeFragment;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CustomerAdditionalQuestionsModule {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract QuestionsFormActivity ColorUtils();

    @FragmentScope
    @ContributesAndroidInjector
    public abstract QuestionsFormItemFragment ColorUtilsCompanion();

    @FragmentScope
    @ContributesAndroidInjector
    public abstract QuestionsWelcomeFragment IsEnabledMessageCompanion();
}
