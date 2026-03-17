package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.finance.navigations.model.limits.model.LimitType;
import br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToChangePixLimitsNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "diaryLimit", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "limitType", "", "taxIdNumber", "<init>", "(Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "component2", "()Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "component3", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/ToChangePixLimitsNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "getDiaryLimit", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitType;", "getLimitType", "Ljava/lang/String;", "getTaxIdNumber"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToChangePixLimitsNavDirection implements NavDirection {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final PixLimitDayTime diaryLimit;
    private final LimitType limitType;
    private final String taxIdNumber;

    public ToChangePixLimitsNavDirection(PixLimitDayTime pixLimitDayTime, LimitType limitType, String str) {
        Intrinsics.checkNotNullParameter(pixLimitDayTime, "");
        Intrinsics.checkNotNullParameter(limitType, "");
        this.diaryLimit = pixLimitDayTime;
        this.limitType = limitType;
        this.taxIdNumber = str;
    }

    public final String toString() {
        int i = 2 % 2;
        PixLimitDayTime pixLimitDayTime = this.diaryLimit;
        LimitType limitType = this.limitType;
        String str = this.taxIdNumber;
        StringBuilder sb = new StringBuilder("ToChangePixLimitsNavDirection(diaryLimit=");
        sb.append(pixLimitDayTime);
        sb.append(", limitType=");
        sb.append(limitType);
        sb.append(", taxIdNumber=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[PHI: r1 r3 r4
      0x0034: PHI (r1v11 int) = (r1v5 int), (r1v13 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r3v3 int) = (r3v1 int), (r3v5 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.navigations.model.pix.ToChangePixLimitsNavDirection.IsEnabledMessage
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.finance.navigations.model.pix.ToChangePixLimitsNavDirection.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L23
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime r1 = r6.diaryLimit
            int r1 = r1.hashCode()
            br.com.xpinc.finance.navigations.model.limits.model.LimitType r3 = r6.limitType
            int r3 = r3.hashCode()
            java.lang.String r4 = r6.taxIdNumber
            r5 = 87
            int r5 = r5 / r2
            if (r4 != 0) goto L34
            goto L41
        L23:
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime r1 = r6.diaryLimit
            int r1 = r1.hashCode()
            br.com.xpinc.finance.navigations.model.limits.model.LimitType r3 = r6.limitType
            int r3 = r3.hashCode()
            java.lang.String r4 = r6.taxIdNumber
            if (r4 != 0) goto L34
            goto L41
        L34:
            int r2 = r4.hashCode()
            int r4 = br.com.xpinc.finance.navigations.model.pix.ToChangePixLimitsNavDirection.ColorUtils
            int r4 = r4 + 31
            int r5 = r4 % 128
            br.com.xpinc.finance.navigations.model.pix.ToChangePixLimitsNavDirection.IsEnabledMessage = r5
            int r4 = r4 % r0
        L41:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.pix.ToChangePixLimitsNavDirection.hashCode():int");
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.taxIdNumber;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LimitType getLimitType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LimitType limitType = this.limitType;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return limitType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitDayTime getDiaryLimit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTime pixLimitDayTime = this.diaryLimit;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return pixLimitDayTime;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToChangePixLimitsNavDirection)) {
            int i5 = i3 + 19;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        ToChangePixLimitsNavDirection toChangePixLimitsNavDirection = (ToChangePixLimitsNavDirection) other;
        if (!Intrinsics.areEqual(this.diaryLimit, toChangePixLimitsNavDirection.diaryLimit)) {
            return false;
        }
        if (this.limitType == toChangePixLimitsNavDirection.limitType) {
            return Intrinsics.areEqual(this.taxIdNumber, toChangePixLimitsNavDirection.taxIdNumber);
        }
        int i7 = IsEnabledMessage + 19;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ToChangePixLimitsNavDirection copy(PixLimitDayTime diaryLimit, LimitType limitType, String taxIdNumber) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(diaryLimit, "");
        Intrinsics.checkNotNullParameter(limitType, "");
        ToChangePixLimitsNavDirection toChangePixLimitsNavDirection = new ToChangePixLimitsNavDirection(diaryLimit, limitType, taxIdNumber);
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return toChangePixLimitsNavDirection;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.taxIdNumber;
            int i4 = 10 / 0;
        } else {
            str = this.taxIdNumber;
        }
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final LimitType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        LimitType limitType = this.limitType;
        int i4 = i2 + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return limitType;
    }

    public final PixLimitDayTime component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTime pixLimitDayTime = this.diaryLimit;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return pixLimitDayTime;
        }
        throw null;
    }

    public static /* synthetic */ ToChangePixLimitsNavDirection copy$default(ToChangePixLimitsNavDirection toChangePixLimitsNavDirection, PixLimitDayTime pixLimitDayTime, LimitType limitType, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 91;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                PixLimitDayTime pixLimitDayTime2 = toChangePixLimitsNavDirection.diaryLimit;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            pixLimitDayTime = toChangePixLimitsNavDirection.diaryLimit;
        }
        if ((i & 2) != 0) {
            limitType = toChangePixLimitsNavDirection.limitType;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 105;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str = toChangePixLimitsNavDirection.taxIdNumber;
        }
        ToChangePixLimitsNavDirection toChangePixLimitsNavDirectionCopy = toChangePixLimitsNavDirection.copy(pixLimitDayTime, limitType, str);
        int i6 = ColorUtils + 77;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return toChangePixLimitsNavDirectionCopy;
    }
}
