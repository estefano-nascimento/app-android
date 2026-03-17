package br.com.xpinc.acquisition.base.domain.mapper.order;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderResultMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "p0", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionOrderResultMapper implements IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO> ColorUtilsCompanion;

    @Inject
    public AcquisitionOrderResultMapper(IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO> iMapper, IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> iMapper2) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtilsCompanion = iMapper;
        this.IsEnabledMessageCompanion = iMapper2;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionOrderResultVO map(AcquisitionOrderResultResponse acquisitionOrderResultResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        AcquisitionOrderResultResponse acquisitionOrderResultResponse2 = acquisitionOrderResultResponse;
        if (i2 % 2 == 0) {
            return FlutterError(acquisitionOrderResultResponse2);
        }
        FlutterError(acquisitionOrderResultResponse2);
        throw null;
    }

    private AcquisitionOrderResultVO FlutterError(AcquisitionOrderResultResponse p0) {
        int i = 2 % 2;
        if (p0 != null) {
            AcquisitionOrderResultVO acquisitionOrderResultVO = new AcquisitionOrderResultVO(this.ColorUtilsCompanion.map(p0.getActions()), this.IsEnabledMessageCompanion.map(p0.getAnalytics()));
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return acquisitionOrderResultVO;
        }
        AcquisitionOrderResultVO acquisitionOrderResultVO2 = AcquisitionOrderResultVO.INSTANCE.getDEFAULT();
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionOrderResultVO2;
        }
        int i5 = 5 / 2;
        return acquisitionOrderResultVO2;
    }
}
