package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.brands.repository.XpIncBrandsRepositoryImpl;
import br.com.xpinc.global.customeradditionalquestions.QuestionsBrand;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class QuestionsSharedModuleBuilder_ProvideQuestionsBrandFactory implements Factory<QuestionsBrand> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<XpIncBrandsRepositoryImpl> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrandIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return questionsBrandIsEnabledMessageCompanion;
    }

    private QuestionsSharedModuleBuilder_ProvideQuestionsBrandFactory(Provider<XpIncBrandsRepositoryImpl> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private QuestionsBrand IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrandIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return questionsBrandIsEnabledMessageCompanion;
    }

    public static QuestionsSharedModuleBuilder_ProvideQuestionsBrandFactory IsEnabledMessage(Provider<XpIncBrandsRepositoryImpl> provider) {
        int i = 2 % 2;
        QuestionsSharedModuleBuilder_ProvideQuestionsBrandFactory questionsSharedModuleBuilder_ProvideQuestionsBrandFactory = new QuestionsSharedModuleBuilder_ProvideQuestionsBrandFactory(provider);
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return questionsSharedModuleBuilder_ProvideQuestionsBrandFactory;
    }

    private static QuestionsBrand IsEnabledMessageCompanion(XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrand = (QuestionsBrand) Preconditions.IsEnabledMessage(QuestionsSharedModuleBuilder.ColorUtilsCompanion(xpIncBrandsRepositoryImpl), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return questionsBrand;
    }
}
