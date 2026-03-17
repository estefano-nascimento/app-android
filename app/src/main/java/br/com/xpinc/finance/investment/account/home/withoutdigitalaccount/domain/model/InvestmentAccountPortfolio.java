package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J`\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b)\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b+\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "", "", "balance", "balancePrefix", "totalFutureStatement", "totalFutureStatementPrefix", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "pendingFundsWithdrawals", "pendingTermsValue", "othersValue", "granteesValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBalance", "getBalancePrefix", "getTotalFutureStatement", "getTotalFutureStatementPrefix", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "getPendingFundsWithdrawals", "getPendingTermsValue", "getOthersValue", "getGranteesValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountPortfolio {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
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
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.balance.hashCode() * 31) + this.balancePrefix.hashCode()) * 31) + this.totalFutureStatement.hashCode()) * 31) + this.totalFutureStatementPrefix.hashCode()) * 31) + this.pendingFundsWithdrawals.hashCode()) * 31) + this.pendingTermsValue.hashCode()) * 31) + this.othersValue.hashCode()) * 31) + this.granteesValue.hashCode();
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTotalFutureStatementPrefix() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.totalFutureStatementPrefix;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTotalFutureStatement() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.totalFutureStatement;
            int i4 = 67 / 0;
        } else {
            str = this.totalFutureStatement;
        }
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FutureStatementValue getPendingTermsValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        FutureStatementValue futureStatementValue = this.pendingTermsValue;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return futureStatementValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FutureStatementValue getPendingFundsWithdrawals() {
        FutureStatementValue futureStatementValue;
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            futureStatementValue = this.pendingFundsWithdrawals;
            int i4 = 36 / 0;
        } else {
            futureStatementValue = this.pendingFundsWithdrawals;
        }
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return futureStatementValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FutureStatementValue getOthersValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FutureStatementValue futureStatementValue = this.othersValue;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return futureStatementValue;
    }

    public final FutureStatementValue getGranteesValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        FutureStatementValue futureStatementValue = this.granteesValue;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return futureStatementValue;
    }

    public final String getBalancePrefix() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.balancePrefix;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.balance;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentAccountPortfolio)) {
            return false;
        }
        InvestmentAccountPortfolio investmentAccountPortfolio = (InvestmentAccountPortfolio) other;
        if (!Intrinsics.areEqual(this.balance, investmentAccountPortfolio.balance)) {
            int i3 = FlutterError + 105;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.balancePrefix, investmentAccountPortfolio.balancePrefix)) {
            int i4 = ColorUtils + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.totalFutureStatement, investmentAccountPortfolio.totalFutureStatement)) {
            int i6 = FlutterError + 27;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.totalFutureStatementPrefix, investmentAccountPortfolio.totalFutureStatementPrefix)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.pendingFundsWithdrawals, investmentAccountPortfolio.pendingFundsWithdrawals)) {
            int i8 = FlutterError + 11;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.pendingTermsValue, investmentAccountPortfolio.pendingTermsValue) || !Intrinsics.areEqual(this.othersValue, investmentAccountPortfolio.othersValue)) {
            return false;
        }
        if (Intrinsics.areEqual(this.granteesValue, investmentAccountPortfolio.granteesValue)) {
            return true;
        }
        int i10 = ColorUtils + 119;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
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
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountPortfolio;
    }

    public final FutureStatementValue component8() {
        FutureStatementValue futureStatementValue;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            futureStatementValue = this.granteesValue;
            int i4 = 63 / 0;
        } else {
            futureStatementValue = this.granteesValue;
        }
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return futureStatementValue;
        }
        throw null;
    }

    public final FutureStatementValue component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FutureStatementValue futureStatementValue = this.othersValue;
        int i4 = i2 + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return futureStatementValue;
    }

    public final FutureStatementValue component6() {
        FutureStatementValue futureStatementValue;
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            futureStatementValue = this.pendingTermsValue;
            int i4 = 31 / 0;
        } else {
            futureStatementValue = this.pendingTermsValue;
        }
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return futureStatementValue;
        }
        throw null;
    }

    public final FutureStatementValue component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FutureStatementValue futureStatementValue = this.pendingFundsWithdrawals;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return futureStatementValue;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.totalFutureStatementPrefix;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.totalFutureStatement;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.balancePrefix;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.balance;
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return str;
    }

    public static /* synthetic */ InvestmentAccountPortfolio copy$default(InvestmentAccountPortfolio investmentAccountPortfolio, String str, String str2, String str3, String str4, FutureStatementValue futureStatementValue, FutureStatementValue futureStatementValue2, FutureStatementValue futureStatementValue3, FutureStatementValue futureStatementValue4, int i, Object obj) {
        String str5;
        FutureStatementValue futureStatementValue5;
        FutureStatementValue futureStatementValue6;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 55;
        int i4 = i3 % 128;
        FlutterError = i4;
        String str6 = (i3 % 2 == 0 || (i & 1) == 0) ? str : investmentAccountPortfolio.balance;
        String str7 = (i & 2) != 0 ? investmentAccountPortfolio.balancePrefix : str2;
        String str8 = (i & 4) != 0 ? investmentAccountPortfolio.totalFutureStatement : str3;
        if ((i & 8) != 0) {
            int i5 = i4 + 111;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str9 = investmentAccountPortfolio.totalFutureStatementPrefix;
                throw null;
            }
            str5 = investmentAccountPortfolio.totalFutureStatementPrefix;
        } else {
            str5 = str4;
        }
        if ((i & 16) != 0) {
            int i6 = ColorUtils + 95;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                FutureStatementValue futureStatementValue7 = investmentAccountPortfolio.pendingFundsWithdrawals;
                throw null;
            }
            futureStatementValue5 = investmentAccountPortfolio.pendingFundsWithdrawals;
        } else {
            futureStatementValue5 = futureStatementValue;
        }
        if ((i & 32) != 0) {
            int i7 = ColorUtils + 87;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                FutureStatementValue futureStatementValue8 = investmentAccountPortfolio.pendingTermsValue;
                throw null;
            }
            futureStatementValue6 = investmentAccountPortfolio.pendingTermsValue;
        } else {
            futureStatementValue6 = futureStatementValue2;
        }
        return investmentAccountPortfolio.copy(str6, str7, str8, str5, futureStatementValue5, futureStatementValue6, (i & 64) != 0 ? investmentAccountPortfolio.othersValue : futureStatementValue3, (i & 128) != 0 ? investmentAccountPortfolio.granteesValue : futureStatementValue4);
    }
}
