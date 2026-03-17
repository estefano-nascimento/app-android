package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJj\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b*\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010\u0011R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b\f\u0010\u001aR\u001a\u0010\r\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b\r\u0010\u001a"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/UserBankAccountResponse;", "", "", "bankName", "bankCode", "branch", "account", "accountDescription", "Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;", "accountType", "accountTypeDescription", "", "isValidAccount", "isDefaultAccount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;", "component7", "component8", "()Z", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;Ljava/lang/String;ZZ)Lbr/com/xpinc/finance/transference/service/model/UserBankAccountResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBankName", "getBankCode", "getBranch", "getAccount", "getAccountDescription", "Lbr/com/xpinc/finance/transference/service/model/AccountTypeResponse;", "getAccountType", "getAccountTypeDescription", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserBankAccountResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String account;
    private final String accountDescription;
    private final AccountTypeResponse accountType;
    private final String accountTypeDescription;
    private final String bankCode;
    private final String bankName;
    private final String branch;
    private final boolean isDefaultAccount;
    private final boolean isValidAccount;

    public UserBankAccountResponse(String str, String str2, String str3, String str4, String str5, AccountTypeResponse accountTypeResponse, String str6, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(accountTypeResponse, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.bankName = str;
        this.bankCode = str2;
        this.branch = str3;
        this.account = str4;
        this.accountDescription = str5;
        this.accountType = accountTypeResponse;
        this.accountTypeDescription = str6;
        this.isValidAccount = z;
        this.isDefaultAccount = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bankName;
        String str2 = this.bankCode;
        String str3 = this.branch;
        String str4 = this.account;
        String str5 = this.accountDescription;
        AccountTypeResponse accountTypeResponse = this.accountType;
        String str6 = this.accountTypeDescription;
        boolean z = this.isValidAccount;
        boolean z2 = this.isDefaultAccount;
        StringBuilder sb = new StringBuilder("UserBankAccountResponse(bankName=");
        sb.append(str);
        sb.append(", bankCode=");
        sb.append(str2);
        sb.append(", branch=");
        sb.append(str3);
        sb.append(", account=");
        sb.append(str4);
        sb.append(", accountDescription=");
        sb.append(str5);
        sb.append(", accountType=");
        sb.append(accountTypeResponse);
        sb.append(", accountTypeDescription=");
        sb.append(str6);
        sb.append(", isValidAccount=");
        sb.append(z);
        sb.append(", isDefaultAccount=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isValidAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isValidAccount;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean isDefaultAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isDefaultAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((this.bankName.hashCode() * 31) + this.bankCode.hashCode()) * 31) + this.branch.hashCode()) * 31) + this.account.hashCode()) * 31) + this.accountDescription.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.accountTypeDescription.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isValidAccount)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDefaultAccount);
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.branch;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBankCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccountTypeDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accountTypeDescription;
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AccountTypeResponse getAccountType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccountDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.accountDescription;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.account;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserBankAccountResponse)) {
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        UserBankAccountResponse userBankAccountResponse = (UserBankAccountResponse) other;
        if (!Intrinsics.areEqual(this.bankName, userBankAccountResponse.bankName)) {
            int i4 = ColorUtilsCompanion + 103;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.bankCode, userBankAccountResponse.bankCode)) {
            int i5 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.branch, userBankAccountResponse.branch)) {
            int i6 = IsEnabledMessage + 101;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.account, userBankAccountResponse.account)) {
            int i7 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.accountDescription, userBankAccountResponse.accountDescription)) {
            int i9 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.accountType != userBankAccountResponse.accountType) {
            int i11 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.accountTypeDescription, userBankAccountResponse.accountTypeDescription)) {
            return false;
        }
        if (this.isValidAccount != userBankAccountResponse.isValidAccount) {
            int i13 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (this.isDefaultAccount == userBankAccountResponse.isDefaultAccount) {
            return true;
        }
        int i15 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i15 % 128;
        return i15 % 2 == 0;
    }

    public final UserBankAccountResponse copy(String bankName, String bankCode, String branch, String account, String accountDescription, AccountTypeResponse accountType, String accountTypeDescription, boolean isValidAccount, boolean isDefaultAccount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(bankCode, "");
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(accountDescription, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        Intrinsics.checkNotNullParameter(accountTypeDescription, "");
        UserBankAccountResponse userBankAccountResponse = new UserBankAccountResponse(bankName, bankCode, branch, account, accountDescription, accountType, accountTypeDescription, isValidAccount, isDefaultAccount);
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userBankAccountResponse;
    }

    public final boolean component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isDefaultAccount;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return z;
    }

    public final boolean component8() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            z = this.isValidAccount;
            int i4 = 29 / 0;
        } else {
            z = this.isValidAccount;
        }
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accountTypeDescription;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AccountTypeResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AccountTypeResponse accountTypeResponse = this.accountType;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return accountTypeResponse;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.accountDescription;
        int i4 = i2 + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.branch;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankCode;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ UserBankAccountResponse copy$default(UserBankAccountResponse userBankAccountResponse, String str, String str2, String str3, String str4, String str5, AccountTypeResponse accountTypeResponse, String str6, boolean z, boolean z2, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        AccountTypeResponse accountTypeResponse2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                str7 = userBankAccountResponse.bankName;
                int i4 = 63 / 0;
            } else {
                str7 = userBankAccountResponse.bankName;
            }
        } else {
            str7 = str;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 63;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            if (i5 % 2 != 0) {
                String str11 = userBankAccountResponse.bankCode;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str8 = userBankAccountResponse.bankCode;
            int i7 = i6 + 55;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 3 / 5;
            }
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            int i9 = ColorUtilsCompanion + 79;
            int i10 = i9 % 128;
            IsEnabledMessage = i10;
            int i11 = i9 % 2;
            str9 = userBankAccountResponse.branch;
            int i12 = i10 + 85;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
        } else {
            str9 = str3;
        }
        String str12 = (i & 8) != 0 ? userBankAccountResponse.account : str4;
        if ((i & 16) != 0) {
            int i14 = IsEnabledMessage + 25;
            int i15 = i14 % 128;
            ColorUtilsCompanion = i15;
            int i16 = i14 % 2;
            str10 = userBankAccountResponse.accountDescription;
            int i17 = i15 + 3;
            IsEnabledMessage = i17 % 128;
            int i18 = i17 % 2;
        } else {
            str10 = str5;
        }
        if ((i & 32) != 0) {
            int i19 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i19 % 128;
            int i20 = i19 % 2;
            accountTypeResponse2 = userBankAccountResponse.accountType;
        } else {
            accountTypeResponse2 = accountTypeResponse;
        }
        return userBankAccountResponse.copy(str7, str8, str9, str12, str10, accountTypeResponse2, (i & 64) != 0 ? userBankAccountResponse.accountTypeDescription : str6, (i & 128) != 0 ? userBankAccountResponse.isValidAccount : z, (i & 256) != 0 ? userBankAccountResponse.isDefaultAccount : z2);
    }
}
