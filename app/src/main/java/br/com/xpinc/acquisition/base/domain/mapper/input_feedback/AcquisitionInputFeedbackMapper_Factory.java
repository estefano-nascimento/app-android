package br.com.xpinc.acquisition.base.domain.mapper.input_feedback;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionInputFeedbackMapper_Factory implements Factory<AcquisitionInputFeedbackMapper> {
    private static int ColorUtils = 0;
    private static final AcquisitionInputFeedbackMapper_Factory ColorUtilsCompanion = new AcquisitionInputFeedbackMapper_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputFeedbackMapper acquisitionInputFeedbackMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionInputFeedbackMapperIsEnabledMessage;
    }

    static {
        int i = FlutterError + 65;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static AcquisitionInputFeedbackMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionInputFeedbackMapper acquisitionInputFeedbackMapper = new AcquisitionInputFeedbackMapper();
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionInputFeedbackMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
