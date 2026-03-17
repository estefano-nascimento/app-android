package br.com.xpinc.acquisition.base.domain.mapper.cellwithicon;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionCellWithIconMapper_Factory implements Factory<AcquisitionCellWithIconMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AcquisitionActionMapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionCellWithIconMapper acquisitionCellWithIconMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionCellWithIconMapperIsEnabledMessage;
    }

    private AcquisitionCellWithIconMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionCellWithIconMapper acquisitionCellWithIconMapper = new AcquisitionCellWithIconMapper(this.FlutterError.get());
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionCellWithIconMapper;
    }
}
