package br.com.xpinc.acquisition.base.domain.mapper.titlevalue;

import br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B=\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/titlevalue/AcquisitionTitleValueMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;", "p0", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "p1", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "p2", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "ColorUtils", "Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTitleValueMapper implements IMapper<AcquisitionComponentResponse, AcquisitionTitleValueVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionValueMapper IsEnabledMessageCompanion;
    private final IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionActionResponse, AcquisitionActionVO> IsEnabledMessage;

    @Inject
    public AcquisitionTitleValueMapper(AcquisitionValueMapper acquisitionValueMapper, IMapper<AcquisitionActionResponse, AcquisitionActionVO> iMapper, IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO> iMapper2) {
        Intrinsics.checkNotNullParameter(acquisitionValueMapper, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.IsEnabledMessageCompanion = acquisitionValueMapper;
        this.IsEnabledMessage = iMapper;
        this.ColorUtilsCompanion = iMapper2;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionTitleValueVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 == 0) {
            FlutterError(acquisitionComponentResponse2);
            throw null;
        }
        AcquisitionTitleValueVO acquisitionTitleValueVOFlutterError = FlutterError(acquisitionComponentResponse2);
        int i3 = FlutterError + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionTitleValueVOFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[PHI: r4
      0x006d: PHI (r4v14 br.com.xpinc.acquisition.base.model.AcquisitionValueResponse) = 
      (r4v13 br.com.xpinc.acquisition.base.model.AcquisitionValueResponse)
      (r4v16 br.com.xpinc.acquisition.base.model.AcquisitionValueResponse)
     binds: [B:25:0x006b, B:22:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r15) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.titlevalue.AcquisitionTitleValueMapper.FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO");
    }
}
