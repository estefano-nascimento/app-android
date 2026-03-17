package br.com.xpinc.mobile.commons.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0018\b\u0003\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u0018\b\u0003\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "", "", "eventName", "", "parameters", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/Map;)Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getEventName", "Ljava/util/Map;", "getParameters"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnalyticsUserInteraction {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String eventName;
    private final Map<String, Object> parameters;

    public AnalyticsUserInteraction(@JsonProperty("eventName") String str, @JsonProperty("parameters") Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "");
        this.eventName = str;
        this.parameters = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnalyticsUserInteraction(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 83;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            map = null;
        }
        this(str, map);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.eventName;
        Map<String, Object> map = this.parameters;
        StringBuilder sb = new StringBuilder("AnalyticsUserInteraction(eventName=");
        sb.append(str);
        sb.append(", parameters=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.eventName.hashCode();
        Map<String, Object> map = this.parameters;
        if (map == null) {
            int i4 = IsEnabledMessageCompanion + 119;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 61;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = map.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final Map<String, Object> getParameters() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Map<String, Object> map = this.parameters;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final String getEventName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.eventName;
        int i4 = i2 + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsUserInteraction)) {
            int i2 = IsEnabledMessageCompanion + 121;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        AnalyticsUserInteraction analyticsUserInteraction = (AnalyticsUserInteraction) other;
        if (!Intrinsics.areEqual(this.eventName, analyticsUserInteraction.eventName)) {
            int i3 = ColorUtils + 17;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.parameters, analyticsUserInteraction.parameters)) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final AnalyticsUserInteraction copy(@JsonProperty("eventName") String eventName, @JsonProperty("parameters") Map<String, ? extends Object> parameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(eventName, "");
        AnalyticsUserInteraction analyticsUserInteraction = new AnalyticsUserInteraction(eventName, parameters);
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsUserInteraction;
    }

    public final Map<String, Object> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Map<String, Object> map = this.parameters;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.eventName;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsUserInteraction copy$default(AnalyticsUserInteraction analyticsUserInteraction, String str, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = analyticsUserInteraction.eventName;
        }
        if ((i & 2) != 0) {
            map = analyticsUserInteraction.parameters;
            int i3 = IsEnabledMessageCompanion + 23;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 % 4;
            }
        }
        AnalyticsUserInteraction analyticsUserInteractionCopy = analyticsUserInteraction.copy(str, map);
        int i5 = ColorUtils + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsUserInteractionCopy;
    }
}
