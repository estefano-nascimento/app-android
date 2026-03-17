package br.com.xpinc.acquisition.base.domain.mapper.input_actions;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionInputActionsMapper_Factory implements Factory<AcquisitionInputActionsMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final AcquisitionInputActionsMapper_Factory IsEnabledMessage = new AcquisitionInputActionsMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputActionsMapper acquisitionInputActionsMapperColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionInputActionsMapperColorUtils;
    }

    static {
        int i = ColorUtils + 15;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static AcquisitionInputActionsMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionInputActionsMapper acquisitionInputActionsMapper = new AcquisitionInputActionsMapper();
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return acquisitionInputActionsMapper;
    }
}
