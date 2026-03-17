package br.com.xpinc.acquisition.base.faq.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionFAQItemMapper_Factory implements Factory<AcquisitionFAQItemMapper> {
    private static int ColorUtils = 1;
    private static final AcquisitionFAQItemMapper_Factory ColorUtilsCompanion = new AcquisitionFAQItemMapper_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 101;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 37 / 0;
        }
    }

    private static AcquisitionFAQItemMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionFAQItemMapper acquisitionFAQItemMapper = new AcquisitionFAQItemMapper();
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFAQItemMapper;
    }
}
