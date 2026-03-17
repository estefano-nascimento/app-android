package br.com.xpinc.acquisition.base.domain.mapper.checkboxterm;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionCheckboxTermMapper_Factory implements Factory<AcquisitionCheckboxTermMapper> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AcquisitionComponentStylesMapper> ColorUtils;
    private final Provider<AcquisitionActionMapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private AcquisitionCheckboxTermMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionCheckboxTermMapper acquisitionCheckboxTermMapper = new AcquisitionCheckboxTermMapper(this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionCheckboxTermMapper;
    }
}
