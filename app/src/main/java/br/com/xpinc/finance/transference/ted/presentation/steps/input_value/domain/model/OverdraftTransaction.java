package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "", "", "limit", "available", "consumed", "<init>", "(DDD)V", "component1", "()D", "component2", "component3", "copy", "(DDD)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getLimit", "getAvailable", "getConsumed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverdraftTransaction {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final double available;
    private final double consumed;
    private final double limit;

    public OverdraftTransaction(double d, double d2, double d3) {
        this.limit = d;
        this.available = d2;
        this.consumed = d3;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.limit;
        double d2 = this.available;
        double d3 = this.consumed;
        StringBuilder sb = new StringBuilder("OverdraftTransaction(limit=");
        sb.append(d);
        sb.append(", available=");
        sb.append(d2);
        sb.append(", consumed=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iM;
        double d;
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            iM = ((UByte$$ExternalSyntheticBackport0.m(this.limit) * 7) - UByte$$ExternalSyntheticBackport0.m(this.available)) >> 51;
            d = this.consumed;
        } else {
            iM = ((UByte$$ExternalSyntheticBackport0.m(this.limit) * 31) + UByte$$ExternalSyntheticBackport0.m(this.available)) * 31;
            d = this.consumed;
        }
        return iM + UByte$$ExternalSyntheticBackport0.m(d);
    }

    public final double getLimit() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.limit;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getConsumed() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.consumed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getAvailable() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.available;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 19;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof OverdraftTransaction)) {
            return false;
        }
        OverdraftTransaction overdraftTransaction = (OverdraftTransaction) other;
        if (Double.compare(this.limit, overdraftTransaction.limit) != 0) {
            return false;
        }
        if (Double.compare(this.available, overdraftTransaction.available) == 0) {
            return Double.compare(this.consumed, overdraftTransaction.consumed) == 0;
        }
        int i4 = ColorUtils + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final OverdraftTransaction copy(double limit, double available, double consumed) {
        int i = 2 % 2;
        OverdraftTransaction overdraftTransaction = new OverdraftTransaction(limit, available, consumed);
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
        return overdraftTransaction;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.consumed;
        int i5 = i2 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.available;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.limit;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ OverdraftTransaction copy$default(OverdraftTransaction overdraftTransaction, double d, double d2, double d3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            d = overdraftTransaction.limit;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 15;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            d2 = overdraftTransaction.available;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 81;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            d3 = overdraftTransaction.consumed;
            int i8 = i6 + 15;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        return overdraftTransaction.copy(d4, d5, d3);
    }
}
