package br.com.xpinc.mobile.commons.session.balanceprovider.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "", "", "prefix", "amount", "amountFormatted", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPrefix", "getAmount", "getAmountFormatted"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountBalance {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String amount;
    private final String amountFormatted;
    private final String prefix;

    public AccountBalance(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.prefix = str;
        this.amount = str2;
        this.amountFormatted = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.prefix;
        String str2 = this.amount;
        String str3 = this.amountFormatted;
        StringBuilder sb = new StringBuilder("AccountBalance(prefix=");
        sb.append(str);
        sb.append(", amount=");
        sb.append(str2);
        sb.append(", amountFormatted=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.prefix.hashCode();
        return i3 != 0 ? (((iHashCode - 67) << this.amount.hashCode()) / 61) % this.amountFormatted.hashCode() : (((iHashCode * 31) + this.amount.hashCode()) * 31) + this.amountFormatted.hashCode();
    }

    public final String getPrefix() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.prefix;
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return str;
    }

    public final String getAmountFormatted() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.amountFormatted;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        Object obj = null;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 91;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 67;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof AccountBalance)) {
            int i6 = IsEnabledMessageCompanion + 21;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        AccountBalance accountBalance = (AccountBalance) other;
        if (!Intrinsics.areEqual(this.prefix, accountBalance.prefix) || !Intrinsics.areEqual(this.amount, accountBalance.amount)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.amountFormatted, accountBalance.amountFormatted)) {
            int i8 = IsEnabledMessageCompanion + 3;
            FlutterError = i8 % 128;
            return i8 % 2 == 0;
        }
        int i9 = IsEnabledMessageCompanion + 53;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    public final AccountBalance copy(String prefix, String amount, String amountFormatted) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(prefix, "");
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(amountFormatted, "");
        AccountBalance accountBalance = new AccountBalance(prefix, amount, amountFormatted);
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return accountBalance;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amountFormatted;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amount;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.prefix;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AccountBalance copy$default(AccountBalance accountBalance, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = accountBalance.prefix;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = accountBalance.amount;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 53;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                String str4 = accountBalance.amountFormatted;
                throw null;
            }
            str3 = accountBalance.amountFormatted;
        }
        return accountBalance.copy(str, str2, str3);
    }
}
