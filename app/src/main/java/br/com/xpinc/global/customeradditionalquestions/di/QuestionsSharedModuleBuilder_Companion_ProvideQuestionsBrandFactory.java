package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.brands.repository.XpIncBrandsRepositoryImpl;
import br.com.xpinc.global.customeradditionalquestions.QuestionsBrand;
import br.com.xpinc.global.customeradditionalquestions.di.QuestionsSharedModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class QuestionsSharedModuleBuilder_Companion_ProvideQuestionsBrandFactory implements Factory<QuestionsBrand> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<XpIncBrandsRepositoryImpl> ColorUtils;
    private final QuestionsSharedModuleBuilder.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrandIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return questionsBrandIsEnabledMessage;
    }

    private QuestionsBrand IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrandIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return questionsBrandIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static QuestionsBrand IsEnabledMessage(QuestionsSharedModuleBuilder.Companion companion, XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrand = (QuestionsBrand) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(xpIncBrandsRepositoryImpl), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return questionsBrand;
    }
}
