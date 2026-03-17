package br.com.xpinc.login.tokenlegacy.registration.model;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/model/AccountContextData;", "", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "enroll", "Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;", "status", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;)V", "component1", "()Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "component2", "()Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;", "copy", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;)Lbr/com/xpinc/login/tokenlegacy/registration/model/AccountContextData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "getEnroll", "Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountContextData {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final EnrollResult enroll;
    private final UserTokenStatus status;

    public AccountContextData(EnrollResult enrollResult, UserTokenStatus userTokenStatus) {
        Intrinsics.checkNotNullParameter(enrollResult, "");
        Intrinsics.checkNotNullParameter(userTokenStatus, "");
        this.enroll = enrollResult;
        this.status = userTokenStatus;
    }

    public final String toString() {
        int i = 2 % 2;
        EnrollResult enrollResult = this.enroll;
        UserTokenStatus userTokenStatus = this.status;
        StringBuilder sb = new StringBuilder("AccountContextData(enroll=");
        sb.append(enrollResult);
        sb.append(", status=");
        sb.append(userTokenStatus);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.enroll.hashCode() * 31) + this.status.hashCode();
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final UserTokenStatus getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        UserTokenStatus userTokenStatus = this.status;
        int i5 = i3 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return userTokenStatus;
        }
        throw null;
    }

    public final EnrollResult getEnroll() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        EnrollResult enrollResult = this.enroll;
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return enrollResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 87;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof AccountContextData)) {
            int i3 = ColorUtils + 69;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        AccountContextData accountContextData = (AccountContextData) other;
        if (!Intrinsics.areEqual(this.enroll, accountContextData.enroll)) {
            int i5 = IsEnabledMessage + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.status != accountContextData.status) {
            return false;
        }
        int i7 = IsEnabledMessage + 41;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final AccountContextData copy(EnrollResult enroll, UserTokenStatus status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(enroll, "");
        Intrinsics.checkNotNullParameter(status, "");
        AccountContextData accountContextData = new AccountContextData(enroll, status);
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return accountContextData;
    }

    public final UserTokenStatus component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final EnrollResult component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnrollResult enrollResult = this.enroll;
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 93 / 0;
        }
        return enrollResult;
    }

    public static /* synthetic */ AccountContextData copy$default(AccountContextData accountContextData, EnrollResult enrollResult, UserTokenStatus userTokenStatus, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            enrollResult = accountContextData.enroll;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 81;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                userTokenStatus = accountContextData.status;
                int i6 = 68 / 0;
            } else {
                userTokenStatus = accountContextData.status;
            }
        }
        AccountContextData accountContextDataCopy = accountContextData.copy(enrollResult, userTokenStatus);
        int i7 = ColorUtils + 19;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return accountContextDataCopy;
    }
}
