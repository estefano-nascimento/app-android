package br.com.xpinc.acquisition.base.domain.mapper.style;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionComponentStylesMapper_Factory implements Factory<AcquisitionComponentStylesMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final AcquisitionComponentStylesMapper_Factory IsEnabledMessage = new AcquisitionComponentStylesMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    static {
        int i = ColorUtils + 43;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AcquisitionComponentStylesMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionComponentStylesMapper acquisitionComponentStylesMapper = new AcquisitionComponentStylesMapper();
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionComponentStylesMapper;
    }
}
