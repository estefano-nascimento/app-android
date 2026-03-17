package br.com.xpinc.acquisition.base.domain.mapper.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEventResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionScreenAnalyticsMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionScreenAnalyticsMapper implements IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO> FlutterError;

    @Inject
    public AcquisitionScreenAnalyticsMapper(IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.FlutterError = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionScreenAnalyticsVO map(AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVOFlutterError = FlutterError(acquisitionScreenAnalyticsResponse);
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenAnalyticsVOFlutterError;
    }

    private AcquisitionScreenAnalyticsVO FlutterError(AcquisitionScreenAnalyticsResponse p0) {
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (p0 != null) {
            acquisitionScreenAnalyticsVO = new AcquisitionScreenAnalyticsVO(this.FlutterError.map(p0.getScreenView()), this.FlutterError.map(p0.getEcommerce()), this.FlutterError.map(p0.getError()));
        } else {
            acquisitionScreenAnalyticsVO = AcquisitionScreenAnalyticsVO.INSTANCE.getDEFAULT();
            int i3 = FlutterError + 49;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = FlutterError + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionScreenAnalyticsVO;
        }
        obj.hashCode();
        throw null;
    }
}
