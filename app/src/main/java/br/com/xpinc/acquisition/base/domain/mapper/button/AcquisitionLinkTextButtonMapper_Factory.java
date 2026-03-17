package br.com.xpinc.acquisition.base.domain.mapper.button;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionLinkTextButtonMapper_Factory implements Factory<AcquisitionLinkTextButtonMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final AcquisitionLinkTextButtonMapper_Factory FlutterError = new AcquisitionLinkTextButtonMapper_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionLinkTextButtonMapper acquisitionLinkTextButtonMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionLinkTextButtonMapperIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 111;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static AcquisitionLinkTextButtonMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionLinkTextButtonMapper acquisitionLinkTextButtonMapper = new AcquisitionLinkTextButtonMapper();
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionLinkTextButtonMapper;
    }
}
