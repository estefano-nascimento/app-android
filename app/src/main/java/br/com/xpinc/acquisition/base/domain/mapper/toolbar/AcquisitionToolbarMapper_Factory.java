package br.com.xpinc.acquisition.base.domain.mapper.toolbar;

import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarInfoComponentResponse;
import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarTitleComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarInfoComponentVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarTitleComponentVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionToolbarMapper_Factory implements Factory<AcquisitionToolbarMapper> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IMapper<AcquisitionToolbarInfoComponentResponse, AcquisitionToolbarInfoComponentVO>> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionToolbarTitleComponentResponse, AcquisitionToolbarTitleComponentVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionToolbarMapper acquisitionToolbarMapperIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionToolbarMapperIsEnabledMessage;
    }

    private AcquisitionToolbarMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionToolbarMapper acquisitionToolbarMapper = new AcquisitionToolbarMapper(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 80 / 0;
        }
        return acquisitionToolbarMapper;
    }
}
