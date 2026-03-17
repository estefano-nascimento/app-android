package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageBackgroundVO;", "", "", "name", "url", "backgroundRadius", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageBackgroundVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getUrl", "getBackgroundRadius"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBannerImageBackgroundVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String backgroundRadius;
    private final String name;
    private final String url;

    public SomaBannerImageBackgroundVO(@JsonProperty("name") String str, @JsonProperty("url") String str2, @JsonProperty("backgroundRadius") String str3) {
        this.name = str;
        this.url = str2;
        this.backgroundRadius = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaBannerImageBackgroundVO(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 109;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 111;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i9 = 2 % 2;
            str3 = null;
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.url;
        String str3 = this.backgroundRadius;
        StringBuilder sb = new StringBuilder("SomaBannerImageBackgroundVO(name=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", backgroundRadius=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int iHashCode2 = 0;
        if (str == null) {
            int i5 = i3 + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i7 = ColorUtilsCompanion + 73;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        String str2 = this.url;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.backgroundRadius;
        if (str3 != null) {
            iHashCode2 = str3.hashCode();
            int i9 = ColorUtilsCompanion + 43;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 5 / 2;
            }
        }
        return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.url;
        int i4 = i2 + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBackgroundRadius() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.backgroundRadius;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaBannerImageBackgroundVO)) {
            return false;
        }
        SomaBannerImageBackgroundVO somaBannerImageBackgroundVO = (SomaBannerImageBackgroundVO) other;
        if (!Intrinsics.areEqual(this.name, somaBannerImageBackgroundVO.name)) {
            int i4 = ColorUtils + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.url, somaBannerImageBackgroundVO.url)) {
            int i6 = ColorUtilsCompanion + 37;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.backgroundRadius, somaBannerImageBackgroundVO.backgroundRadius)) {
            return false;
        }
        int i7 = ColorUtilsCompanion + 109;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final SomaBannerImageBackgroundVO copy(@JsonProperty("name") String name, @JsonProperty("url") String url, @JsonProperty("backgroundRadius") String backgroundRadius) {
        int i = 2 % 2;
        SomaBannerImageBackgroundVO somaBannerImageBackgroundVO = new SomaBannerImageBackgroundVO(name, url, backgroundRadius);
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaBannerImageBackgroundVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.backgroundRadius;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaBannerImageBackgroundVO copy$default(SomaBannerImageBackgroundVO somaBannerImageBackgroundVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = somaBannerImageBackgroundVO.name;
        }
        if ((i & 2) != 0) {
            str2 = somaBannerImageBackgroundVO.url;
        }
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 101;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                str3 = somaBannerImageBackgroundVO.backgroundRadius;
                int i4 = 22 / 0;
            } else {
                str3 = somaBannerImageBackgroundVO.backgroundRadius;
            }
        }
        SomaBannerImageBackgroundVO somaBannerImageBackgroundVOCopy = somaBannerImageBackgroundVO.copy(str, str2, str3);
        int i5 = ColorUtils + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return somaBannerImageBackgroundVOCopy;
    }

    public SomaBannerImageBackgroundVO() {
        this(null, null, null, 7, null);
    }
}
