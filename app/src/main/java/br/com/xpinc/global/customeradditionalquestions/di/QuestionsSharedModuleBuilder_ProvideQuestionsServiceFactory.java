package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class QuestionsSharedModuleBuilder_ProvideQuestionsServiceFactory implements Factory<QuestionsService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuestionsService questionsServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return questionsServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private QuestionsSharedModuleBuilder_ProvideQuestionsServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private QuestionsService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtilsCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        QuestionsService questionsServiceColorUtils = ColorUtils(this.ColorUtilsCompanion.get());
        int i3 = IsEnabledMessage + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return questionsServiceColorUtils;
    }

    public static QuestionsSharedModuleBuilder_ProvideQuestionsServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        QuestionsSharedModuleBuilder_ProvideQuestionsServiceFactory questionsSharedModuleBuilder_ProvideQuestionsServiceFactory = new QuestionsSharedModuleBuilder_ProvideQuestionsServiceFactory(provider);
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return questionsSharedModuleBuilder_ProvideQuestionsServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static QuestionsService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuestionsService questionsService = (QuestionsService) Preconditions.IsEnabledMessage(QuestionsSharedModuleBuilder.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return questionsService;
        }
        throw null;
    }
}
