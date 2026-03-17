package br.com.xpinc.stock.services.survey.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyRepositoryImpl_Factory implements Factory<SurveyRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<SurveyService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SurveyRepositoryImpl surveyRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return surveyRepositoryImplColorUtilsCompanion;
        }
        throw null;
    }

    private SurveyRepositoryImpl_Factory(Provider<SurveyService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private SurveyRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        SurveyRepositoryImpl surveyRepositoryImpl = new SurveyRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return surveyRepositoryImpl;
    }

    public static SurveyRepositoryImpl_Factory IsEnabledMessage(Provider<SurveyService> provider) {
        int i = 2 % 2;
        SurveyRepositoryImpl_Factory surveyRepositoryImpl_Factory = new SurveyRepositoryImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return surveyRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
