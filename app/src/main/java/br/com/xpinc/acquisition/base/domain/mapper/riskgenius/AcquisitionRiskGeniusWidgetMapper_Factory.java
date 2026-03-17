package br.com.xpinc.acquisition.base.domain.mapper.riskgenius;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionRiskGeniusWidgetMapper_Factory implements Factory<AcquisitionRiskGeniusWidgetMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static final AcquisitionRiskGeniusWidgetMapper_Factory IsEnabledMessage = new AcquisitionRiskGeniusWidgetMapper_Factory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRiskGeniusWidgetMapper acquisitionRiskGeniusWidgetMapperColorUtils = ColorUtils();
        int i4 = ColorUtils + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionRiskGeniusWidgetMapperColorUtils;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static AcquisitionRiskGeniusWidgetMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionRiskGeniusWidgetMapper acquisitionRiskGeniusWidgetMapper = new AcquisitionRiskGeniusWidgetMapper();
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusWidgetMapper;
    }
}
