package br.com.xpinc.financeui.bankcontacts.contacts.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ`\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b(\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b*\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b+\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/model/BankContactNavigation;", "", "", "accountNumber", "accountType", "agency", "", "ispb", "bankCode", "fullName", "bankName", "taxIdNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()J", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/contacts/model/BankContactNavigation;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccountNumber", "getAccountType", "getAgency", "J", "getIspb", "getBankCode", "getFullName", "getBankName", "getTaxIdNumber"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankContactNavigation {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String accountNumber;
    private final String accountType;
    private final String agency;
    private final long bankCode;
    private final String bankName;
    private final String fullName;
    private final long ispb;
    private final String taxIdNumber;

    public BankContactNavigation(String str, String str2, String str3, long j, long j2, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.accountNumber = str;
        this.accountType = str2;
        this.agency = str3;
        this.ispb = j;
        this.bankCode = j2;
        this.fullName = str4;
        this.bankName = str5;
        this.taxIdNumber = str6;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accountNumber;
        String str2 = this.accountType;
        String str3 = this.agency;
        long j = this.ispb;
        long j2 = this.bankCode;
        String str4 = this.fullName;
        String str5 = this.bankName;
        String str6 = this.taxIdNumber;
        StringBuilder sb = new StringBuilder("BankContactNavigation(accountNumber=");
        sb.append(str);
        sb.append(", accountType=");
        sb.append(str2);
        sb.append(", agency=");
        sb.append(str3);
        sb.append(", ispb=");
        sb.append(j);
        sb.append(", bankCode=");
        sb.append(j2);
        sb.append(", fullName=");
        sb.append(str4);
        sb.append(", bankName=");
        sb.append(str5);
        sb.append(", taxIdNumber=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.accountNumber.hashCode() * 31) + this.accountType.hashCode()) * 31) + this.agency.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ispb)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode)) * 31) + this.fullName.hashCode()) * 31) + this.bankName.hashCode()) * 31) + this.taxIdNumber.hashCode();
        int i4 = IsEnabledMessage + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.taxIdNumber;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getIspb() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.ispb;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fullName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final long getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankCode;
        }
        int i3 = 63 / 0;
        return this.bankCode;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accountType;
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return str;
    }

    public final String getAccountNumber() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountNumber;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 125;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!(other instanceof BankContactNavigation)) {
            return false;
        }
        BankContactNavigation bankContactNavigation = (BankContactNavigation) other;
        if (!Intrinsics.areEqual(this.accountNumber, bankContactNavigation.accountNumber) || !Intrinsics.areEqual(this.accountType, bankContactNavigation.accountType) || !Intrinsics.areEqual(this.agency, bankContactNavigation.agency)) {
            return false;
        }
        if (this.ispb != bankContactNavigation.ispb) {
            int i5 = FlutterError + 53;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (this.bankCode != bankContactNavigation.bankCode) {
            int i6 = FlutterError + 33;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 14 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.fullName, bankContactNavigation.fullName)) {
            return false;
        }
        if (Intrinsics.areEqual(this.bankName, bankContactNavigation.bankName)) {
            return !(Intrinsics.areEqual(this.taxIdNumber, bankContactNavigation.taxIdNumber) ^ true);
        }
        int i8 = FlutterError;
        int i9 = i8 + 53;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        int i11 = i8 + 33;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final BankContactNavigation copy(String accountNumber, String accountType, String agency, long ispb, long bankCode, String fullName, String bankName, String taxIdNumber) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountNumber, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        BankContactNavigation bankContactNavigation = new BankContactNavigation(accountNumber, accountType, agency, ispb, bankCode, fullName, bankName, taxIdNumber);
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankContactNavigation;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.taxIdNumber;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.fullName;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final long component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.bankCode;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ispb;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agency;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.accountType;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.accountNumber;
        int i4 = i2 + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ BankContactNavigation copy$default(BankContactNavigation bankContactNavigation, String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, int i, Object obj) {
        long j3;
        String str7;
        String str8;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 41;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        String str9 = (i & 1) != 0 ? bankContactNavigation.accountNumber : str;
        String str10 = (i & 2) != 0 ? bankContactNavigation.accountType : str2;
        String str11 = (i & 4) != 0 ? bankContactNavigation.agency : str3;
        long j4 = (i & 8) != 0 ? bankContactNavigation.ispb : j;
        if ((i & 16) != 0) {
            int i6 = i4 + 61;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            j3 = bankContactNavigation.bankCode;
        } else {
            j3 = j2;
        }
        String str12 = (i & 32) != 0 ? bankContactNavigation.fullName : str4;
        if ((i & 64) != 0) {
            int i8 = IsEnabledMessage + 47;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                String str13 = bankContactNavigation.bankName;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str7 = bankContactNavigation.bankName;
        } else {
            str7 = str5;
        }
        if ((i & 128) != 0) {
            int i9 = FlutterError + 1;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str8 = bankContactNavigation.taxIdNumber;
        } else {
            str8 = str6;
        }
        return bankContactNavigation.copy(str9, str10, str11, j4, j3, str12, str7, str8);
    }
}
