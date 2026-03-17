package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome;

import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuestionsWelcomeViewModel_Factory implements Factory<QuestionsWelcomeViewModel> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<QuestionsWelcomeAnalytics> IsEnabledMessage;
    private final Provider<QuestionsInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        QuestionsWelcomeViewModel questionsWelcomeViewModelColorUtils = ColorUtils();
        int i3 = ColorUtils + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return questionsWelcomeViewModelColorUtils;
    }

    private QuestionsWelcomeViewModel_Factory(Provider<QuestionsInteractor> provider, Provider<QuestionsWelcomeAnalytics> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private QuestionsWelcomeViewModel ColorUtils() {
        int i = 2 % 2;
        QuestionsWelcomeViewModel questionsWelcomeViewModel = new QuestionsWelcomeViewModel(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionsWelcomeViewModel;
    }

    public static QuestionsWelcomeViewModel_Factory FlutterError(Provider<QuestionsInteractor> provider, Provider<QuestionsWelcomeAnalytics> provider2) {
        int i = 2 % 2;
        QuestionsWelcomeViewModel_Factory questionsWelcomeViewModel_Factory = new QuestionsWelcomeViewModel_Factory(provider, provider2);
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return questionsWelcomeViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
