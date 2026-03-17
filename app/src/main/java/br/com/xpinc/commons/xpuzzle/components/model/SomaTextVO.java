package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextVO;", "", "", "title", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextStyle;", "style", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextStyle;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextStyle;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextStyle;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextStyle;", "getStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaTextVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final SomaTextStyle style;
    private final String title;

    public SomaTextVO(@JsonProperty("title") String str, @JsonProperty("style") SomaTextStyle somaTextStyle) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.style = somaTextStyle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaTextVO(String str, SomaTextStyle somaTextStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 119;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            somaTextStyle = null;
        }
        this(str, somaTextStyle);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        SomaTextStyle somaTextStyle = this.style;
        StringBuilder sb = new StringBuilder("SomaTextVO(title=");
        sb.append(str);
        sb.append(", style=");
        sb.append(somaTextStyle);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.title.hashCode();
            throw null;
        }
        int iHashCode = this.title.hashCode();
        SomaTextStyle somaTextStyle = this.style;
        if (somaTextStyle == null) {
            i = 0;
        } else {
            int iHashCode2 = somaTextStyle.hashCode();
            int i4 = ColorUtils + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaTextStyle getStyle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        SomaTextStyle somaTextStyle = this.style;
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return somaTextStyle;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaTextVO)) {
            return false;
        }
        SomaTextVO somaTextVO = (SomaTextVO) other;
        if (!(!Intrinsics.areEqual(this.title, somaTextVO.title))) {
            return Intrinsics.areEqual(this.style, somaTextVO.style);
        }
        int i4 = ColorUtilsCompanion + 95;
        int i5 = i4 % 128;
        ColorUtils = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 111;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final SomaTextVO copy(@JsonProperty("title") String title, @JsonProperty("style") SomaTextStyle style) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        SomaTextVO somaTextVO = new SomaTextVO(title, style);
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaTextVO;
    }

    public final SomaTextStyle component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaTextStyle somaTextStyle = this.style;
        int i4 = i2 + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return somaTextStyle;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaTextVO copy$default(SomaTextVO somaTextVO, String str, SomaTextStyle somaTextStyle, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = somaTextVO.title;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 37;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 == 0) {
                SomaTextStyle somaTextStyle2 = somaTextVO.style;
                throw null;
            }
            somaTextStyle = somaTextVO.style;
            int i5 = i4 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return somaTextVO.copy(str, somaTextStyle);
    }
}
