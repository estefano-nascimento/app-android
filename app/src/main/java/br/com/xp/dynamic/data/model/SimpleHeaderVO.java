package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/data/model/SimpleHeaderVO;", "", "", "description", "", FirebaseAnalytics.Param.QUANTITY, "actionDescription", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "copy", "(Ljava/lang/String;ILjava/lang/String;)Lbr/com/xp/dynamic/data/model/SimpleHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getDescription", "I", "getQuantity", "getActionDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleHeaderVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String actionDescription;
    private final String description;
    private final int quantity;

    @JsonCreator
    public SimpleHeaderVO(@JsonProperty("description") String str, @JsonProperty(FirebaseAnalytics.Param.QUANTITY) int i, @JsonProperty("actionDescription") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.description = str;
        this.quantity = i;
        this.actionDescription = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        int i2 = this.quantity;
        String str2 = this.actionDescription;
        StringBuilder sb = new StringBuilder("SimpleHeaderVO(description=");
        sb.append(str);
        sb.append(", quantity=");
        sb.append(i2);
        sb.append(", actionDescription=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.description.hashCode();
        int i4 = this.quantity;
        String str = this.actionDescription;
        if (str == null) {
            int i5 = ColorUtils + 123;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            iHashCode = (i5 % 2 != 0 ? 0 : 1) ^ 1;
            int i7 = i6 + 93;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode2 * 31) + i4) * 31) + iHashCode;
    }

    public final int getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.quantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getActionDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.actionDescription;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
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
        if (!(other instanceof SimpleHeaderVO)) {
            int i2 = ColorUtilsCompanion + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SimpleHeaderVO simpleHeaderVO = (SimpleHeaderVO) other;
        if (!Intrinsics.areEqual(this.description, simpleHeaderVO.description)) {
            return false;
        }
        if (this.quantity != simpleHeaderVO.quantity) {
            int i4 = ColorUtils + 39;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.actionDescription, simpleHeaderVO.actionDescription)) {
            int i5 = ColorUtilsCompanion + 31;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        int i6 = ColorUtils + 123;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final SimpleHeaderVO copy(@JsonProperty("description") String description, @JsonProperty(FirebaseAnalytics.Param.QUANTITY) int quantity, @JsonProperty("actionDescription") String actionDescription) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        SimpleHeaderVO simpleHeaderVO = new SimpleHeaderVO(description, quantity, actionDescription);
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleHeaderVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.actionDescription;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.quantity;
        int i6 = i2 + 13;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SimpleHeaderVO copy$default(SimpleHeaderVO simpleHeaderVO, String str, int i, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils;
        int i5 = i4 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            str = simpleHeaderVO.description;
        }
        if ((i2 & 2) != 0) {
            i = simpleHeaderVO.quantity;
        }
        if ((i2 & 4) != 0) {
            int i7 = i4 + 57;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str2 = simpleHeaderVO.actionDescription;
            int i9 = i4 + 7;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return simpleHeaderVO.copy(str, i, str2);
    }
}
