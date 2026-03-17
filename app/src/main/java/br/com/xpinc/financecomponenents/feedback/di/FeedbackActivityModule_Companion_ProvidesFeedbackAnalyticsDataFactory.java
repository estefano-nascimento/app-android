package br.com.xpinc.financecomponenents.feedback.di;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivity;
import br.com.xpinc.financecomponenents.feedback.di.FeedbackActivityModule;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FeedbackActivityModule_Companion_ProvidesFeedbackAnalyticsDataFactory implements Factory<FeedbackAnalyticsDataVO> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FeedbackActivity> ColorUtilsCompanion;
    private final FeedbackActivityModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVOFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return feedbackAnalyticsDataVOFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private FeedbackAnalyticsDataVO FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return feedbackAnalyticsDataVOIsEnabledMessageCompanion;
    }

    private static FeedbackAnalyticsDataVO IsEnabledMessageCompanion(FeedbackActivityModule.Companion companion, FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            companion.IsEnabledMessageCompanion(feedbackActivity);
            throw null;
        }
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVOIsEnabledMessageCompanion = companion.IsEnabledMessageCompanion(feedbackActivity);
        int i3 = ColorUtils + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return feedbackAnalyticsDataVOIsEnabledMessageCompanion;
    }
}
