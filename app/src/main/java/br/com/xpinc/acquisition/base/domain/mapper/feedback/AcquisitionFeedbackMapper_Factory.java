package br.com.xpinc.acquisition.base.domain.mapper.feedback;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionFeedbackMapper_Factory implements Factory<AcquisitionFeedbackMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final AcquisitionFeedbackMapper_Factory IsEnabledMessage = new AcquisitionFeedbackMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFeedbackMapper acquisitionFeedbackMapperFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return acquisitionFeedbackMapperFlutterError;
    }

    static {
        int i = FlutterError + 79;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static AcquisitionFeedbackMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionFeedbackMapper acquisitionFeedbackMapper = new AcquisitionFeedbackMapper();
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFeedbackMapper;
    }
}
