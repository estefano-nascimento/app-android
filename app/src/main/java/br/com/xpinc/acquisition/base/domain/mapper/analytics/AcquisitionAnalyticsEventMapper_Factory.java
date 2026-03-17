package br.com.xpinc.acquisition.base.domain.mapper.analytics;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionAnalyticsEventMapper_Factory implements Factory<AcquisitionAnalyticsEventMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final AcquisitionAnalyticsEventMapper_Factory IsEnabledMessage = new AcquisitionAnalyticsEventMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AcquisitionAnalyticsEventMapper acquisitionAnalyticsEventMapperColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionAnalyticsEventMapperColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 35 / 0;
        } else {
            acquisitionAnalyticsEventMapperColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return acquisitionAnalyticsEventMapperColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionAnalyticsEventMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionAnalyticsEventMapper acquisitionAnalyticsEventMapper = new AcquisitionAnalyticsEventMapper();
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionAnalyticsEventMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
