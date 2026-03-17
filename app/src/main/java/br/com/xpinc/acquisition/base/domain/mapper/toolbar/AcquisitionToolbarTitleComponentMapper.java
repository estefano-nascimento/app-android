package br.com.xpinc.acquisition.base.domain.mapper.toolbar;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarTitleComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarTitleComponentVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/toolbar/AcquisitionToolbarTitleComponentMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;)Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionToolbarTitleComponentMapper implements IMapper<AcquisitionToolbarTitleComponentResponse, AcquisitionToolbarTitleComponentVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<AcquisitionComponentResponse, AcquisitionComponentVO> IsEnabledMessageCompanion;

    @Inject
    public AcquisitionToolbarTitleComponentMapper(IMapper<AcquisitionComponentResponse, AcquisitionComponentVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessageCompanion = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionToolbarTitleComponentVO map(AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse2 = acquisitionToolbarTitleComponentResponse;
        if (i2 % 2 != 0) {
            FlutterError(acquisitionToolbarTitleComponentResponse2);
            throw null;
        }
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVOFlutterError = FlutterError(acquisitionToolbarTitleComponentResponse2);
        int i3 = ColorUtils + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionToolbarTitleComponentVOFlutterError;
    }

    private AcquisitionToolbarTitleComponentVO FlutterError(AcquisitionToolbarTitleComponentResponse p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            return new AcquisitionToolbarTitleComponentVO(this.IsEnabledMessageCompanion.map(p0.getComponent()));
        }
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO = AcquisitionToolbarTitleComponentVO.INSTANCE.getDEFAULT();
        int i3 = ColorUtils + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionToolbarTitleComponentVO;
    }
}
