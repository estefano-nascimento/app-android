package br.com.xpinc.acquisition.commons.state;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionSaveStateHandleImp_Factory implements Factory<AcquisitionSaveStateHandleImp> {
    private static final AcquisitionSaveStateHandleImp_Factory ColorUtils = new AcquisitionSaveStateHandleImp_Factory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AcquisitionSaveStateHandleImp acquisitionSaveStateHandleImpColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionSaveStateHandleImpColorUtils = ColorUtils();
            int i3 = 95 / 0;
        } else {
            acquisitionSaveStateHandleImpColorUtils = ColorUtils();
        }
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return acquisitionSaveStateHandleImpColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 21 / 0;
        }
    }

    private static AcquisitionSaveStateHandleImp ColorUtils() {
        int i = 2 % 2;
        AcquisitionSaveStateHandleImp acquisitionSaveStateHandleImp = new AcquisitionSaveStateHandleImp();
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionSaveStateHandleImp;
    }
}
