package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionRadioButtonSubtitleMapper_Factory implements Factory<AcquisitionRadioButtonSubtitleMapper> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<AcquisitionValueMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRadioButtonSubtitleMapper acquisitionRadioButtonSubtitleMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionRadioButtonSubtitleMapperColorUtilsCompanion;
    }

    private AcquisitionRadioButtonSubtitleMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionRadioButtonSubtitleMapper acquisitionRadioButtonSubtitleMapper = new AcquisitionRadioButtonSubtitleMapper(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionRadioButtonSubtitleMapper;
        }
        throw null;
    }
}
