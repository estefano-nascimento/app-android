package br.com.xpinc.acquisition.base.domain.mapper.toolbar;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionToolbarInfoComponentMapper_Factory implements Factory<AcquisitionToolbarInfoComponentMapper> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IMapper<AcquisitionActionResponse, AcquisitionActionVO>> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionToolbarInfoComponentMapper acquisitionToolbarInfoComponentMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return acquisitionToolbarInfoComponentMapperIsEnabledMessageCompanion;
    }

    private AcquisitionToolbarInfoComponentMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionToolbarInfoComponentMapper acquisitionToolbarInfoComponentMapper = new AcquisitionToolbarInfoComponentMapper(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionToolbarInfoComponentMapper;
    }
}
