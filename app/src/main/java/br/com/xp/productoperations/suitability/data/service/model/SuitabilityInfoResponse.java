package br.com.xp.productoperations.suitability.data.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoResponse;", "", "", "title", "subtitle", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOptionsResponse;", "options", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Ljava/util/List;", "getOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SuitabilityInfoResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<SuitabilityInfoOptionsResponse> options;
    private final String subtitle;
    private final String title;

    public SuitabilityInfoResponse(String str, String str2, List<SuitabilityInfoOptionsResponse> list) {
        this.title = str;
        this.subtitle = str2;
        this.options = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        List<SuitabilityInfoOptionsResponse> list = this.options;
        StringBuilder sb = new StringBuilder("SuitabilityInfoResponse(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", options=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int iHashCode2 = (i2 % 2 != 0 ? (str = this.title) != null : (str = this.title) != null) ? str.hashCode() : 0;
        String str2 = this.subtitle;
        if (str2 == null) {
            int i3 = ColorUtils + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        List<SuitabilityInfoOptionsResponse> list = this.options;
        int iHashCode3 = (((iHashCode2 * 31) + iHashCode) * 31) + (list != null ? list.hashCode() : 0);
        int i5 = ColorUtils + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.subtitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SuitabilityInfoOptionsResponse> getOptions() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<SuitabilityInfoOptionsResponse> list = this.options;
        int i4 = i3 + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuitabilityInfoResponse)) {
            return false;
        }
        SuitabilityInfoResponse suitabilityInfoResponse = (SuitabilityInfoResponse) other;
        if (!Intrinsics.areEqual(this.title, suitabilityInfoResponse.title)) {
            int i3 = FlutterError + 3;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, suitabilityInfoResponse.subtitle)) {
            int i5 = ColorUtils + 61;
            FlutterError = i5 % 128;
            return i5 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.options, suitabilityInfoResponse.options)) {
            return true;
        }
        int i6 = FlutterError + 59;
        ColorUtils = i6 % 128;
        return i6 % 2 != 0;
    }

    public final SuitabilityInfoResponse copy(String title, String subtitle, List<SuitabilityInfoOptionsResponse> options) {
        int i = 2 % 2;
        SuitabilityInfoResponse suitabilityInfoResponse = new SuitabilityInfoResponse(title, subtitle, options);
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 50 / 0;
        }
        return suitabilityInfoResponse;
    }

    public final List<SuitabilityInfoOptionsResponse> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<SuitabilityInfoOptionsResponse> list = this.options;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.subtitle;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuitabilityInfoResponse copy$default(SuitabilityInfoResponse suitabilityInfoResponse, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 105;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            str = suitabilityInfoResponse.title;
            int i6 = i4 + 11;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 / 3;
            }
        }
        if ((i & 2) != 0) {
            str2 = suitabilityInfoResponse.subtitle;
            int i8 = ColorUtils + 51;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 4) != 0) {
            list = suitabilityInfoResponse.options;
        }
        return suitabilityInfoResponse.copy(str, str2, list);
    }
}
