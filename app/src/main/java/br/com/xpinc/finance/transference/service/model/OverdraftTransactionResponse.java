package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;", "", "", "limit", "available", "consumed", "<init>", "(DDD)V", "component1", "()D", "component2", "component3", "copy", "(DDD)Lbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getLimit", "getAvailable", "getConsumed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverdraftTransactionResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final double available;
    private final double consumed;
    private final double limit;

    public OverdraftTransactionResponse(double d, double d2, double d3) {
        this.limit = d;
        this.available = d2;
        this.consumed = d3;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.limit;
        double d2 = this.available;
        double d3 = this.consumed;
        StringBuilder sb = new StringBuilder("OverdraftTransactionResponse(limit=");
        sb.append(d);
        sb.append(", available=");
        sb.append(d2);
        sb.append(", consumed=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? (((UByte$$ExternalSyntheticBackport0.m(this.limit) % 68) / UByte$$ExternalSyntheticBackport0.m(this.available)) / 15) >>> UByte$$ExternalSyntheticBackport0.m(this.consumed) : (((UByte$$ExternalSyntheticBackport0.m(this.limit) * 31) + UByte$$ExternalSyntheticBackport0.m(this.available)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.consumed);
    }

    public final double getLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.limit;
        }
        int i3 = 88 / 0;
        return this.limit;
    }

    public final double getConsumed() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.consumed;
        if (i4 == 0) {
            int i5 = 51 / 0;
        }
        int i6 = i3 + 41;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double getAvailable() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.available;
        int i4 = i3 + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverdraftTransactionResponse)) {
            return false;
        }
        OverdraftTransactionResponse overdraftTransactionResponse = (OverdraftTransactionResponse) other;
        if (Double.compare(this.limit, overdraftTransactionResponse.limit) != 0) {
            return false;
        }
        if (Double.compare(this.available, overdraftTransactionResponse.available) != 0) {
            int i2 = FlutterError + 75;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (Double.compare(this.consumed, overdraftTransactionResponse.consumed) == 0) {
            return true;
        }
        int i3 = FlutterError + 11;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 51;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final OverdraftTransactionResponse copy(double limit, double available, double consumed) {
        int i = 2 % 2;
        OverdraftTransactionResponse overdraftTransactionResponse = new OverdraftTransactionResponse(limit, available, consumed);
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return overdraftTransactionResponse;
        }
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.consumed;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.available;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.limit;
            int i4 = 93 / 0;
        } else {
            d = this.limit;
        }
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ OverdraftTransactionResponse copy$default(OverdraftTransactionResponse overdraftTransactionResponse, double d, double d2, double d3, int i, Object obj) {
        double d4;
        double d5;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 105;
        ColorUtils = i4 % 128;
        double d6 = (i4 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? d : overdraftTransactionResponse.limit;
        if ((i & 2) != 0) {
            int i5 = i3 + 45;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                double d7 = overdraftTransactionResponse.available;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d4 = overdraftTransactionResponse.available;
            int i6 = i3 + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            d4 = d2;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 55;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                d5 = overdraftTransactionResponse.consumed;
                int i9 = 44 / 0;
            } else {
                d5 = overdraftTransactionResponse.consumed;
            }
        } else {
            d5 = d3;
        }
        return overdraftTransactionResponse.copy(d6, d4, d5);
    }
}
