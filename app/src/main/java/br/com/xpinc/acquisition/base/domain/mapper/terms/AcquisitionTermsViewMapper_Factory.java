package br.com.xpinc.acquisition.base.domain.mapper.terms;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionTermsViewMapper_Factory implements Factory<AcquisitionTermsViewMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final AcquisitionTermsViewMapper_Factory IsEnabledMessageCompanion = new AcquisitionTermsViewMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    static {
        int i = FlutterError + 13;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 45 / 0;
        }
    }

    private static AcquisitionTermsViewMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionTermsViewMapper acquisitionTermsViewMapper = new AcquisitionTermsViewMapper();
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
        return acquisitionTermsViewMapper;
    }
}
