package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.finance.navigations.model.limits.model.BoundaryLimits;
import br.com.xpinc.finance.navigations.model.limits.model.LimitType;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToChangeLimitsNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "limitType", "Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "boundaryLimits", "<init>", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "component2", "()Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "copy", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;)Lbr/com/xpinc/finance/navigations/model/limits/ToChangeLimitsNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "getLimitType", "Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "getBoundaryLimits"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToChangeLimitsNavDirection implements NavDirection {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final BoundaryLimits boundaryLimits;
    private final LimitType limitType;

    public ToChangeLimitsNavDirection(LimitType limitType, BoundaryLimits boundaryLimits) {
        Intrinsics.checkNotNullParameter(limitType, "");
        Intrinsics.checkNotNullParameter(boundaryLimits, "");
        this.limitType = limitType;
        this.boundaryLimits = boundaryLimits;
    }

    public final String toString() {
        int i = 2 % 2;
        LimitType limitType = this.limitType;
        BoundaryLimits boundaryLimits = this.boundaryLimits;
        StringBuilder sb = new StringBuilder("ToChangeLimitsNavDirection(limitType=");
        sb.append(limitType);
        sb.append(", boundaryLimits=");
        sb.append(boundaryLimits);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.limitType.hashCode() * 31) + this.boundaryLimits.hashCode();
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final LimitType getLimitType() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LimitType limitType = this.limitType;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return limitType;
    }

    public final BoundaryLimits getBoundaryLimits() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.boundaryLimits;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof ToChangeLimitsNavDirection) {
            ToChangeLimitsNavDirection toChangeLimitsNavDirection = (ToChangeLimitsNavDirection) other;
            return this.limitType == toChangeLimitsNavDirection.limitType && Intrinsics.areEqual(this.boundaryLimits, toChangeLimitsNavDirection.boundaryLimits);
        }
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        return i5 % 2 == 0;
    }

    public final ToChangeLimitsNavDirection copy(LimitType limitType, BoundaryLimits boundaryLimits) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitType, "");
        Intrinsics.checkNotNullParameter(boundaryLimits, "");
        ToChangeLimitsNavDirection toChangeLimitsNavDirection = new ToChangeLimitsNavDirection(limitType, boundaryLimits);
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 36 / 0;
        }
        return toChangeLimitsNavDirection;
    }

    public final BoundaryLimits component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        BoundaryLimits boundaryLimits = this.boundaryLimits;
        int i4 = i2 + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return boundaryLimits;
        }
        throw null;
    }

    public final LimitType component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LimitType limitType = this.limitType;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return limitType;
    }

    public static /* synthetic */ ToChangeLimitsNavDirection copy$default(ToChangeLimitsNavDirection toChangeLimitsNavDirection, LimitType limitType, BoundaryLimits boundaryLimits, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            limitType = toChangeLimitsNavDirection.limitType;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils;
            int i6 = i5 + 1;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            BoundaryLimits boundaryLimits2 = toChangeLimitsNavDirection.boundaryLimits;
            int i8 = i5 + 51;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 / 5;
            }
            boundaryLimits = boundaryLimits2;
        }
        return toChangeLimitsNavDirection.copy(limitType, boundaryLimits);
    }
}
