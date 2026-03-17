package br.com.xpinc.financecomponenents.recycler.home.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BankCardSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "bank", "branch", "account", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/recycler/home/model/BankCardSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBank", "getBranch", "getAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankCardSection implements IHomeSection {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String account;
    private final String bank;
    private final String branch;

    public BankCardSection(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.bank = str;
        this.branch = str2;
        this.account = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bank;
        String str2 = this.branch;
        String str3 = this.account;
        StringBuilder sb = new StringBuilder("BankCardSection(bank=");
        sb.append(str);
        sb.append(", branch=");
        sb.append(str2);
        sb.append(", account=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.bank.hashCode();
        return i3 != 0 ? (((iHashCode >> 117) - this.branch.hashCode()) + 42) % this.account.hashCode() : (((iHashCode * 31) + this.branch.hashCode()) * 31) + this.account.hashCode();
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.branch;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
        return str;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bank;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankCardSection)) {
            int i5 = i2 + 97;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 / 0;
            }
            return false;
        }
        BankCardSection bankCardSection = (BankCardSection) other;
        if (!Intrinsics.areEqual(this.bank, bankCardSection.bank)) {
            int i7 = ColorUtilsCompanion + 1;
            FlutterError = i7 % 128;
            return i7 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.branch, bankCardSection.branch) || !Intrinsics.areEqual(this.account, bankCardSection.account)) {
            return false;
        }
        int i8 = FlutterError + 7;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BankCardSection copy(String bank, String branch, String account) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(account, "");
        BankCardSection bankCardSection = new BankCardSection(bank, branch, account);
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankCardSection;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.branch;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bank;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ BankCardSection copy$default(BankCardSection bankCardSection, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = bankCardSection.bank;
        }
        if ((i & 2) != 0) {
            str2 = bankCardSection.branch;
        }
        if ((i & 4) != 0) {
            str3 = bankCardSection.account;
            int i5 = i3 + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return bankCardSection.copy(str, str2, str3);
    }
}
