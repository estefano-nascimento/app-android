package br.com.xpinc.acquisition.base.domain.mapper.toolbar;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionToolbarTitleComponentMapper_Factory implements Factory<AcquisitionToolbarTitleComponentMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionComponentResponse, AcquisitionComponentVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private AcquisitionToolbarTitleComponentMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionToolbarTitleComponentMapper acquisitionToolbarTitleComponentMapper = new AcquisitionToolbarTitleComponentMapper(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
        return acquisitionToolbarTitleComponentMapper;
    }
}
