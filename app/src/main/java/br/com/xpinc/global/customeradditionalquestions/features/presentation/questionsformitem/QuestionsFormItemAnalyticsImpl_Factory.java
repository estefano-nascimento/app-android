package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuestionsFormItemAnalyticsImpl_Factory implements Factory<QuestionsFormItemAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<Analytics> FlutterError;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        QuestionsFormItemAnalyticsImpl questionsFormItemAnalyticsImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionsFormItemAnalyticsImplIsEnabledMessage;
    }

    private QuestionsFormItemAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<IReporter> provider2, Provider<CustomerCache> provider3) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
    }

    private QuestionsFormItemAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        QuestionsFormItemAnalyticsImpl questionsFormItemAnalyticsImpl = new QuestionsFormItemAnalyticsImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionsFormItemAnalyticsImpl;
    }

    public static QuestionsFormItemAnalyticsImpl_Factory ColorUtils(Provider<Analytics> provider, Provider<IReporter> provider2, Provider<CustomerCache> provider3) {
        int i = 2 % 2;
        QuestionsFormItemAnalyticsImpl_Factory questionsFormItemAnalyticsImpl_Factory = new QuestionsFormItemAnalyticsImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return questionsFormItemAnalyticsImpl_Factory;
    }
}
