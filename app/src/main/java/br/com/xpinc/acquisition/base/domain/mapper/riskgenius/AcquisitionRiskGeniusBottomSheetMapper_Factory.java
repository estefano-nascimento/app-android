package br.com.xpinc.acquisition.base.domain.mapper.riskgenius;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionRiskGeniusBottomSheetMapper_Factory implements Factory<AcquisitionRiskGeniusBottomSheetMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final AcquisitionRiskGeniusBottomSheetMapper_Factory FlutterError = new AcquisitionRiskGeniusBottomSheetMapper_Factory();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRiskGeniusBottomSheetMapper acquisitionRiskGeniusBottomSheetMapperColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionRiskGeniusBottomSheetMapperColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 65;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionRiskGeniusBottomSheetMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionRiskGeniusBottomSheetMapper acquisitionRiskGeniusBottomSheetMapper = new AcquisitionRiskGeniusBottomSheetMapper();
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusBottomSheetMapper;
    }
}
