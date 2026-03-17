package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;", "", "", "type", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCellControlType {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String type;

    public SomaCellControlType(@JsonProperty("type") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.type = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCellControlType(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str = "";
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        StringBuilder sb = new StringBuilder("SomaCellControlType(type=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.type.hashCode();
        int i4 = ColorUtils + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaCellControlType)) {
            return false;
        }
        if (Intrinsics.areEqual(this.type, ((SomaCellControlType) other).type)) {
            return true;
        }
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        return i4 % 2 == 0;
    }

    public final SomaCellControlType copy(@JsonProperty("type") String type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        SomaCellControlType somaCellControlType = new SomaCellControlType(type);
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaCellControlType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaCellControlType copy$default(SomaCellControlType somaCellControlType, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 9;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = somaCellControlType.type;
                int i4 = 53 / 0;
            } else {
                str = somaCellControlType.type;
            }
        }
        SomaCellControlType somaCellControlTypeCopy = somaCellControlType.copy(str);
        int i5 = IsEnabledMessageCompanion + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return somaCellControlTypeCopy;
    }

    public SomaCellControlType() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
