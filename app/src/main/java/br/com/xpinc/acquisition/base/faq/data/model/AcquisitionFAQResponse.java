package br.com.xpinc.acquisition.base.faq.data.model;

import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQResponse;", "", "", "id", "title", "", "Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQItemResponse;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;)Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "Ljava/util/List;", "getItems", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionFAQResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionScreenAnalyticsResponse analytics;
    private final String id;
    private final List<AcquisitionFAQItemResponse> items;
    private final String title;

    public AcquisitionFAQResponse(String str, String str2, List<AcquisitionFAQItemResponse> list, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse) {
        this.id = str;
        this.title = str2;
        this.items = list;
        this.analytics = acquisitionScreenAnalyticsResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionFAQResponse(String str, String str2, List list, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
            int i7 = 2 % 2;
            list = null;
        }
        this(str, str2, list, (i & 8) != 0 ? null : acquisitionScreenAnalyticsResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        List<AcquisitionFAQItemResponse> list = this.items;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionFAQResponse(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", items=");
        sb.append(list);
        sb.append(", analytics=");
        sb.append(acquisitionScreenAnalyticsResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.id;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.title;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        List<AcquisitionFAQItemResponse> list = this.items;
        if (list == null) {
            int i2 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
        }
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        if (acquisitionScreenAnalyticsResponse != null) {
            int i4 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int iHashCode5 = acquisitionScreenAnalyticsResponse.hashCode();
                int i5 = 64 / 0;
                iHashCode2 = iHashCode5;
            } else {
                iHashCode2 = acquisitionScreenAnalyticsResponse.hashCode();
            }
        }
        return (((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AcquisitionFAQItemResponse> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<AcquisitionFAQItemResponse> list = this.items;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionScreenAnalyticsResponse getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return acquisitionScreenAnalyticsResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionFAQResponse)) {
            return false;
        }
        AcquisitionFAQResponse acquisitionFAQResponse = (AcquisitionFAQResponse) other;
        if (!Intrinsics.areEqual(this.id, acquisitionFAQResponse.id) || !Intrinsics.areEqual(this.title, acquisitionFAQResponse.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.items, acquisitionFAQResponse.items)) {
            int i2 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, acquisitionFAQResponse.analytics)) {
            return true;
        }
        int i4 = IsEnabledMessage;
        int i5 = i4 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 89;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 50 / 0;
        }
        return false;
    }

    public final AcquisitionFAQResponse copy(String id, String title, List<AcquisitionFAQItemResponse> items, AcquisitionScreenAnalyticsResponse analytics) {
        int i = 2 % 2;
        AcquisitionFAQResponse acquisitionFAQResponse = new AcquisitionFAQResponse(id, title, items, analytics);
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFAQResponse;
    }

    public final AcquisitionScreenAnalyticsResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        throw null;
    }

    public final List<AcquisitionFAQItemResponse> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<AcquisitionFAQItemResponse> list = this.items;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionFAQResponse copy$default(AcquisitionFAQResponse acquisitionFAQResponse, String str, String str2, List list, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = acquisitionFAQResponse.id;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 101;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = acquisitionFAQResponse.title;
            if (i6 == 0) {
                int i7 = 18 / 0;
            }
        }
        if ((i & 4) != 0) {
            list = acquisitionFAQResponse.items;
        }
        if ((i & 8) != 0) {
            acquisitionScreenAnalyticsResponse = acquisitionFAQResponse.analytics;
        }
        return acquisitionFAQResponse.copy(str, str2, list, acquisitionScreenAnalyticsResponse);
    }

    public AcquisitionFAQResponse() {
        this(null, null, null, null, 15, null);
    }
}
