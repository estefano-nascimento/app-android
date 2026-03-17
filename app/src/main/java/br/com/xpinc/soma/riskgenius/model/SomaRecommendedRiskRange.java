package br.com.xpinc.soma.riskgenius.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;", "", "", "min", "max", "<init>", "(JJ)V", "component1", "()J", "component2", "copy", "(JJ)Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "getMin", "getMax"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRecommendedRiskRange {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final long max;
    private final long min;

    public SomaRecommendedRiskRange(long j, long j2) {
        this.min = j;
        this.max = j2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.min;
        long j2 = this.max;
        StringBuilder sb = new StringBuilder("SomaRecommendedRiskRange(min=");
        sb.append(j);
        sb.append(", max=");
        sb.append(j2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.min) * 31) + UByte$$ExternalSyntheticBackport0.m(this.max);
        int i4 = IsEnabledMessage + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getMin() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        long j = this.min;
        int i4 = i2 + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final long getMax() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.max;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaRecommendedRiskRange)) {
            int i2 = FlutterError + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SomaRecommendedRiskRange somaRecommendedRiskRange = (SomaRecommendedRiskRange) other;
        if (this.min == somaRecommendedRiskRange.min) {
            if (this.max == somaRecommendedRiskRange.max) {
                return true;
            }
            int i4 = FlutterError + 25;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = FlutterError + 77;
        int i7 = i6 % 128;
        IsEnabledMessage = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 123;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 88 / 0;
        }
        return false;
    }

    public final SomaRecommendedRiskRange copy(long min, long max) {
        int i = 2 % 2;
        SomaRecommendedRiskRange somaRecommendedRiskRange = new SomaRecommendedRiskRange(min, max);
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaRecommendedRiskRange;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.max;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.min;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 17 / 0;
        }
        return j;
    }

    public static /* synthetic */ SomaRecommendedRiskRange copy$default(SomaRecommendedRiskRange somaRecommendedRiskRange, long j, long j2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            j = somaRecommendedRiskRange.min;
        }
        if ((i & 2) != 0) {
            j2 = somaRecommendedRiskRange.max;
        }
        SomaRecommendedRiskRange somaRecommendedRiskRangeCopy = somaRecommendedRiskRange.copy(j, j2);
        int i5 = FlutterError + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return somaRecommendedRiskRangeCopy;
    }
}
