package br.com.xpinc.acquisition.base.domain.mapper.header;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionStepResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionToolbarResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionProgressBarVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/header/AcquisitionHeaderMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;)Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "FlutterError", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionHeaderMapper implements IMapper<AcquisitionConfigResponse, AcquisitionHeaderVO> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final IMapper<AcquisitionToolbarResponse, AcquisitionToolbarVO> FlutterError;

    @Inject
    public AcquisitionHeaderMapper(IMapper<AcquisitionToolbarResponse, AcquisitionToolbarVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.FlutterError = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionHeaderVO map(AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionHeaderVO acquisitionHeaderVOIsEnabledMessage = IsEnabledMessage(acquisitionConfigResponse);
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionHeaderVOIsEnabledMessage;
    }

    private AcquisitionHeaderVO IsEnabledMessage(AcquisitionConfigResponse p0) {
        int iIntValue;
        Integer current;
        Integer count;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionStepResponse steps = p0.getSteps();
        int iIntValue2 = 0;
        if (steps == null || (count = steps.getCount()) == null) {
            iIntValue = 0;
        } else {
            int i4 = ColorUtilsCompanion + 17;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                count.intValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iIntValue = count.intValue();
        }
        AcquisitionStepResponse steps2 = p0.getSteps();
        if (steps2 != null) {
            int i5 = ColorUtilsCompanion + 57;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                current = steps2.getCurrent();
                iIntValue2 = current != null ? current.intValue() : 1;
            } else {
                Integer current2 = steps2.getCurrent();
                if (current2 != null) {
                    current = current2;
                }
            }
        }
        AcquisitionHeaderVO acquisitionHeaderVO = new AcquisitionHeaderVO(new AcquisitionProgressBarVO(iIntValue, iIntValue2), this.FlutterError.map(p0.getToolbar()));
        int i6 = ColorUtilsCompanion + 105;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return acquisitionHeaderVO;
    }
}
