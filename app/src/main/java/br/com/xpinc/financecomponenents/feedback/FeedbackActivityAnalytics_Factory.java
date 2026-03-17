package br.com.xpinc.financecomponenents.feedback;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FeedbackActivityAnalytics_Factory implements Factory<FeedbackActivityAnalytics> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FeedbackActivity> ColorUtilsCompanion;
    private final Provider<FeedbackAnalyticsDataVO> FlutterError;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        FeedbackActivityAnalytics feedbackActivityAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return feedbackActivityAnalyticsIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private FeedbackActivityAnalytics_Factory(Provider<IAnalytics> provider, Provider<FeedbackActivity> provider2, Provider<FeedbackAnalyticsDataVO> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
    }

    private FeedbackActivityAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FeedbackActivityAnalytics feedbackActivityAnalytics = new FeedbackActivityAnalytics(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return feedbackActivityAnalytics;
    }

    public static FeedbackActivityAnalytics_Factory ColorUtils(Provider<IAnalytics> provider, Provider<FeedbackActivity> provider2, Provider<FeedbackAnalyticsDataVO> provider3) {
        int i = 2 % 2;
        FeedbackActivityAnalytics_Factory feedbackActivityAnalytics_Factory = new FeedbackActivityAnalytics_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return feedbackActivityAnalytics_Factory;
    }
}
