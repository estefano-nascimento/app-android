package br.com.xpinc.global.customeradditionalquestions.features.data;

import br.com.xpinc.global.customeradditionalquestions.QuestionsBrand;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class QuestionsRepositoryImpl_Factory implements Factory<QuestionsRepositoryImpl> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<AnswersCache> ColorUtilsCompanion;
    private final Provider<Logger> FlutterError;
    private final Provider<QuestionsBrand> IsEnabledMessage;
    private final Provider<QuestionsService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        QuestionsRepositoryImpl questionsRepositoryImplIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            questionsRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 72 / 0;
        } else {
            questionsRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessage + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return questionsRepositoryImplIsEnabledMessageCompanion;
    }

    private QuestionsRepositoryImpl_Factory(Provider<QuestionsService> provider, Provider<AnswersCache> provider2, Provider<QuestionsBrand> provider3, Provider<IReporter> provider4, Provider<Logger> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
        this.FlutterError = provider5;
    }

    private QuestionsRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        QuestionsRepositoryImpl questionsRepositoryImpl = new QuestionsRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return questionsRepositoryImpl;
    }

    public static QuestionsRepositoryImpl_Factory ColorUtilsCompanion(Provider<QuestionsService> provider, Provider<AnswersCache> provider2, Provider<QuestionsBrand> provider3, Provider<IReporter> provider4, Provider<Logger> provider5) {
        int i = 2 % 2;
        QuestionsRepositoryImpl_Factory questionsRepositoryImpl_Factory = new QuestionsRepositoryImpl_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return questionsRepositoryImpl_Factory;
    }
}
