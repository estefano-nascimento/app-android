package br.com.xpinc.financeui.bankcontacts.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryCurrentLimitResponse;", "", "", "maxLimit", "minLimit", "actualValue", "<init>", "(DDD)V", "component1", "()D", "component2", "component3", "copy", "(DDD)Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryCurrentLimitResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getMaxLimit", "getMinLimit", "getActualValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BeneficiaryCurrentLimitResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final double actualValue;
    private final double maxLimit;
    private final double minLimit;

    public BeneficiaryCurrentLimitResponse(double d, double d2, double d3) {
        this.maxLimit = d;
        this.minLimit = d2;
        this.actualValue = d3;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.maxLimit;
        double d2 = this.minLimit;
        double d3 = this.actualValue;
        StringBuilder sb = new StringBuilder("BeneficiaryCurrentLimitResponse(maxLimit=");
        sb.append(d);
        sb.append(", minLimit=");
        sb.append(d2);
        sb.append(", actualValue=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((UByte$$ExternalSyntheticBackport0.m(this.maxLimit) * 31) + UByte$$ExternalSyntheticBackport0.m(this.minLimit)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.actualValue);
        int i4 = FlutterError + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getMinLimit() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.minLimit;
        if (i4 != 0) {
            int i5 = 66 / 0;
        }
        int i6 = i3 + 121;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double getMaxLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxLimit;
        }
        throw null;
    }

    public final double getActualValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.actualValue;
        int i4 = i3 + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeneficiaryCurrentLimitResponse)) {
            return false;
        }
        BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse = (BeneficiaryCurrentLimitResponse) other;
        if (Double.compare(this.maxLimit, beneficiaryCurrentLimitResponse.maxLimit) != 0) {
            return false;
        }
        if (Double.compare(this.minLimit, beneficiaryCurrentLimitResponse.minLimit) != 0) {
            int i4 = ColorUtils + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Double.compare(this.actualValue, beneficiaryCurrentLimitResponse.actualValue) != 0) {
            return false;
        }
        int i6 = ColorUtils + 15;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BeneficiaryCurrentLimitResponse copy(double maxLimit, double minLimit, double actualValue) {
        int i = 2 % 2;
        BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse = new BeneficiaryCurrentLimitResponse(maxLimit, minLimit, actualValue);
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return beneficiaryCurrentLimitResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.actualValue;
        int i5 = i3 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.minLimit;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.maxLimit;
        }
        int i3 = 54 / 0;
        return this.maxLimit;
    }

    public static /* synthetic */ BeneficiaryCurrentLimitResponse copy$default(BeneficiaryCurrentLimitResponse beneficiaryCurrentLimitResponse, double d, double d2, double d3, int i, Object obj) {
        double d4;
        double d5;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        double d6 = (i & 1) != 0 ? beneficiaryCurrentLimitResponse.maxLimit : d;
        if ((i & 2) != 0) {
            int i6 = i3 + 91;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                double d7 = beneficiaryCurrentLimitResponse.minLimit;
                throw null;
            }
            d4 = beneficiaryCurrentLimitResponse.minLimit;
        } else {
            d4 = d2;
        }
        if ((i & 4) != 0) {
            d5 = beneficiaryCurrentLimitResponse.actualValue;
            int i7 = FlutterError + 93;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        } else {
            d5 = d3;
        }
        return beneficiaryCurrentLimitResponse.copy(d6, d4, d5);
    }
}
