package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionRadioButtonRulesMapper_Factory implements Factory<AcquisitionRadioButtonRulesMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final AcquisitionRadioButtonRulesMapper_Factory FlutterError = new AcquisitionRadioButtonRulesMapper_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRadioButtonRulesMapper acquisitionRadioButtonRulesMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return acquisitionRadioButtonRulesMapperIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 109;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionRadioButtonRulesMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionRadioButtonRulesMapper acquisitionRadioButtonRulesMapper = new AcquisitionRadioButtonRulesMapper();
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionRadioButtonRulesMapper;
        }
        throw null;
    }
}
