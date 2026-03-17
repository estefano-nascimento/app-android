package br.com.xpinc.finance.service.core.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b$\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/UserXPBankAccountInfoResponse;", "", "", "bankName", "brokerName", "", "bankNumber", "brokerNumber", "branch", "bankAccount", "", "financeServicesEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/finance/service/core/model/UserXPBankAccountInfoResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getBankName", "getBrokerName", "I", "getBankNumber", "getBrokerNumber", "getBranch", "getBankAccount", "Z", "getFinanceServicesEnabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserXPBankAccountInfoResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String bankAccount;
    private final String bankName;
    private final int bankNumber;
    private final String branch;
    private final String brokerName;
    private final int brokerNumber;
    private final boolean financeServicesEnabled;

    public UserXPBankAccountInfoResponse(String str, String str2, int i, int i2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.bankName = str;
        this.brokerName = str2;
        this.bankNumber = i;
        this.brokerNumber = i2;
        this.branch = str3;
        this.bankAccount = str4;
        this.financeServicesEnabled = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bankName;
        String str2 = this.brokerName;
        int i2 = this.bankNumber;
        int i3 = this.brokerNumber;
        String str3 = this.branch;
        String str4 = this.bankAccount;
        boolean z = this.financeServicesEnabled;
        StringBuilder sb = new StringBuilder("UserXPBankAccountInfoResponse(bankName=");
        sb.append(str);
        sb.append(", brokerName=");
        sb.append(str2);
        sb.append(", bankNumber=");
        sb.append(i2);
        sb.append(", brokerNumber=");
        sb.append(i3);
        sb.append(", branch=");
        sb.append(str3);
        sb.append(", bankAccount=");
        sb.append(str4);
        sb.append(", financeServicesEnabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.bankName.hashCode() * 31) + this.brokerName.hashCode()) * 31) + this.bankNumber) * 31) + this.brokerNumber) * 31) + this.branch.hashCode()) * 31) + this.bankAccount.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.financeServicesEnabled);
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getFinanceServicesEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.financeServicesEnabled;
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return z;
    }

    public final int getBrokerNumber() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.brokerNumber;
        }
        throw null;
    }

    public final String getBrokerName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.brokerName;
        int i5 = i3 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.branch;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBankNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.bankNumber;
        int i6 = i3 + 7;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final String getBankAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bankAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof UserXPBankAccountInfoResponse)) {
            return false;
        }
        UserXPBankAccountInfoResponse userXPBankAccountInfoResponse = (UserXPBankAccountInfoResponse) other;
        if (!Intrinsics.areEqual(this.bankName, userXPBankAccountInfoResponse.bankName) || !Intrinsics.areEqual(this.brokerName, userXPBankAccountInfoResponse.brokerName) || this.bankNumber != userXPBankAccountInfoResponse.bankNumber) {
            return false;
        }
        if (this.brokerNumber != userXPBankAccountInfoResponse.brokerNumber) {
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.branch, userXPBankAccountInfoResponse.branch)) {
            int i6 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.bankAccount, userXPBankAccountInfoResponse.bankAccount)) {
            int i8 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i8 % 128;
            return i8 % 2 == 0;
        }
        if (this.financeServicesEnabled != userXPBankAccountInfoResponse.financeServicesEnabled) {
            return false;
        }
        int i9 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    public final UserXPBankAccountInfoResponse copy(String bankName, String brokerName, int bankNumber, int brokerNumber, String branch, String bankAccount, boolean financeServicesEnabled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(brokerName, "");
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(bankAccount, "");
        UserXPBankAccountInfoResponse userXPBankAccountInfoResponse = new UserXPBankAccountInfoResponse(bankName, brokerName, bankNumber, brokerNumber, branch, bankAccount, financeServicesEnabled);
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return userXPBankAccountInfoResponse;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.financeServicesEnabled;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankAccount;
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.branch;
            int i4 = 12 / 0;
        } else {
            str = this.branch;
        }
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.brokerNumber;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 59 / 0;
        }
        return i4;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bankNumber;
        int i6 = i2 + 79;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.brokerName;
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.bankName;
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        return str;
    }

    public static /* synthetic */ UserXPBankAccountInfoResponse copy$default(UserXPBankAccountInfoResponse userXPBankAccountInfoResponse, String str, String str2, int i, int i2, String str3, String str4, boolean z, int i3, Object obj) {
        String str5;
        boolean z2;
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 57;
        IsEnabledMessage = i6 % 128;
        String str6 = (i6 % 2 != 0 ? (i3 & 1) == 0 : (i3 & 1) == 0) ? str : userXPBankAccountInfoResponse.bankName;
        String str7 = (i3 & 2) != 0 ? userXPBankAccountInfoResponse.brokerName : str2;
        int i7 = (i3 & 4) != 0 ? userXPBankAccountInfoResponse.bankNumber : i;
        int i8 = (i3 & 8) != 0 ? userXPBankAccountInfoResponse.brokerNumber : i2;
        if ((i3 & 16) != 0) {
            int i9 = i5 + 57;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str5 = userXPBankAccountInfoResponse.branch;
        } else {
            str5 = str3;
        }
        String str8 = (i3 & 32) != 0 ? userXPBankAccountInfoResponse.bankAccount : str4;
        if ((i3 & 64) != 0) {
            int i11 = IsEnabledMessage + 101;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            z2 = userXPBankAccountInfoResponse.financeServicesEnabled;
        } else {
            z2 = z;
        }
        UserXPBankAccountInfoResponse userXPBankAccountInfoResponseCopy = userXPBankAccountInfoResponse.copy(str6, str7, i7, i8, str5, str8, z2);
        int i13 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i13 % 128;
        int i14 = i13 % 2;
        return userXPBankAccountInfoResponseCopy;
    }
}
