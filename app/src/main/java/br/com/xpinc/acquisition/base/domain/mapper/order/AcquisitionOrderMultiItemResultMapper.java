package br.com.xpinc.acquisition.base.domain.mapper.order;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsVO;
import br.com.xpinc.acquisition.base.domain.mapper.analytics.AcquisitionAnalyticsEcommerceMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderMultiItemsResultVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultActionVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderMultiItemResultMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderMultiProductResultResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;)V", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderMultiProductResultResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO;", "ColorUtils", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionOrderMultiItemResultMapper implements IMapper<AcquisitionOrderMultiProductResultResponse, AcquisitionOrderMultiItemsResultVO> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionAnalyticsEcommerceMapper ColorUtils;

    @Inject
    public AcquisitionOrderMultiItemResultMapper(IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO> iMapper, AcquisitionAnalyticsEcommerceMapper acquisitionAnalyticsEcommerceMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEcommerceMapper, "");
        this.ColorUtilsCompanion = iMapper;
        this.ColorUtils = acquisitionAnalyticsEcommerceMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionOrderMultiItemsResultVO map(AcquisitionOrderMultiProductResultResponse acquisitionOrderMultiProductResultResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionOrderMultiItemsResultVO acquisitionOrderMultiItemsResultVOColorUtilsCompanion = ColorUtilsCompanion(acquisitionOrderMultiProductResultResponse);
        int i4 = IsEnabledMessage + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionOrderMultiItemsResultVOColorUtilsCompanion;
    }

    private AcquisitionOrderMultiItemsResultVO ColorUtilsCompanion(AcquisitionOrderMultiProductResultResponse p0) {
        AcquisitionAnalyticsEcommerceResponse ecommerce;
        ArrayList arrayListEmptyList;
        List<AcquisitionAnalyticsResponse> customEvents;
        int i = 2 % 2;
        if (p0 == null) {
            return AcquisitionOrderMultiItemsResultVO.INSTANCE.getDEFAULT();
        }
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionOrderResultActionVO map = this.ColorUtilsCompanion.map(p0.getActions());
        AcquisitionAnalyticsResponse analytics = p0.getAnalytics();
        if (analytics != null) {
            int i4 = IsEnabledMessage + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            ecommerce = analytics.getEcommerce();
        } else {
            ecommerce = null;
        }
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVOIsEnabledMessage = AcquisitionAnalyticsEcommerceMapper.IsEnabledMessage(ecommerce);
        AcquisitionAnalyticsResponse analytics2 = p0.getAnalytics();
        if (analytics2 == null || (customEvents = analytics2.getCustomEvents()) == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<AcquisitionAnalyticsResponse> list = customEvents;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            int i6 = IsEnabledMessage + 65;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            while (it.hasNext()) {
                arrayList.add(new AcquisitionAnalyticsVO(AcquisitionAnalyticsEcommerceMapper.IsEnabledMessage(((AcquisitionAnalyticsResponse) it.next()).getEcommerce()), CollectionsKt.emptyList()));
            }
            arrayListEmptyList = arrayList;
        }
        return new AcquisitionOrderMultiItemsResultVO(map, new AcquisitionAnalyticsVO(acquisitionAnalyticsEcommerceEventVOIsEnabledMessage, arrayListEmptyList));
    }
}
