package br.com.xpinc.finance.digitalaccount.home.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;", "", "", "prefix", "balance", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPrefix", "getBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FutureEntriesBalance {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String balance;
    private final String prefix;

    public FutureEntriesBalance(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.prefix = str;
        this.balance = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.prefix;
        String str2 = this.balance;
        StringBuilder sb = new StringBuilder("FutureEntriesBalance(prefix=");
        sb.append(str);
        sb.append(", balance=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.prefix.hashCode() * 31) + this.balance.hashCode();
        int i4 = IsEnabledMessageCompanion + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return iHashCode;
    }

    public final String getPrefix() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.prefix;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.balance;
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof FutureEntriesBalance)) {
            return false;
        }
        FutureEntriesBalance futureEntriesBalance = (FutureEntriesBalance) other;
        if (Intrinsics.areEqual(this.prefix, futureEntriesBalance.prefix)) {
            return Intrinsics.areEqual(this.balance, futureEntriesBalance.balance);
        }
        int i6 = IsEnabledMessageCompanion + 17;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final FutureEntriesBalance copy(String prefix, String balance) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(prefix, "");
        Intrinsics.checkNotNullParameter(balance, "");
        FutureEntriesBalance futureEntriesBalance = new FutureEntriesBalance(prefix, balance);
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return futureEntriesBalance;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balance;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.prefix;
        int i4 = i3 + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return str;
    }

    public static /* synthetic */ FutureEntriesBalance copy$default(FutureEntriesBalance futureEntriesBalance, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 21;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = futureEntriesBalance.prefix;
        }
        if ((i & 2) != 0) {
            str2 = futureEntriesBalance.balance;
        }
        return futureEntriesBalance.copy(str, str2);
    }
}
