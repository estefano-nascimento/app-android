package br.com.xpinc.global.customeradditionalquestions.features.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class QuestionsMapperImpl_Factory implements Factory<QuestionsMapperImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final QuestionsMapperImpl_Factory FlutterError = new QuestionsMapperImpl_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuestionsMapperImpl questionsMapperImplFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        return questionsMapperImplFlutterError;
    }

    static {
        int i = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static QuestionsMapperImpl FlutterError() {
        int i = 2 % 2;
        QuestionsMapperImpl questionsMapperImpl = new QuestionsMapperImpl();
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionsMapperImpl;
    }

    public static QuestionsMapperImpl_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        QuestionsMapperImpl_Factory questionsMapperImpl_Factory = FlutterError;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return questionsMapperImpl_Factory;
    }
}
