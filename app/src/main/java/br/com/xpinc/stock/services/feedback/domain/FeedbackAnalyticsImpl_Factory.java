package br.com.xpinc.stock.services.feedback.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackAnalyticsImpl_Factory implements Factory<FeedbackAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private FeedbackAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private FeedbackAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        FeedbackAnalyticsImpl feedbackAnalyticsImpl = new FeedbackAnalyticsImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return feedbackAnalyticsImpl;
        }
        throw null;
    }

    public static FeedbackAnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        FeedbackAnalyticsImpl_Factory feedbackAnalyticsImpl_Factory = new FeedbackAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return feedbackAnalyticsImpl_Factory;
        }
        throw null;
    }
}
