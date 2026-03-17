package br.com.xpinc.stock.services.survey.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyAnalyticsImpl_Factory implements Factory<SurveyAnalyticsImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<XpIncBrandsRepository> ColorUtils;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SurveyAnalyticsImpl surveyAnalyticsImplColorUtils = ColorUtils();
        int i4 = FlutterError + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return surveyAnalyticsImplColorUtils;
        }
        throw null;
    }

    private SurveyAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private SurveyAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        SurveyAnalyticsImpl surveyAnalyticsImpl = new SurveyAnalyticsImpl(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return surveyAnalyticsImpl;
    }

    public static SurveyAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        SurveyAnalyticsImpl_Factory surveyAnalyticsImpl_Factory = new SurveyAnalyticsImpl_Factory(provider, provider2);
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return surveyAnalyticsImpl_Factory;
    }
}
