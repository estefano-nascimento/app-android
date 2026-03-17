package br.com.xpinc.acquisition.base.domain.mapper.toolbar;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarInfoComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarInfoComponentVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/toolbar/AcquisitionToolbarInfoComponentMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;)Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "ColorUtils", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionToolbarInfoComponentMapper implements IMapper<AcquisitionToolbarInfoComponentResponse, AcquisitionToolbarInfoComponentVO> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionActionResponse, AcquisitionActionVO> IsEnabledMessage;

    @Inject
    public AcquisitionToolbarInfoComponentMapper(IMapper<AcquisitionActionResponse, AcquisitionActionVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessage = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionToolbarInfoComponentVO map(AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse2 = acquisitionToolbarInfoComponentResponse;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(acquisitionToolbarInfoComponentResponse2);
            throw null;
        }
        AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVOColorUtilsCompanion = ColorUtilsCompanion(acquisitionToolbarInfoComponentResponse2);
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 9 / 0;
        }
        return acquisitionToolbarInfoComponentVOColorUtilsCompanion;
    }

    private AcquisitionToolbarInfoComponentVO ColorUtilsCompanion(AcquisitionToolbarInfoComponentResponse p0) {
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String label = p0.getLabel();
            if (label == null) {
                int i4 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                label = "";
            }
            String icon = p0.getIcon();
            return new AcquisitionToolbarInfoComponentVO(label, icon != null ? icon : "", this.IsEnabledMessage.map(p0.getAndroidAction()));
        }
        return AcquisitionToolbarInfoComponentVO.INSTANCE.getDEFAULT();
    }
}
