package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/OverdraftTransactionResponse;", "", "", "limit", "available", "consumed", "<init>", "(DDD)V", "component1", "()D", "component2", "component3", "copy", "(DDD)Lbr/com/xpinc/pix/pix_service/model/OverdraftTransactionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getLimit", "getAvailable", "getConsumed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverdraftTransactionResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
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
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        return (i2 % 2 == 0 ? ((UByte$$ExternalSyntheticBackport0.m(this.limit) << 97) << UByte$$ExternalSyntheticBackport0.m(this.available)) + 95 : ((UByte$$ExternalSyntheticBackport0.m(this.limit) * 31) + UByte$$ExternalSyntheticBackport0.m(this.available)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.consumed);
    }

    public final double getLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.limit;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getConsumed() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.consumed;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return d;
    }

    public final double getAvailable() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.available;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof OverdraftTransactionResponse)) {
            int i4 = FlutterError + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        OverdraftTransactionResponse overdraftTransactionResponse = (OverdraftTransactionResponse) other;
        if (Double.compare(this.limit, overdraftTransactionResponse.limit) != 0 || Double.compare(this.available, overdraftTransactionResponse.available) != 0) {
            return false;
        }
        if (Double.compare(this.consumed, overdraftTransactionResponse.consumed) != 0) {
            int i6 = ColorUtils + 57;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        int i7 = FlutterError + 63;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 45 / 0;
        }
        return true;
    }

    public final OverdraftTransactionResponse copy(double limit, double available, double consumed) {
        int i = 2 % 2;
        OverdraftTransactionResponse overdraftTransactionResponse = new OverdraftTransactionResponse(limit, available, consumed);
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return overdraftTransactionResponse;
        }
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.consumed;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.available;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.limit;
        int i4 = i2 + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public static /* synthetic */ OverdraftTransactionResponse copy$default(OverdraftTransactionResponse overdraftTransactionResponse, double d, double d2, double d3, int i, Object obj) {
        double d4;
        double d5;
        double d6;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            d4 = overdraftTransactionResponse.limit;
            int i5 = i3 + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            d4 = d;
        }
        if ((i & 2) != 0) {
            int i7 = ColorUtils + 103;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                double d7 = overdraftTransactionResponse.available;
                throw null;
            }
            d5 = overdraftTransactionResponse.available;
        } else {
            d5 = d2;
        }
        if ((i & 4) != 0) {
            int i8 = FlutterError + 25;
            int i9 = i8 % 128;
            ColorUtils = i9;
            int i10 = i8 % 2;
            d6 = overdraftTransactionResponse.consumed;
            int i11 = i9 + 27;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
        } else {
            d6 = d3;
        }
        OverdraftTransactionResponse overdraftTransactionResponseCopy = overdraftTransactionResponse.copy(d4, d5, d6);
        int i13 = FlutterError + 41;
        ColorUtils = i13 % 128;
        int i14 = i13 % 2;
        return overdraftTransactionResponseCopy;
    }
}
