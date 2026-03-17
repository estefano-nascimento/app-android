package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitConsumedResponse;", "", "", "consumedValue", "", "percentage", "<init>", "(Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "()D", "copy", "(Ljava/lang/String;D)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitConsumedResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getConsumedValue", "D", "getPercentage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitConsumedResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String consumedValue;
    private final double percentage;

    public PixLimitConsumedResponse(String str, double d) {
        Intrinsics.checkNotNullParameter(str, "");
        this.consumedValue = str;
        this.percentage = d;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.consumedValue;
        double d = this.percentage;
        StringBuilder sb = new StringBuilder("PixLimitConsumedResponse(consumedValue=");
        sb.append(str);
        sb.append(", percentage=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.consumedValue.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.percentage);
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final double getPercentage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.percentage;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getConsumedValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.consumedValue;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof PixLimitConsumedResponse)) {
            int i3 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        PixLimitConsumedResponse pixLimitConsumedResponse = (PixLimitConsumedResponse) other;
        if (!Intrinsics.areEqual(this.consumedValue, pixLimitConsumedResponse.consumedValue)) {
            int i5 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Double.compare(this.percentage, pixLimitConsumedResponse.percentage) == 0) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final PixLimitConsumedResponse copy(String consumedValue, double percentage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(consumedValue, "");
        PixLimitConsumedResponse pixLimitConsumedResponse = new PixLimitConsumedResponse(consumedValue, percentage);
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitConsumedResponse;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.percentage;
        }
        int i3 = 86 / 0;
        return this.percentage;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.consumedValue;
        int i4 = i2 + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ PixLimitConsumedResponse copy$default(PixLimitConsumedResponse pixLimitConsumedResponse, String str, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 109;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str2 = pixLimitConsumedResponse.consumedValue;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = pixLimitConsumedResponse.consumedValue;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 61;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            d = pixLimitConsumedResponse.percentage;
        }
        return pixLimitConsumedResponse.copy(str, d);
    }
}
