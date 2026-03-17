package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/BankDetail;", "", "Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;", "accountType", "", "bankCode", "agencyCode", "", "accountCode", "<init>", "(Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;IIJ)V", "component1", "()Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;", "component2", "()I", "component3", "component4", "()J", "copy", "(Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;IIJ)Lbr/com/xpinc/finance/transference/service/model/BankDetail;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;", "getAccountType", "I", "getBankCode", "getAgencyCode", "J", "getAccountCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankDetail {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final long accountCode;
    private final AccountTypeResponse accountType;
    private final int agencyCode;
    private final int bankCode;

    public BankDetail(AccountTypeResponse accountTypeResponse, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(accountTypeResponse, "");
        this.accountType = accountTypeResponse;
        this.bankCode = i;
        this.agencyCode = i2;
        this.accountCode = j;
    }

    public final String toString() {
        int i = 2 % 2;
        AccountTypeResponse accountTypeResponse = this.accountType;
        int i2 = this.bankCode;
        int i3 = this.agencyCode;
        long j = this.accountCode;
        StringBuilder sb = new StringBuilder("BankDetail(accountType=");
        sb.append(accountTypeResponse);
        sb.append(", bankCode=");
        sb.append(i2);
        sb.append(", agencyCode=");
        sb.append(i3);
        sb.append(", accountCode=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.accountType.hashCode() * 31) + this.bankCode) * 31) + this.agencyCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.accountCode);
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.bankCode;
        int i6 = i3 + 95;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getAgencyCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.agencyCode;
        int i6 = i2 + 125;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AccountTypeResponse getAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AccountTypeResponse accountTypeResponse = this.accountType;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return accountTypeResponse;
    }

    public final long getAccountCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountCode;
        }
        int i3 = 79 / 0;
        return this.accountCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BankDetail)) {
            int i4 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        BankDetail bankDetail = (BankDetail) other;
        if (this.accountType != bankDetail.accountType) {
            return false;
        }
        if (this.bankCode == bankDetail.bankCode) {
            return this.agencyCode == bankDetail.agencyCode && this.accountCode == bankDetail.accountCode;
        }
        int i6 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i6 % 128;
        return i6 % 2 == 0;
    }

    public final BankDetail copy(AccountTypeResponse accountType, int bankCode, int agencyCode, long accountCode) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountType, "");
        BankDetail bankDetail = new BankDetail(accountType, bankCode, agencyCode, accountCode);
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankDetail;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountCode;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.agencyCode;
        int i6 = i3 + 17;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 36 / 0;
        }
        return i5;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankCode;
        }
        throw null;
    }

    public final AccountTypeResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AccountTypeResponse accountTypeResponse = this.accountType;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return accountTypeResponse;
    }

    public static /* synthetic */ BankDetail copy$default(BankDetail bankDetail, AccountTypeResponse accountTypeResponse, int i, int i2, long j, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 49;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0 && (i3 & 1) != 0) {
            accountTypeResponse = bankDetail.accountType;
        }
        AccountTypeResponse accountTypeResponse2 = accountTypeResponse;
        if ((i3 & 2) != 0) {
            int i7 = i5 + 27;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = bankDetail.bankCode;
            if (i8 == 0) {
                int i10 = 78 / 0;
            }
            i = i9;
        }
        int i11 = i;
        if ((i3 & 4) != 0) {
            i2 = bankDetail.agencyCode;
        }
        int i12 = i2;
        if ((i3 & 8) != 0) {
            int i13 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                long j2 = bankDetail.accountCode;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            j = bankDetail.accountCode;
        }
        return bankDetail.copy(accountTypeResponse2, i11, i12, j);
    }
}
