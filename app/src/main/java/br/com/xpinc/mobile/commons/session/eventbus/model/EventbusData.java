package br.com.xpinc.mobile.commons.session.eventbus.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\tJ4\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/eventbus/model/EventbusData;", "", "", "event", "", "value", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "toMap", "()Ljava/util/Map;", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/util/Map;)Lbr/com/xpinc/mobile/commons/session/eventbus/model/EventbusData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getEvent", "Ljava/util/Map;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EventbusData {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String event;
    private final Map<String, Object> value;

    public EventbusData(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "");
        this.event = str;
        this.value = map;
    }

    public final Map<String, Object> toMap() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return MapsKt.mapOf(TuplesKt.to("event", this.event), TuplesKt.to("value", this.value));
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("event", this.event);
        pairArr[0] = TuplesKt.to("value", this.value);
        return MapsKt.mapOf(pairArr);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.event;
        Map<String, Object> map = this.value;
        StringBuilder sb = new StringBuilder("EventbusData(event=");
        sb.append(str);
        sb.append(", value=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 28 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.event.hashCode();
        Map<String, Object> map = this.value;
        if (map == null) {
            int i3 = IsEnabledMessage + 79;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode2 = map.hashCode();
            int i5 = ColorUtils + 95;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final Map<String, Object> getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Map<String, Object> map = this.value;
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return map;
    }

    public final String getEvent() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.event;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventbusData)) {
            int i2 = IsEnabledMessage + 35;
            ColorUtils = i2 % 128;
            return !(i2 % 2 == 0);
        }
        EventbusData eventbusData = (EventbusData) other;
        if (!Intrinsics.areEqual(this.event, eventbusData.event)) {
            int i3 = IsEnabledMessage + 53;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.value, eventbusData.value)) {
            return true;
        }
        int i5 = ColorUtils + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final EventbusData copy(String event, Map<String, ? extends Object> value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(event, "");
        EventbusData eventbusData = new EventbusData(event, value);
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return eventbusData;
    }

    public final Map<String, Object> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Map<String, Object> map = this.value;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.event;
        int i4 = i2 + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventbusData copy$default(EventbusData eventbusData, String str, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 63;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = eventbusData.event;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 55;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            map = eventbusData.value;
            if (i7 != 0) {
                int i8 = 84 / 0;
            }
        }
        EventbusData eventbusDataCopy = eventbusData.copy(str, map);
        int i9 = IsEnabledMessage + 121;
        ColorUtils = i9 % 128;
        if (i9 % 2 == 0) {
            return eventbusDataCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
