package br.com.xpinc.acquisition.components.checkbox.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BQ\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJf\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b*\u0010\u0013R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u0018R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001aR\u001a\u0010\r\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b\r\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b1\u0010\u0013R\u001a\u0010\u000f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b2\u0010\u001a"}, d2 = {"Lbr/com/xpinc/acquisition/components/checkbox/model/AcquisitionCheckboxVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;", "", "uniqueId", "sendableData", "", "notifyIds", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "", "blockScreen", "isChecked", "label", "replaceMaximumValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;ZZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component5", "()Z", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;ZZLjava/lang/String;Z)Lbr/com/xpinc/acquisition/components/checkbox/model/AcquisitionCheckboxVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "getSendableData", "Ljava/util/List;", "getNotifyIds", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Z", "getBlockScreen", "getLabel", "getReplaceMaximumValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionCheckboxVO implements AcquisitionComponentVO, AcquisitionDependencyVO, AcquisitionSendableDataVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final boolean blockScreen;
    private final boolean isChecked;
    private final String label;
    private final List<String> notifyIds;
    private final boolean replaceMaximumValue;
    private final String sendableData;
    private final AcquisitionComponentStylesVO styles;
    private final String uniqueId;

    public AcquisitionCheckboxVO(String str, String str2, List<String> list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, boolean z, boolean z2, String str3, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.uniqueId = str;
        this.sendableData = str2;
        this.notifyIds = list;
        this.styles = acquisitionComponentStylesVO;
        this.blockScreen = z;
        this.isChecked = z2;
        this.label = str3;
        this.replaceMaximumValue = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionCheckboxVO(String str, String str2, List list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, boolean z, boolean z2, String str3, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        boolean z5;
        if ((i & 16) != 0) {
            int i2 = ColorUtils + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            z4 = false;
        } else {
            z4 = z;
        }
        if ((i & 32) != 0) {
            int i4 = ColorUtils + 111;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 3;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            z5 = false;
        } else {
            z5 = z2;
        }
        this(str, str2, list, acquisitionComponentStylesVO, z4, z5, str3, z3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        String str2 = this.sendableData;
        List<String> list = this.notifyIds;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        boolean z = this.blockScreen;
        boolean z2 = this.isChecked;
        String str3 = this.label;
        boolean z3 = this.replaceMaximumValue;
        StringBuilder sb = new StringBuilder("AcquisitionCheckboxVO(uniqueId=");
        sb.append(str);
        sb.append(", sendableData=");
        sb.append(str2);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", blockScreen=");
        sb.append(z);
        sb.append(", isChecked=");
        sb.append(z2);
        sb.append(", label=");
        sb.append(str3);
        sb.append(", replaceMaximumValue=");
        sb.append(z3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final boolean isChecked() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isChecked;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.uniqueId.hashCode() * 31) + this.sendableData.hashCode()) * 31) + this.notifyIds.hashCode()) * 31) + this.styles.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.blockScreen)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isChecked)) * 31) + this.label.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.replaceMaximumValue);
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        AcquisitionComponentStylesVO acquisitionComponentStylesVO;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            acquisitionComponentStylesVO = this.styles;
            int i4 = 96 / 0;
        } else {
            acquisitionComponentStylesVO = this.styles;
        }
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO
    public final String getSendableData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sendableData;
        }
        throw null;
    }

    public final boolean getReplaceMaximumValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.replaceMaximumValue;
        int i4 = i2 + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.notifyIds;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getBlockScreen() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.blockScreen;
        int i4 = i2 + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionCheckboxVO)) {
            int i2 = ColorUtils + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            throw null;
        }
        AcquisitionCheckboxVO acquisitionCheckboxVO = (AcquisitionCheckboxVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionCheckboxVO.uniqueId) || !Intrinsics.areEqual(this.sendableData, acquisitionCheckboxVO.sendableData)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.notifyIds, acquisitionCheckboxVO.notifyIds)) {
            int i3 = ColorUtils + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.styles, acquisitionCheckboxVO.styles) || this.blockScreen != acquisitionCheckboxVO.blockScreen) {
            return false;
        }
        if (this.isChecked != acquisitionCheckboxVO.isChecked) {
            int i5 = ColorUtils + 47;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.label, acquisitionCheckboxVO.label)) {
            int i6 = ColorUtilsCompanion + 77;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.replaceMaximumValue != acquisitionCheckboxVO.replaceMaximumValue) {
            return false;
        }
        int i8 = ColorUtils + 21;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return true;
    }

    public final AcquisitionCheckboxVO copy(String uniqueId, String sendableData, List<String> notifyIds, AcquisitionComponentStylesVO styles, boolean blockScreen, boolean isChecked, String label, boolean replaceMaximumValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(sendableData, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(label, "");
        AcquisitionCheckboxVO acquisitionCheckboxVO = new AcquisitionCheckboxVO(uniqueId, sendableData, notifyIds, styles, blockScreen, isChecked, label, replaceMaximumValue);
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionCheckboxVO;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.replaceMaximumValue;
        int i4 = i3 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isChecked;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.blockScreen;
        }
        throw null;
    }

    public final AcquisitionComponentStylesVO component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionComponentStylesVO;
        }
        throw null;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.notifyIds;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sendableData;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.uniqueId;
            int i4 = 17 / 0;
        } else {
            str = this.uniqueId;
        }
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionCheckboxVO copy$default(AcquisitionCheckboxVO acquisitionCheckboxVO, String str, String str2, List list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, boolean z, boolean z2, String str3, boolean z3, int i, Object obj) {
        String str4;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2;
        boolean z4;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 51;
        ColorUtils = i4 % 128;
        String str5 = (i4 % 2 == 0 || (i & 1) == 0) ? str : acquisitionCheckboxVO.uniqueId;
        if ((i & 2) != 0) {
            int i5 = i3 + 63;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                String str6 = acquisitionCheckboxVO.sendableData;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str4 = acquisitionCheckboxVO.sendableData;
        } else {
            str4 = str2;
        }
        List list2 = (i & 4) != 0 ? acquisitionCheckboxVO.notifyIds : list;
        if ((i & 8) != 0) {
            acquisitionComponentStylesVO2 = acquisitionCheckboxVO.styles;
            int i6 = i3 + 53;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            acquisitionComponentStylesVO2 = acquisitionComponentStylesVO;
        }
        if ((i & 16) != 0) {
            int i8 = i3 + 111;
            int i9 = i8 % 128;
            ColorUtils = i9;
            int i10 = i8 % 2;
            z4 = acquisitionCheckboxVO.blockScreen;
            int i11 = i9 + 13;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 5 / 4;
            }
        } else {
            z4 = z;
        }
        return acquisitionCheckboxVO.copy(str5, str4, list2, acquisitionComponentStylesVO2, z4, (i & 32) != 0 ? acquisitionCheckboxVO.isChecked : z2, (i & 64) != 0 ? acquisitionCheckboxVO.label : str3, (i & 128) != 0 ? acquisitionCheckboxVO.replaceMaximumValue : z3);
    }
}
