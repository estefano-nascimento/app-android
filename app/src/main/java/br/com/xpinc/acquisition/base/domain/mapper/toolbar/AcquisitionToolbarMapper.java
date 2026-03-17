package br.com.xpinc.acquisition.base.domain.mapper.toolbar;

import br.com.xpinc.acquisition.base.model.AcquisitionToolbarResponse;
import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarInfoComponentResponse;
import br.com.xpinc.acquisition.base.model.toolbar.AcquisitionToolbarTitleComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarInfoComponentVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarTitleComponentVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/toolbar/AcquisitionToolbarMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "p0", "Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;)Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionToolbarMapper implements IMapper<AcquisitionToolbarResponse, AcquisitionToolbarVO> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<AcquisitionToolbarInfoComponentResponse, AcquisitionToolbarInfoComponentVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionToolbarTitleComponentResponse, AcquisitionToolbarTitleComponentVO> ColorUtilsCompanion;

    @Inject
    public AcquisitionToolbarMapper(IMapper<AcquisitionToolbarTitleComponentResponse, AcquisitionToolbarTitleComponentVO> iMapper, IMapper<AcquisitionToolbarInfoComponentResponse, AcquisitionToolbarInfoComponentVO> iMapper2) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtilsCompanion = iMapper;
        this.IsEnabledMessageCompanion = iMapper2;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionToolbarVO map(AcquisitionToolbarResponse acquisitionToolbarResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionToolbarVO acquisitionToolbarVOFlutterError = FlutterError(acquisitionToolbarResponse);
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionToolbarVOFlutterError;
    }

    private AcquisitionToolbarVO FlutterError(AcquisitionToolbarResponse p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (p0 != null) {
            return new AcquisitionToolbarVO(this.ColorUtilsCompanion.map(p0.getTitleComponent()), this.IsEnabledMessageCompanion.map(p0.getInfoComponent()));
        }
        AcquisitionToolbarVO acquisitionToolbarVO = AcquisitionToolbarVO.INSTANCE.getDEFAULT();
        int i3 = ColorUtils + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionToolbarVO;
    }
}
