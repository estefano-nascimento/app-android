package br.com.xpinc.acquisition.base.domain.mapper.bounds;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionBoundsMapper_Factory implements Factory<AcquisitionBoundsMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final AcquisitionBoundsMapper_Factory IsEnabledMessage = new AcquisitionBoundsMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionBoundsMapper acquisitionBoundsMapperColorUtils = ColorUtils();
        int i4 = FlutterError + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionBoundsMapperColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionBoundsMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionBoundsMapper acquisitionBoundsMapper = new AcquisitionBoundsMapper();
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionBoundsMapper;
    }
}
