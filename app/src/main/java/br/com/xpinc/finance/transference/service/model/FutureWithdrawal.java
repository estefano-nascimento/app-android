package br.com.xpinc.finance.transference.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/FutureWithdrawal;", "", "", "total", "", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalTransactions;", "transactions", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/transference/service/model/FutureWithdrawal;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTotal", "Ljava/util/List;", "getTransactions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FutureWithdrawal {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String total;
    private final List<WithdrawalTransactions> transactions;

    public FutureWithdrawal(String str, List<WithdrawalTransactions> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.total = str;
        this.transactions = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.total;
        List<WithdrawalTransactions> list = this.transactions;
        StringBuilder sb = new StringBuilder("FutureWithdrawal(total=");
        sb.append(str);
        sb.append(", transactions=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.total.hashCode();
        return i3 == 0 ? (iHashCode / 48) << this.transactions.hashCode() : (iHashCode * 31) + this.transactions.hashCode();
    }

    public final List<WithdrawalTransactions> getTransactions() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<WithdrawalTransactions> list = this.transactions;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTotal() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.total;
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (other instanceof FutureWithdrawal) {
            FutureWithdrawal futureWithdrawal = (FutureWithdrawal) other;
            return ((Intrinsics.areEqual(this.total, futureWithdrawal.total) ^ true) || (Intrinsics.areEqual(this.transactions, futureWithdrawal.transactions) ^ true)) ? false : true;
        }
        int i6 = i2 + 123;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final FutureWithdrawal copy(String total, List<WithdrawalTransactions> transactions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(total, "");
        Intrinsics.checkNotNullParameter(transactions, "");
        FutureWithdrawal futureWithdrawal = new FutureWithdrawal(total, transactions);
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return futureWithdrawal;
        }
        throw null;
    }

    public final List<WithdrawalTransactions> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<WithdrawalTransactions> list = this.transactions;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.total;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FutureWithdrawal copy$default(FutureWithdrawal futureWithdrawal, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = futureWithdrawal.total;
        }
        if ((i & 2) != 0) {
            list = futureWithdrawal.transactions;
            int i5 = ColorUtils + 7;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return futureWithdrawal.copy(str, list);
    }
}
