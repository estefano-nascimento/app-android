package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model;

import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "", "", "name", "", "balance", "<init>", "(Ljava/lang/String;D)V", "getBalanceInMoneyFormat", "()Ljava/lang/String;", "component1", "component2", "()D", "copy", "(Ljava/lang/String;D)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "D", "getBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Account {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final double balance;
    private final String name;

    public Account(String str, double d) {
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
        this.balance = d;
    }

    public final String getBalanceInMoneyFormat() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        String strIsEnabledMessage = FinanceCurrencyExtKt.IsEnabledMessage(this.balance, null, null, 3);
        int i4 = IsEnabledMessage + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        double d = this.balance;
        StringBuilder sb = new StringBuilder("Account(name=");
        sb.append(str);
        sb.append(", balance=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 91 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.name.hashCode() * 59) >> UByte$$ExternalSyntheticBackport0.m(this.balance) : (this.name.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.balance);
        int i3 = IsEnabledMessage + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getBalance() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.balance;
            int i4 = 41 / 0;
        } else {
            d = this.balance;
        }
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            int i5 = i3 + 37;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Account account = (Account) other;
        if (Intrinsics.areEqual(this.name, account.name)) {
            return Double.compare(this.balance, account.balance) == 0;
        }
        int i7 = IsEnabledMessage;
        int i8 = i7 + 1;
        FlutterError = i8 % 128;
        boolean z = i8 % 2 == 0;
        int i9 = i7 + 71;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final Account copy(String name, double balance) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Account account = new Account(name, balance);
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return account;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.balance;
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ Account copy$default(Account account, String str, double d, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 83;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                String str2 = account.name;
                throw null;
            }
            str = account.name;
        }
        if ((i & 2) != 0) {
            d = account.balance;
        }
        Account accountCopy = account.copy(str, d);
        int i4 = FlutterError + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return accountCopy;
    }
}
