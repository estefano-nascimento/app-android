package br.com.xpinc.stock.services.survey.domain;

import br.com.xpinc.stock.services.survey.data.SurveyRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyInteractorImpl_Factory implements Factory<SurveyInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<SurveyRepository> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SurveyInteractorImpl surveyInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return surveyInteractorImplColorUtilsCompanion;
    }

    private SurveyInteractorImpl_Factory(Provider<SurveyRepository> provider) {
        this.ColorUtils = provider;
    }

    private SurveyInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        SurveyInteractorImpl surveyInteractorImpl = new SurveyInteractorImpl(this.ColorUtils.get());
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return surveyInteractorImpl;
        }
        throw null;
    }

    public static SurveyInteractorImpl_Factory FlutterError(Provider<SurveyRepository> provider) {
        int i = 2 % 2;
        SurveyInteractorImpl_Factory surveyInteractorImpl_Factory = new SurveyInteractorImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return surveyInteractorImpl_Factory;
    }
}
