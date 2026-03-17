package br.com.xpinc.acquisition.base.model.analytics;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u001e\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JR\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0016\b\u0003\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "", "", "eventName", "taggingVersion", "", "parameters", "", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceItemResponse;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getEventName", "getTaggingVersion", "Ljava/util/Map;", "getParameters", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsEcommerceResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String eventName;
    private final List<AcquisitionAnalyticsEcommerceItemResponse> items;
    private final Map<String, String> parameters;
    private final String taggingVersion;

    public AcquisitionAnalyticsEcommerceResponse(@Json(name = "eventName") String str, @Json(name = "taggingVersion") String str2, @Json(name = "parameters") Map<String, String> map, @Json(name = FirebaseAnalytics.Param.ITEMS) List<AcquisitionAnalyticsEcommerceItemResponse> list) {
        this.eventName = str;
        this.taggingVersion = str2;
        this.parameters = map;
        this.items = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionAnalyticsEcommerceResponse(String str, String str2, Map map, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 % 4;
            } else {
                int i7 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 67;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i9 = 2 % 2;
            str2 = null;
        }
        this(str, str2, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : list);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.eventName;
        String str2 = this.taggingVersion;
        Map<String, String> map = this.parameters;
        List<AcquisitionAnalyticsEcommerceItemResponse> list = this.items;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsEcommerceResponse(eventName=");
        sb.append(str);
        sb.append(", taggingVersion=");
        sb.append(str2);
        sb.append(", parameters=");
        sb.append(map);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.eventName;
        if (str == null) {
            int i2 = FlutterError + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = FlutterError + 41;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.taggingVersion;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        Map<String, String> map = this.parameters;
        int iHashCode3 = map == null ? 0 : map.hashCode();
        List<AcquisitionAnalyticsEcommerceItemResponse> list = this.items;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.taggingVersion;
        }
        throw null;
    }

    public final Map<String, String> getParameters() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Map<String, String> map = this.parameters;
        int i4 = i3 + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    public final List<AcquisitionAnalyticsEcommerceItemResponse> getItems() {
        List<AcquisitionAnalyticsEcommerceItemResponse> list;
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            list = this.items;
            int i4 = 4 / 0;
        } else {
            list = this.items;
        }
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEventName() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.eventName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionAnalyticsEcommerceResponse)) {
            return false;
        }
        AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse = (AcquisitionAnalyticsEcommerceResponse) other;
        if ((!Intrinsics.areEqual(this.eventName, acquisitionAnalyticsEcommerceResponse.eventName)) || !Intrinsics.areEqual(this.taggingVersion, acquisitionAnalyticsEcommerceResponse.taggingVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.parameters, acquisitionAnalyticsEcommerceResponse.parameters)) {
            int i4 = FlutterError + 23;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.items, acquisitionAnalyticsEcommerceResponse.items)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 87;
        FlutterError = i6 % 128;
        return i6 % 2 != 0;
    }

    public final AcquisitionAnalyticsEcommerceResponse copy(@Json(name = "eventName") String eventName, @Json(name = "taggingVersion") String taggingVersion, @Json(name = "parameters") Map<String, String> parameters, @Json(name = FirebaseAnalytics.Param.ITEMS) List<AcquisitionAnalyticsEcommerceItemResponse> items) {
        int i = 2 % 2;
        AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse = new AcquisitionAnalyticsEcommerceResponse(eventName, taggingVersion, parameters, items);
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionAnalyticsEcommerceResponse;
    }

    public final List<AcquisitionAnalyticsEcommerceItemResponse> component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<AcquisitionAnalyticsEcommerceItemResponse> list = this.items;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final Map<String, String> component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Map<String, String> map = this.parameters;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.taggingVersion;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.eventName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionAnalyticsEcommerceResponse copy$default(AcquisitionAnalyticsEcommerceResponse acquisitionAnalyticsEcommerceResponse, String str, String str2, Map map, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 65;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = acquisitionAnalyticsEcommerceResponse.eventName;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 55;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = acquisitionAnalyticsEcommerceResponse.taggingVersion;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = acquisitionAnalyticsEcommerceResponse.taggingVersion;
        }
        if ((i & 4) != 0) {
            int i6 = i4 + 87;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            map = acquisitionAnalyticsEcommerceResponse.parameters;
        }
        if ((i & 8) != 0) {
            list = acquisitionAnalyticsEcommerceResponse.items;
        }
        return acquisitionAnalyticsEcommerceResponse.copy(str, str2, map, list);
    }

    public AcquisitionAnalyticsEcommerceResponse() {
        this(null, null, null, null, 15, null);
    }
}
