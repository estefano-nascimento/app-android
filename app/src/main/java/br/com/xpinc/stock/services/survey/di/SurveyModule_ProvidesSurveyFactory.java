package br.com.xpinc.stock.services.survey.di;

import br.com.xpinc.stock.services.survey.domain.model.Survey;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyModule_ProvidesSurveyFactory implements Factory<Survey> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SurveyActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Survey surveyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return surveyIsEnabledMessageCompanion;
    }

    private SurveyModule_ProvidesSurveyFactory(Provider<SurveyActivity> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private Survey IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SurveyModule_ProvidesSurveyFactory FlutterError(Provider<SurveyActivity> provider) {
        int i = 2 % 2;
        SurveyModule_ProvidesSurveyFactory surveyModule_ProvidesSurveyFactory = new SurveyModule_ProvidesSurveyFactory(provider);
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return surveyModule_ProvidesSurveyFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Survey IsEnabledMessageCompanion(SurveyActivity surveyActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Survey surveyColorUtils = SurveyModule.ColorUtils(surveyActivity);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return surveyColorUtils;
    }
}
