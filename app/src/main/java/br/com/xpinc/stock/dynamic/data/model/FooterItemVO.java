package br.com.xpinc.stock.dynamic.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/FooterItemVO;", "", "", "title", "value", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/dynamic/data/model/FooterItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "getColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FooterItemVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String color;
    private final String title;
    private final String value;

    @JsonCreator
    public FooterItemVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = str2;
        this.color = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        String str3 = this.color;
        StringBuilder sb = new StringBuilder("FooterItemVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", color=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.value.hashCode();
        String str = this.color;
        if (str == null) {
            int i4 = ColorUtilsCompanion + 35;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 31;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.color;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FooterItemVO)) {
            return false;
        }
        FooterItemVO footerItemVO = (FooterItemVO) other;
        if (!Intrinsics.areEqual(this.title, footerItemVO.title)) {
            int i4 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.value, footerItemVO.value)) {
            return Intrinsics.areEqual(this.color, footerItemVO.color);
        }
        int i6 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final FooterItemVO copy(@JsonProperty("title") String title, @JsonProperty("value") String value, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        FooterItemVO footerItemVO = new FooterItemVO(title, value, color);
        int i2 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return footerItemVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.color;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ FooterItemVO copy$default(FooterItemVO footerItemVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = footerItemVO.title;
        }
        if ((i & 2) != 0) {
            str2 = footerItemVO.value;
        }
        if ((i & 4) != 0) {
            str3 = footerItemVO.color;
        }
        FooterItemVO footerItemVOCopy = footerItemVO.copy(str, str2, str3);
        int i5 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return footerItemVOCopy;
    }
}
