package br.com.xpinc.acquisition.base.domain.mapper.datepicker;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionDatePickerWarningsMapper_Factory implements Factory<AcquisitionDatePickerWarningsMapper> {
    private static int ColorUtils = 0;
    private static final AcquisitionDatePickerWarningsMapper_Factory ColorUtilsCompanion = new AcquisitionDatePickerWarningsMapper_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDatePickerWarningsMapper acquisitionDatePickerWarningsMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDatePickerWarningsMapperColorUtilsCompanion;
    }

    static {
        int i = FlutterError + 107;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionDatePickerWarningsMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionDatePickerWarningsMapper acquisitionDatePickerWarningsMapper = new AcquisitionDatePickerWarningsMapper();
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionDatePickerWarningsMapper;
    }
}
