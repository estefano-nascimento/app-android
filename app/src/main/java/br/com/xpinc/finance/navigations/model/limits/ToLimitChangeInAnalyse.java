package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.finance.navigations.model.limits.model.LimitType;
import br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToLimitChangeInAnalyse;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "limitType", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "diaryLimit", "", "limitValue", "<init>", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;D)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "component2", "()Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "component3", "()D", "copy", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;D)Lbr/com/xpinc/finance/navigations/model/limits/ToLimitChangeInAnalyse;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "getLimitType", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "getDiaryLimit", "D", "getLimitValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToLimitChangeInAnalyse implements NavDirection {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final PixLimitDayTime diaryLimit;
    private final LimitType limitType;
    private final double limitValue;

    public ToLimitChangeInAnalyse(LimitType limitType, PixLimitDayTime pixLimitDayTime, double d) {
        Intrinsics.checkNotNullParameter(limitType, "");
        Intrinsics.checkNotNullParameter(pixLimitDayTime, "");
        this.limitType = limitType;
        this.diaryLimit = pixLimitDayTime;
        this.limitValue = d;
    }

    public final String toString() {
        int i = 2 % 2;
        LimitType limitType = this.limitType;
        PixLimitDayTime pixLimitDayTime = this.diaryLimit;
        double d = this.limitValue;
        StringBuilder sb = new StringBuilder("ToLimitChangeInAnalyse(limitType=");
        sb.append(limitType);
        sb.append(", diaryLimit=");
        sb.append(pixLimitDayTime);
        sb.append(", limitValue=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.limitType.hashCode();
        return i3 == 0 ? (((iHashCode / 39) >>> this.diaryLimit.hashCode()) / 72) * UByte$$ExternalSyntheticBackport0.m(this.limitValue) : (((iHashCode * 31) + this.diaryLimit.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.limitValue);
    }

    public final double getLimitValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.limitValue;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final LimitType getLimitType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limitType;
        }
        throw null;
    }

    public final PixLimitDayTime getDiaryLimit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixLimitDayTime pixLimitDayTime = this.diaryLimit;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTime;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToLimitChangeInAnalyse)) {
            int i4 = i2 + 13;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        ToLimitChangeInAnalyse toLimitChangeInAnalyse = (ToLimitChangeInAnalyse) other;
        if (this.limitType != toLimitChangeInAnalyse.limitType) {
            return false;
        }
        if (!Intrinsics.areEqual(this.diaryLimit, toLimitChangeInAnalyse.diaryLimit)) {
            int i5 = ColorUtilsCompanion + 17;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        if (Double.compare(this.limitValue, toLimitChangeInAnalyse.limitValue) == 0) {
            return true;
        }
        int i6 = ColorUtils + 111;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ToLimitChangeInAnalyse copy(LimitType limitType, PixLimitDayTime diaryLimit, double limitValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitType, "");
        Intrinsics.checkNotNullParameter(diaryLimit, "");
        ToLimitChangeInAnalyse toLimitChangeInAnalyse = new ToLimitChangeInAnalyse(limitType, diaryLimit, limitValue);
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return toLimitChangeInAnalyse;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limitValue;
        }
        throw null;
    }

    public final PixLimitDayTime component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixLimitDayTime pixLimitDayTime = this.diaryLimit;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return pixLimitDayTime;
    }

    public final LimitType component1() {
        LimitType limitType;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            limitType = this.limitType;
            int i4 = 13 / 0;
        } else {
            limitType = this.limitType;
        }
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return limitType;
    }

    public static /* synthetic */ ToLimitChangeInAnalyse copy$default(ToLimitChangeInAnalyse toLimitChangeInAnalyse, LimitType limitType, PixLimitDayTime pixLimitDayTime, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 61;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 3;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2;
            LimitType limitType2 = toLimitChangeInAnalyse.limitType;
            int i9 = i7 + 73;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            limitType = limitType2;
        }
        if ((i & 2) != 0) {
            int i11 = ColorUtilsCompanion + 107;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                pixLimitDayTime = toLimitChangeInAnalyse.diaryLimit;
                int i12 = 43 / 0;
            } else {
                pixLimitDayTime = toLimitChangeInAnalyse.diaryLimit;
            }
        }
        if ((i & 4) != 0) {
            int i13 = ColorUtilsCompanion + 65;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            d = toLimitChangeInAnalyse.limitValue;
        }
        ToLimitChangeInAnalyse toLimitChangeInAnalyseCopy = toLimitChangeInAnalyse.copy(limitType, pixLimitDayTime, d);
        int i15 = ColorUtils + 21;
        ColorUtilsCompanion = i15 % 128;
        int i16 = i15 % 2;
        return toLimitChangeInAnalyseCopy;
    }
}
