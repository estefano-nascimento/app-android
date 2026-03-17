package br.com.xpinc.acquisition.components.simpletitle.model;

import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JL\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0017"}, d2 = {"Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;", "styles", "title", "rightIcon", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "bottomSheet", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;", "component3", "component4", "component5", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "component6", "()Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;)Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;", "getStyles", "getTitle", "getRightIcon", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "getBottomSheet"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionSimpleTitleVO implements AcquisitionComponentVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final AcquisitionActionVO action;
    private final AcquisitionBottomSheetVO bottomSheet;
    private final String rightIcon;
    private final AcquisitionSimpleTitleStyleVO styles;
    private final String title;
    private final String uniqueId;

    public AcquisitionSimpleTitleVO(String str, AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO, String str2, String str3, AcquisitionActionVO acquisitionActionVO, AcquisitionBottomSheetVO acquisitionBottomSheetVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionSimpleTitleStyleVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        Intrinsics.checkNotNullParameter(acquisitionBottomSheetVO, "");
        this.uniqueId = str;
        this.styles = acquisitionSimpleTitleStyleVO;
        this.title = str2;
        this.rightIcon = str3;
        this.action = acquisitionActionVO;
        this.bottomSheet = acquisitionBottomSheetVO;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO = this.styles;
        String str2 = this.title;
        String str3 = this.rightIcon;
        AcquisitionActionVO acquisitionActionVO = this.action;
        AcquisitionBottomSheetVO acquisitionBottomSheetVO = this.bottomSheet;
        StringBuilder sb = new StringBuilder("AcquisitionSimpleTitleVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionSimpleTitleStyleVO);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", rightIcon=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(", bottomSheet=");
        sb.append(acquisitionBottomSheetVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.uniqueId.hashCode() * 31) + this.styles.hashCode()) * 31) + this.title.hashCode()) * 31) + this.rightIcon.hashCode()) * 31) + this.action.hashCode()) * 31) + this.bottomSheet.hashCode();
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionSimpleTitleStyleVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO = this.styles;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionSimpleTitleStyleVO;
        }
        throw null;
    }

    public final String getRightIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.rightIcon;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionBottomSheetVO getBottomSheet() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionBottomSheetVO acquisitionBottomSheetVO = this.bottomSheet;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 30 / 0;
        }
        return acquisitionBottomSheetVO;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.action;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        return acquisitionActionVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionSimpleTitleVO)) {
            return false;
        }
        AcquisitionSimpleTitleVO acquisitionSimpleTitleVO = (AcquisitionSimpleTitleVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionSimpleTitleVO.uniqueId) || this.styles != acquisitionSimpleTitleVO.styles || !Intrinsics.areEqual(this.title, acquisitionSimpleTitleVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.rightIcon, acquisitionSimpleTitleVO.rightIcon)) {
            if (Intrinsics.areEqual(this.action, acquisitionSimpleTitleVO.action)) {
                return Intrinsics.areEqual(this.bottomSheet, acquisitionSimpleTitleVO.bottomSheet);
            }
            int i2 = ColorUtils + 7;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            throw null;
        }
        int i3 = ColorUtils + 91;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 13;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionSimpleTitleVO copy(String uniqueId, AcquisitionSimpleTitleStyleVO styles, String title, String rightIcon, AcquisitionActionVO action, AcquisitionBottomSheetVO bottomSheet) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(rightIcon, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(bottomSheet, "");
        AcquisitionSimpleTitleVO acquisitionSimpleTitleVO = new AcquisitionSimpleTitleVO(uniqueId, styles, title, rightIcon, action, bottomSheet);
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionSimpleTitleVO;
        }
        throw null;
    }

    public final AcquisitionBottomSheetVO component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bottomSheet;
        }
        throw null;
    }

    public final AcquisitionActionVO component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.rightIcon;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionSimpleTitleStyleVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO = this.styles;
        int i4 = i3 + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionSimpleTitleStyleVO;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionSimpleTitleVO copy$default(AcquisitionSimpleTitleVO acquisitionSimpleTitleVO, String str, AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO, String str2, String str3, AcquisitionActionVO acquisitionActionVO, AcquisitionBottomSheetVO acquisitionBottomSheetVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 1;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = acquisitionSimpleTitleVO.uniqueId;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            acquisitionSimpleTitleStyleVO = acquisitionSimpleTitleVO.styles;
        }
        AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO2 = acquisitionSimpleTitleStyleVO;
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 51;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = acquisitionSimpleTitleVO.title;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = acquisitionSimpleTitleVO.rightIcon;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            acquisitionActionVO = acquisitionSimpleTitleVO.action;
        }
        AcquisitionActionVO acquisitionActionVO2 = acquisitionActionVO;
        if ((i & 32) != 0) {
            acquisitionBottomSheetVO = acquisitionSimpleTitleVO.bottomSheet;
            int i7 = ColorUtils + 49;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return acquisitionSimpleTitleVO.copy(str4, acquisitionSimpleTitleStyleVO2, str5, str6, acquisitionActionVO2, acquisitionBottomSheetVO);
    }
}
