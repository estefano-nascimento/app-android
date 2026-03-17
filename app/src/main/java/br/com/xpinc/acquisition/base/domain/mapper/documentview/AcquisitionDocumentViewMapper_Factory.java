package br.com.xpinc.acquisition.base.domain.mapper.documentview;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionDocumentViewMapper_Factory implements Factory<AcquisitionDocumentViewMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final AcquisitionDocumentViewMapper_Factory IsEnabledMessageCompanion = new AcquisitionDocumentViewMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AcquisitionDocumentViewMapper acquisitionDocumentViewMapperColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionDocumentViewMapperColorUtils = ColorUtils();
            int i3 = 45 / 0;
        } else {
            acquisitionDocumentViewMapperColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDocumentViewMapperColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 25;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionDocumentViewMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionDocumentViewMapper acquisitionDocumentViewMapper = new AcquisitionDocumentViewMapper();
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 85 / 0;
        }
        return acquisitionDocumentViewMapper;
    }
}
