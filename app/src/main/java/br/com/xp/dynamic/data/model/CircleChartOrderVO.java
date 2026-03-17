package br.com.xp.dynamic.data.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJF\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/data/model/CircleChartOrderVO;", "", "", "title", "value", "", "percentage", "action", "orderValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()F", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/CircleChartOrderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", CoreConstants.Wrapper.Type.FLUTTER, "getPercentage", "getAction", "getOrderValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CircleChartOrderVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String action;
    private final String orderValue;
    private final float percentage;
    private final String title;
    private final String value;

    @JsonCreator
    public CircleChartOrderVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty("percentage") float f, @JsonProperty("action") String str3, @JsonProperty("orderValue") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = str2;
        this.percentage = f;
        this.action = str3;
        this.orderValue = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        float f = this.percentage;
        String str3 = this.action;
        String str4 = this.orderValue;
        StringBuilder sb = new StringBuilder("CircleChartOrderVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", percentage=");
        sb.append(f);
        sb.append(", action=");
        sb.append(str3);
        sb.append(", orderValue=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.value.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.percentage);
        String str = this.action;
        int iHashCode4 = 0;
        if (str == null) {
            int i4 = ColorUtils + 13;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i6 = ColorUtils + 123;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        String str2 = this.orderValue;
        if (str2 != null) {
            iHashCode4 = str2.hashCode();
            int i8 = ColorUtils + 47;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iFloatToIntBits) * 31) + iHashCode) * 31) + iHashCode4;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getPercentage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.percentage;
        int i4 = i3 + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final String getOrderValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.orderValue;
        int i4 = i2 + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAction() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.action;
            int i4 = 51 / 0;
        } else {
            str = this.action;
        }
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 103;
            int i3 = i2 % 128;
            ColorUtils = i3;
            boolean z = !(i2 % 2 != 0);
            int i4 = i3 + 35;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(!(other instanceof CircleChartOrderVO))) {
            CircleChartOrderVO circleChartOrderVO = (CircleChartOrderVO) other;
            if (!(!Intrinsics.areEqual(this.title, circleChartOrderVO.title))) {
                if (!Intrinsics.areEqual(this.value, circleChartOrderVO.value)) {
                    int i6 = IsEnabledMessage + 53;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 52 / 0;
                    }
                    return false;
                }
                if (Float.compare(this.percentage, circleChartOrderVO.percentage) == 0) {
                    return Intrinsics.areEqual(this.action, circleChartOrderVO.action) && Intrinsics.areEqual(this.orderValue, circleChartOrderVO.orderValue);
                }
                int i8 = IsEnabledMessage + 71;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            int i10 = ColorUtils + 67;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        return false;
    }

    public final CircleChartOrderVO copy(@JsonProperty("title") String title, @JsonProperty("value") String value, @JsonProperty("percentage") float percentage, @JsonProperty("action") String action, @JsonProperty("orderValue") String orderValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        CircleChartOrderVO circleChartOrderVO = new CircleChartOrderVO(title, value, percentage, action, orderValue);
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return circleChartOrderVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderValue;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        float f = this.percentage;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 5 / 0;
        }
        return f;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CircleChartOrderVO copy$default(CircleChartOrderVO circleChartOrderVO, String str, String str2, float f, String str3, String str4, int i, Object obj) {
        String str5;
        String str6;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            String str7 = circleChartOrderVO.title;
            int i6 = i3 + 75;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str5 = str7;
        } else {
            str5 = str;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtils + 85;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                str6 = circleChartOrderVO.value;
                int i9 = 63 / 0;
            } else {
                str6 = circleChartOrderVO.value;
            }
            str2 = str6;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            f = circleChartOrderVO.percentage;
            int i10 = ColorUtils + 41;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            int i12 = ColorUtils + 111;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 == 0) {
                String str9 = circleChartOrderVO.action;
                throw null;
            }
            str3 = circleChartOrderVO.action;
        }
        String str10 = str3;
        if ((i & 16) != 0) {
            str4 = circleChartOrderVO.orderValue;
        }
        return circleChartOrderVO.copy(str5, str8, f2, str10, str4);
    }
}
