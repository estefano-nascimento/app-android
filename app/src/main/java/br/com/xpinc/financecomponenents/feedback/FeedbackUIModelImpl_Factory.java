package br.com.xpinc.financecomponenents.feedback;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class FeedbackUIModelImpl_Factory implements Factory<FeedbackUIModelImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final FeedbackUIModelImpl_Factory IsEnabledMessage = new FeedbackUIModelImpl_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        int i3 = 2 / 0;
        return IsEnabledMessageCompanion();
    }

    static {
        int i = FlutterError + 37;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static FeedbackUIModelImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FeedbackUIModelImpl feedbackUIModelImpl = new FeedbackUIModelImpl();
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return feedbackUIModelImpl;
    }

    public static FeedbackUIModelImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage;
        }
        throw null;
    }
}
