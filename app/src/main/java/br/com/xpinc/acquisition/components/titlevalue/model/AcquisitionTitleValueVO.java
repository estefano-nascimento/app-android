package br.com.xpinc.acquisition.components.titlevalue.model;

import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b!\u0010\"Jp\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b.\u0010\u0015R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b3\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b4\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b5\u0010\u0015R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b\u000f\u0010 R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00109\u001a\u0004\b:\u0010\""}, d2 = {"Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "", "uniqueId", "", "notifyIds", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;", "styles", "title", "value", "rightIcon", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "", "isHidden", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "bottomSheet", "<init>", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;ZLbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;", "component4", "component5", "component6", "component7", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "component8", "()Z", "component9", "()Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "copy", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;ZLbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;)Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Ljava/util/List;", "getNotifyIds", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;", "getStyles", "getTitle", "getValue", "getRightIcon", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction", "Z", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "getBottomSheet"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionTitleValueVO implements AcquisitionComponentVO, AcquisitionDependencyVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final AcquisitionActionVO action;
    private final AcquisitionBottomSheetVO bottomSheet;
    private final boolean isHidden;
    private final List<String> notifyIds;
    private final String rightIcon;
    private final AcquisitionTitleValueStyleVO styles;
    private final String title;
    private final String uniqueId;
    private final String value;

    public AcquisitionTitleValueVO(String str, List<String> list, AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO, String str2, String str3, String str4, AcquisitionActionVO acquisitionActionVO, boolean z, AcquisitionBottomSheetVO acquisitionBottomSheetVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionTitleValueStyleVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        Intrinsics.checkNotNullParameter(acquisitionBottomSheetVO, "");
        this.uniqueId = str;
        this.notifyIds = list;
        this.styles = acquisitionTitleValueStyleVO;
        this.title = str2;
        this.value = str3;
        this.rightIcon = str4;
        this.action = acquisitionActionVO;
        this.isHidden = z;
        this.bottomSheet = acquisitionBottomSheetVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionTitleValueVO(String str, List list, AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO, String str2, String str3, String str4, AcquisitionActionVO acquisitionActionVO, boolean z, AcquisitionBottomSheetVO acquisitionBottomSheetVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i & 128) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 83;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 27;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            z2 = false;
        } else {
            z2 = z;
        }
        this(str, list, acquisitionTitleValueStyleVO, str2, str3, str4, acquisitionActionVO, z2, acquisitionBottomSheetVO);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        List<String> list = this.notifyIds;
        AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO = this.styles;
        String str2 = this.title;
        String str3 = this.value;
        String str4 = this.rightIcon;
        AcquisitionActionVO acquisitionActionVO = this.action;
        boolean z = this.isHidden;
        AcquisitionBottomSheetVO acquisitionBottomSheetVO = this.bottomSheet;
        StringBuilder sb = new StringBuilder("AcquisitionTitleValueVO(uniqueId=");
        sb.append(str);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", styles=");
        sb.append(acquisitionTitleValueStyleVO);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", rightIcon=");
        sb.append(str4);
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(", isHidden=");
        sb.append(z);
        sb.append(", bottomSheet=");
        sb.append(acquisitionBottomSheetVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isHidden() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isHidden;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((this.uniqueId.hashCode() * 31) + this.notifyIds.hashCode()) * 31) + this.styles.hashCode()) * 31) + this.title.hashCode()) * 31) + this.value.hashCode()) * 31) + this.rightIcon.hashCode()) * 31) + this.action.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isHidden)) * 31) + this.bottomSheet.hashCode();
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.uniqueId;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionTitleValueStyleVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO = this.styles;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionTitleValueStyleVO;
        }
        throw null;
    }

    public final String getRightIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rightIcon;
        }
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.notifyIds;
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionBottomSheetVO getBottomSheet() {
        AcquisitionBottomSheetVO acquisitionBottomSheetVO;
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            acquisitionBottomSheetVO = this.bottomSheet;
            int i4 = 98 / 0;
        } else {
            acquisitionBottomSheetVO = this.bottomSheet;
        }
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionBottomSheetVO;
        }
        throw null;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i4 = i2 + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionActionVO;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionTitleValueVO)) {
            int i5 = i2 + 91;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        AcquisitionTitleValueVO acquisitionTitleValueVO = (AcquisitionTitleValueVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionTitleValueVO.uniqueId)) {
            int i6 = ColorUtilsCompanion + 55;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.notifyIds, acquisitionTitleValueVO.notifyIds)) {
            int i8 = ColorUtilsCompanion + 95;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.styles != acquisitionTitleValueVO.styles) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionTitleValueVO.title)) {
            int i10 = ColorUtils + 93;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.value, acquisitionTitleValueVO.value)) || !Intrinsics.areEqual(this.rightIcon, acquisitionTitleValueVO.rightIcon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.action, acquisitionTitleValueVO.action)) {
            int i12 = ColorUtils + 53;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (this.isHidden != acquisitionTitleValueVO.isHidden) {
            int i14 = ColorUtilsCompanion + 45;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.bottomSheet, acquisitionTitleValueVO.bottomSheet)) {
            return true;
        }
        int i16 = ColorUtils + 29;
        ColorUtilsCompanion = i16 % 128;
        int i17 = i16 % 2;
        return false;
    }

    public final AcquisitionTitleValueVO copy(String uniqueId, List<String> notifyIds, AcquisitionTitleValueStyleVO styles, String title, String value, String rightIcon, AcquisitionActionVO action, boolean isHidden, AcquisitionBottomSheetVO bottomSheet) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(rightIcon, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(bottomSheet, "");
        AcquisitionTitleValueVO acquisitionTitleValueVO = new AcquisitionTitleValueVO(uniqueId, notifyIds, styles, title, value, rightIcon, action, isHidden, bottomSheet);
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionTitleValueVO;
    }

    public final AcquisitionBottomSheetVO component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionBottomSheetVO acquisitionBottomSheetVO = this.bottomSheet;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return acquisitionBottomSheetVO;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isHidden;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AcquisitionActionVO component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i4 = i3 + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionActionVO;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rightIcon;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionTitleValueStyleVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO = this.styles;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionTitleValueStyleVO;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<String> list = this.notifyIds;
        int i4 = i3 + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionTitleValueVO copy$default(AcquisitionTitleValueVO acquisitionTitleValueVO, String str, List list, AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO, String str2, String str3, String str4, AcquisitionActionVO acquisitionActionVO, boolean z, AcquisitionBottomSheetVO acquisitionBottomSheetVO, int i, Object obj) {
        String str5;
        List list2;
        AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO2;
        boolean z2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 27;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str6 = acquisitionTitleValueVO.uniqueId;
                throw null;
            }
            str5 = acquisitionTitleValueVO.uniqueId;
        } else {
            str5 = str;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            list2 = acquisitionTitleValueVO.notifyIds;
        } else {
            list2 = list;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 51;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            acquisitionTitleValueStyleVO2 = acquisitionTitleValueVO.styles;
        } else {
            acquisitionTitleValueStyleVO2 = acquisitionTitleValueStyleVO;
        }
        String str7 = (i & 8) != 0 ? acquisitionTitleValueVO.title : str2;
        String str8 = (i & 16) != 0 ? acquisitionTitleValueVO.value : str3;
        String str9 = (i & 32) != 0 ? acquisitionTitleValueVO.rightIcon : str4;
        AcquisitionActionVO acquisitionActionVO2 = (i & 64) != 0 ? acquisitionTitleValueVO.action : acquisitionActionVO;
        if ((i & 128) != 0) {
            int i8 = ColorUtilsCompanion + 97;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            z2 = acquisitionTitleValueVO.isHidden;
        } else {
            z2 = z;
        }
        AcquisitionTitleValueVO acquisitionTitleValueVOCopy = acquisitionTitleValueVO.copy(str5, list2, acquisitionTitleValueStyleVO2, str7, str8, str9, acquisitionActionVO2, z2, (i & 256) != 0 ? acquisitionTitleValueVO.bottomSheet : acquisitionBottomSheetVO);
        int i10 = ColorUtils + 27;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return acquisitionTitleValueVOCopy;
    }
}
