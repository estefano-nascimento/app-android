package br.com.xpinc.acquisition.base.domain.mapper.titlevalue;

import br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionTitleValueMapper_Factory implements Factory<AcquisitionTitleValueMapper> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<AcquisitionValueMapper> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO>> FlutterError;
    private final Provider<IMapper<AcquisitionActionResponse, AcquisitionActionVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionTitleValueMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionTitleValueMapper acquisitionTitleValueMapper = new AcquisitionTitleValueMapper(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionTitleValueMapper;
    }
}
