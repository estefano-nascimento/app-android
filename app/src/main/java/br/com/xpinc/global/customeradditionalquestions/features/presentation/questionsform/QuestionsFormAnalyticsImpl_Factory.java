package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuestionsFormAnalyticsImpl_Factory implements Factory<QuestionsFormAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IReporter> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsFormAnalyticsImpl questionsFormAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return questionsFormAnalyticsImplIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private QuestionsFormAnalyticsImpl_Factory(Provider<IReporter> provider) {
        this.IsEnabledMessage = provider;
    }

    private QuestionsFormAnalyticsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        QuestionsFormAnalyticsImpl questionsFormAnalyticsImpl = new QuestionsFormAnalyticsImpl(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return questionsFormAnalyticsImpl;
        }
        throw null;
    }

    public static QuestionsFormAnalyticsImpl_Factory ColorUtilsCompanion(Provider<IReporter> provider) {
        int i = 2 % 2;
        QuestionsFormAnalyticsImpl_Factory questionsFormAnalyticsImpl_Factory = new QuestionsFormAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return questionsFormAnalyticsImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
