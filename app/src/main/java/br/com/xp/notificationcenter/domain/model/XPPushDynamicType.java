package br.com.xp.notificationcenter.domain.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\n"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/XPPushDynamicType;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lbr/com/xp/notificationcenter/domain/model/XPPushDynamicType;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "Ljava/lang/Object;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPPushDynamicType {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String type;
    private final Object value;

    @JsonCreator
    public XPPushDynamicType(@JsonProperty("type") String str, @JsonProperty("value") Object obj) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(obj, "");
        this.type = str;
        this.value = obj;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        Object obj = this.value;
        StringBuilder sb = new StringBuilder("XPPushDynamicType(type=");
        sb.append(str);
        sb.append(", value=");
        sb.append(obj);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.type.hashCode() * 31) + this.value.hashCode();
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final Object getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i3 + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof XPPushDynamicType)) {
            return false;
        }
        XPPushDynamicType xPPushDynamicType = (XPPushDynamicType) other;
        if (!Intrinsics.areEqual(this.type, xPPushDynamicType.type)) {
            int i3 = IsEnabledMessageCompanion + 107;
            FlutterError = i3 % 128;
            return i3 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.value, xPPushDynamicType.value)) {
            return true;
        }
        int i4 = FlutterError + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final XPPushDynamicType copy(@JsonProperty("type") String type, @JsonProperty("value") Object value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(value, "");
        XPPushDynamicType xPPushDynamicType = new XPPushDynamicType(type, value);
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xPPushDynamicType;
    }

    public final Object component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XPPushDynamicType copy$default(XPPushDynamicType xPPushDynamicType, String str, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = xPPushDynamicType.type;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 29;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                Object obj3 = xPPushDynamicType.value;
                Object obj4 = null;
                obj4.hashCode();
                throw null;
            }
            obj = xPPushDynamicType.value;
        }
        return xPPushDynamicType.copy(str, obj);
    }
}
