package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToDecreaseLimitFeedback;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "newLimit", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/limits/ToDecreaseLimitFeedback;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNewLimit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToDecreaseLimitFeedback implements NavDirection {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String newLimit;

    public ToDecreaseLimitFeedback(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.newLimit = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.newLimit;
        StringBuilder sb = new StringBuilder("ToDecreaseLimitFeedback(newLimit=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.newLimit.hashCode();
            throw null;
        }
        int iHashCode = this.newLimit.hashCode();
        int i3 = ColorUtilsCompanion + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getNewLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.newLimit;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 97;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 57 / 0;
            }
            return true;
        }
        if (!(other instanceof ToDecreaseLimitFeedback)) {
            int i7 = i2 + 105;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.newLimit, ((ToDecreaseLimitFeedback) other).newLimit)) {
            return true;
        }
        int i9 = ColorUtilsCompanion + 63;
        ColorUtils = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 46 / 0;
        }
        return false;
    }

    public final ToDecreaseLimitFeedback copy(String newLimit) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newLimit, "");
        ToDecreaseLimitFeedback toDecreaseLimitFeedback = new ToDecreaseLimitFeedback(newLimit);
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toDecreaseLimitFeedback;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.newLimit;
        int i4 = i2 + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ ToDecreaseLimitFeedback copy$default(ToDecreaseLimitFeedback toDecreaseLimitFeedback, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 57;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 13;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = toDecreaseLimitFeedback.newLimit;
            if (i6 == 0) {
                int i7 = 96 / 0;
            }
        }
        return toDecreaseLimitFeedback.copy(str);
    }
}
