package br.com.xp.dynamic.data.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/data/model/ChartItem;", "", "", "value", "", FirebaseAnalytics.Param.INDEX, "label", "<init>", "(FLjava/lang/String;Ljava/lang/String;)V", "component1", "()F", "component2", "()Ljava/lang/String;", "component3", "copy", "(FLjava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/ChartItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", CoreConstants.Wrapper.Type.FLUTTER, "getValue", "Ljava/lang/String;", "getIndex", "getLabel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChartItem {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String index;
    private final String label;
    private final float value;

    @JsonCreator
    public ChartItem(@JsonProperty("value") float f, @JsonProperty(FirebaseAnalytics.Param.INDEX) String str, @JsonProperty("label") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.value = f;
        this.index = str;
        this.label = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        float f = this.value;
        String str = this.index;
        String str2 = this.label;
        StringBuilder sb = new StringBuilder("ChartItem(value=");
        sb.append(f);
        sb.append(", index=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int iFloatToIntBits = (i2 % 2 != 0 ? ((Float.floatToIntBits(this.value) << 87) - this.index.hashCode()) >> 112 : ((Float.floatToIntBits(this.value) * 31) + this.index.hashCode()) * 31) + this.label.hashCode();
        int i3 = IsEnabledMessageCompanion + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 55 / 0;
        }
        return iFloatToIntBits;
    }

    public final float getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        float f = this.value;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIndex() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.index;
        int i5 = i3 + 117;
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
        if (this != other) {
            if (!(!(other instanceof ChartItem))) {
                ChartItem chartItem = (ChartItem) other;
                return Float.compare(this.value, chartItem.value) == 0 && Intrinsics.areEqual(this.index, chartItem.index) && Intrinsics.areEqual(this.label, chartItem.label);
            }
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        int i3 = ColorUtils;
        int i4 = i3 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 55;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final ChartItem copy(@JsonProperty("value") float value, @JsonProperty(FirebaseAnalytics.Param.INDEX) String index, @JsonProperty("label") String label) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(index, "");
        Intrinsics.checkNotNullParameter(label, "");
        ChartItem chartItem = new ChartItem(value, index, label);
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return chartItem;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.index;
            int i4 = 51 / 0;
        } else {
            str = this.index;
        }
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final float component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        float f = this.value;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public static /* synthetic */ ChartItem copy$default(ChartItem chartItem, float f, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 119;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            f = chartItem.value;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 25;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            String str3 = chartItem.index;
            int i8 = i6 + 95;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str = str3;
        }
        if ((i & 4) != 0) {
            str2 = chartItem.label;
        }
        return chartItem.copy(f, str, str2);
    }
}
