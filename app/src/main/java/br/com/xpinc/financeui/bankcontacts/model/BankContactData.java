package br.com.xpinc.financeui.bankcontacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J`\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b$\u0010\u001eJ\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0010J\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b/\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b2\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b3\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b4\u0010\u0010R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u0019"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/model/BankContactData;", "Lbr/com/xpinc/financeui/bankcontacts/model/IContactTransferenceData;", "", "fullName", "taxIdNumber", "bankName", "", "bankCode", "ispbCode", "agency", "accountNumber", "Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;", "accountType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()J", "component5", "component6", "component7", "component8", "()Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;)Lbr/com/xpinc/financeui/bankcontacts/model/BankContactData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getFullName", "getTaxIdNumber", "getBankName", "J", "getBankCode", "getIspbCode", "getAgency", "getAccountNumber", "Lbr/com/xpinc/financeui/bankcontacts/model/BeneficiaryAccountType;", "getAccountType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankContactData implements IContactTransferenceData {
    public static final Parcelable.Creator<BankContactData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String accountNumber;
    private final BeneficiaryAccountType accountType;
    private final String agency;
    private final long bankCode;
    private final String bankName;
    private final String fullName;
    private final long ispbCode;
    private final String taxIdNumber;

    public BankContactData(String str, String str2, String str3, long j, long j2, String str4, String str5, BeneficiaryAccountType beneficiaryAccountType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(beneficiaryAccountType, "");
        this.fullName = str;
        this.taxIdNumber = str2;
        this.bankName = str3;
        this.bankCode = j;
        this.ispbCode = j2;
        this.agency = str4;
        this.accountNumber = str5;
        this.accountType = beneficiaryAccountType;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.fullName);
        dest.writeString(this.taxIdNumber);
        dest.writeString(this.bankName);
        dest.writeLong(this.bankCode);
        dest.writeLong(this.ispbCode);
        dest.writeString(this.agency);
        dest.writeString(this.accountNumber);
        dest.writeString(this.accountType.name());
        int i4 = ColorUtils + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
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
        BeneficiaryAccountType beneficiaryAccountType = this.accountType;
        StringBuilder sb = new StringBuilder("BankContactData(fullName=");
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
        sb.append(beneficiaryAccountType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.fullName.hashCode() * 31) + this.taxIdNumber.hashCode()) * 31) + this.bankName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ispbCode)) * 31) + this.agency.hashCode()) * 31) + this.accountNumber.hashCode()) * 31) + this.accountType.hashCode();
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return iHashCode;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.taxIdNumber;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public final long getIspbCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.ispbCode;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fullName;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return str;
    }

    public final long getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.bankCode;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agency;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final BeneficiaryAccountType getAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        BeneficiaryAccountType beneficiaryAccountType = this.accountType;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryAccountType;
    }

    public final String getAccountNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accountNumber;
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankContactData)) {
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        BankContactData bankContactData = (BankContactData) other;
        if (!Intrinsics.areEqual(this.fullName, bankContactData.fullName)) {
            int i4 = ColorUtils + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.taxIdNumber, bankContactData.taxIdNumber)) {
            int i6 = IsEnabledMessageCompanion + 79;
            ColorUtils = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.bankName, bankContactData.bankName)) {
            int i7 = ColorUtils + 9;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.bankCode != bankContactData.bankCode || this.ispbCode != bankContactData.ispbCode || !Intrinsics.areEqual(this.agency, bankContactData.agency) || !Intrinsics.areEqual(this.accountNumber, bankContactData.accountNumber)) {
            return false;
        }
        if (this.accountType == bankContactData.accountType) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 91;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BankContactData copy(String fullName, String taxIdNumber, String bankName, long bankCode, long ispbCode, String agency, String accountNumber, BeneficiaryAccountType accountType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(accountNumber, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        BankContactData bankContactData = new BankContactData(fullName, taxIdNumber, bankName, bankCode, ispbCode, agency, accountNumber, accountType);
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return bankContactData;
    }

    public final BeneficiaryAccountType component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        BeneficiaryAccountType beneficiaryAccountType = this.accountType;
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryAccountType;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountNumber;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ispbCode;
        }
        int i3 = 67 / 0;
        return this.ispbCode;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BankContactData> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BankContactData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 95;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                ColorUtilsCompanion(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            BankContactData[] bankContactDataArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i4 = ColorUtilsCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return bankContactDataArrColorUtilsCompanion;
        }

        private static BankContactData[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 91;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            Object obj = null;
            BankContactData[] bankContactDataArr = new BankContactData[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return bankContactDataArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BankContactData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            BankContactData bankContactDataColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 == 0) {
                int i4 = 24 / 0;
            }
            int i5 = FlutterError + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return bankContactDataColorUtilsCompanion;
        }

        private static BankContactData ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            BankContactData bankContactData = new BankContactData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), BeneficiaryAccountType.valueOf(parcel.readString()));
            int i2 = FlutterError + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return bankContactData;
        }
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        long j = this.bankCode;
        int i4 = i2 + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taxIdNumber;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fullName;
        }
        throw null;
    }

    public static /* synthetic */ BankContactData copy$default(BankContactData bankContactData, String str, String str2, String str3, long j, long j2, String str4, String str5, BeneficiaryAccountType beneficiaryAccountType, int i, Object obj) {
        long j3;
        long j4;
        String str6;
        int i2 = 2 % 2;
        String str7 = (i & 1) != 0 ? bankContactData.fullName : str;
        String str8 = (i & 2) != 0 ? bankContactData.taxIdNumber : str2;
        String str9 = (i & 4) != 0 ? bankContactData.bankName : str3;
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessageCompanion + 107;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            j3 = bankContactData.bankCode;
        } else {
            j3 = j;
        }
        if ((i & 16) != 0) {
            j4 = bankContactData.ispbCode;
            int i5 = IsEnabledMessageCompanion + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            j4 = j2;
        }
        String str10 = (i & 32) != 0 ? bankContactData.agency : str4;
        if ((i & 64) != 0) {
            int i7 = IsEnabledMessageCompanion + 117;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str6 = bankContactData.accountNumber;
        } else {
            str6 = str5;
        }
        return bankContactData.copy(str7, str8, str9, j3, j4, str10, str6, (i & 128) != 0 ? bankContactData.accountType : beneficiaryAccountType);
    }

    static {
        int i = ColorUtilsCompanion + 55;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
