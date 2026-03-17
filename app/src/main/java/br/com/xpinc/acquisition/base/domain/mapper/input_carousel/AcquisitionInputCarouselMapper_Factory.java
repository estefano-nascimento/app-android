package br.com.xpinc.acquisition.base.domain.mapper.input_carousel;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionInputCarouselMapper_Factory implements Factory<AcquisitionInputCarouselMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final AcquisitionInputCarouselMapper_Factory IsEnabledMessageCompanion = new AcquisitionInputCarouselMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    static {
        int i = FlutterError + 77;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static AcquisitionInputCarouselMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionInputCarouselMapper acquisitionInputCarouselMapper = new AcquisitionInputCarouselMapper();
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionInputCarouselMapper;
        }
        throw null;
    }
}
