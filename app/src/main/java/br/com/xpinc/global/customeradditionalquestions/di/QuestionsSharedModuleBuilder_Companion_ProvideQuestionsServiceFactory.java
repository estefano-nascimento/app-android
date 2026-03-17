package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.global.customeradditionalquestions.di.QuestionsSharedModuleBuilder;
import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class QuestionsSharedModuleBuilder_Companion_ProvideQuestionsServiceFactory implements Factory<QuestionsService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final QuestionsSharedModuleBuilder.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsService questionsServiceColorUtils = ColorUtils();
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionsServiceColorUtils;
    }

    private QuestionsService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QuestionsService questionsServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionsServiceIsEnabledMessageCompanion;
    }

    private static QuestionsService IsEnabledMessageCompanion(QuestionsSharedModuleBuilder.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QuestionsService questionsService = (QuestionsService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return questionsService;
    }
}
