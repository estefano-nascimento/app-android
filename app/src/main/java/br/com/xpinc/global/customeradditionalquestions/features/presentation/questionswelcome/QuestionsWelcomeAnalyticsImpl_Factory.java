package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuestionsWelcomeAnalyticsImpl_Factory implements Factory<QuestionsWelcomeAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Analytics> ColorUtils;
    private final Provider<IReporter> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private QuestionsWelcomeAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<IReporter> provider2, Provider<CustomerCache> provider3) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private QuestionsWelcomeAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        QuestionsWelcomeAnalyticsImpl questionsWelcomeAnalyticsImpl = new QuestionsWelcomeAnalyticsImpl(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionsWelcomeAnalyticsImpl;
    }

    public static QuestionsWelcomeAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider, Provider<IReporter> provider2, Provider<CustomerCache> provider3) {
        int i = 2 % 2;
        QuestionsWelcomeAnalyticsImpl_Factory questionsWelcomeAnalyticsImpl_Factory = new QuestionsWelcomeAnalyticsImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionsWelcomeAnalyticsImpl_Factory;
    }
}
