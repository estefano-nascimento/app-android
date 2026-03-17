package br.com.xpinc.soma.assetcard.components.vo;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018Jb\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u0011R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0018R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b,\u0010\u0018"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "", "", "label", "", "labelTextColor", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "title", "actionIcon", "", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardHeaderActionIconVO;", "headerActions", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardHeaderInfoIconVO;", "infoIcons", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "component4", "component5", "()Ljava/util/List;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Ljava/lang/Integer;", "getLabelTextColor", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "getTitle", "getActionIcon", "Ljava/util/List;", "getHeaderActions", "getInfoIcons"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssetCardActionHeaderVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String actionIcon;
    private final List<SomaAssetCardHeaderActionIconVO> headerActions;
    private final List<SomaAssetCardHeaderInfoIconVO> infoIcons;
    private final String label;
    private final Integer labelTextColor;
    private final SomaAssetCardTitleVO title;

    public SomaAssetCardActionHeaderVO(String str, Integer num, SomaAssetCardTitleVO somaAssetCardTitleVO, String str2, List<SomaAssetCardHeaderActionIconVO> list, List<SomaAssetCardHeaderInfoIconVO> list2) {
        Intrinsics.checkNotNullParameter(somaAssetCardTitleVO, "");
        this.label = str;
        this.labelTextColor = num;
        this.title = somaAssetCardTitleVO;
        this.actionIcon = str2;
        this.headerActions = list;
        this.infoIcons = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardActionHeaderVO(String str, Integer num, SomaAssetCardTitleVO somaAssetCardTitleVO, String str2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        String str3;
        List list3;
        List list4;
        Object obj = null;
        String str4 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 55;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 67;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i & 16) != 0) {
            int i11 = FlutterError + 57;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i12 = 2 % 2;
            list3 = null;
        } else {
            list3 = list;
        }
        if ((i & 32) != 0) {
            int i13 = IsEnabledMessageCompanion + 111;
            FlutterError = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            list4 = null;
        } else {
            list4 = list2;
        }
        this(str4, num2, somaAssetCardTitleVO, str3, list3, list4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        Integer num = this.labelTextColor;
        SomaAssetCardTitleVO somaAssetCardTitleVO = this.title;
        String str2 = this.actionIcon;
        List<SomaAssetCardHeaderActionIconVO> list = this.headerActions;
        List<SomaAssetCardHeaderInfoIconVO> list2 = this.infoIcons;
        StringBuilder sb = new StringBuilder("SomaAssetCardActionHeaderVO(label=");
        sb.append(str);
        sb.append(", labelTextColor=");
        sb.append(num);
        sb.append(", title=");
        sb.append(somaAssetCardTitleVO);
        sb.append(", actionIcon=");
        sb.append(str2);
        sb.append(", headerActions=");
        sb.append(list);
        sb.append(", infoIcons=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.label;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 107;
            FlutterError = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        Integer num = this.labelTextColor;
        int iHashCode5 = num == null ? 0 : num.hashCode();
        int iHashCode6 = this.title.hashCode();
        String str2 = this.actionIcon;
        if (str2 == null) {
            int i3 = FlutterError + 91;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        List<SomaAssetCardHeaderActionIconVO> list = this.headerActions;
        if (list == null) {
            int i5 = IsEnabledMessageCompanion + 1;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = list.hashCode();
        }
        List<SomaAssetCardHeaderInfoIconVO> list2 = this.infoIcons;
        if (list2 != null) {
            int i7 = FlutterError + 17;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                list2.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode4 = list2.hashCode();
        }
        return (((((((((iHashCode * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4;
    }

    public final SomaAssetCardTitleVO getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        SomaAssetCardTitleVO somaAssetCardTitleVO = this.title;
        int i4 = i3 + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardTitleVO;
    }

    public final Integer getLabelTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.labelTextColor;
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return num;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<SomaAssetCardHeaderInfoIconVO> getInfoIcons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.infoIcons;
        }
        throw null;
    }

    public final List<SomaAssetCardHeaderActionIconVO> getHeaderActions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<SomaAssetCardHeaderActionIconVO> list = this.headerActions;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getActionIcon() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.actionIcon;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 13;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaAssetCardActionHeaderVO)) {
            int i4 = FlutterError + 105;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO = (SomaAssetCardActionHeaderVO) other;
        if (!Intrinsics.areEqual(this.label, somaAssetCardActionHeaderVO.label) || !Intrinsics.areEqual(this.labelTextColor, somaAssetCardActionHeaderVO.labelTextColor) || !Intrinsics.areEqual(this.title, somaAssetCardActionHeaderVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.actionIcon, somaAssetCardActionHeaderVO.actionIcon)) {
            int i6 = FlutterError + 37;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.headerActions, somaAssetCardActionHeaderVO.headerActions)) {
            return false;
        }
        if (Intrinsics.areEqual(this.infoIcons, somaAssetCardActionHeaderVO.infoIcons)) {
            return true;
        }
        int i8 = IsEnabledMessageCompanion + 59;
        FlutterError = i8 % 128;
        return i8 % 2 == 0;
    }

    public final SomaAssetCardActionHeaderVO copy(String label, Integer labelTextColor, SomaAssetCardTitleVO title, String actionIcon, List<SomaAssetCardHeaderActionIconVO> headerActions, List<SomaAssetCardHeaderInfoIconVO> infoIcons) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO = new SomaAssetCardActionHeaderVO(label, labelTextColor, title, actionIcon, headerActions, infoIcons);
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 96 / 0;
        }
        return somaAssetCardActionHeaderVO;
    }

    public final List<SomaAssetCardHeaderInfoIconVO> component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<SomaAssetCardHeaderInfoIconVO> list = this.infoIcons;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return list;
    }

    public final List<SomaAssetCardHeaderActionIconVO> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<SomaAssetCardHeaderActionIconVO> list = this.headerActions;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.actionIcon;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaAssetCardTitleVO component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SomaAssetCardTitleVO somaAssetCardTitleVO = this.title;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return somaAssetCardTitleVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.labelTextColor;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 33 / 0;
        }
        return num;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaAssetCardActionHeaderVO copy$default(SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO, String str, Integer num, SomaAssetCardTitleVO somaAssetCardTitleVO, String str2, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = somaAssetCardActionHeaderVO.label;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            num = somaAssetCardActionHeaderVO.labelTextColor;
            int i5 = FlutterError + 85;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            somaAssetCardTitleVO = somaAssetCardActionHeaderVO.title;
        }
        SomaAssetCardTitleVO somaAssetCardTitleVO2 = somaAssetCardTitleVO;
        if ((i & 8) != 0) {
            str2 = somaAssetCardActionHeaderVO.actionIcon;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            list = somaAssetCardActionHeaderVO.headerActions;
            int i7 = FlutterError + 93;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        List list3 = list;
        if ((i & 32) != 0) {
            int i9 = IsEnabledMessageCompanion + 83;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                List<SomaAssetCardHeaderInfoIconVO> list4 = somaAssetCardActionHeaderVO.infoIcons;
                throw null;
            }
            list2 = somaAssetCardActionHeaderVO.infoIcons;
        }
        return somaAssetCardActionHeaderVO.copy(str3, num2, somaAssetCardTitleVO2, str4, list3, list2);
    }
}
