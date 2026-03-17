package br.com.xpinc.acquisition.base.domain.mapper.welcomeinfo;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionWelcomeInfoMapper_Factory implements Factory<AcquisitionWelcomeInfoMapper> {
    private static final AcquisitionWelcomeInfoMapper_Factory ColorUtils = new AcquisitionWelcomeInfoMapper_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionWelcomeInfoMapper acquisitionWelcomeInfoMapperColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return acquisitionWelcomeInfoMapperColorUtils;
    }

    static {
        int i = FlutterError + 7;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionWelcomeInfoMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionWelcomeInfoMapper acquisitionWelcomeInfoMapper = new AcquisitionWelcomeInfoMapper();
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionWelcomeInfoMapper;
    }
}
