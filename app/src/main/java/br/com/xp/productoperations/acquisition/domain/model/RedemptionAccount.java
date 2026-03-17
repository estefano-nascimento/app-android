package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b*\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b+\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;", "Landroid/os/Parcelable;", "", "bankCode", "", "bankName", "agency", "account", "accountDigit", "bankAccountType", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getBankCode", "Ljava/lang/String;", "getBankName", "getAgency", "getAccount", "getAccountDigit", "getBankAccountType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RedemptionAccount implements Parcelable {
    public static final Parcelable.Creator<RedemptionAccount> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String account;
    private final String accountDigit;
    private final int agency;
    private final String bankAccountType;
    private final int bankCode;
    private final String bankName;

    public RedemptionAccount(int i, String str, int i2, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.bankCode = i;
        this.bankName = str;
        this.agency = i2;
        this.account = str2;
        this.accountDigit = str3;
        this.bankAccountType = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.bankCode);
        dest.writeString(this.bankName);
        dest.writeInt(this.agency);
        dest.writeString(this.account);
        dest.writeString(this.accountDigit);
        dest.writeString(this.bankAccountType);
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.bankCode;
        String str = this.bankName;
        int i3 = this.agency;
        String str2 = this.account;
        String str3 = this.accountDigit;
        String str4 = this.bankAccountType;
        StringBuilder sb = new StringBuilder("RedemptionAccount(bankCode=");
        sb.append(i2);
        sb.append(", bankName=");
        sb.append(str);
        sb.append(", agency=");
        sb.append(i3);
        sb.append(", account=");
        sb.append(str2);
        sb.append(", accountDigit=");
        sb.append(str3);
        sb.append(", bankAccountType=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.bankCode * 31) + this.bankName.hashCode()) * 31) + this.agency) * 31) + this.account.hashCode()) * 31) + this.accountDigit.hashCode()) * 31) + this.bankAccountType.hashCode();
        int i4 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final int getBankCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.bankCode;
            int i5 = 71 / 0;
        } else {
            i = this.bankCode;
        }
        int i6 = i3 + 95;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    public final String getBankAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bankAccountType;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    public final int getAgency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.agency;
        }
        throw null;
    }

    public final String getAccountDigit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountDigit;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof RedemptionAccount)) {
            int i3 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RedemptionAccount redemptionAccount = (RedemptionAccount) other;
        if (this.bankCode != redemptionAccount.bankCode || !Intrinsics.areEqual(this.bankName, redemptionAccount.bankName) || this.agency != redemptionAccount.agency) {
            return false;
        }
        if (!Intrinsics.areEqual(this.account, redemptionAccount.account)) {
            int i4 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.accountDigit, redemptionAccount.accountDigit)) {
            int i6 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.bankAccountType, redemptionAccount.bankAccountType)) {
            return true;
        }
        int i8 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final RedemptionAccount copy(int bankCode, String bankName, int agency, String account, String accountDigit, String bankAccountType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(accountDigit, "");
        Intrinsics.checkNotNullParameter(bankAccountType, "");
        RedemptionAccount redemptionAccount = new RedemptionAccount(bankCode, bankName, agency, account, accountDigit, bankAccountType);
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return redemptionAccount;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankAccountType;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountDigit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RedemptionAccount> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RedemptionAccount[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 7;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            RedemptionAccount[] redemptionAccountArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtilsCompanion + 21;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return redemptionAccountArrIsEnabledMessage;
        }

        private static RedemptionAccount[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            RedemptionAccount[] redemptionAccountArr = new RedemptionAccount[i];
            int i6 = i3 + 77;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return redemptionAccountArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RedemptionAccount createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError(parcel);
                throw null;
            }
            RedemptionAccount redemptionAccountFlutterError = FlutterError(parcel);
            int i3 = ColorUtils + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return redemptionAccountFlutterError;
        }

        private static RedemptionAccount FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            RedemptionAccount redemptionAccount = new RedemptionAccount(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return redemptionAccount;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.account;
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.agency;
        int i6 = i2 + 37;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.bankName;
        int i4 = i2 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankCode;
        }
        throw null;
    }

    public static /* synthetic */ RedemptionAccount copy$default(RedemptionAccount redemptionAccount, int i, String str, int i2, String str2, String str3, String str4, int i3, Object obj) {
        String str5;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessageCompanion;
        int i6 = i5 + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        if ((i3 & 1) != 0) {
            int i8 = i5 + 25;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = redemptionAccount.bankCode;
                throw null;
            }
            i = redemptionAccount.bankCode;
        }
        int i10 = i;
        if ((i3 & 2) != 0) {
            int i11 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                str5 = redemptionAccount.bankName;
                int i12 = 22 / 0;
            } else {
                str5 = redemptionAccount.bankName;
            }
            str = str5;
        }
        String str6 = str;
        if ((i3 & 4) != 0) {
            i2 = redemptionAccount.agency;
        }
        int i13 = i2;
        if ((i3 & 8) != 0) {
            str2 = redemptionAccount.account;
        }
        String str7 = str2;
        if ((i3 & 16) != 0) {
            str3 = redemptionAccount.accountDigit;
        }
        String str8 = str3;
        if ((i3 & 32) != 0) {
            int i14 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i14 % 128;
            if (i14 % 2 == 0) {
                String str9 = redemptionAccount.bankAccountType;
                throw null;
            }
            str4 = redemptionAccount.bankAccountType;
        }
        return redemptionAccount.copy(i10, str6, i13, str7, str8, str4);
    }

    static {
        int i = FlutterError + 87;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
