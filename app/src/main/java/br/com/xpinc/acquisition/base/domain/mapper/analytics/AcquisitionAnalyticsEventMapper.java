package br.com.xpinc.acquisition.base.domain.mapper.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventType;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEventResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEventMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionAnalyticsEventMapper implements IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public AcquisitionAnalyticsEventMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionAnalyticsEventVO map(AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionAnalyticsEventResponse);
        int i4 = ColorUtils + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionAnalyticsEventVOIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AcquisitionAnalyticsEventVO IsEnabledMessageCompanion(AcquisitionAnalyticsEventResponse p0) {
        int i = 2 % 2;
        if (p0 == null) {
            AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = AcquisitionAnalyticsEventVO.INSTANCE.getDEFAULT();
            int i2 = IsEnabledMessage + 9;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 4;
            }
            return acquisitionAnalyticsEventVO;
        }
        AcquisitionAnalyticsEventType.Companion companion = AcquisitionAnalyticsEventType.INSTANCE;
        String eventName = p0.getEventName();
        if (eventName == null) {
            int i4 = ColorUtils + 101;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 95 / 0;
            }
            eventName = "";
        }
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventTypeIsEnabledMessageCompanion = AcquisitionAnalyticsEventType.Companion.IsEnabledMessageCompanion(eventName);
        String taggingVersion = p0.getTaggingVersion();
        String str = taggingVersion != null ? taggingVersion : "";
        Map<String, String> parameters = p0.getParameters();
        if (parameters == null) {
            int i6 = IsEnabledMessage + 85;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            parameters = MapsKt.emptyMap();
        }
        return new AcquisitionAnalyticsEventVO(str, acquisitionAnalyticsEventTypeIsEnabledMessageCompanion, parameters);
    }
}
