package br.com.xpinc.acquisition.base.model.analytics;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u001e\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "", "", "taggingVersion", "eventName", "", "parameters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTaggingVersion", "getEventName", "Ljava/util/Map;", "getParameters"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsEventResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String eventName;
    private final Map<String, String> parameters;
    private final String taggingVersion;

    public AcquisitionAnalyticsEventResponse(String str, String str2, Map<String, String> map) {
        this.taggingVersion = str;
        this.eventName = str2;
        this.parameters = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionAnalyticsEventResponse(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 85 / 0;
            }
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 15;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtilsCompanion + 1;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            map = null;
        }
        this(str, str2, map);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.taggingVersion;
        String str2 = this.eventName;
        Map<String, String> map = this.parameters;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsEventResponse(taggingVersion=");
        sb.append(str);
        sb.append(", eventName=");
        sb.append(str2);
        sb.append(", parameters=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode2 = 0;
        int iHashCode3 = (i2 % 2 != 0 ? (str = this.taggingVersion) != null : (str = this.taggingVersion) != null) ? str.hashCode() : 0;
        String str2 = this.eventName;
        if (str2 == null) {
            int i3 = ColorUtils + 107;
            ColorUtilsCompanion = i3 % 128;
            iHashCode = (i3 % 2 == 0 ? 0 : 1) ^ 1;
        } else {
            iHashCode = str2.hashCode();
        }
        Map<String, String> map = this.parameters;
        if (map != null) {
            int i4 = ColorUtils + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                map.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode2 = map.hashCode();
        }
        return (((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.taggingVersion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Map<String, String> getParameters() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.parameters;
        }
        throw null;
    }

    public final String getEventName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.eventName;
        int i5 = i2 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionAnalyticsEventResponse)) {
            return false;
        }
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = (AcquisitionAnalyticsEventResponse) other;
        if (!Intrinsics.areEqual(this.taggingVersion, acquisitionAnalyticsEventResponse.taggingVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventName, acquisitionAnalyticsEventResponse.eventName)) {
            int i4 = ColorUtils + 93;
            ColorUtilsCompanion = i4 % 128;
            return !(i4 % 2 != 0);
        }
        if (!Intrinsics.areEqual(this.parameters, acquisitionAnalyticsEventResponse.parameters)) {
            return false;
        }
        int i5 = ColorUtils + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final AcquisitionAnalyticsEventResponse copy(String taggingVersion, String eventName, Map<String, String> parameters) {
        int i = 2 % 2;
        AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse = new AcquisitionAnalyticsEventResponse(taggingVersion, eventName, parameters);
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
        return acquisitionAnalyticsEventResponse;
    }

    public final Map<String, String> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.parameters;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.eventName;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.taggingVersion;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionAnalyticsEventResponse copy$default(AcquisitionAnalyticsEventResponse acquisitionAnalyticsEventResponse, String str, String str2, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            int i5 = i3 + 49;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = acquisitionAnalyticsEventResponse.taggingVersion;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = acquisitionAnalyticsEventResponse.taggingVersion;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionAnalyticsEventResponse.eventName;
        }
        if ((i & 4) != 0) {
            map = acquisitionAnalyticsEventResponse.parameters;
            int i6 = i3 + 123;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 % 2;
            }
        }
        return acquisitionAnalyticsEventResponse.copy(str, str2, map);
    }

    public AcquisitionAnalyticsEventResponse() {
        this(null, null, null, 7, null);
    }
}
