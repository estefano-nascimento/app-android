package br.com.xpinc.acquisition.base.domain.mapper.actioncell;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEventResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionComponentAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/actioncell/AcquisitionCompAnalyticsMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCompAnalyticsMapper implements IMapper<AcquisitionComponentAnalyticsResponse, AcquisitionComponentAnalyticsVO> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO> IsEnabledMessageCompanion;

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionComponentAnalyticsVO map(AcquisitionComponentAnalyticsResponse acquisitionComponentAnalyticsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVOColorUtilsCompanion = ColorUtilsCompanion(acquisitionComponentAnalyticsResponse);
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return acquisitionComponentAnalyticsVOColorUtilsCompanion;
    }

    @Inject
    public AcquisitionCompAnalyticsMapper(IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessageCompanion = iMapper;
    }

    public final AcquisitionComponentAnalyticsVO ColorUtilsCompanion(AcquisitionComponentAnalyticsResponse p0) {
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            acquisitionComponentAnalyticsVO = new AcquisitionComponentAnalyticsVO(this.IsEnabledMessageCompanion.map(p0.getSelectContent()));
        } else {
            acquisitionComponentAnalyticsVO = AcquisitionComponentAnalyticsVO.INSTANCE.getDEFAULT();
            int i3 = IsEnabledMessageCompanion + 11;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 % 2;
            }
        }
        int i5 = ColorUtils + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentAnalyticsVO;
    }
}
