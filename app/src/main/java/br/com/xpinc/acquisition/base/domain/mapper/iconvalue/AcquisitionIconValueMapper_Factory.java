package br.com.xpinc.acquisition.base.domain.mapper.iconvalue;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionIconValueMapper_Factory implements Factory<AcquisitionIconValueMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final AcquisitionIconValueMapper_Factory IsEnabledMessage = new AcquisitionIconValueMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionIconValueMapper acquisitionIconValueMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return acquisitionIconValueMapperIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 91 / 0;
        }
    }

    private static AcquisitionIconValueMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionIconValueMapper acquisitionIconValueMapper = new AcquisitionIconValueMapper();
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionIconValueMapper;
    }
}
