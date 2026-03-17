package br.com.xpinc.acquisition.base.domain.mapper.bottomsheet;

import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse;
import br.com.xpinc.acquisition.base.model.button.AcquisitionLinkTextButtonDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionBottomSheetMapper_Factory implements Factory<AcquisitionBottomSheetMapper> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<IMapper<AcquisitionTitleDescriptionResponse, AcquisitionTitleDescriptionVO>> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionLinkTextButtonDataResponse, AcquisitionButtonVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionBottomSheetMapper acquisitionBottomSheetMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionBottomSheetMapperIsEnabledMessage;
        }
        throw null;
    }

    private AcquisitionBottomSheetMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionBottomSheetMapper acquisitionBottomSheetMapper = new AcquisitionBottomSheetMapper(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionBottomSheetMapper;
    }
}
