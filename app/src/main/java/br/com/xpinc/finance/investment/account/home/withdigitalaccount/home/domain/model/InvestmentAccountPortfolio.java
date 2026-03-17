package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model;

import br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J`\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b)\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b+\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "", "", "balance", "balancePrefix", "totalFutureStatement", "totalFutureStatementPrefix", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "pendingFundsWithdrawals", "pendingTermsValue", "othersValue", "granteesValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBalance", "getBalancePrefix", "getTotalFutureStatement", "getTotalFutureStatementPrefix", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "getPendingFundsWithdrawals", "getPendingTermsValue", "getOthersValue", "getGranteesValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountPortfolio {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String balance;
    private final String balancePrefix;
    private final FutureStatementValue granteesValue;
    private final FutureStatementValue othersValue;
    private final FutureStatementValue pendingFundsWithdrawals;
    private final FutureStatementValue pendingTermsValue;
    private final String totalFutureStatement;
    private final String totalFutureStatementPrefix;

    public InvestmentAccountPortfolio(String str, String str2, String str3, String str4, FutureStatementValue futureStatementValue, FutureStatementValue futureStatementValue2, FutureStatementValue futureStatementValue3, FutureStatementValue futureStatementValue4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(futureStatementValue, "");
        Intrinsics.checkNotNullParameter(futureStatementValue2, "");
        Intrinsics.checkNotNullParameter(futureStatementValue3, "");
        Intrinsics.checkNotNullParameter(futureStatementValue4, "");
        this.balance = str;
        this.balancePrefix = str2;
        this.totalFutureStatement = str3;
        this.totalFutureStatementPrefix = str4;
        this.pendingFundsWithdrawals = futureStatementValue;
        this.pendingTermsValue = futureStatementValue2;
        this.othersValue = futureStatementValue3;
        this.granteesValue = futureStatementValue4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.balance;
        String str2 = this.balancePrefix;
        String str3 = this.totalFutureStatement;
        String str4 = this.totalFutureStatementPrefix;
        FutureStatementValue futureStatementValue = this.pendingFundsWithdrawals;
        FutureStatementValue futureStatementValue2 = this.pendingTermsValue;
        FutureStatementValue futureStatementValue3 = this.othersValue;
        FutureStatementValue futureStatementValue4 = this.granteesValue;
        StringBuilder sb = new StringBuilder("InvestmentAccountPortfolio(balance=");
        sb.append(str);
        sb.append(", balancePrefix=");
        sb.append(str2);
        sb.append(", totalFutureStatement=");
        sb.append(str3);
        sb.append(", totalFutureStatementPrefix=");
        sb.append(str4);
        sb.append(", pendingFundsWithdrawals=");
        sb.append(futureStatementValue);
        sb.append(", pendingTermsValue=");
        sb.append(futureStatementValue2);
        sb.append(", othersValue=");
        sb.append(futureStatementValue3);
        sb.append(", granteesValue=");
        sb.append(futureStatementValue4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.balance.hashCode() * 31) + this.balancePrefix.hashCode()) * 31) + this.totalFutureStatement.hashCode()) * 31) + this.totalFutureStatementPrefix.hashCode()) * 31) + this.pendingFundsWithdrawals.hashCode()) * 31) + this.pendingTermsValue.hashCode()) * 31) + this.othersValue.hashCode()) * 31) + this.granteesValue.hashCode();
        int i4 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return iHashCode;
    }

    public final String getTotalFutureStatementPrefix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.totalFutureStatementPrefix;
        }
        throw null;
    }

    public final String getTotalFutureStatement() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.totalFutureStatement;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final FutureStatementValue getPendingTermsValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.pendingTermsValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FutureStatementValue getPendingFundsWithdrawals() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.pendingFundsWithdrawals;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FutureStatementValue getOthersValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FutureStatementValue futureStatementValue = this.othersValue;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return futureStatementValue;
    }

    public final FutureStatementValue getGranteesValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FutureStatementValue futureStatementValue = this.granteesValue;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return futureStatementValue;
    }

    public final String getBalancePrefix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balancePrefix;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBalance() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.balance;
            int i4 = 24 / 0;
        } else {
            str = this.balance;
        }
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InvestmentAccountPortfolio)) {
            return false;
        }
        InvestmentAccountPortfolio investmentAccountPortfolio = (InvestmentAccountPortfolio) other;
        if (!Intrinsics.areEqual(this.balance, investmentAccountPortfolio.balance) || !Intrinsics.areEqual(this.balancePrefix, investmentAccountPortfolio.balancePrefix) || !Intrinsics.areEqual(this.totalFutureStatement, investmentAccountPortfolio.totalFutureStatement)) {
            return false;
        }
        if (Intrinsics.areEqual(this.totalFutureStatementPrefix, investmentAccountPortfolio.totalFutureStatementPrefix)) {
            return !(Intrinsics.areEqual(this.pendingFundsWithdrawals, investmentAccountPortfolio.pendingFundsWithdrawals) ^ true) && Intrinsics.areEqual(this.pendingTermsValue, investmentAccountPortfolio.pendingTermsValue) && !(Intrinsics.areEqual(this.othersValue, investmentAccountPortfolio.othersValue) ^ true) && Intrinsics.areEqual(this.granteesValue, investmentAccountPortfolio.granteesValue);
        }
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final InvestmentAccountPortfolio copy(String balance, String balancePrefix, String totalFutureStatement, String totalFutureStatementPrefix, FutureStatementValue pendingFundsWithdrawals, FutureStatementValue pendingTermsValue, FutureStatementValue othersValue, FutureStatementValue granteesValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(balance, "");
        Intrinsics.checkNotNullParameter(balancePrefix, "");
        Intrinsics.checkNotNullParameter(totalFutureStatement, "");
        Intrinsics.checkNotNullParameter(totalFutureStatementPrefix, "");
        Intrinsics.checkNotNullParameter(pendingFundsWithdrawals, "");
        Intrinsics.checkNotNullParameter(pendingTermsValue, "");
        Intrinsics.checkNotNullParameter(othersValue, "");
        Intrinsics.checkNotNullParameter(granteesValue, "");
        InvestmentAccountPortfolio investmentAccountPortfolio = new InvestmentAccountPortfolio(balance, balancePrefix, totalFutureStatement, totalFutureStatementPrefix, pendingFundsWithdrawals, pendingTermsValue, othersValue, granteesValue);
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
        return investmentAccountPortfolio;
    }

    public final FutureStatementValue component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.granteesValue;
        }
        throw null;
    }

    public final FutureStatementValue component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FutureStatementValue futureStatementValue = this.othersValue;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return futureStatementValue;
    }

    public final FutureStatementValue component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FutureStatementValue futureStatementValue = this.pendingTermsValue;
        int i4 = i2 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return futureStatementValue;
        }
        obj.hashCode();
        throw null;
    }

    public final FutureStatementValue component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FutureStatementValue futureStatementValue = this.pendingFundsWithdrawals;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return futureStatementValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.totalFutureStatementPrefix;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.totalFutureStatement;
            int i4 = 96 / 0;
        } else {
            str = this.totalFutureStatement;
        }
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balancePrefix;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balance;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestmentAccountPortfolio copy$default(InvestmentAccountPortfolio investmentAccountPortfolio, String str, String str2, String str3, String str4, FutureStatementValue futureStatementValue, FutureStatementValue futureStatementValue2, FutureStatementValue futureStatementValue3, FutureStatementValue futureStatementValue4, int i, Object obj) {
        FutureStatementValue futureStatementValue5;
        FutureStatementValue futureStatementValue6;
        FutureStatementValue futureStatementValue7;
        int i2 = 2 % 2;
        String str5 = (i & 1) != 0 ? investmentAccountPortfolio.balance : str;
        String str6 = (i & 2) != 0 ? investmentAccountPortfolio.balancePrefix : str2;
        String str7 = (i & 4) != 0 ? investmentAccountPortfolio.totalFutureStatement : str3;
        String str8 = (i & 8) != 0 ? investmentAccountPortfolio.totalFutureStatementPrefix : str4;
        if ((i & 16) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 37;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                futureStatementValue5 = investmentAccountPortfolio.pendingFundsWithdrawals;
                int i5 = 18 / 0;
            } else {
                futureStatementValue5 = investmentAccountPortfolio.pendingFundsWithdrawals;
            }
            int i6 = i3 + 7;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            futureStatementValue5 = futureStatementValue;
        }
        if ((i & 32) != 0) {
            int i8 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                futureStatementValue6 = investmentAccountPortfolio.pendingTermsValue;
                int i9 = 73 / 0;
            } else {
                futureStatementValue6 = investmentAccountPortfolio.pendingTermsValue;
            }
        } else {
            futureStatementValue6 = futureStatementValue2;
        }
        if ((i & 64) != 0) {
            futureStatementValue7 = investmentAccountPortfolio.othersValue;
            int i10 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            futureStatementValue7 = futureStatementValue3;
        }
        return investmentAccountPortfolio.copy(str5, str6, str7, str8, futureStatementValue5, futureStatementValue6, futureStatementValue7, (i & 128) != 0 ? investmentAccountPortfolio.granteesValue : futureStatementValue4);
    }
}
