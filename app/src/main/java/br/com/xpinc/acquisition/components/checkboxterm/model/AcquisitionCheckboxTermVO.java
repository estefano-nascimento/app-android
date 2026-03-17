package br.com.xpinc.acquisition.components.checkboxterm.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Ba\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b#\u0010\u001dJz\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b0\u0010\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0019R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u001bR\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001dR\u001a\u0010\r\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b\r\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00107\u001a\u0004\b8\u0010 R\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b9\u0010\u0016R\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b:\u0010\u0016R\u001a\u0010\u0012\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\b;\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;", "", "uniqueId", "sendableData", "", "notifyIds", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "", "blockScreen", "isChecked", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "label", "labelLinkText", "replaceMaximumValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;ZZLbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component5", "()Z", "component6", "component7", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;ZZLbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "getSendableData", "Ljava/util/List;", "getNotifyIds", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Z", "getBlockScreen", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction", "getLabel", "getLabelLinkText", "getReplaceMaximumValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionCheckboxTermVO implements AcquisitionComponentVO, AcquisitionDependencyVO, AcquisitionSendableDataVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionActionVO action;
    private final boolean blockScreen;
    private final boolean isChecked;
    private final String label;
    private final String labelLinkText;
    private final List<String> notifyIds;
    private final boolean replaceMaximumValue;
    private final String sendableData;
    private final AcquisitionComponentStylesVO styles;
    private final String uniqueId;

    public AcquisitionCheckboxTermVO(String str, String str2, List<String> list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, boolean z, boolean z2, AcquisitionActionVO acquisitionActionVO, String str3, String str4, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.uniqueId = str;
        this.sendableData = str2;
        this.notifyIds = list;
        this.styles = acquisitionComponentStylesVO;
        this.blockScreen = z;
        this.isChecked = z2;
        this.action = acquisitionActionVO;
        this.label = str3;
        this.labelLinkText = str4;
        this.replaceMaximumValue = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionCheckboxTermVO(String str, String str2, List list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, boolean z, boolean z2, AcquisitionActionVO acquisitionActionVO, String str3, String str4, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        boolean z5;
        if ((i & 16) != 0) {
            int i2 = 2 % 2;
            z4 = false;
        } else {
            z4 = z;
        }
        if ((i & 32) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 31;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 19;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            z5 = false;
        } else {
            z5 = z2;
        }
        this(str, str2, list, acquisitionComponentStylesVO, z4, z5, acquisitionActionVO, str3, str4, z3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        String str2 = this.sendableData;
        List<String> list = this.notifyIds;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        boolean z = this.blockScreen;
        boolean z2 = this.isChecked;
        AcquisitionActionVO acquisitionActionVO = this.action;
        String str3 = this.label;
        String str4 = this.labelLinkText;
        boolean z3 = this.replaceMaximumValue;
        StringBuilder sb = new StringBuilder("AcquisitionCheckboxTermVO(uniqueId=");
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
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(", label=");
        sb.append(str3);
        sb.append(", labelLinkText=");
        sb.append(str4);
        sb.append(", replaceMaximumValue=");
        sb.append(z3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isChecked() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            z = this.isChecked;
            int i4 = 53 / 0;
        } else {
            z = this.isChecked;
        }
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((this.uniqueId.hashCode() * 31) + this.sendableData.hashCode()) * 31) + this.notifyIds.hashCode()) * 31) + this.styles.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.blockScreen)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isChecked)) * 31) + this.action.hashCode()) * 31) + this.label.hashCode()) * 31) + this.labelLinkText.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.replaceMaximumValue);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        return str;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionComponentStylesVO;
        }
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO
    public final String getSendableData() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.sendableData;
            int i4 = 66 / 0;
        } else {
            str = this.sendableData;
        }
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    public final boolean getReplaceMaximumValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.replaceMaximumValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        List<String> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            list = this.notifyIds;
            int i4 = 10 / 0;
        } else {
            list = this.notifyIds;
        }
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabelLinkText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.labelLinkText;
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getBlockScreen() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.blockScreen;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionCheckboxTermVO)) {
            int i4 = ColorUtils + 59;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 121;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                return false;
            }
            throw null;
        }
        AcquisitionCheckboxTermVO acquisitionCheckboxTermVO = (AcquisitionCheckboxTermVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionCheckboxTermVO.uniqueId) || !Intrinsics.areEqual(this.sendableData, acquisitionCheckboxTermVO.sendableData)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.notifyIds, acquisitionCheckboxTermVO.notifyIds)) {
            int i8 = IsEnabledMessageCompanion;
            int i9 = i8 + 109;
            ColorUtils = i9 % 128;
            boolean z = i9 % 2 != 0;
            int i10 = i8 + 53;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return z;
        }
        if ((!Intrinsics.areEqual(this.styles, acquisitionCheckboxTermVO.styles)) || this.blockScreen != acquisitionCheckboxTermVO.blockScreen || this.isChecked != acquisitionCheckboxTermVO.isChecked || !Intrinsics.areEqual(this.action, acquisitionCheckboxTermVO.action)) {
            return false;
        }
        if (Intrinsics.areEqual(this.label, acquisitionCheckboxTermVO.label)) {
            return Intrinsics.areEqual(this.labelLinkText, acquisitionCheckboxTermVO.labelLinkText) && this.replaceMaximumValue == acquisitionCheckboxTermVO.replaceMaximumValue;
        }
        int i12 = ColorUtils + 23;
        IsEnabledMessageCompanion = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final AcquisitionCheckboxTermVO copy(String uniqueId, String sendableData, List<String> notifyIds, AcquisitionComponentStylesVO styles, boolean blockScreen, boolean isChecked, AcquisitionActionVO action, String label, String labelLinkText, boolean replaceMaximumValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(sendableData, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(labelLinkText, "");
        AcquisitionCheckboxTermVO acquisitionCheckboxTermVO = new AcquisitionCheckboxTermVO(uniqueId, sendableData, notifyIds, styles, blockScreen, isChecked, action, label, labelLinkText, replaceMaximumValue);
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionCheckboxTermVO;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.labelLinkText;
        int i4 = i3 + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionActionVO component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionActionVO;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isChecked;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.blockScreen;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AcquisitionComponentStylesVO component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<String> list = this.notifyIds;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.sendableData;
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        return str;
    }

    public final boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.replaceMaximumValue;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionCheckboxTermVO copy$default(AcquisitionCheckboxTermVO acquisitionCheckboxTermVO, String str, String str2, List list, AcquisitionComponentStylesVO acquisitionComponentStylesVO, boolean z, boolean z2, AcquisitionActionVO acquisitionActionVO, String str3, String str4, boolean z3, int i, Object obj) {
        List list2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2;
        AcquisitionActionVO acquisitionActionVO2;
        boolean z4;
        int i2 = 2 % 2;
        String str5 = (i & 1) != 0 ? acquisitionCheckboxTermVO.uniqueId : str;
        String str6 = (i & 2) != 0 ? acquisitionCheckboxTermVO.sendableData : str2;
        if ((i & 4) != 0) {
            int i3 = ColorUtils + 75;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                List<String> list3 = acquisitionCheckboxTermVO.notifyIds;
                throw null;
            }
            list2 = acquisitionCheckboxTermVO.notifyIds;
        } else {
            list2 = list;
        }
        if ((i & 8) != 0) {
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                acquisitionComponentStylesVO2 = acquisitionCheckboxTermVO.styles;
                int i5 = 81 / 0;
            } else {
                acquisitionComponentStylesVO2 = acquisitionCheckboxTermVO.styles;
            }
        } else {
            acquisitionComponentStylesVO2 = acquisitionComponentStylesVO;
        }
        boolean z5 = (i & 16) != 0 ? acquisitionCheckboxTermVO.blockScreen : z;
        boolean z6 = (i & 32) != 0 ? acquisitionCheckboxTermVO.isChecked : z2;
        if ((i & 64) != 0) {
            int i6 = ColorUtils + 55;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            acquisitionActionVO2 = acquisitionCheckboxTermVO.action;
        } else {
            acquisitionActionVO2 = acquisitionActionVO;
        }
        String str7 = (i & 128) != 0 ? acquisitionCheckboxTermVO.label : str3;
        String str8 = (i & 256) != 0 ? acquisitionCheckboxTermVO.labelLinkText : str4;
        if ((i & 512) != 0) {
            int i8 = IsEnabledMessageCompanion + 93;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            z4 = acquisitionCheckboxTermVO.replaceMaximumValue;
        } else {
            z4 = z3;
        }
        return acquisitionCheckboxTermVO.copy(str5, str6, list2, acquisitionComponentStylesVO2, z5, z6, acquisitionActionVO2, str7, str8, z4);
    }
}
