package br.com.xpinc.acquisition.base.domain.mapper.input_value_rules;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionInputValueRulesMapper_Factory implements Factory<AcquisitionInputValueRulesMapper> {
    private static int ColorUtils = 1;
    private static final AcquisitionInputValueRulesMapper_Factory ColorUtilsCompanion = new AcquisitionInputValueRulesMapper_Factory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputValueRulesMapper acquisitionInputValueRulesMapperColorUtils = ColorUtils();
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionInputValueRulesMapperColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionInputValueRulesMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionInputValueRulesMapper acquisitionInputValueRulesMapper = new AcquisitionInputValueRulesMapper();
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionInputValueRulesMapper;
        }
        throw null;
    }
}
