package br.com.xpinc.acquisition.base.domain.mapper.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventType;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceItemResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/BilletComboAnalyticsMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "<init>", "()V", "p0", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BilletComboAnalyticsMapper implements IMapper<AcquisitionAnalyticsEcommerceResponse, AcquisitionAnalyticsEventVO> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public BilletComboAnalyticsMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionAnalyticsEventVO map(AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse2 = acquisitionAnalyticsEcommerceResponse;
        if (i2 % 2 == 0) {
            ColorUtils(acquisitionAnalyticsEcommerceResponse2);
            obj.hashCode();
            throw null;
        }
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVOColorUtils = ColorUtils(acquisitionAnalyticsEcommerceResponse2);
        int i3 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionAnalyticsEventVOColorUtils;
        }
        throw null;
    }

    private static AcquisitionAnalyticsEventVO ColorUtils(AcquisitionAnalyticsEcommerceResponse p0) {
        LinkedHashMap linkedHashMap;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (p0 == null) {
            return AcquisitionAnalyticsEventVO.INSTANCE.getDEFAULT();
        }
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
        List<AcquisitionAnalyticsEcommerceItemResponse> items = p0.getItems();
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        List<AcquisitionAnalyticsEcommerceItemResponse> list = items;
        Map<String, String> parameters = p0.getParameters();
        if (parameters == null || (linkedHashMap = MapsKt.toMutableMap(parameters)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        for (AcquisitionAnalyticsEcommerceItemResponse acquisitionAnalyticsEcommerceItemResponse : list) {
            String price = (String) linkedHashMap.get("item_price");
            if (price == null && (price = acquisitionAnalyticsEcommerceItemResponse.getPrice()) == null) {
                int i3 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                price = "";
            }
            linkedHashMap.put("item_price", price);
            String itemBrand = (String) linkedHashMap.get(FirebaseAnalytics.Param.ITEM_BRAND);
            if (itemBrand == null) {
                int i5 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                itemBrand = acquisitionAnalyticsEcommerceItemResponse.getItemBrand();
                if (itemBrand == null) {
                    int i7 = IsEnabledMessageCompanion + 15;
                    IsEnabledMessage = i7 % 128;
                    if (i7 % 2 == 0) {
                        throw null;
                    }
                    itemBrand = "";
                }
            }
            linkedHashMap.put(FirebaseAnalytics.Param.ITEM_BRAND, itemBrand);
            String itemCategory = (String) linkedHashMap.get(FirebaseAnalytics.Param.ITEM_CATEGORY2);
            if (itemCategory == null) {
                int i8 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                itemCategory = acquisitionAnalyticsEcommerceItemResponse.getItemCategory();
                if (itemCategory == null) {
                    int i10 = IsEnabledMessageCompanion + 29;
                    IsEnabledMessage = i10 % 128;
                    int i11 = i10 % 2;
                    itemCategory = "";
                }
            }
            linkedHashMap.put(FirebaseAnalytics.Param.ITEM_CATEGORY2, itemCategory);
            String itemName = (String) linkedHashMap.get(FirebaseAnalytics.Param.ITEM_NAME);
            if (itemName == null && (itemName = acquisitionAnalyticsEcommerceItemResponse.getItemName()) == null) {
                itemName = "";
            }
            linkedHashMap.put(FirebaseAnalytics.Param.ITEM_NAME, itemName);
            String itemVariant = (String) linkedHashMap.get(FirebaseAnalytics.Param.ITEM_VARIANT);
            if (itemVariant == null) {
                int i12 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i12 % 128;
                int i13 = i12 % 2;
                itemVariant = acquisitionAnalyticsEcommerceItemResponse.getItemVariant();
                if (itemVariant == null) {
                    itemVariant = "";
                }
            }
            linkedHashMap.put(FirebaseAnalytics.Param.ITEM_VARIANT, itemVariant);
            String itemId = (String) linkedHashMap.get(FirebaseAnalytics.Param.ITEM_ID);
            if (itemId == null && (itemId = acquisitionAnalyticsEcommerceItemResponse.getItemId()) == null) {
                itemId = "";
            }
            linkedHashMap.put(FirebaseAnalytics.Param.ITEM_ID, itemId);
            String quantity = (String) linkedHashMap.get(FirebaseAnalytics.Param.QUANTITY);
            if (quantity == null) {
                int i14 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i14 % 128;
                if (i14 % 2 != 0) {
                    acquisitionAnalyticsEcommerceItemResponse.getQuantity();
                    obj.hashCode();
                    throw null;
                }
                quantity = acquisitionAnalyticsEcommerceItemResponse.getQuantity();
                if (quantity == null) {
                    quantity = "";
                }
            }
            linkedHashMap.put(FirebaseAnalytics.Param.QUANTITY, quantity);
            String itemLabel = (String) linkedHashMap.get("item_label");
            if (itemLabel == null && (itemLabel = acquisitionAnalyticsEcommerceItemResponse.getItemLabel()) == null) {
                itemLabel = "";
            }
            linkedHashMap.put("item_label", itemLabel);
            String contentType = (String) linkedHashMap.get(FirebaseAnalytics.Param.CONTENT_TYPE);
            if (contentType == null) {
                int i15 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i15 % 128;
                int i16 = i15 % 2;
                contentType = acquisitionAnalyticsEcommerceItemResponse.getContentType();
                if (contentType == null) {
                    contentType = "";
                }
            }
            linkedHashMap.put(FirebaseAnalytics.Param.CONTENT_TYPE, contentType);
        }
        return new AcquisitionAnalyticsEventVO(taggingVersion, acquisitionAnalyticsEventTypeIsEnabledMessageCompanion, MapsKt.toMap(linkedHashMap));
    }
}
