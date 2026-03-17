package br.com.xpinc.stock.services.survey.di;

import br.com.xpinc.stock.services.survey.di.SurveyModule;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SurveyModule_Companion_ProvidesSurveyFactory implements Factory<Survey> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final SurveyModule.Companion ColorUtils;
    private final Provider<SurveyActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Survey surveyColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return surveyColorUtilsCompanion;
    }

    private Survey ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
            obj.hashCode();
            throw null;
        }
        Survey surveyColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i3 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return surveyColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static Survey ColorUtilsCompanion(SurveyModule.Companion companion, SurveyActivity surveyActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Survey surveyIsEnabledMessageCompanion = companion.IsEnabledMessageCompanion(surveyActivity);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        return surveyIsEnabledMessageCompanion;
    }
}
