package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0003\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ`\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00042\b\b\u0003\u0010\n\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b)\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b,\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b.\u0010\u0011R\"\u0010\r\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010/\u001a\u0004\b\r\u0010\u001b\"\u0004\b0\u00101"}, d2 = {"Lbr/com/xp/dynamic/data/model/WithdrawalItemVO;", "", "", "withdrawalCode", "", "requestDate", "schedulingDate", "", "amount", "bankName", "agencyCode", "accountCode", "", "isLoading", "<init>", "(JLjava/lang/String;Ljava/lang/String;DLjava/lang/String;JJZ)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()D", "component5", "component6", "component7", "component8", "()Z", "copy", "(JLjava/lang/String;Ljava/lang/String;DLjava/lang/String;JJZ)Lbr/com/xp/dynamic/data/model/WithdrawalItemVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getWithdrawalCode", "Ljava/lang/String;", "getRequestDate", "getSchedulingDate", "D", "getAmount", "getBankName", "getAgencyCode", "getAccountCode", "Z", "setLoading", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalItemVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final long accountCode;
    private final long agencyCode;
    private final double amount;
    private final String bankName;
    private boolean isLoading;
    private final String requestDate;
    private final String schedulingDate;
    private final long withdrawalCode;

    @JsonCreator
    public WithdrawalItemVO(@JsonProperty("withdrawalCode") long j, @JsonProperty("requestDate") String str, @JsonProperty("schedulingDate") String str2, @JsonProperty("amount") double d, @JsonProperty("bankName") String str3, @JsonProperty("agencyCode") long j2, @JsonProperty("accountCode") long j3, @JsonProperty("loading") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.withdrawalCode = j;
        this.requestDate = str;
        this.schedulingDate = str2;
        this.amount = d;
        this.bankName = str3;
        this.agencyCode = j2;
        this.accountCode = j3;
        this.isLoading = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WithdrawalItemVO(long j, String str, String str2, double d, String str3, long j2, long j3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i & 128) != 0) {
            int i2 = IsEnabledMessage + 113;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 49;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        this(j, str, str2, d, str3, j2, j3, z2);
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.withdrawalCode;
        String str = this.requestDate;
        String str2 = this.schedulingDate;
        double d = this.amount;
        String str3 = this.bankName;
        long j2 = this.agencyCode;
        long j3 = this.accountCode;
        boolean z = this.isLoading;
        StringBuilder sb = new StringBuilder("WithdrawalItemVO(withdrawalCode=");
        sb.append(j);
        sb.append(", requestDate=");
        sb.append(str);
        sb.append(", schedulingDate=");
        sb.append(str2);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", bankName=");
        sb.append(str3);
        sb.append(", agencyCode=");
        sb.append(j2);
        sb.append(", accountCode=");
        sb.append(j3);
        sb.append(", isLoading=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return string;
    }

    public final void setLoading(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.isLoading = z;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean isLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isLoading;
        int i5 = i3 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((((ResponseStatus$$ExternalSyntheticBackport0.m(this.withdrawalCode) * 31) + this.requestDate.hashCode()) * 31) + this.schedulingDate.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.amount)) * 31) + this.bankName.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.agencyCode)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.accountCode)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.isLoading);
        int i4 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return iM;
    }

    public final long getWithdrawalCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.withdrawalCode;
        int i4 = i3 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final String getSchedulingDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.schedulingDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getRequestDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.requestDate;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final long getAgencyCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.agencyCode;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final long getAccountCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.accountCode;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WithdrawalItemVO)) {
            return false;
        }
        WithdrawalItemVO withdrawalItemVO = (WithdrawalItemVO) other;
        if (this.withdrawalCode != withdrawalItemVO.withdrawalCode) {
            int i2 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.requestDate, withdrawalItemVO.requestDate)) {
            int i4 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.schedulingDate, withdrawalItemVO.schedulingDate)) {
            int i6 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.amount, withdrawalItemVO.amount) != 0 || !Intrinsics.areEqual(this.bankName, withdrawalItemVO.bankName)) {
            return false;
        }
        if (this.agencyCode != withdrawalItemVO.agencyCode) {
            int i8 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.accountCode != withdrawalItemVO.accountCode) {
            return false;
        }
        if (this.isLoading == withdrawalItemVO.isLoading) {
            return true;
        }
        int i10 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final WithdrawalItemVO copy(@JsonProperty("withdrawalCode") long withdrawalCode, @JsonProperty("requestDate") String requestDate, @JsonProperty("schedulingDate") String schedulingDate, @JsonProperty("amount") double amount, @JsonProperty("bankName") String bankName, @JsonProperty("agencyCode") long agencyCode, @JsonProperty("accountCode") long accountCode, @JsonProperty("loading") boolean isLoading) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(requestDate, "");
        Intrinsics.checkNotNullParameter(schedulingDate, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        WithdrawalItemVO withdrawalItemVO = new WithdrawalItemVO(withdrawalCode, requestDate, schedulingDate, amount, bankName, agencyCode, accountCode, isLoading);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return withdrawalItemVO;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isLoading;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.accountCode;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.agencyCode;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bankName;
        }
        throw null;
    }

    public final double component4() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.amount;
            int i4 = 70 / 0;
        } else {
            d = this.amount;
        }
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.schedulingDate;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.requestDate;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.withdrawalCode;
        if (i4 == 0) {
            int i5 = 78 / 0;
        }
        int i6 = i3 + 63;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ WithdrawalItemVO copy$default(WithdrawalItemVO withdrawalItemVO, long j, String str, String str2, double d, String str3, long j2, long j3, boolean z, int i, Object obj) {
        long j4;
        String str4;
        String str5;
        String str6;
        long j5;
        long j6;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                j4 = withdrawalItemVO.withdrawalCode;
                int i4 = 95 / 0;
            } else {
                j4 = withdrawalItemVO.withdrawalCode;
            }
        } else {
            j4 = j;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str4 = withdrawalItemVO.requestDate;
        } else {
            str4 = str;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                str5 = withdrawalItemVO.schedulingDate;
                int i8 = 11 / 0;
            } else {
                str5 = withdrawalItemVO.schedulingDate;
            }
        } else {
            str5 = str2;
        }
        double d2 = (i & 8) != 0 ? withdrawalItemVO.amount : d;
        if ((i & 16) != 0) {
            str6 = withdrawalItemVO.bankName;
            int i9 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        } else {
            str6 = str3;
        }
        if ((i & 32) != 0) {
            int i11 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 != 0) {
                long j7 = withdrawalItemVO.agencyCode;
                throw null;
            }
            j5 = withdrawalItemVO.agencyCode;
        } else {
            j5 = j2;
        }
        if ((i & 64) != 0) {
            int i12 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                j6 = withdrawalItemVO.accountCode;
                int i13 = 34 / 0;
            } else {
                j6 = withdrawalItemVO.accountCode;
            }
        } else {
            j6 = j3;
        }
        return withdrawalItemVO.copy(j4, str4, str5, d2, str6, j5, j6, (i & 128) != 0 ? withdrawalItemVO.isLoading : z);
    }
}
