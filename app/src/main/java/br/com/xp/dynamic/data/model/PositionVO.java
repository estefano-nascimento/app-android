package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xp/dynamic/data/model/PositionVO;", "", "", "title", "", "value", "<init>", "(Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "()D", "copy", "(Ljava/lang/String;D)Lbr/com/xp/dynamic/data/model/PositionVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "D", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PositionVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String title;
    private final double value;

    @JsonCreator
    public PositionVO(@JsonProperty("title") String str, @JsonProperty("value") double d) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.value = d;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        double d = this.value;
        StringBuilder sb = new StringBuilder("PositionVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 105;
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
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.value);
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        int i3 = 84 / 0;
        return this.value;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 15;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof PositionVO)) {
            return false;
        }
        PositionVO positionVO = (PositionVO) other;
        if (!Intrinsics.areEqual(this.title, positionVO.title)) {
            int i3 = IsEnabledMessageCompanion + 19;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Double.compare(this.value, positionVO.value) == 0) {
            return true;
        }
        int i5 = ColorUtils + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final PositionVO copy(@JsonProperty("title") String title, @JsonProperty("value") double value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        PositionVO positionVO = new PositionVO(title, value);
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return positionVO;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.value;
        int i5 = i3 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PositionVO copy$default(PositionVO positionVO, String str, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = positionVO.title;
        }
        if ((i & 2) != 0) {
            d = positionVO.value;
            int i6 = i3 + 39;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 5 % 4;
            }
        }
        return positionVO.copy(str, d);
    }
}
