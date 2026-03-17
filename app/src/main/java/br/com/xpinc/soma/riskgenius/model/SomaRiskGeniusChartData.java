package br.com.xpinc.soma.riskgenius.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0011"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;", "", "", "currentRisk", "afterRisk", "policyRisk", "profileRisk", "Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;", "recommendedRange", "<init>", "(JJJJLbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;)V", "component1", "()J", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;", "copy", "(JJJJLbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;)Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "getCurrentRisk", "getAfterRisk", "getPolicyRisk", "getProfileRisk", "Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;", "getRecommendedRange"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRiskGeniusChartData {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final long afterRisk;
    private final long currentRisk;
    private final long policyRisk;
    private final long profileRisk;
    private final SomaRecommendedRiskRange recommendedRange;

    public SomaRiskGeniusChartData(long j, long j2, long j3, long j4, SomaRecommendedRiskRange somaRecommendedRiskRange) {
        this.currentRisk = j;
        this.afterRisk = j2;
        this.policyRisk = j3;
        this.profileRisk = j4;
        this.recommendedRange = somaRecommendedRiskRange;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaRiskGeniusChartData(long j, long j2, long j3, long j4, SomaRecommendedRiskRange somaRecommendedRiskRange, int i, DefaultConstructorMarker defaultConstructorMarker) {
        SomaRecommendedRiskRange somaRecommendedRiskRange2;
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            somaRecommendedRiskRange2 = null;
        } else {
            somaRecommendedRiskRange2 = somaRecommendedRiskRange;
        }
        this(j, j2, j3, j4, somaRecommendedRiskRange2);
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.currentRisk;
        long j2 = this.afterRisk;
        long j3 = this.policyRisk;
        long j4 = this.profileRisk;
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.recommendedRange;
        StringBuilder sb = new StringBuilder("SomaRiskGeniusChartData(currentRisk=");
        sb.append(j);
        sb.append(", afterRisk=");
        sb.append(j2);
        sb.append(", policyRisk=");
        sb.append(j3);
        sb.append(", profileRisk=");
        sb.append(j4);
        sb.append(", recommendedRange=");
        sb.append(somaRecommendedRiskRange);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.currentRisk);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.afterRisk);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.policyRisk);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.profileRisk);
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.recommendedRange;
        if (somaRecommendedRiskRange == null) {
            int i3 = IsEnabledMessageCompanion + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode = somaRecommendedRiskRange.hashCode();
            int i5 = ColorUtils + 107;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 4;
            }
            i = iHashCode;
        }
        return (((((((iM * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + i;
    }

    public final SomaRecommendedRiskRange getRecommendedRange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.recommendedRange;
        int i4 = i3 + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaRecommendedRiskRange;
    }

    public final long getProfileRisk() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.profileRisk;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getPolicyRisk() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.policyRisk;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getCurrentRisk() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentRisk;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getAfterRisk() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.afterRisk;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaRiskGeniusChartData)) {
            return false;
        }
        SomaRiskGeniusChartData somaRiskGeniusChartData = (SomaRiskGeniusChartData) other;
        if (this.currentRisk != somaRiskGeniusChartData.currentRisk) {
            return false;
        }
        if (this.afterRisk == somaRiskGeniusChartData.afterRisk) {
            if (this.policyRisk != somaRiskGeniusChartData.policyRisk) {
                return false;
            }
            if (this.profileRisk == somaRiskGeniusChartData.profileRisk) {
                return Intrinsics.areEqual(this.recommendedRange, somaRiskGeniusChartData.recommendedRange);
            }
            int i2 = ColorUtils + 7;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        int i3 = IsEnabledMessageCompanion + 107;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 57;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaRiskGeniusChartData copy(long currentRisk, long afterRisk, long policyRisk, long profileRisk, SomaRecommendedRiskRange recommendedRange) {
        int i = 2 % 2;
        SomaRiskGeniusChartData somaRiskGeniusChartData = new SomaRiskGeniusChartData(currentRisk, afterRisk, policyRisk, profileRisk, recommendedRange);
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return somaRiskGeniusChartData;
    }

    public final SomaRecommendedRiskRange component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.recommendedRange;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
        return somaRecommendedRiskRange;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.profileRisk;
        if (i4 != 0) {
            int i5 = 17 / 0;
        }
        int i6 = i3 + 1;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 96 / 0;
        }
        return j;
    }

    public final long component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        long j = this.policyRisk;
        int i4 = i2 + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final long component2() {
        long j;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            j = this.afterRisk;
            int i4 = 96 / 0;
        } else {
            j = this.afterRisk;
        }
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.currentRisk;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public static /* synthetic */ SomaRiskGeniusChartData copy$default(SomaRiskGeniusChartData somaRiskGeniusChartData, long j, long j2, long j3, long j4, SomaRecommendedRiskRange somaRecommendedRiskRange, int i, Object obj) {
        long j5;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 85;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        long j6 = (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? j : somaRiskGeniusChartData.currentRisk;
        long j7 = (i & 2) != 0 ? somaRiskGeniusChartData.afterRisk : j2;
        long j8 = (i & 4) != 0 ? somaRiskGeniusChartData.policyRisk : j3;
        if ((i & 8) != 0) {
            j5 = somaRiskGeniusChartData.profileRisk;
            int i5 = i4 + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            j5 = j4;
        }
        return somaRiskGeniusChartData.copy(j6, j7, j8, j5, (i & 16) != 0 ? somaRiskGeniusChartData.recommendedRange : somaRecommendedRiskRange);
    }
}
