package br.com.xp.carteira.splash.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JX\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u000eR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u00101"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/SharedCustomer;", "Landroid/os/Parcelable;", "", "CPF", "account", "hash", "deviceID", "phoneNumber", "name", "", "brand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lbr/com/xp/carteira/splash/domain/model/SharedCustomer;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCPF", "getAccount", "getHash", "getDeviceID", "getPhoneNumber", "getName", "Ljava/lang/Integer;", "getBrand", "setBrand", "(Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SharedCustomer implements Parcelable {
    public static final Parcelable.Creator<SharedCustomer> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String CPF;
    private final String account;
    private Integer brand;
    private final String deviceID;
    private final String hash;
    private final String name;
    private final String phoneNumber;

    public SharedCustomer(String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.CPF = str;
        this.account = str2;
        this.hash = str3;
        this.deviceID = str4;
        this.phoneNumber = str5;
        this.name = str6;
        this.brand = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SharedCustomer(String str, String str2, String str3, String str4, String str5, String str6, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        if ((i & 64) != 0) {
            int i2 = FlutterError + 125;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                int i4 = 48 / 0;
            }
            int i5 = i3 + 73;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        this(str, str2, str3, str4, str5, str6, num2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.CPF);
        dest.writeString(this.account);
        dest.writeString(this.hash);
        dest.writeString(this.deviceID);
        dest.writeString(this.phoneNumber);
        dest.writeString(this.name);
        Integer num = this.brand;
        if (num == null) {
            int i4 = FlutterError + 101;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.CPF;
        String str2 = this.account;
        String str3 = this.hash;
        String str4 = this.deviceID;
        String str5 = this.phoneNumber;
        String str6 = this.name;
        Integer num = this.brand;
        StringBuilder sb = new StringBuilder("SharedCustomer(CPF=");
        sb.append(str);
        sb.append(", account=");
        sb.append(str2);
        sb.append(", hash=");
        sb.append(str3);
        sb.append(", deviceID=");
        sb.append(str4);
        sb.append(", phoneNumber=");
        sb.append(str5);
        sb.append(", name=");
        sb.append(str6);
        sb.append(", brand=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setBrand(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.brand = num;
        if (i4 != 0) {
            int i5 = 75 / 0;
        }
        int i6 = i2 + 27;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.CPF.hashCode();
        int iHashCode2 = this.account.hashCode();
        int iHashCode3 = this.hash.hashCode();
        int iHashCode4 = this.deviceID.hashCode();
        int iHashCode5 = this.phoneNumber.hashCode();
        int iHashCode6 = this.name.hashCode();
        Integer num = this.brand;
        int iHashCode7 = (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (num == null ? 0 : num.hashCode());
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode7;
    }

    public final String getPhoneNumber() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.phoneNumber;
            int i4 = 16 / 0;
        } else {
            str = this.phoneNumber;
        }
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getHash() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.hash;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDeviceID() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceID;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCPF() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.CPF;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer getBrand() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.brand;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SharedCustomer)) {
            int i7 = i3 + 3;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        SharedCustomer sharedCustomer = (SharedCustomer) other;
        if (!Intrinsics.areEqual(this.CPF, sharedCustomer.CPF)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.account, sharedCustomer.account)) {
            int i9 = FlutterError + 87;
            IsEnabledMessageCompanion = i9 % 128;
            return i9 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.hash, sharedCustomer.hash)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.deviceID, sharedCustomer.deviceID)) {
            int i10 = FlutterError + 9;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.phoneNumber, sharedCustomer.phoneNumber) || !Intrinsics.areEqual(this.name, sharedCustomer.name)) {
            return false;
        }
        if (Intrinsics.areEqual(this.brand, sharedCustomer.brand)) {
            return true;
        }
        int i12 = FlutterError + 53;
        IsEnabledMessageCompanion = i12 % 128;
        return i12 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final SharedCustomer copy(String CPF, String account, String hash, String deviceID, String phoneNumber, String name, Integer brand) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(CPF, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(hash, "");
        Intrinsics.checkNotNullParameter(deviceID, "");
        Intrinsics.checkNotNullParameter(phoneNumber, "");
        Intrinsics.checkNotNullParameter(name, "");
        SharedCustomer sharedCustomer = new SharedCustomer(CPF, account, hash, deviceID, phoneNumber, name, brand);
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sharedCustomer;
    }

    public final Integer component7() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            num = this.brand;
            int i4 = 56 / 0;
        } else {
            num = this.brand;
        }
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.phoneNumber;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SharedCustomer> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharedCustomer[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            SharedCustomer[] sharedCustomerArrNewArray = newArray(i);
            int i5 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return sharedCustomerArrNewArray;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SharedCustomer[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 115;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            SharedCustomer[] sharedCustomerArr = new SharedCustomer[i];
            if (i3 % 2 != 0) {
                int i5 = 4 / 0;
            }
            int i6 = i4 + 33;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return sharedCustomerArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SharedCustomer createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return createFromParcel(parcel);
            }
            createFromParcel(parcel);
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SharedCustomer createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Integer numValueOf = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 == 0) {
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readInt();
                throw null;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i4 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 22 / 0;
                }
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new SharedCustomer(string, string2, string3, string4, string5, string6, numValueOf);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.deviceID;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.hash;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.CPF;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public static /* synthetic */ SharedCustomer copy$default(SharedCustomer sharedCustomer, String str, String str2, String str3, String str4, String str5, String str6, Integer num, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        int i2 = 2 % 2;
        String str10 = (i & 1) != 0 ? sharedCustomer.CPF : str;
        String str11 = (i & 2) != 0 ? sharedCustomer.account : str2;
        String str12 = (i & 4) != 0 ? sharedCustomer.hash : str3;
        if ((i & 8) != 0) {
            int i3 = FlutterError + 45;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str7 = sharedCustomer.deviceID;
                int i4 = 62 / 0;
            } else {
                str7 = sharedCustomer.deviceID;
            }
        } else {
            str7 = str4;
        }
        Object obj2 = null;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 7;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str13 = sharedCustomer.phoneNumber;
                throw null;
            }
            str8 = sharedCustomer.phoneNumber;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i6 = IsEnabledMessageCompanion + 45;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                String str14 = sharedCustomer.name;
                obj2.hashCode();
                throw null;
            }
            str9 = sharedCustomer.name;
        } else {
            str9 = str6;
        }
        return sharedCustomer.copy(str10, str11, str12, str7, str8, str9, (i & 64) != 0 ? sharedCustomer.brand : num);
    }

    static {
        int i = IsEnabledMessage + 41;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 93 / 0;
        }
    }
}
