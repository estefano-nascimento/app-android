package br.com.xpinc.finance.activation.advertisement.presentation.pattern;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementFeedbackBuilder_Factory implements Factory<DigitalAccountAdvertisementFeedbackBuilder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final DigitalAccountAdvertisementFeedbackBuilder_Factory IsEnabledMessageCompanion = new DigitalAccountAdvertisementFeedbackBuilder_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 37;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 23 / 0;
        }
    }

    private static DigitalAccountAdvertisementFeedbackBuilder FlutterError() {
        int i = 2 % 2;
        DigitalAccountAdvertisementFeedbackBuilder digitalAccountAdvertisementFeedbackBuilder = new DigitalAccountAdvertisementFeedbackBuilder();
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountAdvertisementFeedbackBuilder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountAdvertisementFeedbackBuilder_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        DigitalAccountAdvertisementFeedbackBuilder_Factory digitalAccountAdvertisementFeedbackBuilder_Factory = IsEnabledMessageCompanion;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return digitalAccountAdvertisementFeedbackBuilder_Factory;
    }
}
