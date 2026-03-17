package br.com.xpinc.acquisition.base.faq.domain;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.faq.data.model.AcquisitionFAQItemResponse;
import br.com.xpinc.acquisition.base.faq.data.model.AcquisitionFAQResponse;
import br.com.xpinc.acquisition.base.faq.presentation.model.AcquisitionFAQItemVO;
import br.com.xpinc.acquisition.base.faq.presentation.model.AcquisitionFAQVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\"\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/domain/AcquisitionFAQMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQResponse;", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQVO;", "Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQItemResponse;", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", "p0", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQResponse;)Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQVO;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFAQMapper implements IMapper<AcquisitionFAQResponse, AcquisitionFAQVO> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionFAQItemResponse, AcquisitionFAQItemVO> ColorUtilsCompanion;

    @Inject
    public AcquisitionFAQMapper(IMapper<AcquisitionFAQItemResponse, AcquisitionFAQItemVO> iMapper, IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> iMapper2) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtilsCompanion = iMapper;
        this.IsEnabledMessageCompanion = iMapper2;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionFAQVO map(AcquisitionFAQResponse acquisitionFAQResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        AcquisitionFAQResponse acquisitionFAQResponse2 = acquisitionFAQResponse;
        if (i2 % 2 != 0) {
            IsEnabledMessage(acquisitionFAQResponse2);
            throw null;
        }
        AcquisitionFAQVO acquisitionFAQVOIsEnabledMessage = IsEnabledMessage(acquisitionFAQResponse2);
        int i3 = ColorUtils + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionFAQVOIsEnabledMessage;
    }

    private AcquisitionFAQVO IsEnabledMessage(AcquisitionFAQResponse p0) {
        ArrayList arrayListEmptyList;
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        String id = p0.getId();
        if (id == null) {
            int i2 = ColorUtilsCompanion + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 93 / 0;
            }
            id = "";
        }
        String title = p0.getTitle();
        if (title != null) {
            int i4 = ColorUtils + 93;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = title;
        }
        List<AcquisitionFAQItemResponse> items = p0.getItems();
        if (items != null) {
            List<AcquisitionFAQItemResponse> list = items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.ColorUtilsCompanion.map((AcquisitionFAQItemResponse) it.next()));
                int i6 = ColorUtils + 61;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            arrayListEmptyList = arrayList;
            int i8 = ColorUtils + 55;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        return new AcquisitionFAQVO(id, str, arrayListEmptyList, this.IsEnabledMessageCompanion.map(p0.getAnalytics()));
    }
}
