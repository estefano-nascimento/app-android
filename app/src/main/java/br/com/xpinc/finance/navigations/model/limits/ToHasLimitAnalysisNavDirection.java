package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.finance.navigations.model.limits.model.BoundaryLimits;
import br.com.xpinc.finance.navigations.model.limits.model.LimitAnalysis;
import br.com.xpinc.finance.navigations.model.limits.model.LimitType;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToHasLimitAnalysisNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "limitType", "Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "boundaryLimits", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitAnalysis;", "limitOnAnalysis", "<init>", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;Lbr/com/xpinc/finance/navigations/model/limits/model/LimitAnalysis;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "component2", "()Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "component3", "()Lbr/com/xpinc/finance/navigations/model/limits/model/LimitAnalysis;", "copy", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;Lbr/com/xpinc/finance/navigations/model/limits/model/LimitAnalysis;)Lbr/com/xpinc/finance/navigations/model/limits/ToHasLimitAnalysisNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "getLimitType", "Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "getBoundaryLimits", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitAnalysis;", "getLimitOnAnalysis"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToHasLimitAnalysisNavDirection implements NavDirection {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final BoundaryLimits boundaryLimits;
    private final LimitAnalysis limitOnAnalysis;
    private final LimitType limitType;

    public ToHasLimitAnalysisNavDirection(LimitType limitType, BoundaryLimits boundaryLimits, LimitAnalysis limitAnalysis) {
        Intrinsics.checkNotNullParameter(limitType, "");
        Intrinsics.checkNotNullParameter(boundaryLimits, "");
        Intrinsics.checkNotNullParameter(limitAnalysis, "");
        this.limitType = limitType;
        this.boundaryLimits = boundaryLimits;
        this.limitOnAnalysis = limitAnalysis;
    }

    public final String toString() {
        int i = 2 % 2;
        LimitType limitType = this.limitType;
        BoundaryLimits boundaryLimits = this.boundaryLimits;
        LimitAnalysis limitAnalysis = this.limitOnAnalysis;
        StringBuilder sb = new StringBuilder("ToHasLimitAnalysisNavDirection(limitType=");
        sb.append(limitType);
        sb.append(", boundaryLimits=");
        sb.append(boundaryLimits);
        sb.append(", limitOnAnalysis=");
        sb.append(limitAnalysis);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.limitType.hashCode();
        return i3 != 0 ? (((iHashCode >> 108) - this.boundaryLimits.hashCode()) % 109) % this.limitOnAnalysis.hashCode() : (((iHashCode * 31) + this.boundaryLimits.hashCode()) * 31) + this.limitOnAnalysis.hashCode();
    }

    public final LimitType getLimitType() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LimitType limitType = this.limitType;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return limitType;
    }

    public final LimitAnalysis getLimitOnAnalysis() {
        LimitAnalysis limitAnalysis;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            limitAnalysis = this.limitOnAnalysis;
            int i4 = 95 / 0;
        } else {
            limitAnalysis = this.limitOnAnalysis;
        }
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return limitAnalysis;
    }

    public final BoundaryLimits getBoundaryLimits() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.boundaryLimits;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToHasLimitAnalysisNavDirection)) {
            return false;
        }
        ToHasLimitAnalysisNavDirection toHasLimitAnalysisNavDirection = (ToHasLimitAnalysisNavDirection) other;
        if (this.limitType != toHasLimitAnalysisNavDirection.limitType) {
            return false;
        }
        if (!Intrinsics.areEqual(this.boundaryLimits, toHasLimitAnalysisNavDirection.boundaryLimits)) {
            int i2 = FlutterError + 87;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.limitOnAnalysis, toHasLimitAnalysisNavDirection.limitOnAnalysis)) {
            return true;
        }
        int i3 = FlutterError + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final ToHasLimitAnalysisNavDirection copy(LimitType limitType, BoundaryLimits boundaryLimits, LimitAnalysis limitOnAnalysis) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitType, "");
        Intrinsics.checkNotNullParameter(boundaryLimits, "");
        Intrinsics.checkNotNullParameter(limitOnAnalysis, "");
        ToHasLimitAnalysisNavDirection toHasLimitAnalysisNavDirection = new ToHasLimitAnalysisNavDirection(limitType, boundaryLimits, limitOnAnalysis);
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return toHasLimitAnalysisNavDirection;
    }

    public final LimitAnalysis component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LimitAnalysis limitAnalysis = this.limitOnAnalysis;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return limitAnalysis;
        }
        throw null;
    }

    public final BoundaryLimits component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        BoundaryLimits boundaryLimits = this.boundaryLimits;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return boundaryLimits;
    }

    public final LimitType component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LimitType limitType = this.limitType;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return limitType;
    }

    public static /* synthetic */ ToHasLimitAnalysisNavDirection copy$default(ToHasLimitAnalysisNavDirection toHasLimitAnalysisNavDirection, LimitType limitType, BoundaryLimits boundaryLimits, LimitAnalysis limitAnalysis, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 1;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            limitType = toHasLimitAnalysisNavDirection.limitType;
        }
        if ((i & 2) != 0) {
            boundaryLimits = toHasLimitAnalysisNavDirection.boundaryLimits;
        }
        if ((i & 4) != 0) {
            int i6 = i4 + 121;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            limitAnalysis = toHasLimitAnalysisNavDirection.limitOnAnalysis;
            if (i7 == 0) {
                int i8 = 35 / 0;
            }
        }
        return toHasLimitAnalysisNavDirection.copy(limitType, boundaryLimits, limitAnalysis);
    }
}
