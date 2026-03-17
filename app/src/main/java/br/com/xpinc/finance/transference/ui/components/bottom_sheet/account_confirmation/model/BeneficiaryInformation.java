package br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.finance.transference.commons.model.PersonType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u001d\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010)R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010&\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010)R\"\u0010\u0005\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010)R\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u00101R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u00105"}, d2 = {"Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "Landroid/os/Parcelable;", "", "name", "document", "tradingAccount", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;", "bankInformation", "Lbr/com/xpinc/finance/transference/commons/model/PersonType;", "personType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;Lbr/com/xpinc/finance/transference/commons/model/PersonType;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;", "component5", "()Lbr/com/xpinc/finance/transference/commons/model/PersonType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;Lbr/com/xpinc/finance/transference/commons/model/PersonType;)Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getDocument", "setDocument", "getTradingAccount", "setTradingAccount", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;", "getBankInformation", "setBankInformation", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;)V", "Lbr/com/xpinc/finance/transference/commons/model/PersonType;", "getPersonType", "setPersonType", "(Lbr/com/xpinc/finance/transference/commons/model/PersonType;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BeneficiaryInformation implements Parcelable {
    public static final Parcelable.Creator<BeneficiaryInformation> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private BankInformation bankInformation;
    private String document;
    private String name;
    private PersonType personType;
    private String tradingAccount;

    public BeneficiaryInformation(String str, String str2, String str3, BankInformation bankInformation, PersonType personType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bankInformation, "");
        this.name = str;
        this.document = str2;
        this.tradingAccount = str3;
        this.bankInformation = bankInformation;
        this.personType = personType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BeneficiaryInformation(String str, String str2, String str3, BankInformation bankInformation, PersonType personType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 37;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 75;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 4;
            } else {
                int i7 = 2 % 2;
            }
            personType = null;
        }
        this(str, str2, str3, bankInformation, personType);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        dest.writeString(this.document);
        dest.writeString(this.tradingAccount);
        this.bankInformation.writeToParcel(dest, flags);
        PersonType personType = this.personType;
        if (personType != null) {
            dest.writeInt(1);
            dest.writeString(personType.name());
            return;
        }
        dest.writeInt(0);
        int i4 = IsEnabledMessage + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.document;
        String str3 = this.tradingAccount;
        BankInformation bankInformation = this.bankInformation;
        PersonType personType = this.personType;
        StringBuilder sb = new StringBuilder("BeneficiaryInformation(name=");
        sb.append(str);
        sb.append(", document=");
        sb.append(str2);
        sb.append(", tradingAccount=");
        sb.append(str3);
        sb.append(", bankInformation=");
        sb.append(bankInformation);
        sb.append(", personType=");
        sb.append(personType);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTradingAccount(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.tradingAccount = str;
        int i4 = IsEnabledMessage + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setPersonType(PersonType personType) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.personType = personType;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setDocument(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.document = str;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
    }

    public final void setBankInformation(BankInformation bankInformation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankInformation, "");
        this.bankInformation = bankInformation;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.name.hashCode();
        int iHashCode2 = this.document.hashCode();
        int iHashCode3 = this.tradingAccount.hashCode();
        int iHashCode4 = this.bankInformation.hashCode();
        PersonType personType = this.personType;
        if (personType == null) {
            i = 0;
        } else {
            int iHashCode5 = personType.hashCode();
            int i5 = IsEnabledMessage + 55;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 3;
            }
            i = iHashCode5;
        }
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i;
    }

    public final String getTradingAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradingAccount;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final PersonType getPersonType() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PersonType personType = this.personType;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return personType;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
        return str;
    }

    public final BankInformation getBankInformation() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bankInformation;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeneficiaryInformation)) {
            return false;
        }
        BeneficiaryInformation beneficiaryInformation = (BeneficiaryInformation) other;
        if (!Intrinsics.areEqual(this.name, beneficiaryInformation.name)) {
            int i2 = FlutterError + 37;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.document, beneficiaryInformation.document) || !Intrinsics.areEqual(this.tradingAccount, beneficiaryInformation.tradingAccount) || (!Intrinsics.areEqual(this.bankInformation, beneficiaryInformation.bankInformation))) {
            return false;
        }
        if (this.personType == beneficiaryInformation.personType) {
            return true;
        }
        int i3 = IsEnabledMessage + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BeneficiaryInformation copy(String name, String document, String tradingAccount, BankInformation bankInformation, PersonType personType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(tradingAccount, "");
        Intrinsics.checkNotNullParameter(bankInformation, "");
        BeneficiaryInformation beneficiaryInformation = new BeneficiaryInformation(name, document, tradingAccount, bankInformation, personType);
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return beneficiaryInformation;
    }

    public final PersonType component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PersonType personType = this.personType;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return personType;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BeneficiaryInformation> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BeneficiaryInformation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            BeneficiaryInformation[] beneficiaryInformationArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return beneficiaryInformationArrIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static BeneficiaryInformation[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            BeneficiaryInformation[] beneficiaryInformationArr = new BeneficiaryInformation[i];
            int i6 = i3 + 35;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return beneficiaryInformationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BeneficiaryInformation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            BeneficiaryInformation beneficiaryInformationColorUtils = ColorUtils(parcel);
            if (i3 != 0) {
                int i4 = 97 / 0;
            }
            return beneficiaryInformationColorUtils;
        }

        private static BeneficiaryInformation ColorUtils(Parcel parcel) {
            PersonType personTypeValueOf;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            BankInformation bankInformationCreateFromParcel = BankInformation.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                personTypeValueOf = null;
            } else {
                personTypeValueOf = PersonType.valueOf(parcel.readString());
                int i4 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            return new BeneficiaryInformation(string, string2, string3, bankInformationCreateFromParcel, personTypeValueOf);
        }
    }

    public final BankInformation component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        BankInformation bankInformation = this.bankInformation;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return bankInformation;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.tradingAccount;
        int i4 = i3 + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BeneficiaryInformation copy$default(BeneficiaryInformation beneficiaryInformation, String str, String str2, String str3, BankInformation bankInformation, PersonType personType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 21;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str4 = beneficiaryInformation.name;
                throw null;
            }
            str = beneficiaryInformation.name;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = beneficiaryInformation.document;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i4 = FlutterError + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str3 = beneficiaryInformation.tradingAccount;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 107;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            bankInformation = beneficiaryInformation.bankInformation;
        }
        BankInformation bankInformation2 = bankInformation;
        if ((i & 16) != 0) {
            int i8 = FlutterError + 123;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            personType = beneficiaryInformation.personType;
        }
        return beneficiaryInformation.copy(str5, str6, str7, bankInformation2, personType);
    }

    static {
        int i = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
