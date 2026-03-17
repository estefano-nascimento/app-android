package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xp/dynamic/data/model/TooltipVO;", "", "", "text", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/TooltipVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TooltipVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String text;

    @JsonCreator
    public TooltipVO(@JsonProperty("text") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        StringBuilder sb = new StringBuilder("TooltipVO(text=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.text.hashCode();
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipVO)) {
            int i5 = i2 + 15;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.text, ((TooltipVO) other).text))) {
            return true;
        }
        int i7 = ColorUtils + 41;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final TooltipVO copy(@JsonProperty("text") String text) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        TooltipVO tooltipVO = new TooltipVO(text);
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return tooltipVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.text;
            int i4 = 38 / 0;
        } else {
            str = this.text;
        }
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ TooltipVO copy$default(TooltipVO tooltipVO, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 89;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = tooltipVO.text;
        }
        TooltipVO tooltipVOCopy = tooltipVO.copy(str);
        int i5 = ColorUtils + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return tooltipVOCopy;
    }
}
