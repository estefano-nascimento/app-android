package br.com.xpinc.acquisition.base.domain.mapper.actioncell;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionActionCellMapper_Factory implements Factory<AcquisitionActionCellMapper> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<AcquisitionCompAnalyticsMapper> ColorUtils;
    private final Provider<AcquisitionComponentStylesMapper> ColorUtilsCompanion;
    private final Provider<AcquisitionActionMapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionCellMapper acquisitionActionCellMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionActionCellMapperColorUtilsCompanion;
        }
        throw null;
    }

    private AcquisitionActionCellMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionActionCellMapper acquisitionActionCellMapper = new AcquisitionActionCellMapper(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionActionCellMapper;
    }
}
