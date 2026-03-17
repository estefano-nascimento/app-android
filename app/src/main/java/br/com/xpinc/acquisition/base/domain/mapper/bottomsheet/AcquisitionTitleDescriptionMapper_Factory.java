package br.com.xpinc.acquisition.base.domain.mapper.bottomsheet;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionTitleDescriptionMapper_Factory implements Factory<AcquisitionTitleDescriptionMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final AcquisitionTitleDescriptionMapper_Factory IsEnabledMessageCompanion = new AcquisitionTitleDescriptionMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionTitleDescriptionMapper acquisitionTitleDescriptionMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionTitleDescriptionMapperColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 29;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static AcquisitionTitleDescriptionMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionTitleDescriptionMapper acquisitionTitleDescriptionMapper = new AcquisitionTitleDescriptionMapper();
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionTitleDescriptionMapper;
    }
}
