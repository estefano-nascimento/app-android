package br.com.xpinc.acquisition.components.inputquantity.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ^\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b(\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0015R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b3\u0010\u0013R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u0010\u001e"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "", "notifyIds", "", "initialValue", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "rules", "label", "", "disabled", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/util/List;DLbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component3", "()Ljava/util/List;", "component4", "()D", "component5", "()Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Ljava/util/List;DLbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;Ljava/lang/String;Z)Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Ljava/util/List;", "getNotifyIds", "D", "getInitialValue", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "getRules", "getLabel", "Z", "getDisabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputQuantityVO implements AcquisitionComponentVO, AcquisitionDependencyVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean disabled;
    private final double initialValue;
    private final String label;
    private final List<String> notifyIds;
    private final AcquisitionInputQuantityRulesVO rules;
    private final AcquisitionComponentStylesVO styles;
    private final String uniqueId;

    public AcquisitionInputQuantityVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List<String> list, double d, AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionInputQuantityRulesVO, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.notifyIds = list;
        this.initialValue = d;
        this.rules = acquisitionInputQuantityRulesVO;
        this.label = str2;
        this.disabled = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionInputQuantityVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List list, double d, AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        boolean z2;
        if ((i & 32) != 0) {
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i & 64) != 0) {
            int i3 = FlutterError + 103;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        this(str, acquisitionComponentStylesVO, list, d, acquisitionInputQuantityRulesVO, str3, z2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        List<String> list = this.notifyIds;
        double d = this.initialValue;
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO = this.rules;
        String str2 = this.label;
        boolean z = this.disabled;
        StringBuilder sb = new StringBuilder("AcquisitionInputQuantityVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(", initialValue=");
        sb.append(d);
        sb.append(", rules=");
        sb.append(acquisitionInputQuantityRulesVO);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", disabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.uniqueId.hashCode();
        int iHashCode2 = this.styles.hashCode();
        int iHashCode3 = this.notifyIds.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.initialValue);
        int iHashCode4 = this.rules.hashCode();
        String str = this.label;
        if (str == null) {
            int i5 = FlutterError + 15;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            int iHashCode5 = str.hashCode();
            int i7 = IsEnabledMessageCompanion + 75;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            i = iHashCode5;
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM) * 31) + iHashCode4) * 31) + i) * 31) + UByte$$ExternalSyntheticBackport0.m(this.disabled);
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.uniqueId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i4 = i3 + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionComponentStylesVO;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionInputQuantityRulesVO getRules() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO = this.rules;
        int i4 = i2 + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionInputQuantityRulesVO;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.notifyIds;
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return list;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getInitialValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.initialValue;
        }
        throw null;
    }

    public final boolean getDisabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.disabled;
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionInputQuantityVO)) {
            int i4 = i3 + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionInputQuantityVO acquisitionInputQuantityVO = (AcquisitionInputQuantityVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionInputQuantityVO.uniqueId)) {
            int i6 = FlutterError + 21;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.styles, acquisitionInputQuantityVO.styles)) {
            int i8 = FlutterError + 5;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.notifyIds, acquisitionInputQuantityVO.notifyIds) || Double.compare(this.initialValue, acquisitionInputQuantityVO.initialValue) != 0 || !Intrinsics.areEqual(this.rules, acquisitionInputQuantityVO.rules) || !Intrinsics.areEqual(this.label, acquisitionInputQuantityVO.label)) {
            return false;
        }
        if (this.disabled == acquisitionInputQuantityVO.disabled) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 85;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final AcquisitionInputQuantityVO copy(String uniqueId, AcquisitionComponentStylesVO styles, List<String> notifyIds, double initialValue, AcquisitionInputQuantityRulesVO rules, String label, boolean disabled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        Intrinsics.checkNotNullParameter(rules, "");
        AcquisitionInputQuantityVO acquisitionInputQuantityVO = new AcquisitionInputQuantityVO(uniqueId, styles, notifyIds, initialValue, rules, label, disabled);
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionInputQuantityVO;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.disabled;
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return z;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final AcquisitionInputQuantityRulesVO component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO = this.rules;
        int i4 = i2 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionInputQuantityRulesVO;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.initialValue;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.notifyIds;
        int i4 = i2 + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return list;
    }

    public final AcquisitionComponentStylesVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i4 = i3 + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionComponentStylesVO;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionInputQuantityVO copy$default(AcquisitionInputQuantityVO acquisitionInputQuantityVO, String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, List list, double d, AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO, String str2, boolean z, int i, Object obj) {
        String str3;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2;
        List list2;
        double d2;
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 1;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str3 = acquisitionInputQuantityVO.uniqueId;
        } else {
            str3 = str;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 1;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            acquisitionComponentStylesVO2 = acquisitionInputQuantityVO.styles;
        } else {
            acquisitionComponentStylesVO2 = acquisitionComponentStylesVO;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 9;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            list2 = acquisitionInputQuantityVO.notifyIds;
        } else {
            list2 = list;
        }
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 43;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            d2 = acquisitionInputQuantityVO.initialValue;
        } else {
            d2 = d;
        }
        if ((i & 16) != 0) {
            int i11 = FlutterError + 39;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            acquisitionInputQuantityRulesVO2 = acquisitionInputQuantityVO.rules;
        } else {
            acquisitionInputQuantityRulesVO2 = acquisitionInputQuantityRulesVO;
        }
        return acquisitionInputQuantityVO.copy(str3, acquisitionComponentStylesVO2, list2, d2, acquisitionInputQuantityRulesVO2, (i & 32) != 0 ? acquisitionInputQuantityVO.label : str2, (i & 64) != 0 ? acquisitionInputQuantityVO.disabled : z);
    }
}
