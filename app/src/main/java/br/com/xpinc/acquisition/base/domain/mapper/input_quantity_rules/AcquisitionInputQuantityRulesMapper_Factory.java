package br.com.xpinc.acquisition.base.domain.mapper.input_quantity_rules;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionInputQuantityRulesMapper_Factory implements Factory<AcquisitionInputQuantityRulesMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final AcquisitionInputQuantityRulesMapper_Factory IsEnabledMessageCompanion = new AcquisitionInputQuantityRulesMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 53;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AcquisitionInputQuantityRulesMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionInputQuantityRulesMapper acquisitionInputQuantityRulesMapper = new AcquisitionInputQuantityRulesMapper();
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionInputQuantityRulesMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
