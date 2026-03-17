package br.com.xpinc.acquisition.components.inputvalue.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionRulesVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 22\u00020\u0001:\u00012BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0010Jl\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b%\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b1\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRulesVO;", "", "unitValue", "minimumValue", "maximumValue", "minimumValueDiscounted", "minimumQuantity", "maximumQuantity", "balance", "", "maskFormatter", "stepQuantity", "<init>", "(DDDDDDLjava/lang/Double;Ljava/lang/String;D)V", "component1", "()D", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Double;", "component8", "()Ljava/lang/String;", "component9", "copy", "(DDDDDDLjava/lang/Double;Ljava/lang/String;D)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getUnitValue", "getMinimumValue", "getMaximumValue", "getMinimumValueDiscounted", "getMinimumQuantity", "getMaximumQuantity", "Ljava/lang/Double;", "getBalance", "Ljava/lang/String;", "getMaskFormatter", "getStepQuantity", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputValueRulesVO implements AcquisitionRulesVO {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionInputValueRulesVO DEFAULT = new AcquisitionInputValueRulesVO(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), "%.0f", 1.0d);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Double balance;
    private final String maskFormatter;
    private final double maximumQuantity;
    private final double maximumValue;
    private final double minimumQuantity;
    private final double minimumValue;
    private final double minimumValueDiscounted;
    private final double stepQuantity;
    private final double unitValue;

    public AcquisitionInputValueRulesVO(double d, double d2, double d3, double d4, double d5, double d6, Double d7, String str, double d8) {
        Intrinsics.checkNotNullParameter(str, "");
        this.unitValue = d;
        this.minimumValue = d2;
        this.maximumValue = d3;
        this.minimumValueDiscounted = d4;
        this.minimumQuantity = d5;
        this.maximumQuantity = d6;
        this.balance = d7;
        this.maskFormatter = str;
        this.stepQuantity = d8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionInputValueRulesVO(double d, double d2, double d3, double d4, double d5, double d6, Double d7, String str, double d8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        double d9;
        String str2 = (i & 128) != 0 ? "%.0f" : str;
        if ((i & 256) != 0) {
            int i2 = IsEnabledMessageCompanion + 101;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            d9 = 1.0d;
        } else {
            d9 = d8;
        }
        this(d, d2, d3, d4, d5, d6, d7, str2, d9);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public final AcquisitionInputValueRulesVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = FlutterError + 43;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                AcquisitionInputValueRulesVO.access$getDEFAULT$cp();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            AcquisitionInputValueRulesVO acquisitionInputValueRulesVOAccess$getDEFAULT$cp = AcquisitionInputValueRulesVO.access$getDEFAULT$cp();
            int i3 = FlutterError + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return acquisitionInputValueRulesVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 123;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.unitValue;
        double d2 = this.minimumValue;
        double d3 = this.maximumValue;
        double d4 = this.minimumValueDiscounted;
        double d5 = this.minimumQuantity;
        double d6 = this.maximumQuantity;
        Double d7 = this.balance;
        String str = this.maskFormatter;
        double d8 = this.stepQuantity;
        StringBuilder sb = new StringBuilder("AcquisitionInputValueRulesVO(unitValue=");
        sb.append(d);
        sb.append(", minimumValue=");
        sb.append(d2);
        sb.append(", maximumValue=");
        sb.append(d3);
        sb.append(", minimumValueDiscounted=");
        sb.append(d4);
        sb.append(", minimumQuantity=");
        sb.append(d5);
        sb.append(", maximumQuantity=");
        sb.append(d6);
        sb.append(", balance=");
        sb.append(d7);
        sb.append(", maskFormatter=");
        sb.append(str);
        sb.append(", stepQuantity=");
        sb.append(d8);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.unitValue);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.minimumValue);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.maximumValue);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.minimumValueDiscounted);
        int iM5 = UByte$$ExternalSyntheticBackport0.m(this.minimumQuantity);
        int iM6 = UByte$$ExternalSyntheticBackport0.m(this.maximumQuantity);
        Double d = this.balance;
        if (d == null) {
            int i4 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        return (((((((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iM5) * 31) + iM6) * 31) + iHashCode) * 31) + this.maskFormatter.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.stepQuantity);
    }

    public final double getUnitValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.unitValue;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionRulesVO
    public final double getStepQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.stepQuantity;
        int i4 = i2 + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getMinimumValueDiscounted() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.minimumValueDiscounted;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getMinimumValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.minimumValue;
        if (i4 != 0) {
            int i5 = 26 / 0;
        }
        int i6 = i3 + 107;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double getMinimumQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.minimumQuantity;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final double getMaximumValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maximumValue;
        }
        throw null;
    }

    public final double getMaximumQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maximumQuantity;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionRulesVO
    public final String getMaskFormatter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.maskFormatter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.balance;
        int i4 = i2 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionInputValueRulesVO)) {
            return false;
        }
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = (AcquisitionInputValueRulesVO) other;
        if (Double.compare(this.unitValue, acquisitionInputValueRulesVO.unitValue) != 0 || Double.compare(this.minimumValue, acquisitionInputValueRulesVO.minimumValue) != 0) {
            return false;
        }
        if (Double.compare(this.maximumValue, acquisitionInputValueRulesVO.maximumValue) != 0) {
            int i4 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Double.compare(this.minimumValueDiscounted, acquisitionInputValueRulesVO.minimumValueDiscounted) != 0) {
            int i6 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.minimumQuantity, acquisitionInputValueRulesVO.minimumQuantity) != 0) {
            int i8 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 == 0;
        }
        if (Double.compare(this.maximumQuantity, acquisitionInputValueRulesVO.maximumQuantity) != 0 || !Intrinsics.areEqual((Object) this.balance, (Object) acquisitionInputValueRulesVO.balance) || !Intrinsics.areEqual(this.maskFormatter, acquisitionInputValueRulesVO.maskFormatter)) {
            return false;
        }
        if (Double.compare(this.stepQuantity, acquisitionInputValueRulesVO.stepQuantity) == 0) {
            return true;
        }
        int i9 = IsEnabledMessage + 11;
        int i10 = i9 % 128;
        IsEnabledMessageCompanion = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 59;
        IsEnabledMessage = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final AcquisitionInputValueRulesVO copy(double unitValue, double minimumValue, double maximumValue, double minimumValueDiscounted, double minimumQuantity, double maximumQuantity, Double balance, String maskFormatter, double stepQuantity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(maskFormatter, "");
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = new AcquisitionInputValueRulesVO(unitValue, minimumValue, maximumValue, minimumValueDiscounted, minimumQuantity, maximumQuantity, balance, maskFormatter, stepQuantity);
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionInputValueRulesVO;
        }
        throw null;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.stepQuantity;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.maskFormatter;
        int i5 = i2 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
        return str;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.balance;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.maximumQuantity;
        int i4 = i3 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.minimumQuantity;
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.minimumValueDiscounted;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maximumValue;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.minimumValue;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.unitValue;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionInputValueRulesVO copy$default(AcquisitionInputValueRulesVO acquisitionInputValueRulesVO, double d, double d2, double d3, double d4, double d5, double d6, Double d7, String str, double d8, int i, Object obj) {
        double d9;
        double d10;
        double d11;
        Double d12;
        int i2 = 2 % 2;
        double d13 = (i & 1) != 0 ? acquisitionInputValueRulesVO.unitValue : d;
        double d14 = (i & 2) != 0 ? acquisitionInputValueRulesVO.minimumValue : d2;
        double d15 = (i & 4) != 0 ? acquisitionInputValueRulesVO.maximumValue : d3;
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                double d16 = acquisitionInputValueRulesVO.minimumValueDiscounted;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d9 = acquisitionInputValueRulesVO.minimumValueDiscounted;
        } else {
            d9 = d4;
        }
        if ((i & 16) != 0) {
            int i4 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            d10 = acquisitionInputValueRulesVO.minimumQuantity;
        } else {
            d10 = d5;
        }
        double d17 = (i & 32) != 0 ? acquisitionInputValueRulesVO.maximumQuantity : d6;
        if ((i & 64) != 0) {
            int i6 = IsEnabledMessage + 111;
            d11 = d17;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            d12 = acquisitionInputValueRulesVO.balance;
            if (i7 == 0) {
                int i8 = 45 / 0;
            }
        } else {
            d11 = d17;
            d12 = d7;
        }
        return acquisitionInputValueRulesVO.copy(d13, d14, d15, d9, d10, d11, d12, (i & 128) != 0 ? acquisitionInputValueRulesVO.maskFormatter : str, (i & 256) != 0 ? acquisitionInputValueRulesVO.stepQuantity : d8);
    }

    public static final /* synthetic */ AcquisitionInputValueRulesVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = DEFAULT;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionInputValueRulesVO;
    }
}
