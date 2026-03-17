package br.com.xpinc.acquisition.analytics.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JJ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0013R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0015R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0017"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "", "", "taggingVersion", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "type", "", "parameters", "", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceItemVO;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;Ljava/util/Map;Ljava/util/List;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "toAcquisitionAnalyticsEventVO", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "component3", "()Ljava/util/Map;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;Ljava/util/Map;Ljava/util/List;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTaggingVersion", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "getType", "Ljava/util/Map;", "getParameters", "Ljava/util/List;", "getItems", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsEcommerceEventVO {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionAnalyticsEcommerceEventVO DEFAULT = new AcquisitionAnalyticsEcommerceEventVO("", AcquisitionAnalyticsEventType.UNKNOWN, MapsKt.emptyMap(), CollectionsKt.emptyList());
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<AcquisitionAnalyticsEcommerceItemVO> items;
    private final Map<String, Object> parameters;
    private final String taggingVersion;
    private final AcquisitionAnalyticsEventType type;

    public AcquisitionAnalyticsEcommerceEventVO(String str, AcquisitionAnalyticsEventType acquisitionAnalyticsEventType, Map<String, ? extends Object> map, List<AcquisitionAnalyticsEcommerceItemVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventType, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.taggingVersion = str;
        this.type = acquisitionAnalyticsEventType;
        this.parameters = map;
        this.items = list;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionAnalyticsEcommerceEventVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVOAccess$getDEFAULT$cp = AcquisitionAnalyticsEcommerceEventVO.access$getDEFAULT$cp();
            int i4 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionAnalyticsEcommerceEventVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final AcquisitionAnalyticsEventVO toAcquisitionAnalyticsEventVO() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = this.type;
        String str = this.taggingVersion;
        List<AcquisitionAnalyticsEcommerceItemVO> list = this.items;
        Map mutableMap = MapsKt.toMutableMap(this.parameters);
        for (AcquisitionAnalyticsEcommerceItemVO acquisitionAnalyticsEcommerceItemVO : list) {
            Object objValueOf = mutableMap.get("item_price");
            if (objValueOf == null) {
                int i4 = ColorUtilsCompanion + 79;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                objValueOf = Double.valueOf(acquisitionAnalyticsEcommerceItemVO.getPrice());
            }
            mutableMap.put("item_price", objValueOf);
            Object itemBrand = mutableMap.get(FirebaseAnalytics.Param.ITEM_BRAND);
            if (itemBrand == null) {
                itemBrand = acquisitionAnalyticsEcommerceItemVO.getItemBrand();
            }
            mutableMap.put(FirebaseAnalytics.Param.ITEM_BRAND, itemBrand);
            Object itemCategory = mutableMap.get(FirebaseAnalytics.Param.ITEM_CATEGORY2);
            if (itemCategory == null) {
                itemCategory = acquisitionAnalyticsEcommerceItemVO.getItemCategory();
            }
            mutableMap.put(FirebaseAnalytics.Param.ITEM_CATEGORY2, itemCategory);
            Object itemName = mutableMap.get(FirebaseAnalytics.Param.ITEM_NAME);
            if (itemName == null) {
                itemName = acquisitionAnalyticsEcommerceItemVO.getItemName();
            }
            mutableMap.put(FirebaseAnalytics.Param.ITEM_NAME, itemName);
            Object itemVariant = mutableMap.get(FirebaseAnalytics.Param.ITEM_VARIANT);
            if (itemVariant == null) {
                itemVariant = acquisitionAnalyticsEcommerceItemVO.getItemVariant();
            }
            mutableMap.put(FirebaseAnalytics.Param.ITEM_VARIANT, itemVariant);
            Object itemId = mutableMap.get(FirebaseAnalytics.Param.ITEM_ID);
            if (itemId == null) {
                itemId = acquisitionAnalyticsEcommerceItemVO.getItemId();
            }
            mutableMap.put(FirebaseAnalytics.Param.ITEM_ID, itemId);
            Object objValueOf2 = mutableMap.get(FirebaseAnalytics.Param.QUANTITY);
            if (objValueOf2 == null) {
                objValueOf2 = Long.valueOf(acquisitionAnalyticsEcommerceItemVO.getQuantity());
            }
            mutableMap.put(FirebaseAnalytics.Param.QUANTITY, objValueOf2);
            Object itemLabel = mutableMap.get("item_label");
            if (itemLabel == null) {
                itemLabel = acquisitionAnalyticsEcommerceItemVO.getItemLabel();
            }
            mutableMap.put("item_label", itemLabel);
            Object contentType = mutableMap.get(FirebaseAnalytics.Param.CONTENT_TYPE);
            if (contentType == null) {
                int i6 = FlutterError + 11;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                contentType = acquisitionAnalyticsEcommerceItemVO.getContentType();
            }
            mutableMap.put(FirebaseAnalytics.Param.CONTENT_TYPE, contentType);
        }
        return new AcquisitionAnalyticsEventVO(str, acquisitionAnalyticsEventType, MapsKt.toMap(mutableMap));
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.taggingVersion;
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = this.type;
        Map<String, Object> map = this.parameters;
        List<AcquisitionAnalyticsEcommerceItemVO> list = this.items;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsEcommerceEventVO(taggingVersion=");
        sb.append(str);
        sb.append(", type=");
        sb.append(acquisitionAnalyticsEventType);
        sb.append(", parameters=");
        sb.append(map);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.taggingVersion.hashCode() * 31) + this.type.hashCode()) * 31) + this.parameters.hashCode()) * 31) + this.items.hashCode();
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return iHashCode;
    }

    public final AcquisitionAnalyticsEventType getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = this.type;
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        return acquisitionAnalyticsEventType;
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taggingVersion;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final Map<String, Object> getParameters() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.parameters;
        }
        throw null;
    }

    public final List<AcquisitionAnalyticsEcommerceItemVO> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<AcquisitionAnalyticsEcommerceItemVO> list = this.items;
        int i4 = i3 + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionAnalyticsEcommerceEventVO)) {
            int i4 = ColorUtilsCompanion + 87;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO = (AcquisitionAnalyticsEcommerceEventVO) other;
        if (!Intrinsics.areEqual(this.taggingVersion, acquisitionAnalyticsEcommerceEventVO.taggingVersion)) {
            int i6 = FlutterError + 79;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.type != acquisitionAnalyticsEcommerceEventVO.type) {
            int i8 = FlutterError + 115;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.parameters, acquisitionAnalyticsEcommerceEventVO.parameters)) {
            if (Intrinsics.areEqual(this.items, acquisitionAnalyticsEcommerceEventVO.items)) {
                return true;
            }
            int i10 = ColorUtilsCompanion + 105;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 82 / 0;
            }
            return false;
        }
        int i12 = FlutterError + 33;
        int i13 = i12 % 128;
        ColorUtilsCompanion = i13;
        int i14 = i12 % 2;
        int i15 = i13 + 95;
        FlutterError = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    public final AcquisitionAnalyticsEcommerceEventVO copy(String taggingVersion, AcquisitionAnalyticsEventType type, Map<String, ? extends Object> parameters, List<AcquisitionAnalyticsEcommerceItemVO> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(taggingVersion, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(parameters, "");
        Intrinsics.checkNotNullParameter(list, "");
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO = new AcquisitionAnalyticsEcommerceEventVO(taggingVersion, type, parameters, list);
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionAnalyticsEcommerceEventVO;
    }

    public final List<AcquisitionAnalyticsEcommerceItemVO> component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<AcquisitionAnalyticsEcommerceItemVO> list = this.items;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final Map<String, Object> component3() {
        Map<String, Object> map;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            map = this.parameters;
            int i4 = 18 / 0;
        } else {
            map = this.parameters;
        }
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final AcquisitionAnalyticsEventType component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = this.type;
        int i4 = i3 + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsEventType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.taggingVersion;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionAnalyticsEcommerceEventVO copy$default(AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO, String str, AcquisitionAnalyticsEventType acquisitionAnalyticsEventType, Map map, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = acquisitionAnalyticsEcommerceEventVO.taggingVersion;
                int i4 = 11 / 0;
            } else {
                str = acquisitionAnalyticsEcommerceEventVO.taggingVersion;
            }
        }
        if ((i & 2) != 0) {
            acquisitionAnalyticsEventType = acquisitionAnalyticsEcommerceEventVO.type;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 7;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Map<String, Object> map2 = acquisitionAnalyticsEcommerceEventVO.parameters;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            Map<String, Object> map3 = acquisitionAnalyticsEcommerceEventVO.parameters;
            int i7 = i5 + 35;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            map = map3;
        }
        if ((i & 8) != 0) {
            list = acquisitionAnalyticsEcommerceEventVO.items;
        }
        return acquisitionAnalyticsEcommerceEventVO.copy(str, acquisitionAnalyticsEventType, map, list);
    }

    public static final /* synthetic */ AcquisitionAnalyticsEcommerceEventVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO = DEFAULT;
        int i4 = i3 + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsEcommerceEventVO;
    }
}
