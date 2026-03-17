package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuestionsFormViewModel_Factory implements Factory<QuestionsFormViewModel> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<QuestionsFormAnalytics> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Logger> IsEnabledMessage;
    private final Provider<QuestionsInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private QuestionsFormViewModel_Factory(Provider<QuestionsInteractor> provider, Provider<QuestionsFormAnalytics> provider2, Provider<Logger> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.FlutterError = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private QuestionsFormViewModel IsEnabledMessage() {
        int i = 2 % 2;
        QuestionsFormViewModel questionsFormViewModel = new QuestionsFormViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return questionsFormViewModel;
    }

    public static QuestionsFormViewModel_Factory IsEnabledMessageCompanion(Provider<QuestionsInteractor> provider, Provider<QuestionsFormAnalytics> provider2, Provider<Logger> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        QuestionsFormViewModel_Factory questionsFormViewModel_Factory = new QuestionsFormViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return questionsFormViewModel_Factory;
    }
}
