package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "", "", "total", "", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountWithdrawalTransactions;", "transactions", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTotal", "Ljava/util/List;", "getTransactions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountFutureWithdrawal {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String total;
    private final List<InvestmentAccountWithdrawalTransactions> transactions;

    public InvestmentAccountFutureWithdrawal(String str, List<InvestmentAccountWithdrawalTransactions> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.total = str;
        this.transactions = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.total;
        List<InvestmentAccountWithdrawalTransactions> list = this.transactions;
        StringBuilder sb = new StringBuilder("InvestmentAccountFutureWithdrawal(total=");
        sb.append(str);
        sb.append(", transactions=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.total.hashCode() * 31) + this.transactions.hashCode();
        int i4 = FlutterError + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final List<InvestmentAccountWithdrawalTransactions> getTransactions() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<InvestmentAccountWithdrawalTransactions> list = this.transactions;
        int i4 = i3 + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final String getTotal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.total;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 29;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof InvestmentAccountFutureWithdrawal)) {
            int i8 = i2 + 121;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.total, ((InvestmentAccountFutureWithdrawal) other).total)) {
            if (!(!Intrinsics.areEqual(this.transactions, r6.transactions))) {
                return true;
            }
            int i10 = IsEnabledMessageCompanion + 109;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        int i12 = FlutterError + 39;
        int i13 = i12 % 128;
        IsEnabledMessageCompanion = i13;
        int i14 = i12 % 2;
        int i15 = i13 + 109;
        FlutterError = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    public final InvestmentAccountFutureWithdrawal copy(String total, List<InvestmentAccountWithdrawalTransactions> transactions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(total, "");
        Intrinsics.checkNotNullParameter(transactions, "");
        InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal = new InvestmentAccountFutureWithdrawal(total, transactions);
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountFutureWithdrawal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<InvestmentAccountWithdrawalTransactions> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<InvestmentAccountWithdrawalTransactions> list = this.transactions;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.total;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvestmentAccountFutureWithdrawal copy$default(InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 17;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = investmentAccountFutureWithdrawal.total;
        }
        if ((i & 2) != 0) {
            list = investmentAccountFutureWithdrawal.transactions;
            int i5 = FlutterError + 101;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return investmentAccountFutureWithdrawal.copy(str, list);
    }
}
