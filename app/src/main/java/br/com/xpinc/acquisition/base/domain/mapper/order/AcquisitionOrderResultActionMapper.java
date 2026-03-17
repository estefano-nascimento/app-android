package br.com.xpinc.acquisition.base.domain.mapper.order;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultActionVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderResultActionMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionOrderResultActionMapper implements IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final IMapper<AcquisitionActionResponse, AcquisitionActionVO> ColorUtilsCompanion;

    @Inject
    public AcquisitionOrderResultActionMapper(IMapper<AcquisitionActionResponse, AcquisitionActionVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.ColorUtilsCompanion = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionOrderResultActionVO map(AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse2 = acquisitionOrderResultActionResponse;
        if (i2 % 2 != 0) {
            IsEnabledMessage(acquisitionOrderResultActionResponse2);
            throw null;
        }
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVOIsEnabledMessage = IsEnabledMessage(acquisitionOrderResultActionResponse2);
        int i3 = ColorUtils + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return acquisitionOrderResultActionVOIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private AcquisitionOrderResultActionVO IsEnabledMessage(AcquisitionOrderResultActionResponse p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            return new AcquisitionOrderResultActionVO(this.ColorUtilsCompanion.map(p0.getAndroidAction()));
        }
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVO = AcquisitionOrderResultActionVO.INSTANCE.getDEFAULT();
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionOrderResultActionVO;
    }
}
