package br.com.xpinc.pix.pix_service.model;

import br.com.xpinc.pix.pix_service.util.PixExtKt;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013JV\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b*\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b-\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/BankDataRequest;", "", "", "ispb", "", "branch", "account", "fullName", "taxIdNumber", "Lbr/com/xpinc/pix/pix_service/model/PixAccountType;", "accountType", "bankName", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixAccountType;Ljava/lang/String;)V", "clearNonDigits", "()Lbr/com/xpinc/pix/pix_service/model/BankDataRequest;", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/pix/pix_service/model/PixAccountType;", "component7", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixAccountType;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/BankDataRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getIspb", "Ljava/lang/String;", "getBranch", "getAccount", "getFullName", "getTaxIdNumber", "Lbr/com/xpinc/pix/pix_service/model/PixAccountType;", "getAccountType", "getBankName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankDataRequest {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String account;
    private final PixAccountType accountType;
    private final String bankName;
    private final String branch;
    private final String fullName;
    private final long ispb;
    private final String taxIdNumber;

    public BankDataRequest(long j, String str, String str2, String str3, String str4, PixAccountType pixAccountType, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(pixAccountType, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.ispb = j;
        this.branch = str;
        this.account = str2;
        this.fullName = str3;
        this.taxIdNumber = str4;
        this.accountType = pixAccountType;
        this.bankName = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BankDataRequest(long j, String str, String str2, String str3, String str4, PixAccountType pixAccountType, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i & 64) != 0) {
            int i2 = IsEnabledMessage + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 121;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str6 = "";
        } else {
            str6 = str5;
        }
        this(j, str, str2, str3, str4, pixAccountType, str6);
    }

    public final BankDataRequest clearNonDigits() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BankDataRequest bankDataRequestCopy$default = copy$default(this, 0L, StringsKt.padStart(this.branch, 4, '0'), PixExtKt.IsEnabledMessageCompanion(this.account), null, PixExtKt.IsEnabledMessageCompanion(this.taxIdNumber), null, null, 105, null);
        int i4 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
        return bankDataRequestCopy$default;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.ispb;
        String str = this.branch;
        String str2 = this.account;
        String str3 = this.fullName;
        String str4 = this.taxIdNumber;
        PixAccountType pixAccountType = this.accountType;
        String str5 = this.bankName;
        StringBuilder sb = new StringBuilder("BankDataRequest(ispb=");
        sb.append(j);
        sb.append(", branch=");
        sb.append(str);
        sb.append(", account=");
        sb.append(str2);
        sb.append(", fullName=");
        sb.append(str3);
        sb.append(", taxIdNumber=");
        sb.append(str4);
        sb.append(", accountType=");
        sb.append(pixAccountType);
        sb.append(", bankName=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((UByte$$ExternalSyntheticBackport0.m(this.ispb) * 31) + this.branch.hashCode()) * 31) + this.account.hashCode()) * 31) + this.fullName.hashCode()) * 31) + this.taxIdNumber.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.bankName.hashCode();
        int i4 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.taxIdNumber;
        int i4 = i2 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final long getIspb() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.ispb;
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.fullName;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.branch;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final PixAccountType getAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountType;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BankDataRequest)) {
            return false;
        }
        BankDataRequest bankDataRequest = (BankDataRequest) other;
        if (this.ispb != bankDataRequest.ispb) {
            int i4 = IsEnabledMessage + 81;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.branch, bankDataRequest.branch)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.account, bankDataRequest.account)) {
            int i6 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 42 / 0;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.fullName, bankDataRequest.fullName)) {
            return Intrinsics.areEqual(this.taxIdNumber, bankDataRequest.taxIdNumber) && this.accountType == bankDataRequest.accountType && Intrinsics.areEqual(this.bankName, bankDataRequest.bankName);
        }
        int i8 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i8 % 128;
        return i8 % 2 == 0;
    }

    public final BankDataRequest copy(long ispb, String branch, String account, String fullName, String taxIdNumber, PixAccountType accountType, String bankName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        BankDataRequest bankDataRequest = new BankDataRequest(ispb, branch, account, fullName, taxIdNumber, accountType, bankName);
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 20 / 0;
        }
        return bankDataRequest;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return str;
    }

    public final PixAccountType component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixAccountType pixAccountType = this.accountType;
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return pixAccountType;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.taxIdNumber;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.fullName;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.branch;
            int i4 = 76 / 0;
        } else {
            str = this.branch;
        }
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.ispb;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public static /* synthetic */ BankDataRequest copy$default(BankDataRequest bankDataRequest, long j, String str, String str2, String str3, String str4, PixAccountType pixAccountType, String str5, int i, Object obj) {
        String str6;
        String str7;
        int i2 = 2 % 2;
        long j2 = (i & 1) != 0 ? bankDataRequest.ispb : j;
        String str8 = (i & 2) != 0 ? bankDataRequest.branch : str;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str9 = bankDataRequest.account;
                throw null;
            }
            str6 = bankDataRequest.account;
        } else {
            str6 = str2;
        }
        String str10 = (i & 8) != 0 ? bankDataRequest.fullName : str3;
        if ((i & 16) != 0) {
            int i4 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str11 = bankDataRequest.taxIdNumber;
                throw null;
            }
            str7 = bankDataRequest.taxIdNumber;
        } else {
            str7 = str4;
        }
        return bankDataRequest.copy(j2, str8, str6, str10, str7, (i & 32) != 0 ? bankDataRequest.accountType : pixAccountType, (i & 64) != 0 ? bankDataRequest.bankName : str5);
    }
}
