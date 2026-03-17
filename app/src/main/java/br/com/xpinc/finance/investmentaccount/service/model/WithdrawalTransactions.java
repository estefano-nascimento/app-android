package br.com.xpinc.finance.investmentaccount.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/investmentaccount/service/model/WithdrawalTransactions;", "", "", "date", "", "Lbr/com/xpinc/finance/investmentaccount/service/model/Withdrawals;", "schedules", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/investmentaccount/service/model/WithdrawalTransactions;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "Ljava/util/List;", "getSchedules"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalTransactions {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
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
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 13 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.date.hashCode();
        return i3 != 0 ? (iHashCode % 125) % this.schedules.hashCode() : (iHashCode * 31) + this.schedules.hashCode();
    }

    public final List<Withdrawals> getSchedules() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.schedules;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 13;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof WithdrawalTransactions)) {
            int i8 = i4 + 27;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        WithdrawalTransactions withdrawalTransactions = (WithdrawalTransactions) other;
        if (Intrinsics.areEqual(this.date, withdrawalTransactions.date)) {
            return Intrinsics.areEqual(this.schedules, withdrawalTransactions.schedules);
        }
        int i10 = FlutterError + 81;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final WithdrawalTransactions copy(String date, List<Withdrawals> schedules) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(schedules, "");
        WithdrawalTransactions withdrawalTransactions = new WithdrawalTransactions(date, schedules);
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return withdrawalTransactions;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Withdrawals> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<Withdrawals> list = this.schedules;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.date;
            int i4 = 30 / 0;
        } else {
            str = this.date;
        }
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WithdrawalTransactions copy$default(WithdrawalTransactions withdrawalTransactions, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 1;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str2 = withdrawalTransactions.date;
                obj2.hashCode();
                throw null;
            }
            str = withdrawalTransactions.date;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 89;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            if (i4 % 2 != 0) {
                List<Withdrawals> list2 = withdrawalTransactions.schedules;
                throw null;
            }
            list = withdrawalTransactions.schedules;
            int i6 = i5 + 105;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return withdrawalTransactions.copy(str, list);
    }
}
