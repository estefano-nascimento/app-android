package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0012R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010\u0014"}, d2 = {"Lbr/com/xp/dynamic/data/model/BarChartItemVO;", "", "", "value", "", "label", "", "enabled", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "detail", "<init>", "(FLjava/lang/String;ZLjava/util/List;)V", "component1", "()F", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "()Ljava/util/List;", "copy", "(FLjava/lang/String;ZLjava/util/List;)Lbr/com/xp/dynamic/data/model/BarChartItemVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", CoreConstants.Wrapper.Type.FLUTTER, "getValue", "Ljava/lang/String;", "getLabel", "Z", "getEnabled", "Ljava/util/List;", "getDetail"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BarChartItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final List<SimpleVO> detail;
    private final boolean enabled;
    private final String label;
    private final float value;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public BarChartItemVO(@JsonProperty("value") float f, @JsonProperty("label") String str, @JsonProperty("enabled") boolean z, @JsonProperty("detail") List<? extends SimpleVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.value = f;
        this.label = str;
        this.enabled = z;
        this.detail = list;
    }

    public final String toString() {
        int i = 2 % 2;
        float f = this.value;
        String str = this.label;
        boolean z = this.enabled;
        List<SimpleVO> list = this.detail;
        StringBuilder sb = new StringBuilder("BarChartItemVO(value=");
        sb.append(f);
        sb.append(", label=");
        sb.append(str);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(", detail=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int iFloatToIntBits = (i2 % 2 != 0 ? ((((Float.floatToIntBits(this.value) / 24) << this.label.hashCode()) >> 13) / ResponseStatus$$ExternalSyntheticBackport0.m(this.enabled)) - 60 : ((((Float.floatToIntBits(this.value) * 31) + this.label.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.enabled)) * 31) + this.detail.hashCode();
        int i3 = IsEnabledMessage + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iFloatToIntBits;
    }

    public final float getValue() {
        float f;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            f = this.value;
            int i4 = 0 / 0;
        } else {
            f = this.value;
        }
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public final boolean getEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.enabled;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final List<SimpleVO> getDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<SimpleVO> list = this.detail;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof BarChartItemVO) {
            BarChartItemVO barChartItemVO = (BarChartItemVO) other;
            return Float.compare(this.value, barChartItemVO.value) == 0 && Intrinsics.areEqual(this.label, barChartItemVO.label) && this.enabled == barChartItemVO.enabled && Intrinsics.areEqual(this.detail, barChartItemVO.detail);
        }
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final BarChartItemVO copy(@JsonProperty("value") float value, @JsonProperty("label") String label, @JsonProperty("enabled") boolean enabled, @JsonProperty("detail") List<? extends SimpleVO> detail) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(detail, "");
        BarChartItemVO barChartItemVO = new BarChartItemVO(value, label, enabled, detail);
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return barChartItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SimpleVO> component4() {
        List<SimpleVO> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.detail;
            int i4 = 39 / 0;
        } else {
            list = this.detail;
        }
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.enabled;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final float component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        float f = this.value;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BarChartItemVO copy$default(BarChartItemVO barChartItemVO, float f, String str, boolean z, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            f = barChartItemVO.value;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = barChartItemVO.label;
        }
        if ((i & 4) != 0) {
            z = barChartItemVO.enabled;
        }
        if ((i & 8) != 0) {
            list = barChartItemVO.detail;
        }
        BarChartItemVO barChartItemVOCopy = barChartItemVO.copy(f, str, z, list);
        int i7 = IsEnabledMessage + 83;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return barChartItemVOCopy;
    }
}
