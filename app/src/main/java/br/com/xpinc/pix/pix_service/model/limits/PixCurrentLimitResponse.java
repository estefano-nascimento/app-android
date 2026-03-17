package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "", "", "maxLimit", "minLimit", "value", "<init>", "(DDD)V", "component1", "()D", "component2", "component3", "copy", "(DDD)Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getMaxLimit", "getMinLimit", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixCurrentLimitResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final double maxLimit;
    private final double minLimit;
    private final double value;

    public PixCurrentLimitResponse(double d, double d2, double d3) {
        this.maxLimit = d;
        this.minLimit = d2;
        this.value = d3;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.maxLimit;
        double d2 = this.minLimit;
        double d3 = this.value;
        StringBuilder sb = new StringBuilder("PixCurrentLimitResponse(maxLimit=");
        sb.append(d);
        sb.append(", minLimit=");
        sb.append(d2);
        sb.append(", value=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((UByte$$ExternalSyntheticBackport0.m(this.maxLimit) * 31) + UByte$$ExternalSyntheticBackport0.m(this.minLimit)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.value);
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.value;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getMinLimit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.minLimit;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 54 / 0;
        }
        return d;
    }

    public final double getMaxLimit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maxLimit;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (other instanceof PixCurrentLimitResponse) {
            PixCurrentLimitResponse pixCurrentLimitResponse = (PixCurrentLimitResponse) other;
            return Double.compare(this.maxLimit, pixCurrentLimitResponse.maxLimit) == 0 && Double.compare(this.minLimit, pixCurrentLimitResponse.minLimit) == 0 && Double.compare(this.value, pixCurrentLimitResponse.value) == 0;
        }
        int i3 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final PixCurrentLimitResponse copy(double maxLimit, double minLimit, double value) {
        int i = 2 % 2;
        PixCurrentLimitResponse pixCurrentLimitResponse = new PixCurrentLimitResponse(maxLimit, minLimit, value);
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixCurrentLimitResponse;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.value;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 30 / 0;
        }
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.minLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixCurrentLimitResponse copy$default(PixCurrentLimitResponse pixCurrentLimitResponse, double d, double d2, double d3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 101;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                d = pixCurrentLimitResponse.maxLimit;
                int i4 = 89 / 0;
            } else {
                d = pixCurrentLimitResponse.maxLimit;
            }
        }
        double d4 = d;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            d2 = pixCurrentLimitResponse.minLimit;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            d3 = pixCurrentLimitResponse.value;
        }
        return pixCurrentLimitResponse.copy(d4, d5, d3);
    }
}
