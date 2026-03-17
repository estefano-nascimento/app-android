package br.com.xpinc.acquisition.base.domain.mapper.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceItemVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventType;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceItemResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \t2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "<init>", "()V", "p0", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionAnalyticsEcommerceMapper implements IMapper<AcquisitionAnalyticsEcommerceResponse, AcquisitionAnalyticsEcommerceEventVO> {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public AcquisitionAnalyticsEcommerceMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionAnalyticsEcommerceEventVO map(AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVOIsEnabledMessage = IsEnabledMessage(acquisitionAnalyticsEcommerceResponse);
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionAnalyticsEcommerceEventVOIsEnabledMessage;
        }
        throw null;
    }

    public static AcquisitionAnalyticsEcommerceEventVO IsEnabledMessage(AcquisitionAnalyticsEcommerceResponse p0) {
        ArrayList arrayListEmptyList;
        String str;
        String str2;
        String str3;
        long jLongValue;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            AcquisitionAnalyticsEventType.Companion companion = AcquisitionAnalyticsEventType.INSTANCE;
            String eventName = p0.getEventName();
            if (eventName == null) {
                eventName = "";
            }
            AcquisitionAnalyticsEventType acquisitionAnalyticsEventTypeIsEnabledMessageCompanion = AcquisitionAnalyticsEventType.Companion.IsEnabledMessageCompanion(eventName);
            String taggingVersion = p0.getTaggingVersion();
            if (taggingVersion == null) {
                taggingVersion = "v2";
            }
            Map<String, String> parameters = p0.getParameters();
            if (parameters == null) {
                parameters = MapsKt.emptyMap();
            }
            List<AcquisitionAnalyticsEcommerceItemResponse> items = p0.getItems();
            if (items == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<AcquisitionAnalyticsEcommerceItemResponse> list = items;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (!(!it.hasNext())) {
                    AcquisitionAnalyticsEcommerceItemResponse acquisitionAnalyticsEcommerceItemResponse = (AcquisitionAnalyticsEcommerceItemResponse) it.next();
                    String index = acquisitionAnalyticsEcommerceItemResponse.getIndex();
                    Object obj = null;
                    if (index == null) {
                        int i4 = IsEnabledMessageCompanion + 67;
                        ColorUtilsCompanion = i4 % 128;
                        if (i4 % 2 != 0) {
                            throw null;
                        }
                        str = "";
                    } else {
                        str = index;
                    }
                    String itemName = acquisitionAnalyticsEcommerceItemResponse.getItemName();
                    String str4 = itemName == null ? "" : itemName;
                    String itemId = acquisitionAnalyticsEcommerceItemResponse.getItemId();
                    if (itemId == null) {
                        int i5 = ColorUtilsCompanion + 15;
                        IsEnabledMessageCompanion = i5 % 128;
                        if (i5 % 2 == 0) {
                            obj.hashCode();
                            throw null;
                        }
                        str2 = "";
                    } else {
                        str2 = itemId;
                    }
                    String price = acquisitionAnalyticsEcommerceItemResponse.getPrice();
                    if (price == null) {
                        int i6 = ColorUtilsCompanion + 117;
                        IsEnabledMessageCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        price = "";
                    }
                    Double doubleOrNull = StringsKt.toDoubleOrNull(price);
                    double dDoubleValue = doubleOrNull != null ? doubleOrNull.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    String itemCategory = acquisitionAnalyticsEcommerceItemResponse.getItemCategory();
                    if (itemCategory == null) {
                        int i8 = ColorUtilsCompanion + 5;
                        IsEnabledMessageCompanion = i8 % 128;
                        if (i8 % 2 == 0) {
                            throw null;
                        }
                        str3 = "";
                    } else {
                        str3 = itemCategory;
                    }
                    String itemVariant = acquisitionAnalyticsEcommerceItemResponse.getItemVariant();
                    String str5 = itemVariant == null ? "" : itemVariant;
                    String quantity = acquisitionAnalyticsEcommerceItemResponse.getQuantity();
                    if (quantity == null) {
                        quantity = "";
                    }
                    Long longOrNull = StringsKt.toLongOrNull(quantity);
                    if (longOrNull != null) {
                        int i9 = ColorUtilsCompanion + 21;
                        IsEnabledMessageCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long j = jLongValue;
                    String itemBrand = acquisitionAnalyticsEcommerceItemResponse.getItemBrand();
                    String str6 = itemBrand == null ? "" : itemBrand;
                    String itemLabel = acquisitionAnalyticsEcommerceItemResponse.getItemLabel();
                    String str7 = itemLabel == null ? "" : itemLabel;
                    String contentType = acquisitionAnalyticsEcommerceItemResponse.getContentType();
                    arrayList.add(new AcquisitionAnalyticsEcommerceItemVO(str, str4, str2, dDoubleValue, str3, str5, j, str6, str7, contentType == null ? "" : contentType));
                }
                arrayListEmptyList = arrayList;
            }
            return new AcquisitionAnalyticsEcommerceEventVO(taggingVersion, acquisitionAnalyticsEventTypeIsEnabledMessageCompanion, parameters, arrayListEmptyList);
        }
        return AcquisitionAnalyticsEcommerceEventVO.INSTANCE.getDEFAULT();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 79;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
