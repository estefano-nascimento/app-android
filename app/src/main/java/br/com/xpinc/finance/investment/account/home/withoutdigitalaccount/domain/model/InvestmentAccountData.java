package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J`\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b+\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0018R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u001aR\u001a\u0010\r\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "", "", "branch", "bankAccount", "bank", "", "showDigitalAccountOffer", "balance", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatement;", "futureStatement", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "futureWithdrawal", "isEligibleForDebitCard", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatement;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatement;", "component7", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatement;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;Z)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBranch", "getBankAccount", "getBank", "Z", "getShowDigitalAccountOffer", "getBalance", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatement;", "getFutureStatement", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "getFutureWithdrawal"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountData {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String balance;
    private final String bank;
    private final String bankAccount;
    private final String branch;
    private final InvestmentAccountFutureStatement futureStatement;
    private final InvestmentAccountFutureWithdrawal futureWithdrawal;
    private final boolean isEligibleForDebitCard;
    private final boolean showDigitalAccountOffer;

    public InvestmentAccountData(String str, String str2, String str3, boolean z, String str4, InvestmentAccountFutureStatement investmentAccountFutureStatement, InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(investmentAccountFutureStatement, "");
        Intrinsics.checkNotNullParameter(investmentAccountFutureWithdrawal, "");
        this.branch = str;
        this.bankAccount = str2;
        this.bank = str3;
        this.showDigitalAccountOffer = z;
        this.balance = str4;
        this.futureStatement = investmentAccountFutureStatement;
        this.futureWithdrawal = investmentAccountFutureWithdrawal;
        this.isEligibleForDebitCard = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.branch;
        String str2 = this.bankAccount;
        String str3 = this.bank;
        boolean z = this.showDigitalAccountOffer;
        String str4 = this.balance;
        InvestmentAccountFutureStatement investmentAccountFutureStatement = this.futureStatement;
        InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal = this.futureWithdrawal;
        boolean z2 = this.isEligibleForDebitCard;
        StringBuilder sb = new StringBuilder("InvestmentAccountData(branch=");
        sb.append(str);
        sb.append(", bankAccount=");
        sb.append(str2);
        sb.append(", bank=");
        sb.append(str3);
        sb.append(", showDigitalAccountOffer=");
        sb.append(z);
        sb.append(", balance=");
        sb.append(str4);
        sb.append(", futureStatement=");
        sb.append(investmentAccountFutureStatement);
        sb.append(", futureWithdrawal=");
        sb.append(investmentAccountFutureWithdrawal);
        sb.append(", isEligibleForDebitCard=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return string;
    }

    public final boolean isEligibleForDebitCard() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isEligibleForDebitCard;
            int i4 = 15 / 0;
        } else {
            z = this.isEligibleForDebitCard;
        }
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.branch.hashCode() * 31) + this.bankAccount.hashCode()) * 31) + this.bank.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showDigitalAccountOffer)) * 31) + this.balance.hashCode()) * 31) + this.futureStatement.hashCode()) * 31) + this.futureWithdrawal.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEligibleForDebitCard);
        int i4 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return iHashCode;
    }

    public final boolean getShowDigitalAccountOffer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.showDigitalAccountOffer;
        int i4 = i3 + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final InvestmentAccountFutureWithdrawal getFutureWithdrawal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.futureWithdrawal;
        }
        throw null;
    }

    public final InvestmentAccountFutureStatement getFutureStatement() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        InvestmentAccountFutureStatement investmentAccountFutureStatement = this.futureStatement;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return investmentAccountFutureStatement;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.branch;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getBankAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.bankAccount;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bank;
        }
        throw null;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.balance;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentAccountData)) {
            return false;
        }
        InvestmentAccountData investmentAccountData = (InvestmentAccountData) other;
        if (!Intrinsics.areEqual(this.branch, investmentAccountData.branch) || !Intrinsics.areEqual(this.bankAccount, investmentAccountData.bankAccount) || !Intrinsics.areEqual(this.bank, investmentAccountData.bank)) {
            return false;
        }
        if (this.showDigitalAccountOffer != investmentAccountData.showDigitalAccountOffer) {
            int i2 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.balance, investmentAccountData.balance)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.futureStatement, investmentAccountData.futureStatement)) {
            int i3 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.futureWithdrawal, investmentAccountData.futureWithdrawal)) {
            int i5 = IsEnabledMessage + 39;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (this.isEligibleForDebitCard != investmentAccountData.isEligibleForDebitCard) {
            return false;
        }
        int i6 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final InvestmentAccountData copy(String branch, String bankAccount, String bank, boolean showDigitalAccountOffer, String balance, InvestmentAccountFutureStatement futureStatement, InvestmentAccountFutureWithdrawal futureWithdrawal, boolean isEligibleForDebitCard) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(bankAccount, "");
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(balance, "");
        Intrinsics.checkNotNullParameter(futureStatement, "");
        Intrinsics.checkNotNullParameter(futureWithdrawal, "");
        InvestmentAccountData investmentAccountData = new InvestmentAccountData(branch, bankAccount, bank, showDigitalAccountOffer, balance, futureStatement, futureWithdrawal, isEligibleForDebitCard);
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountData;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isEligibleForDebitCard;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final InvestmentAccountFutureWithdrawal component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal = this.futureWithdrawal;
        int i5 = i2 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return investmentAccountFutureWithdrawal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InvestmentAccountFutureStatement component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InvestmentAccountFutureStatement investmentAccountFutureStatement = this.futureStatement;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return investmentAccountFutureStatement;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.balance;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showDigitalAccountOffer;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.bank;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.bankAccount;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.branch;
        int i4 = i2 + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ InvestmentAccountData copy$default(InvestmentAccountData investmentAccountData, String str, String str2, String str3, boolean z, String str4, InvestmentAccountFutureStatement investmentAccountFutureStatement, InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal, boolean z2, int i, Object obj) {
        String str5;
        boolean z3;
        String str6;
        int i2 = 2 % 2;
        String str7 = (i & 1) != 0 ? investmentAccountData.branch : str;
        String str8 = (i & 2) != 0 ? investmentAccountData.bankAccount : str2;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                String str9 = investmentAccountData.bank;
                throw null;
            }
            str5 = investmentAccountData.bank;
            int i5 = i3 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str5 = str3;
        }
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage;
            int i8 = i7 + 91;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            z3 = investmentAccountData.showDigitalAccountOffer;
            int i10 = i7 + 87;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            z3 = z;
        }
        if ((i & 16) != 0) {
            int i12 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 == 0) {
                String str10 = investmentAccountData.balance;
                obj2.hashCode();
                throw null;
            }
            str6 = investmentAccountData.balance;
        } else {
            str6 = str4;
        }
        return investmentAccountData.copy(str7, str8, str5, z3, str6, (i & 32) != 0 ? investmentAccountData.futureStatement : investmentAccountFutureStatement, (i & 64) != 0 ? investmentAccountData.futureWithdrawal : investmentAccountFutureWithdrawal, (i & 128) != 0 ? investmentAccountData.isEligibleForDebitCard : z2);
    }
}
