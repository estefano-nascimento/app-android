package br.com.xpinc.finance.transference.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/WithdrawalTransactions;", "", "", "date", "", "Lbr/com/xpinc/finance/transference/service/model/Withdrawals;", "schedules", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/transference/service/model/WithdrawalTransactions;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "Ljava/util/List;", "getSchedules"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalTransactions {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String date;
    private final List<Withdrawals> schedules;

    public WithdrawalTransactions(String str, List<Withdrawals> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.date = str;
        this.schedules = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        List<Withdrawals> list = this.schedules;
        StringBuilder sb = new StringBuilder("WithdrawalTransactions(date=");
        sb.append(str);
        sb.append(", schedules=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.date.hashCode();
        return i3 == 0 ? (iHashCode * 60) % this.schedules.hashCode() : (iHashCode * 31) + this.schedules.hashCode();
    }

    public final List<Withdrawals> getSchedules() {
        List<Withdrawals> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            list = this.schedules;
            int i4 = 35 / 0;
        } else {
            list = this.schedules;
        }
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 121;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof WithdrawalTransactions)) {
            return false;
        }
        WithdrawalTransactions withdrawalTransactions = (WithdrawalTransactions) other;
        if (!Intrinsics.areEqual(this.date, withdrawalTransactions.date)) {
            return false;
        }
        if (Intrinsics.areEqual(this.schedules, withdrawalTransactions.schedules)) {
            return true;
        }
        int i6 = ColorUtils + 105;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final WithdrawalTransactions copy(String date, List<Withdrawals> schedules) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(schedules, "");
        WithdrawalTransactions withdrawalTransactions = new WithdrawalTransactions(date, schedules);
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return withdrawalTransactions;
        }
        throw null;
    }

    public final List<Withdrawals> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<Withdrawals> list = this.schedules;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WithdrawalTransactions copy$default(WithdrawalTransactions withdrawalTransactions, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = withdrawalTransactions.date;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            list = withdrawalTransactions.schedules;
            if (i6 == 0) {
                int i7 = 73 / 0;
            }
        }
        return withdrawalTransactions.copy(str, list);
    }
}
