package br.com.xpinc.financecomponenents.feedback.di;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FeedbackActivityModule_ProvidesFeedbackAnalyticsDataFactory implements Factory<FeedbackAnalyticsDataVO> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<FeedbackActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVOIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return feedbackAnalyticsDataVOIsEnabledMessageCompanion;
    }

    private FeedbackActivityModule_ProvidesFeedbackAnalyticsDataFactory(Provider<FeedbackActivity> provider) {
        this.ColorUtils = provider;
    }

    private FeedbackAnalyticsDataVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVOFlutterError = FlutterError(this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return feedbackAnalyticsDataVOFlutterError;
        }
        throw null;
    }

    public static FeedbackActivityModule_ProvidesFeedbackAnalyticsDataFactory IsEnabledMessage(Provider<FeedbackActivity> provider) {
        int i = 2 % 2;
        FeedbackActivityModule_ProvidesFeedbackAnalyticsDataFactory feedbackActivityModule_ProvidesFeedbackAnalyticsDataFactory = new FeedbackActivityModule_ProvidesFeedbackAnalyticsDataFactory(provider);
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return feedbackActivityModule_ProvidesFeedbackAnalyticsDataFactory;
        }
        throw null;
    }

    private static FeedbackAnalyticsDataVO FlutterError(FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVOIsEnabledMessageCompanion = FeedbackActivityModule.IsEnabledMessageCompanion(feedbackActivity);
        int i4 = IsEnabledMessageCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return feedbackAnalyticsDataVOIsEnabledMessageCompanion;
        }
        throw null;
    }
}
