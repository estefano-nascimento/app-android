package br.com.xpinc.riskgenius.simulate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;", "", "", "label", "", "value", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "J", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RiskOperationContentVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String label;
    private final long value;

    public RiskOperationContentVO(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.value = j;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        long j = this.value;
        StringBuilder sb = new StringBuilder("RiskOperationContentVO(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.label.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.value);
        int i4 = ColorUtils + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return iHashCode;
    }

    public final long getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.value;
        int i4 = i2 + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 93;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof RiskOperationContentVO)) {
            int i3 = FlutterError + 63;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        RiskOperationContentVO riskOperationContentVO = (RiskOperationContentVO) other;
        if (!Intrinsics.areEqual(this.label, riskOperationContentVO.label)) {
            int i4 = FlutterError + 57;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (this.value != riskOperationContentVO.value) {
            int i5 = ColorUtils + 71;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = FlutterError + 83;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final RiskOperationContentVO copy(String label, long value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        RiskOperationContentVO riskOperationContentVO = new RiskOperationContentVO(label, value);
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskOperationContentVO;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.value;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i3 + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ RiskOperationContentVO copy$default(RiskOperationContentVO riskOperationContentVO, String str, long j, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 13;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 11;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = riskOperationContentVO.label;
            if (i7 != 0) {
                int i8 = 31 / 0;
            }
        }
        if ((i & 2) != 0) {
            j = riskOperationContentVO.value;
            int i9 = ColorUtils + 17;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        return riskOperationContentVO.copy(str, j);
    }
}
