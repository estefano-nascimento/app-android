package br.com.xpinc.finance.transference.ted.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J`\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b(\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b*\u0010\u0010R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;", "", "", "fullName", "taxIdNumber", "bankName", "", "bankCode", "ispbCode", "agency", "accountNumber", "", "accountType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()J", "component5", "component6", "component7", "component8", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getFullName", "getTaxIdNumber", "getBankName", "J", "getBankCode", "getIspbCode", "getAgency", "getAccountNumber", "I", "getAccountType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContactBankData {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String accountNumber;
    private final int accountType;
    private final String agency;
    private final long bankCode;
    private final String bankName;
    private final String fullName;
    private final long ispbCode;
    private final String taxIdNumber;

    public ContactBankData(String str, String str2, String str3, long j, long j2, String str4, String str5, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.fullName = str;
        this.taxIdNumber = str2;
        this.bankName = str3;
        this.bankCode = j;
        this.ispbCode = j2;
        this.agency = str4;
        this.accountNumber = str5;
        this.accountType = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fullName;
        String str2 = this.taxIdNumber;
        String str3 = this.bankName;
        long j = this.bankCode;
        long j2 = this.ispbCode;
        String str4 = this.agency;
        String str5 = this.accountNumber;
        int i2 = this.accountType;
        StringBuilder sb = new StringBuilder("ContactBankData(fullName=");
        sb.append(str);
        sb.append(", taxIdNumber=");
        sb.append(str2);
        sb.append(", bankName=");
        sb.append(str3);
        sb.append(", bankCode=");
        sb.append(j);
        sb.append(", ispbCode=");
        sb.append(j2);
        sb.append(", agency=");
        sb.append(str4);
        sb.append(", accountNumber=");
        sb.append(str5);
        sb.append(", accountType=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.fullName.hashCode() * 31) + this.taxIdNumber.hashCode()) * 31) + this.bankName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ispbCode)) * 31) + this.agency.hashCode()) * 31) + this.accountNumber.hashCode()) * 31) + this.accountType;
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.taxIdNumber;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long getIspbCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ispbCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.fullName;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final long getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        long j = this.bankCode;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agency;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return str;
    }

    public final int getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccountNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountNumber;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ContactBankData)) {
            return false;
        }
        ContactBankData contactBankData = (ContactBankData) other;
        if (!Intrinsics.areEqual(this.fullName, contactBankData.fullName) || !Intrinsics.areEqual(this.taxIdNumber, contactBankData.taxIdNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bankName, contactBankData.bankName)) {
            int i4 = IsEnabledMessage + 9;
            int i5 = i4 % 128;
            FlutterError = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 31;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.bankCode != contactBankData.bankCode) {
            return false;
        }
        if (this.ispbCode != contactBankData.ispbCode) {
            int i9 = FlutterError + 15;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.agency, contactBankData.agency)) {
            return false;
        }
        if (Intrinsics.areEqual(this.accountNumber, contactBankData.accountNumber)) {
            return this.accountType == contactBankData.accountType;
        }
        int i11 = FlutterError + 35;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final ContactBankData copy(String fullName, String taxIdNumber, String bankName, long bankCode, long ispbCode, String agency, String accountNumber, int accountType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(accountNumber, "");
        ContactBankData contactBankData = new ContactBankData(fullName, taxIdNumber, bankName, bankCode, ispbCode, agency, accountNumber, accountType);
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return contactBankData;
    }

    public final int component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.accountType;
        int i6 = i3 + 33;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.accountNumber;
        int i4 = i2 + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agency;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 83 / 0;
        }
        return str;
    }

    public final long component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ispbCode;
        }
        int i3 = 94 / 0;
        return this.ispbCode;
    }

    public final long component4() {
        long j;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            j = this.bankCode;
            int i4 = 44 / 0;
        } else {
            j = this.bankCode;
        }
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.bankName;
            int i4 = 39 / 0;
        } else {
            str = this.bankName;
        }
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.taxIdNumber;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.fullName;
        int i4 = i2 + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ ContactBankData copy$default(ContactBankData contactBankData, String str, String str2, String str3, long j, long j2, String str4, String str5, int i, int i2, Object obj) {
        String str6;
        long j3;
        int i3;
        int i4 = 2 % 2;
        int i5 = FlutterError + 123;
        int i6 = i5 % 128;
        IsEnabledMessage = i6;
        int i7 = i5 % 2;
        String str7 = (i2 & 1) != 0 ? contactBankData.fullName : str;
        if ((i2 & 2) != 0) {
            int i8 = i6 + 75;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str6 = contactBankData.taxIdNumber;
        } else {
            str6 = str2;
        }
        String str8 = (i2 & 4) != 0 ? contactBankData.bankName : str3;
        long j4 = (i2 & 8) != 0 ? contactBankData.bankCode : j;
        if ((i2 & 16) != 0) {
            int i10 = i6 + 41;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            j3 = contactBankData.ispbCode;
        } else {
            j3 = j2;
        }
        String str9 = (i2 & 32) != 0 ? contactBankData.agency : str4;
        String str10 = (i2 & 64) != 0 ? contactBankData.accountNumber : str5;
        if ((i2 & 128) != 0) {
            int i12 = FlutterError + 65;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            i3 = contactBankData.accountType;
        } else {
            i3 = i;
        }
        return contactBankData.copy(str7, str6, str8, j4, j3, str9, str10, i3);
    }
}
