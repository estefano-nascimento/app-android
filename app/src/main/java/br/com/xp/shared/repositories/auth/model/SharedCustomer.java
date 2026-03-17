package br.com.xp.shared.repositories.auth.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JX\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u000eR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u00101"}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/SharedCustomer;", "Landroid/os/Parcelable;", "", "CPF", "account", "hash", "deviceID", "phoneNumber", "name", "", "brand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lbr/com/xp/shared/repositories/auth/model/SharedCustomer;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCPF", "getAccount", "getHash", "getDeviceID", "getPhoneNumber", "getName", "Ljava/lang/Integer;", "getBrand", "setBrand", "(Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SharedCustomer implements Parcelable {
    public static final Parcelable.Creator<SharedCustomer> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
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
            int i2 = FlutterError + 23;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                int i4 = 16 / 0;
            }
            int i5 = i3 + 1;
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
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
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
            int i4 = FlutterError + 85;
            ColorUtilsCompanion = i4 % 128;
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
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setBrand(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.brand = num;
        if (i4 != 0) {
            int i5 = 11 / 0;
        }
        int i6 = i3 + 109;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.CPF.hashCode();
        int iHashCode3 = this.account.hashCode();
        int iHashCode4 = this.hash.hashCode();
        int iHashCode5 = this.deviceID.hashCode();
        int iHashCode6 = this.phoneNumber.hashCode();
        int iHashCode7 = this.name.hashCode();
        Integer num = this.brand;
        if (num == null) {
            int i4 = FlutterError + 55;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        int i6 = (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode;
        int i7 = ColorUtilsCompanion + 77;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final String getPhoneNumber() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.phoneNumber;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHash() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.hash;
        int i4 = i3 + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDeviceID() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceID;
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCPF() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.CPF;
        }
        throw null;
    }

    public final Integer getBrand() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.brand;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedCustomer)) {
            return false;
        }
        SharedCustomer sharedCustomer = (SharedCustomer) other;
        if (!Intrinsics.areEqual(this.CPF, sharedCustomer.CPF) || (!Intrinsics.areEqual(this.account, sharedCustomer.account))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.hash, sharedCustomer.hash)) {
            int i2 = ColorUtilsCompanion + 107;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.deviceID, sharedCustomer.deviceID) || !Intrinsics.areEqual(this.phoneNumber, sharedCustomer.phoneNumber) || !Intrinsics.areEqual(this.name, sharedCustomer.name)) {
            return false;
        }
        if (Intrinsics.areEqual(this.brand, sharedCustomer.brand)) {
            int i4 = FlutterError + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = ColorUtilsCompanion + 121;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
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
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 37 / 0;
        }
        return sharedCustomer;
    }

    public final Integer component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.brand;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.phoneNumber;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SharedCustomer> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharedCustomer[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 17;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return IsEnabledMessageCompanion(i);
            }
            IsEnabledMessageCompanion(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static SharedCustomer[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 35;
            FlutterError = i3 % 128;
            SharedCustomer[] sharedCustomerArr = new SharedCustomer[i];
            if (i3 % 2 == 0) {
                return sharedCustomerArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharedCustomer createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SharedCustomer sharedCustomerIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            if (i3 != 0) {
                int i4 = 8 / 0;
            }
            return sharedCustomerIsEnabledMessageCompanion;
        }

        private static SharedCustomer IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Integer numValueOf = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readInt();
                numValueOf.hashCode();
                throw null;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
                int i4 = ColorUtilsCompanion + 17;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
            return new SharedCustomer(string, string2, string3, string4, string5, string6, numValueOf);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.deviceID;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.hash;
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.account;
        int i4 = i3 + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.CPF;
        }
        throw null;
    }

    public static /* synthetic */ SharedCustomer copy$default(SharedCustomer sharedCustomer, String str, String str2, String str3, String str4, String str5, String str6, Integer num, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        Integer num2;
        int i2 = 2 % 2;
        int i3 = FlutterError + 111;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str7 = sharedCustomer.CPF;
            int i6 = i4 + 11;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str7 = str;
        }
        String str10 = (i & 2) != 0 ? sharedCustomer.account : str2;
        String str11 = (i & 4) != 0 ? sharedCustomer.hash : str3;
        String str12 = (i & 8) != 0 ? sharedCustomer.deviceID : str4;
        Object obj2 = null;
        if ((i & 16) != 0) {
            int i8 = i4 + 89;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                String str13 = sharedCustomer.phoneNumber;
                throw null;
            }
            str8 = sharedCustomer.phoneNumber;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i9 = i4 + 81;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            str9 = sharedCustomer.name;
        } else {
            str9 = str6;
        }
        if ((i & 64) != 0) {
            int i11 = FlutterError;
            int i12 = i11 + 25;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                Integer num3 = sharedCustomer.brand;
                obj2.hashCode();
                throw null;
            }
            num2 = sharedCustomer.brand;
            int i13 = i11 + 123;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
        } else {
            num2 = num;
        }
        return sharedCustomer.copy(str7, str10, str11, str12, str8, str9, num2);
    }

    static {
        int i = IsEnabledMessageCompanion + 95;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 95 / 0;
        }
    }
}
