package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/BankData;", "", "", "code", "branch", "account", "accountType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/BankData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode", "getBranch", "getAccount", "getAccountType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankData {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String account;
    private final String accountType;
    private final String branch;
    private final String code;

    public BankData(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.code = str;
        this.branch = str2;
        this.account = str3;
        this.accountType = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        String str2 = this.branch;
        String str3 = this.account;
        String str4 = this.accountType;
        StringBuilder sb = new StringBuilder("BankData(code=");
        sb.append(str);
        sb.append(", branch=");
        sb.append(str2);
        sb.append(", account=");
        sb.append(str3);
        sb.append(", accountType=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 != 0 ? (((((r0 * 106) % this.branch.hashCode()) + 30) % this.account.hashCode()) - 43) * this.accountType.hashCode() : (((((this.code.hashCode() * 31) + this.branch.hashCode()) * 31) + this.account.hashCode()) * 31) + this.accountType.hashCode();
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.branch;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountType;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BankData)) {
            int i4 = FlutterError + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        BankData bankData = (BankData) other;
        if (!Intrinsics.areEqual(this.code, bankData.code)) {
            int i6 = IsEnabledMessageCompanion + 7;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.branch, bankData.branch)) {
            return !(Intrinsics.areEqual(this.account, bankData.account) ^ true) && Intrinsics.areEqual(this.accountType, bankData.accountType);
        }
        int i8 = FlutterError + 43;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 != 0;
    }

    public final BankData copy(String code, String branch, String account, String accountType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(code, "");
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        BankData bankData = new BankData(code, branch, account, accountType);
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return bankData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountType;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.branch;
        int i4 = i3 + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.code;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ BankData copy$default(BankData bankData, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            String str5 = bankData.code;
            int i6 = i3 + 63;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = str5;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 107;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str2 = bankData.branch;
        }
        if ((i & 4) != 0) {
            str3 = bankData.account;
        }
        if ((i & 8) != 0) {
            str4 = bankData.accountType;
        }
        return bankData.copy(str, str2, str3, str4);
    }
}
