package br.com.xpinc.commons.xpuzzle.components.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/VerticalSpacingVO;", "", "", "spacing", "", "customSpacing", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Float;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/VerticalSpacingVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getSpacing", "Ljava/lang/Float;", "getCustomSpacing", "getBackgroundColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VerticalSpacingVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String backgroundColor;

    @SerializedName("customSpacing")
    private final Float customSpacing;

    @SerializedName("somaSpacingStack")
    private final String spacing;

    public VerticalSpacingVO(@JsonProperty("somaSpacingStack") String str, @JsonProperty("customSpacing") Float f, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String str2) {
        this.spacing = str;
        this.customSpacing = f;
        this.backgroundColor = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VerticalSpacingVO(String str, Float f, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            f = null;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 30 / 0;
            }
            int i8 = 2 % 2;
            str2 = null;
        }
        this(str, f, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.spacing;
        Float f = this.customSpacing;
        String str2 = this.backgroundColor;
        StringBuilder sb = new StringBuilder("VerticalSpacingVO(spacing=");
        sb.append(str);
        sb.append(", customSpacing=");
        sb.append(f);
        sb.append(", backgroundColor=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.spacing;
        int iHashCode3 = 0;
        if (str == null) {
            int i5 = i3 + 47;
            IsEnabledMessageCompanion = i5 % 128;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
            int i6 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        Float f = this.customSpacing;
        if (f == null) {
            int i8 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = f.hashCode();
        }
        String str2 = this.backgroundColor;
        if (str2 != null) {
            int i10 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                str2.hashCode();
                throw null;
            }
            iHashCode3 = str2.hashCode();
        }
        int i11 = (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
        int i12 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i12 % 128;
        if (i12 % 2 != 0) {
            return i11;
        }
        throw null;
    }

    public final String getSpacing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.spacing;
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Float getCustomSpacing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.customSpacing;
        }
        throw null;
    }

    public final String getBackgroundColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.backgroundColor;
        int i4 = i2 + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalSpacingVO)) {
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        VerticalSpacingVO verticalSpacingVO = (VerticalSpacingVO) other;
        if (!Intrinsics.areEqual(this.spacing, verticalSpacingVO.spacing)) {
            int i4 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual((Object) this.customSpacing, (Object) verticalSpacingVO.customSpacing)) {
            if (Intrinsics.areEqual(this.backgroundColor, verticalSpacingVO.backgroundColor)) {
                return true;
            }
            int i5 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final VerticalSpacingVO copy(@JsonProperty("somaSpacingStack") String spacing, @JsonProperty("customSpacing") Float customSpacing, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String backgroundColor) {
        int i = 2 % 2;
        VerticalSpacingVO verticalSpacingVO = new VerticalSpacingVO(spacing, customSpacing, backgroundColor);
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return verticalSpacingVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.backgroundColor;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Float component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Float f = this.customSpacing;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.spacing;
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ VerticalSpacingVO copy$default(VerticalSpacingVO verticalSpacingVO, String str, Float f, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = verticalSpacingVO.spacing;
        }
        if ((i & 2) != 0) {
            f = verticalSpacingVO.customSpacing;
            int i5 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            str2 = verticalSpacingVO.backgroundColor;
        }
        return verticalSpacingVO.copy(str, f, str2);
    }

    public VerticalSpacingVO() {
        this(null, null, null, 7, null);
    }
}
