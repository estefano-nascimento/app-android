package br.com.xpinc.acquisition.base.domain.mapper.input_carousel;

import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionCarouselOptionsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputCarouselOptionsVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/input_carousel/AcquisitionInputCarouselMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputCarouselMapper implements IMapper<AcquisitionCarouselOptionsResponse, AcquisitionInputCarouselOptionsVO> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public AcquisitionInputCarouselMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionInputCarouselOptionsVO map(AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionCarouselOptionsResponse);
        int i4 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionInputCarouselOptionsVOIsEnabledMessageCompanion;
    }

    private static AcquisitionInputCarouselOptionsVO IsEnabledMessageCompanion(AcquisitionCarouselOptionsResponse p0) {
        AcquisitionInputCarouselOptionsVO acquisitionInputCarouselOptionsVO;
        int i = 2 % 2;
        if (p0 != null) {
            String first = p0.getFirst();
            if (first == null) {
                int i2 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
                first = "";
            }
            String second = p0.getSecond();
            if (second == null) {
                second = "";
            }
            String third = p0.getThird();
            acquisitionInputCarouselOptionsVO = new AcquisitionInputCarouselOptionsVO(first, second, third != null ? third : "");
        } else {
            acquisitionInputCarouselOptionsVO = AcquisitionInputCarouselOptionsVO.INSTANCE.getDEFAULT();
        }
        int i3 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionInputCarouselOptionsVO;
    }
}
