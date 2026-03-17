package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionRadioButtonButtonsMapper_Factory implements Factory<AcquisitionRadioButtonButtonsMapper> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AcquisitionRadioButtonSubtitleMapper> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        AcquisitionRadioButtonButtonsMapper acquisitionRadioButtonButtonsMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionRadioButtonButtonsMapperIsEnabledMessageCompanion;
    }

    private AcquisitionRadioButtonButtonsMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionRadioButtonButtonsMapper acquisitionRadioButtonButtonsMapper = new AcquisitionRadioButtonButtonsMapper(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRadioButtonButtonsMapper;
    }
}
