package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountWithdrawals;", "", "", "withdrawalCode", "", "amount", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountSummaryBankData;", "bank", "requestDate", "<init>", "(JLjava/lang/String;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountSummaryBankData;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountSummaryBankData;", "component4", "copy", "(JLjava/lang/String;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountSummaryBankData;Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountWithdrawals;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getWithdrawalCode", "Ljava/lang/String;", "getAmount", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountSummaryBankData;", "getBank", "getRequestDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountWithdrawals {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String amount;
    private final InvestmentAccountSummaryBankData bank;
    private final String requestDate;
    private final long withdrawalCode;

    public InvestmentAccountWithdrawals(long j, String str, InvestmentAccountSummaryBankData investmentAccountSummaryBankData, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(investmentAccountSummaryBankData, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.withdrawalCode = j;
        this.amount = str;
        this.bank = investmentAccountSummaryBankData;
        this.requestDate = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.withdrawalCode;
        String str = this.amount;
        InvestmentAccountSummaryBankData investmentAccountSummaryBankData = this.bank;
        String str2 = this.requestDate;
        StringBuilder sb = new StringBuilder("InvestmentAccountWithdrawals(withdrawalCode=");
        sb.append(j);
        sb.append(", amount=");
        sb.append(str);
        sb.append(", bank=");
        sb.append(investmentAccountSummaryBankData);
        sb.append(", requestDate=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((UByte$$ExternalSyntheticBackport0.m(this.withdrawalCode) * 31) + this.amount.hashCode()) * 31) + this.bank.hashCode()) * 31) + this.requestDate.hashCode();
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final long getWithdrawalCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.withdrawalCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getRequestDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requestDate;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InvestmentAccountSummaryBankData getBank() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        InvestmentAccountSummaryBankData investmentAccountSummaryBankData = this.bank;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return investmentAccountSummaryBankData;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.amount;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 9;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InvestmentAccountWithdrawals)) {
            return false;
        }
        InvestmentAccountWithdrawals investmentAccountWithdrawals = (InvestmentAccountWithdrawals) other;
        if (this.withdrawalCode != investmentAccountWithdrawals.withdrawalCode) {
            int i4 = ColorUtilsCompanion + 69;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.amount, investmentAccountWithdrawals.amount) || !Intrinsics.areEqual(this.bank, investmentAccountWithdrawals.bank)) {
            return false;
        }
        if (Intrinsics.areEqual(this.requestDate, investmentAccountWithdrawals.requestDate)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 105;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final InvestmentAccountWithdrawals copy(long withdrawalCode, String amount, InvestmentAccountSummaryBankData bank, String requestDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(requestDate, "");
        InvestmentAccountWithdrawals investmentAccountWithdrawals = new InvestmentAccountWithdrawals(withdrawalCode, amount, bank, requestDate);
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountWithdrawals;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requestDate;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InvestmentAccountSummaryBankData component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        InvestmentAccountSummaryBankData investmentAccountSummaryBankData = this.bank;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return investmentAccountSummaryBankData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.amount;
        int i4 = i2 + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        long j = this.withdrawalCode;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public static /* synthetic */ InvestmentAccountWithdrawals copy$default(InvestmentAccountWithdrawals investmentAccountWithdrawals, long j, String str, InvestmentAccountSummaryBankData investmentAccountSummaryBankData, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            j = investmentAccountWithdrawals.withdrawalCode;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 119;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = investmentAccountWithdrawals.amount;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            investmentAccountSummaryBankData = investmentAccountWithdrawals.bank;
        }
        InvestmentAccountSummaryBankData investmentAccountSummaryBankData2 = investmentAccountSummaryBankData;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = investmentAccountWithdrawals.requestDate;
        }
        return investmentAccountWithdrawals.copy(j2, str3, investmentAccountSummaryBankData2, str2);
    }
}
