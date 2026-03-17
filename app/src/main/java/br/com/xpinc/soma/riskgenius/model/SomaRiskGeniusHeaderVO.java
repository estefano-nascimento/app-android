package br.com.xpinc.soma.riskgenius.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;", "", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;", "currentRisk", "simulateRisk", "", "isComparatorIconVisible", "<init>", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;Z)V", "component1", "()Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;", "component2", "component3", "()Z", "copy", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;Z)Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;", "getCurrentRisk", "getSimulateRisk", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRiskGeniusHeaderVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SomaRiskGeniusHeaderItemVO currentRisk;
    private final boolean isComparatorIconVisible;
    private final SomaRiskGeniusHeaderItemVO simulateRisk;

    public SomaRiskGeniusHeaderVO(SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO, SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO2, boolean z) {
        Intrinsics.checkNotNullParameter(somaRiskGeniusHeaderItemVO, "");
        Intrinsics.checkNotNullParameter(somaRiskGeniusHeaderItemVO2, "");
        this.currentRisk = somaRiskGeniusHeaderItemVO;
        this.simulateRisk = somaRiskGeniusHeaderItemVO2;
        this.isComparatorIconVisible = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaRiskGeniusHeaderVO(SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO, SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            z = true;
        }
        this(somaRiskGeniusHeaderItemVO, somaRiskGeniusHeaderItemVO2, z);
    }

    public final String toString() {
        int i = 2 % 2;
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO = this.currentRisk;
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO2 = this.simulateRisk;
        boolean z = this.isComparatorIconVisible;
        StringBuilder sb = new StringBuilder("SomaRiskGeniusHeaderVO(currentRisk=");
        sb.append(somaRiskGeniusHeaderItemVO);
        sb.append(", simulateRisk=");
        sb.append(somaRiskGeniusHeaderItemVO2);
        sb.append(", isComparatorIconVisible=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isComparatorIconVisible() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            z = this.isComparatorIconVisible;
            int i4 = 6 / 0;
        } else {
            z = this.isComparatorIconVisible;
        }
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.currentRisk.hashCode() * 31) + this.simulateRisk.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isComparatorIconVisible);
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return iHashCode;
    }

    public final SomaRiskGeniusHeaderItemVO getSimulateRisk() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO = this.simulateRisk;
        int i5 = i3 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return somaRiskGeniusHeaderItemVO;
    }

    public final SomaRiskGeniusHeaderItemVO getCurrentRisk() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO = this.currentRisk;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return somaRiskGeniusHeaderItemVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaRiskGeniusHeaderVO)) {
            int i4 = IsEnabledMessageCompanion + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO = (SomaRiskGeniusHeaderVO) other;
        if (!Intrinsics.areEqual(this.currentRisk, somaRiskGeniusHeaderVO.currentRisk)) {
            return false;
        }
        if (Intrinsics.areEqual(this.simulateRisk, somaRiskGeniusHeaderVO.simulateRisk)) {
            if (this.isComparatorIconVisible == somaRiskGeniusHeaderVO.isComparatorIconVisible) {
                return true;
            }
            int i6 = FlutterError + 1;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = FlutterError + 21;
        int i9 = i8 % 128;
        IsEnabledMessageCompanion = i9;
        int i10 = i8 % 2;
        int i11 = i9 + 21;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final SomaRiskGeniusHeaderVO copy(SomaRiskGeniusHeaderItemVO currentRisk, SomaRiskGeniusHeaderItemVO simulateRisk, boolean isComparatorIconVisible) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(currentRisk, "");
        Intrinsics.checkNotNullParameter(simulateRisk, "");
        SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO = new SomaRiskGeniusHeaderVO(currentRisk, simulateRisk, isComparatorIconVisible);
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaRiskGeniusHeaderVO;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isComparatorIconVisible;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return z;
    }

    public final SomaRiskGeniusHeaderItemVO component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO = this.simulateRisk;
        int i4 = i3 + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return somaRiskGeniusHeaderItemVO;
    }

    public final SomaRiskGeniusHeaderItemVO component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO = this.currentRisk;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaRiskGeniusHeaderItemVO;
    }

    public static /* synthetic */ SomaRiskGeniusHeaderVO copy$default(SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO, SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO, SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 91;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            somaRiskGeniusHeaderItemVO = somaRiskGeniusHeaderVO.currentRisk;
        }
        if ((i & 2) != 0) {
            somaRiskGeniusHeaderItemVO2 = somaRiskGeniusHeaderVO.simulateRisk;
            int i5 = IsEnabledMessageCompanion + 45;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            z = somaRiskGeniusHeaderVO.isComparatorIconVisible;
            int i7 = FlutterError + 53;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return somaRiskGeniusHeaderVO.copy(somaRiskGeniusHeaderItemVO, somaRiskGeniusHeaderItemVO2, z);
    }
}
