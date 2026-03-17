package br.com.xpinc.global.customeradditionalquestions.features.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AnswersCacheImpl_Factory implements Factory<AnswersCacheImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnswersCacheImpl answersCacheImplFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return answersCacheImplFlutterError;
    }

    private AnswersCacheImpl_Factory(Provider<ICache> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private AnswersCacheImpl FlutterError() {
        int i = 2 % 2;
        AnswersCacheImpl answersCacheImpl = new AnswersCacheImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return answersCacheImpl;
    }

    public static AnswersCacheImpl_Factory IsEnabledMessageCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        AnswersCacheImpl_Factory answersCacheImpl_Factory = new AnswersCacheImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return answersCacheImpl_Factory;
    }
}
