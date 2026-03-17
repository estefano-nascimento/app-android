package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixConsumedLimitResponse;", "", "", "consumedValue", "", "percentage", "<init>", "(Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "()D", "copy", "(Ljava/lang/String;D)Lbr/com/xpinc/pix/pix_service/model/limits/PixConsumedLimitResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getConsumedValue", "D", "getPercentage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixConsumedLimitResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String consumedValue;
    private final double percentage;

    public PixConsumedLimitResponse(String str, double d) {
        Intrinsics.checkNotNullParameter(str, "");
        this.consumedValue = str;
        this.percentage = d;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.consumedValue;
        double d = this.percentage;
        StringBuilder sb = new StringBuilder("PixConsumedLimitResponse(consumedValue=");
        sb.append(str);
        sb.append(", percentage=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.consumedValue.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.percentage);
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return iHashCode;
    }

    public final double getPercentage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.percentage;
        }
        int i3 = 16 / 0;
        return this.percentage;
    }

    public final String getConsumedValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.consumedValue;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixConsumedLimitResponse)) {
            int i2 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        PixConsumedLimitResponse pixConsumedLimitResponse = (PixConsumedLimitResponse) other;
        if (!Intrinsics.areEqual(this.consumedValue, pixConsumedLimitResponse.consumedValue)) {
            return false;
        }
        if (Double.compare(this.percentage, pixConsumedLimitResponse.percentage) == 0) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixConsumedLimitResponse copy(String consumedValue, double percentage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(consumedValue, "");
        PixConsumedLimitResponse pixConsumedLimitResponse = new PixConsumedLimitResponse(consumedValue, percentage);
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixConsumedLimitResponse;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.percentage;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.consumedValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixConsumedLimitResponse copy$default(PixConsumedLimitResponse pixConsumedLimitResponse, String str, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 105;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = pixConsumedLimitResponse.consumedValue;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            d = pixConsumedLimitResponse.percentage;
        }
        return pixConsumedLimitResponse.copy(str, d);
    }
}
