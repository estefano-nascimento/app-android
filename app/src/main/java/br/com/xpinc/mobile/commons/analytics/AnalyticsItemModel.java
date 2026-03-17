package br.com.xpinc.mobile.commons.analytics;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsItemModel;", "", "", "eventName", "", "parameters", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getEventName", "Ljava/util/Map;", "getParameters", "()Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnalyticsItemModel {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String eventName;
    private final Map<String, Object> parameters;

    public AnalyticsItemModel(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "");
        this.eventName = str;
        this.parameters = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnalyticsItemModel(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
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
        StringBuilder sb = new StringBuilder("AnalyticsItemModel(eventName=");
        sb.append(str);
        sb.append(", parameters=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.eventName.hashCode();
            throw null;
        }
        int iHashCode2 = this.eventName.hashCode();
        Map<String, Object> map = this.parameters;
        if (map == null) {
            int i3 = FlutterError + 21;
            ColorUtilsCompanion = i3 % 128;
            iHashCode = i3 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = map.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final Map<String, Object> getParameters() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Map<String, Object> map = this.parameters;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 37 / 0;
        }
        return map;
    }

    public final String getEventName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.eventName;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == p0) {
            int i4 = i2 + 41;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(p0 instanceof AnalyticsItemModel)) {
            return false;
        }
        AnalyticsItemModel analyticsItemModel = (AnalyticsItemModel) p0;
        if (Intrinsics.areEqual(this.eventName, analyticsItemModel.eventName)) {
            return !(Intrinsics.areEqual(this.parameters, analyticsItemModel.parameters) ^ true);
        }
        int i6 = ColorUtilsCompanion + 31;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }
}
