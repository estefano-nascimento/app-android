package br.com.xpinc.global.customeradditionalquestions.features.domain;

import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AdditionalQuestionsInteractorImpl_Factory implements Factory<AdditionalQuestionsInteractorImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<QuestionsRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AdditionalQuestionsInteractorImpl additionalQuestionsInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return additionalQuestionsInteractorImplColorUtilsCompanion;
    }

    private AdditionalQuestionsInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        AdditionalQuestionsInteractorImpl additionalQuestionsInteractorImpl = new AdditionalQuestionsInteractorImpl(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return additionalQuestionsInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
