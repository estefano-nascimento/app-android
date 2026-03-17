package br.com.xpinc.acquisition.components.inputquantity.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionRulesVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRulesVO;", "", "unitValue", "minimumQuantity", "maximumQuantity", "", "maskFormatter", "stepQuantity", "<init>", "(DDDLjava/lang/String;D)V", "component1", "()D", "component2", "component3", "component4", "()Ljava/lang/String;", "component5", "copy", "(DDDLjava/lang/String;D)Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getUnitValue", "getMinimumQuantity", "getMaximumQuantity", "Ljava/lang/String;", "getMaskFormatter", "getStepQuantity", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputQuantityRulesVO implements AcquisitionRulesVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final AcquisitionInputQuantityRulesVO DEFAULT = new AcquisitionInputQuantityRulesVO(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, "%.0f", 1.0d);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String maskFormatter;
    private final double maximumQuantity;
    private final double minimumQuantity;
    private final double stepQuantity;
    private final double unitValue;

    public AcquisitionInputQuantityRulesVO(double d, double d2, double d3, String str, double d4) {
        Intrinsics.checkNotNullParameter(str, "");
        this.unitValue = d;
        this.minimumQuantity = d2;
        this.maximumQuantity = d3;
        this.maskFormatter = str;
        this.stepQuantity = d4;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final AcquisitionInputQuantityRulesVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVOAccess$getDEFAULT$cp = AcquisitionInputQuantityRulesVO.access$getDEFAULT$cp();
            int i4 = ColorUtils + 31;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return acquisitionInputQuantityRulesVOAccess$getDEFAULT$cp;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 39;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.unitValue;
        double d2 = this.minimumQuantity;
        double d3 = this.maximumQuantity;
        String str = this.maskFormatter;
        double d4 = this.stepQuantity;
        StringBuilder sb = new StringBuilder("AcquisitionInputQuantityRulesVO(unitValue=");
        sb.append(d);
        sb.append(", minimumQuantity=");
        sb.append(d2);
        sb.append(", maximumQuantity=");
        sb.append(d3);
        sb.append(", maskFormatter=");
        sb.append(str);
        sb.append(", stepQuantity=");
        sb.append(d4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((UByte$$ExternalSyntheticBackport0.m(this.unitValue) * 31) + UByte$$ExternalSyntheticBackport0.m(this.minimumQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.maximumQuantity)) * 31) + this.maskFormatter.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.stepQuantity);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final double getUnitValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.unitValue;
        int i4 = i2 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionRulesVO
    public final double getStepQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.stepQuantity;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return d;
    }

    public final double getMinimumQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.minimumQuantity;
        }
        throw null;
    }

    public final double getMaximumQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.maximumQuantity;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionRulesVO
    public final String getMaskFormatter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.maskFormatter;
        int i4 = i3 + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionInputQuantityRulesVO)) {
            return false;
        }
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO = (AcquisitionInputQuantityRulesVO) other;
        if (Double.compare(this.unitValue, acquisitionInputQuantityRulesVO.unitValue) != 0) {
            return false;
        }
        if (Double.compare(this.minimumQuantity, acquisitionInputQuantityRulesVO.minimumQuantity) != 0) {
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Double.compare(this.maximumQuantity, acquisitionInputQuantityRulesVO.maximumQuantity) != 0) {
            return false;
        }
        if (Intrinsics.areEqual(this.maskFormatter, acquisitionInputQuantityRulesVO.maskFormatter)) {
            if (Double.compare(this.stepQuantity, acquisitionInputQuantityRulesVO.stepQuantity) == 0) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 14 / 0;
            }
            return false;
        }
        int i6 = IsEnabledMessageCompanion + 35;
        int i7 = i6 % 128;
        ColorUtils = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 65;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final AcquisitionInputQuantityRulesVO copy(double unitValue, double minimumQuantity, double maximumQuantity, String maskFormatter, double stepQuantity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(maskFormatter, "");
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO = new AcquisitionInputQuantityRulesVO(unitValue, minimumQuantity, maximumQuantity, maskFormatter, stepQuantity);
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return acquisitionInputQuantityRulesVO;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.stepQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.maskFormatter;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.maximumQuantity;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.minimumQuantity;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.unitValue;
            int i4 = 57 / 0;
        } else {
            d = this.unitValue;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ AcquisitionInputQuantityRulesVO copy$default(AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO, double d, double d2, double d3, String str, double d4, int i, Object obj) {
        double d5;
        String str2;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 97;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        double d6 = (i & 1) != 0 ? acquisitionInputQuantityRulesVO.unitValue : d;
        double d7 = (i & 2) != 0 ? acquisitionInputQuantityRulesVO.minimumQuantity : d2;
        if ((i & 4) != 0) {
            d5 = acquisitionInputQuantityRulesVO.maximumQuantity;
            int i6 = i4 + 19;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            d5 = d3;
        }
        if ((i & 8) != 0) {
            str2 = acquisitionInputQuantityRulesVO.maskFormatter;
            int i8 = i4 + 61;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        } else {
            str2 = str;
        }
        return acquisitionInputQuantityRulesVO.copy(d6, d7, d5, str2, (i & 16) != 0 ? acquisitionInputQuantityRulesVO.stepQuantity : d4);
    }

    public static final /* synthetic */ AcquisitionInputQuantityRulesVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return DEFAULT;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
