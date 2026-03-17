package br.com.xpinc.global.customeradditionalquestions.features.domain;

import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class QuestionsInteractorImpl_Factory implements Factory<QuestionsInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<Logger> ColorUtils;
    private final Provider<QuestionsMapper> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<QuestionsRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private QuestionsInteractorImpl_Factory(Provider<QuestionsRepository> provider, Provider<QuestionsMapper> provider2, Provider<IReporter> provider3, Provider<Logger> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
    }

    private QuestionsInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        QuestionsInteractorImpl questionsInteractorImpl = new QuestionsInteractorImpl(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return questionsInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static QuestionsInteractorImpl_Factory FlutterError(Provider<QuestionsRepository> provider, Provider<QuestionsMapper> provider2, Provider<IReporter> provider3, Provider<Logger> provider4) {
        int i = 2 % 2;
        QuestionsInteractorImpl_Factory questionsInteractorImpl_Factory = new QuestionsInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return questionsInteractorImpl_Factory;
    }
}
