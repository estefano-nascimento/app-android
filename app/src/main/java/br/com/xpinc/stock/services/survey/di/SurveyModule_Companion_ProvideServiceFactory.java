package br.com.xpinc.stock.services.survey.di;

import br.com.xpinc.stock.services.survey.data.SurveyService;
import br.com.xpinc.stock.services.survey.di.SurveyModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class SurveyModule_Companion_ProvideServiceFactory implements Factory<SurveyService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> FlutterError;
    private final SurveyModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SurveyService surveyServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return surveyServiceColorUtils;
        }
        throw null;
    }

    private SurveyService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SurveyService ColorUtilsCompanion(SurveyModule.Companion companion, Retrofit retrofit) {
        SurveyService surveyService;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            surveyService = (SurveyService) objIsEnabledMessage;
            int i4 = 40 / 0;
        } else {
            surveyService = (SurveyService) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return surveyService;
    }
}
