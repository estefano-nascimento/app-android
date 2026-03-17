package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.finance.navigations.model.limits.model.CurrentLimitsOperationWindows;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToChangeLimitOperationWindowNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/limits/model/CurrentLimitsOperationWindows;", "currentLimitsOperationWindows", "<init>", "(Lbr/com/xpinc/finance/navigations/model/limits/model/CurrentLimitsOperationWindows;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/limits/model/CurrentLimitsOperationWindows;", "copy", "(Lbr/com/xpinc/finance/navigations/model/limits/model/CurrentLimitsOperationWindows;)Lbr/com/xpinc/finance/navigations/model/limits/ToChangeLimitOperationWindowNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/limits/model/CurrentLimitsOperationWindows;", "getCurrentLimitsOperationWindows"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToChangeLimitOperationWindowNavDirection implements NavDirection {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final CurrentLimitsOperationWindows currentLimitsOperationWindows;

    public ToChangeLimitOperationWindowNavDirection(CurrentLimitsOperationWindows currentLimitsOperationWindows) {
        Intrinsics.checkNotNullParameter(currentLimitsOperationWindows, "");
        this.currentLimitsOperationWindows = currentLimitsOperationWindows;
    }

    public final String toString() {
        int i = 2 % 2;
        CurrentLimitsOperationWindows currentLimitsOperationWindows = this.currentLimitsOperationWindows;
        StringBuilder sb = new StringBuilder("ToChangeLimitOperationWindowNavDirection(currentLimitsOperationWindows=");
        sb.append(currentLimitsOperationWindows);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.currentLimitsOperationWindows.hashCode();
            int i3 = 7 / 0;
        } else {
            iHashCode = this.currentLimitsOperationWindows.hashCode();
        }
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return iHashCode;
    }

    public final CurrentLimitsOperationWindows getCurrentLimitsOperationWindows() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CurrentLimitsOperationWindows currentLimitsOperationWindows = this.currentLimitsOperationWindows;
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return currentLimitsOperationWindows;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToChangeLimitOperationWindowNavDirection)) {
            return false;
        }
        if (Intrinsics.areEqual(this.currentLimitsOperationWindows, ((ToChangeLimitOperationWindowNavDirection) other).currentLimitsOperationWindows)) {
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ToChangeLimitOperationWindowNavDirection copy(CurrentLimitsOperationWindows currentLimitsOperationWindows) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(currentLimitsOperationWindows, "");
        ToChangeLimitOperationWindowNavDirection toChangeLimitOperationWindowNavDirection = new ToChangeLimitOperationWindowNavDirection(currentLimitsOperationWindows);
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toChangeLimitOperationWindowNavDirection;
    }

    public final CurrentLimitsOperationWindows component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        CurrentLimitsOperationWindows currentLimitsOperationWindows = this.currentLimitsOperationWindows;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return currentLimitsOperationWindows;
    }

    public static /* synthetic */ ToChangeLimitOperationWindowNavDirection copy$default(ToChangeLimitOperationWindowNavDirection toChangeLimitOperationWindowNavDirection, CurrentLimitsOperationWindows currentLimitsOperationWindows, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 27;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            currentLimitsOperationWindows = toChangeLimitOperationWindowNavDirection.currentLimitsOperationWindows;
            int i6 = i4 + 97;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return toChangeLimitOperationWindowNavDirection.copy(currentLimitsOperationWindows);
    }
}
