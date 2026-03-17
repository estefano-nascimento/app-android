package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionRadioButtonMapper_Factory implements Factory<AcquisitionRadioButtonMapper> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<AcquisitionRadioButtonButtonsMapper> ColorUtilsCompanion;
    private final Provider<AcquisitionComponentStylesMapper> FlutterError;
    private final Provider<AcquisitionRadioButtonRulesMapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRadioButtonMapper acquisitionRadioButtonMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionRadioButtonMapperIsEnabledMessage;
    }

    private AcquisitionRadioButtonMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionRadioButtonMapper acquisitionRadioButtonMapper = new AcquisitionRadioButtonMapper(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRadioButtonMapper;
    }
}
