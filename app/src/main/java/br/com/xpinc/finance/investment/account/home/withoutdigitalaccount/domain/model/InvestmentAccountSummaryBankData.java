package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountSummaryBankData;", "", "", "name", "branch", "account", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountSummaryBankData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getBranch", "getAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountSummaryBankData {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String account;
    private final String branch;
    private final String name;

    public InvestmentAccountSummaryBankData(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.name = str;
        this.branch = str2;
        this.account = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.branch;
        String str3 = this.account;
        StringBuilder sb = new StringBuilder("InvestmentAccountSummaryBankData(name=");
        sb.append(str);
        sb.append(", branch=");
        sb.append(str2);
        sb.append(", account=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? (((r0 * 76) * this.branch.hashCode()) - 56) / this.account.hashCode() : (((this.name.hashCode() * 31) + this.branch.hashCode()) * 31) + this.account.hashCode();
    }

    public final String getName() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.name;
            int i4 = 83 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.branch;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 77;
            FlutterError = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(other instanceof InvestmentAccountSummaryBankData)) {
            int i6 = i3 + 115;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        InvestmentAccountSummaryBankData investmentAccountSummaryBankData = (InvestmentAccountSummaryBankData) other;
        if (!Intrinsics.areEqual(this.name, investmentAccountSummaryBankData.name) || !Intrinsics.areEqual(this.branch, investmentAccountSummaryBankData.branch)) {
            return false;
        }
        if (Intrinsics.areEqual(this.account, investmentAccountSummaryBankData.account)) {
            return true;
        }
        int i8 = FlutterError + 17;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final InvestmentAccountSummaryBankData copy(String name, String branch, String account) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(account, "");
        InvestmentAccountSummaryBankData investmentAccountSummaryBankData = new InvestmentAccountSummaryBankData(name, branch, account);
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountSummaryBankData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.branch;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.name;
            int i4 = 77 / 0;
        } else {
            str = this.name;
        }
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ InvestmentAccountSummaryBankData copy$default(InvestmentAccountSummaryBankData investmentAccountSummaryBankData, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 51;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = investmentAccountSummaryBankData.name;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 85;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = investmentAccountSummaryBankData.branch;
        }
        if ((i & 4) != 0) {
            str3 = investmentAccountSummaryBankData.account;
        }
        return investmentAccountSummaryBankData.copy(str, str2, str3);
    }
}
