package br.com.xpinc.soma.assetcard.components.vo;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u008a\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b/\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b0\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b\u000b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b2\u0010\u0018R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b4\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b5\u0010\u001c"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "", "", "title", "subtitle", "value", "", "titleTextColor", "subtitleTextColor", "valueTextColor", "", "isSubtitleSingleLine", "titleMinLine", "", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleStampIconVO;", "stamps", "showFullStamps", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "component9", "()Ljava/util/List;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "getValue", "Ljava/lang/Integer;", "getTitleTextColor", "getSubtitleTextColor", "getValueTextColor", "Ljava/lang/Boolean;", "getTitleMinLine", "Ljava/util/List;", "getStamps", "getShowFullStamps"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssetCardTitleVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Boolean isSubtitleSingleLine;
    private final Boolean showFullStamps;
    private final List<SomaAssetCardTitleStampIconVO> stamps;
    private final String subtitle;
    private final Integer subtitleTextColor;
    private final String title;
    private final Integer titleMinLine;
    private final Integer titleTextColor;
    private final String value;
    private final Integer valueTextColor;

    public SomaAssetCardTitleVO(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Boolean bool, Integer num4, List<SomaAssetCardTitleStampIconVO> list, Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.subtitle = str2;
        this.value = str3;
        this.titleTextColor = num;
        this.subtitleTextColor = num2;
        this.valueTextColor = num3;
        this.isSubtitleSingleLine = bool;
        this.titleMinLine = num4;
        this.stamps = list;
        this.showFullStamps = bool2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardTitleVO(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Boolean bool, Integer num4, List list, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        Integer num5;
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            str4 = null;
        } else {
            str4 = str3;
        }
        Integer num6 = (i & 8) != 0 ? null : num;
        Integer num7 = (i & 16) != 0 ? null : num2;
        Integer num8 = (i & 32) != 0 ? null : num3;
        Boolean bool3 = (i & 64) != 0 ? null : bool;
        if ((i & 128) != 0) {
            int i4 = ColorUtilsCompanion + 25;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 71;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 2;
            }
            num5 = null;
        } else {
            num5 = num4;
        }
        this(str, str2, str4, num6, num7, num8, bool3, num5, (i & 256) != 0 ? null : list, (i & 512) != 0 ? null : bool2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.value;
        Integer num = this.titleTextColor;
        Integer num2 = this.subtitleTextColor;
        Integer num3 = this.valueTextColor;
        Boolean bool = this.isSubtitleSingleLine;
        Integer num4 = this.titleMinLine;
        List<SomaAssetCardTitleStampIconVO> list = this.stamps;
        Boolean bool2 = this.showFullStamps;
        StringBuilder sb = new StringBuilder("SomaAssetCardTitleVO(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", titleTextColor=");
        sb.append(num);
        sb.append(", subtitleTextColor=");
        sb.append(num2);
        sb.append(", valueTextColor=");
        sb.append(num3);
        sb.append(", isSubtitleSingleLine=");
        sb.append(bool);
        sb.append(", titleMinLine=");
        sb.append(num4);
        sb.append(", stamps=");
        sb.append(list);
        sb.append(", showFullStamps=");
        sb.append(bool2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isSubtitleSingleLine() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isSubtitleSingleLine;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.subtitle.hashCode();
        String str = this.value;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        Integer num = this.titleTextColor;
        int iHashCode6 = num == null ? 0 : num.hashCode();
        Integer num2 = this.subtitleTextColor;
        if (num2 == null) {
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = num2.hashCode();
        }
        Integer num3 = this.valueTextColor;
        int iHashCode7 = num3 == null ? 0 : num3.hashCode();
        Boolean bool = this.isSubtitleSingleLine;
        int iHashCode8 = bool == null ? 0 : bool.hashCode();
        Integer num4 = this.titleMinLine;
        int iHashCode9 = num4 == null ? 0 : num4.hashCode();
        List<SomaAssetCardTitleStampIconVO> list = this.stamps;
        if (list == null) {
            int i3 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = list.hashCode();
        }
        Boolean bool2 = this.showFullStamps;
        return (((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode2) * 31) + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Integer getValueTextColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.valueTextColor;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 13 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer getTitleTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.titleTextColor;
        int i4 = i3 + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Integer getTitleMinLine() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.titleMinLine;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getSubtitleTextColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.subtitleTextColor;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SomaAssetCardTitleStampIconVO> getStamps() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<SomaAssetCardTitleStampIconVO> list = this.stamps;
        int i4 = i2 + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final Boolean getShowFullStamps() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            bool = this.showFullStamps;
            int i4 = 69 / 0;
        } else {
            bool = this.showFullStamps;
        }
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 39;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 121;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof SomaAssetCardTitleVO)) {
            return false;
        }
        SomaAssetCardTitleVO somaAssetCardTitleVO = (SomaAssetCardTitleVO) other;
        if (!Intrinsics.areEqual(this.title, somaAssetCardTitleVO.title)) {
            int i6 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, somaAssetCardTitleVO.subtitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.value, somaAssetCardTitleVO.value)) {
            int i8 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.titleTextColor, somaAssetCardTitleVO.titleTextColor) || !Intrinsics.areEqual(this.subtitleTextColor, somaAssetCardTitleVO.subtitleTextColor) || !Intrinsics.areEqual(this.valueTextColor, somaAssetCardTitleVO.valueTextColor)) {
            return false;
        }
        if (Intrinsics.areEqual(this.isSubtitleSingleLine, somaAssetCardTitleVO.isSubtitleSingleLine)) {
            return !(Intrinsics.areEqual(this.titleMinLine, somaAssetCardTitleVO.titleMinLine) ^ true) && Intrinsics.areEqual(this.stamps, somaAssetCardTitleVO.stamps) && Intrinsics.areEqual(this.showFullStamps, somaAssetCardTitleVO.showFullStamps);
        }
        int i10 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final SomaAssetCardTitleVO copy(String title, String subtitle, String value, Integer titleTextColor, Integer subtitleTextColor, Integer valueTextColor, Boolean isSubtitleSingleLine, Integer titleMinLine, List<SomaAssetCardTitleStampIconVO> stamps, Boolean showFullStamps) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        SomaAssetCardTitleVO somaAssetCardTitleVO = new SomaAssetCardTitleVO(title, subtitle, value, titleTextColor, subtitleTextColor, valueTextColor, isSubtitleSingleLine, titleMinLine, stamps, showFullStamps);
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
        return somaAssetCardTitleVO;
    }

    public final List<SomaAssetCardTitleStampIconVO> component9() {
        List<SomaAssetCardTitleStampIconVO> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            list = this.stamps;
            int i4 = 0 / 0;
        } else {
            list = this.stamps;
        }
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final Integer component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.titleMinLine;
        int i4 = i2 + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isSubtitleSingleLine;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return bool;
    }

    public final Integer component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.valueTextColor;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.subtitleTextColor;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.titleTextColor;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.subtitle;
        int i4 = i3 + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Boolean component10() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            bool = this.showFullStamps;
            int i4 = 90 / 0;
        } else {
            bool = this.showFullStamps;
        }
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaAssetCardTitleVO copy$default(SomaAssetCardTitleVO somaAssetCardTitleVO, String str, String str2, String str3, Integer num, Integer num2, Integer num3, Boolean bool, Integer num4, List list, Boolean bool2, int i, Object obj) {
        String str4;
        Integer num5;
        Integer num6;
        Boolean bool3;
        Boolean bool4;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 19;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str5 = somaAssetCardTitleVO.title;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str4 = somaAssetCardTitleVO.title;
        } else {
            str4 = str;
        }
        String str6 = (i & 2) != 0 ? somaAssetCardTitleVO.subtitle : str2;
        String str7 = (i & 4) != 0 ? somaAssetCardTitleVO.value : str3;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            num5 = somaAssetCardTitleVO.titleTextColor;
        } else {
            num5 = num;
        }
        if ((i & 16) != 0) {
            int i9 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            num6 = somaAssetCardTitleVO.subtitleTextColor;
        } else {
            num6 = num2;
        }
        Integer num7 = (i & 32) != 0 ? somaAssetCardTitleVO.valueTextColor : num3;
        if ((i & 64) != 0) {
            bool3 = somaAssetCardTitleVO.isSubtitleSingleLine;
            int i11 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
        } else {
            bool3 = bool;
        }
        Integer num8 = (i & 128) != 0 ? somaAssetCardTitleVO.titleMinLine : num4;
        List list2 = (i & 256) != 0 ? somaAssetCardTitleVO.stamps : list;
        if ((i & 512) != 0) {
            int i13 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            bool4 = somaAssetCardTitleVO.showFullStamps;
        } else {
            bool4 = bool2;
        }
        SomaAssetCardTitleVO somaAssetCardTitleVOCopy = somaAssetCardTitleVO.copy(str4, str6, str7, num5, num6, num7, bool3, num8, list2, bool4);
        int i15 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i15 % 128;
        int i16 = i15 % 2;
        return somaAssetCardTitleVOCopy;
    }
}
