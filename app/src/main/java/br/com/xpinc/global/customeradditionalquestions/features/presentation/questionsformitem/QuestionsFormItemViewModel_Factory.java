package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem;

import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuestionsFormItemViewModel_Factory implements Factory<QuestionsFormItemViewModel> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<QuestionsInteractor> ColorUtilsCompanion;
    private final Provider<QuestionsFormItemAnalytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsFormItemViewModel questionsFormItemViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionsFormItemViewModelIsEnabledMessageCompanion;
    }

    private QuestionsFormItemViewModel_Factory(Provider<QuestionsFormItemAnalytics> provider, Provider<QuestionsInteractor> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private QuestionsFormItemViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        QuestionsFormItemViewModel questionsFormItemViewModel = new QuestionsFormItemViewModel(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return questionsFormItemViewModel;
        }
        throw null;
    }

    public static QuestionsFormItemViewModel_Factory ColorUtilsCompanion(Provider<QuestionsFormItemAnalytics> provider, Provider<QuestionsInteractor> provider2) {
        int i = 2 % 2;
        QuestionsFormItemViewModel_Factory questionsFormItemViewModel_Factory = new QuestionsFormItemViewModel_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return questionsFormItemViewModel_Factory;
    }
}
