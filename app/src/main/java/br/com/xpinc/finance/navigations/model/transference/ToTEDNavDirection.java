package br.com.xpinc.finance.navigations.model.transference;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V", "FromBankContacts", "FromOwnershipLobby", "Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromBankContacts;", "Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromOwnershipLobby;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToTEDNavDirection implements NavDirection {
    private ToTEDNavDirection() {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J`\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u0019J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010\u0019J\u0010\u0010$\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b$\u0010\u0011J\u001d\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000b¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b-\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b.\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b1\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b2\u0010\u0011R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b5\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromBankContacts;", "Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection;", "Landroid/os/Parcelable;", "", "fullName", "taxIdNumber", "bankName", "", "bankCode", "ispbCode", "agency", "", "accountType", "accountNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()J", "component5", "component6", "component7", "()I", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;ILjava/lang/String;)Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromBankContacts;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getFullName", "getTaxIdNumber", "getBankName", "J", "getBankCode", "getIspbCode", "getAgency", "I", "getAccountType", "getAccountNumber"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FromBankContacts extends ToTEDNavDirection implements Parcelable {
        public static final Parcelable.Creator<FromBankContacts> CREATOR = new Creator();
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String accountNumber;
        private final int accountType;
        private final String agency;
        private final long bankCode;
        private final String bankName;
        private final String fullName;
        private final long ispbCode;
        private final String taxIdNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FromBankContacts(String str, String str2, String str3, long j, long j2, String str4, int i, String str5) {
            super(null);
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
            this.accountType = i;
            this.accountNumber = str5;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.fullName);
            dest.writeString(this.taxIdNumber);
            dest.writeString(this.bankName);
            dest.writeLong(this.bankCode);
            dest.writeLong(this.ispbCode);
            dest.writeString(this.agency);
            dest.writeInt(this.accountType);
            dest.writeString(this.accountNumber);
            int i4 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i4 % 128;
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
            int i2 = this.accountType;
            String str5 = this.accountNumber;
            StringBuilder sb = new StringBuilder("FromBankContacts(fullName=");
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
            sb.append(", accountType=");
            sb.append(i2);
            sb.append(", accountNumber=");
            sb.append(str5);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((((((((this.fullName.hashCode() * 31) + this.taxIdNumber.hashCode()) * 31) + this.bankName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ispbCode)) * 31) + this.agency.hashCode()) * 31) + this.accountType) * 31) + this.accountNumber.hashCode();
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 29 / 0;
            }
            return iHashCode;
        }

        public final String getTaxIdNumber() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 71;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.taxIdNumber;
            int i5 = i2 + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final long getIspbCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            long j = this.ispbCode;
            int i4 = i3 + 57;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return j;
            }
            obj.hashCode();
            throw null;
        }

        public final String getFullName() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.fullName;
            int i4 = i3 + 97;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String getBankName() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.bankName;
            if (i3 != 0) {
                int i4 = 36 / 0;
            }
            return str;
        }

        public final long getBankCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 7;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            long j = this.bankCode;
            int i5 = i3 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return j;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getAgency() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 87;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.agency;
            int i5 = i2 + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final int getAccountType() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.accountType;
            if (i3 != 0) {
                int i5 = 33 / 0;
            }
            return i4;
        }

        public final String getAccountNumber() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.accountNumber;
            int i5 = i3 + 95;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof FromBankContacts)) {
                int i2 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            FromBankContacts fromBankContacts = (FromBankContacts) other;
            if (!Intrinsics.areEqual(this.fullName, fromBankContacts.fullName)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.taxIdNumber, fromBankContacts.taxIdNumber)) {
                int i4 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.bankName, fromBankContacts.bankName)) {
                if (this.bankCode != fromBankContacts.bankCode || this.ispbCode != fromBankContacts.ispbCode || !Intrinsics.areEqual(this.agency, fromBankContacts.agency) || this.accountType != fromBankContacts.accountType) {
                    return false;
                }
                if (Intrinsics.areEqual(this.accountNumber, fromBankContacts.accountNumber)) {
                    return true;
                }
                int i5 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i5 % 128;
                return i5 % 2 != 0;
            }
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 113;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 95;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 111;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            throw null;
        }

        public final FromBankContacts copy(String fullName, String taxIdNumber, String bankName, long bankCode, long ispbCode, String agency, int accountType, String accountNumber) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(fullName, "");
            Intrinsics.checkNotNullParameter(taxIdNumber, "");
            Intrinsics.checkNotNullParameter(bankName, "");
            Intrinsics.checkNotNullParameter(agency, "");
            Intrinsics.checkNotNullParameter(accountNumber, "");
            FromBankContacts fromBankContacts = new FromBankContacts(fullName, taxIdNumber, bankName, bankCode, ispbCode, agency, accountType, accountNumber);
            int i2 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return fromBankContacts;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component8() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.accountNumber;
            int i4 = i3 + 45;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final int component7() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.accountType;
            int i6 = i3 + 39;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public final String component6() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.agency;
            int i5 = i3 + 7;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final long component5() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            long j = this.ispbCode;
            int i4 = i3 + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return j;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromBankContacts> {
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromBankContacts[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return FlutterError(i);
                }
                FlutterError(i);
                throw null;
            }

            private static FromBankContacts[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils;
                int i4 = i3 + 91;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                FromBankContacts[] fromBankContactsArr = new FromBankContacts[i];
                int i6 = i3 + 101;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return fromBankContactsArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromBankContacts createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 57;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                FromBankContacts fromBankContactsColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = FlutterError + 33;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return fromBankContactsColorUtilsCompanion;
            }

            private static FromBankContacts ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                FromBankContacts fromBankContacts = new FromBankContacts(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readString());
                int i2 = FlutterError + 81;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 91 / 0;
                }
                return fromBankContacts;
            }
        }

        public final long component4() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            long j = this.bankCode;
            if (i4 != 0) {
                int i5 = 76 / 0;
            }
            int i6 = i3 + 1;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return j;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 55;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.bankName;
            int i4 = i2 + 81;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 47;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.taxIdNumber;
            int i4 = i2 + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 107;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.fullName;
            int i5 = i2 + 63;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 54 / 0;
            }
            return str;
        }

        public static /* synthetic */ FromBankContacts copy$default(FromBankContacts fromBankContacts, String str, String str2, String str3, long j, long j2, String str4, int i, String str5, int i2, Object obj) {
            long j3;
            long j4;
            String str6;
            int i3;
            int i4 = 2 % 2;
            int i5 = ColorUtilsCompanion;
            int i6 = i5 + 61;
            IsEnabledMessage = i6 % 128;
            String str7 = (i6 % 2 == 0 && (i2 & 1) != 0) ? fromBankContacts.fullName : str;
            String str8 = (i2 & 2) != 0 ? fromBankContacts.taxIdNumber : str2;
            String str9 = (i2 & 4) != 0 ? fromBankContacts.bankName : str3;
            Object obj2 = null;
            if ((i2 & 8) != 0) {
                int i7 = i5 + 15;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    long j5 = fromBankContacts.bankCode;
                    obj2.hashCode();
                    throw null;
                }
                j3 = fromBankContacts.bankCode;
            } else {
                j3 = j;
            }
            if ((i2 & 16) != 0) {
                j4 = fromBankContacts.ispbCode;
                int i8 = i5 + 61;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 4 % 4;
                }
            } else {
                j4 = j2;
            }
            if ((i2 & 32) != 0) {
                int i10 = IsEnabledMessage + 13;
                ColorUtilsCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    String str10 = fromBankContacts.agency;
                    obj2.hashCode();
                    throw null;
                }
                str6 = fromBankContacts.agency;
            } else {
                str6 = str4;
            }
            if ((i2 & 64) != 0) {
                int i11 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
                i3 = fromBankContacts.accountType;
                if (i12 != 0) {
                    int i13 = 43 / 0;
                }
            } else {
                i3 = i;
            }
            return fromBankContacts.copy(str7, str8, str9, j3, j4, str6, i3, (i2 & 128) != 0 ? fromBankContacts.accountNumber : str5);
        }

        static {
            int i = IsEnabledMessageCompanion + 107;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 4 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromOwnershipLobby;", "Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection;", "Landroid/os/Parcelable;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FromOwnershipLobby extends ToTEDNavDirection implements Parcelable {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final FromOwnershipLobby INSTANCE = new FromOwnershipLobby();
        public static final Parcelable.Creator<FromOwnershipLobby> CREATOR = new Creator();

        private FromOwnershipLobby() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromOwnershipLobby> {
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromOwnershipLobby[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    FlutterError(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                FromOwnershipLobby[] fromOwnershipLobbyArrFlutterError = FlutterError(i);
                int i4 = FlutterError + 87;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 97 / 0;
                }
                return fromOwnershipLobbyArrFlutterError;
            }

            private static FromOwnershipLobby[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                int i4 = i3 % 128;
                FlutterError = i4;
                FromOwnershipLobby[] fromOwnershipLobbyArr = new FromOwnershipLobby[i];
                if (i3 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = i4 + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return fromOwnershipLobbyArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromOwnershipLobby createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 43;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                FromOwnershipLobby fromOwnershipLobbyColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = FlutterError + 71;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return fromOwnershipLobbyColorUtilsCompanion;
            }

            private static FromOwnershipLobby ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 81;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                FromOwnershipLobby fromOwnershipLobby = FromOwnershipLobby.INSTANCE;
                if (i3 != 0) {
                    return fromOwnershipLobby;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtils + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        static {
            int i = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ToTEDNavDirection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
