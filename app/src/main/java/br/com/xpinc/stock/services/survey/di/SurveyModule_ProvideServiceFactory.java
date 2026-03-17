package br.com.xpinc.stock.services.survey.di;

import br.com.xpinc.stock.services.survey.data.SurveyService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyModule_ProvideServiceFactory implements Factory<SurveyService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SurveyService surveyServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return surveyServiceColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SurveyModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private SurveyService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SurveyService surveyServiceColorUtils = ColorUtils(this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return surveyServiceColorUtils;
    }

    public static SurveyModule_ProvideServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        SurveyModule_ProvideServiceFactory surveyModule_ProvideServiceFactory = new SurveyModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return surveyModule_ProvideServiceFactory;
    }

    private static SurveyService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SurveyService surveyService = (SurveyService) Preconditions.IsEnabledMessage(SurveyModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return surveyService;
    }
}
