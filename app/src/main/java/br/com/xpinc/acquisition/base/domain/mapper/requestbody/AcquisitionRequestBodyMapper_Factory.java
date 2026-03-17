package br.com.xpinc.acquisition.base.domain.mapper.requestbody;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionRequestBodyMapper_Factory implements Factory<AcquisitionRequestBodyMapper> {
    private static int ColorUtils = 1;
    private static final AcquisitionRequestBodyMapper_Factory ColorUtilsCompanion = new AcquisitionRequestBodyMapper_Factory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        AcquisitionRequestBodyMapper acquisitionRequestBodyMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionRequestBodyMapperColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 119;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AcquisitionRequestBodyMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionRequestBodyMapper acquisitionRequestBodyMapper = new AcquisitionRequestBodyMapper();
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRequestBodyMapper;
    }
}
