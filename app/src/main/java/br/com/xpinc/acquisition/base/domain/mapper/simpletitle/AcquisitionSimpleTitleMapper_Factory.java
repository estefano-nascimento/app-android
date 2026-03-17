package br.com.xpinc.acquisition.base.domain.mapper.simpletitle;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionSimpleTitleMapper_Factory implements Factory<AcquisitionSimpleTitleMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IMapper<AcquisitionActionResponse, AcquisitionActionVO>> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionSimpleTitleMapper acquisitionSimpleTitleMapperColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionSimpleTitleMapperColorUtils;
        }
        throw null;
    }

    private AcquisitionSimpleTitleMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionSimpleTitleMapper acquisitionSimpleTitleMapper = new AcquisitionSimpleTitleMapper(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionSimpleTitleMapper;
    }
}
