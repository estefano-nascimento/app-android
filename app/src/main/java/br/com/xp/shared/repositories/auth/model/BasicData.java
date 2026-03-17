package br.com.xp.shared.repositories.auth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Scopes;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJV\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00072\b\b\u0003\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0012J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u001d\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b/\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b0\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b1\u0010\u000f"}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/BasicData;", "Landroid/os/Parcelable;", "", "name", "birthDate", "", "cellPhoneDDD", "", "cellPhone", "phoneDDD", "phone", Scopes.EMAIL, "<init>", "(Ljava/lang/String;Ljava/lang/String;IJIJLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()J", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;IJIJLjava/lang/String;)Lbr/com/xp/shared/repositories/auth/model/BasicData;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "getBirthDate", "I", "getCellPhoneDDD", "J", "getCellPhone", "getPhoneDDD", "getPhone", "getEmail"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BasicData implements Parcelable {
    public static final Parcelable.Creator<BasicData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String birthDate;
    private final long cellPhone;
    private final int cellPhoneDDD;
    private final String email;
    private final String name;
    private final long phone;
    private final int phoneDDD;

    public BasicData(@Json(name = "nome") String str, @Json(name = "dataNascimento") String str2, @Json(name = "dddCelular") int i, @Json(name = "celular") long j, @Json(name = "dddTelefone") int i2, @Json(name = "telefone") long j2, @Json(name = Scopes.EMAIL) String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.name = str;
        this.birthDate = str2;
        this.cellPhoneDDD = i;
        this.cellPhone = j;
        this.phoneDDD = i2;
        this.phone = j2;
        this.email = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        dest.writeString(this.birthDate);
        dest.writeInt(this.cellPhoneDDD);
        dest.writeLong(this.cellPhone);
        dest.writeInt(this.phoneDDD);
        dest.writeLong(this.phone);
        dest.writeString(this.email);
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.birthDate;
        int i2 = this.cellPhoneDDD;
        long j = this.cellPhone;
        int i3 = this.phoneDDD;
        long j2 = this.phone;
        String str3 = this.email;
        StringBuilder sb = new StringBuilder("BasicData(name=");
        sb.append(str);
        sb.append(", birthDate=");
        sb.append(str2);
        sb.append(", cellPhoneDDD=");
        sb.append(i2);
        sb.append(", cellPhone=");
        sb.append(j);
        sb.append(", phoneDDD=");
        sb.append(i3);
        sb.append(", phone=");
        sb.append(j2);
        sb.append(", email=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtils + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.name.hashCode() * 31) + this.birthDate.hashCode()) * 31) + this.cellPhoneDDD) * 31) + UByte$$ExternalSyntheticBackport0.m(this.cellPhone)) * 31) + this.phoneDDD) * 31) + UByte$$ExternalSyntheticBackport0.m(this.phone)) * 31) + this.email.hashCode();
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getPhoneDDD() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.phoneDDD;
        int i6 = i3 + 49;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getPhone() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.phone;
        int i5 = i3 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.name;
            int i4 = 27 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getEmail() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.email;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int getCellPhoneDDD() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.cellPhoneDDD;
        int i6 = i3 + 95;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final long getCellPhone() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.cellPhone;
        int i5 = i2 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBirthDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.birthDate;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 69;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof BasicData)) {
            return false;
        }
        BasicData basicData = (BasicData) other;
        if (!Intrinsics.areEqual(this.name, basicData.name) || !Intrinsics.areEqual(this.birthDate, basicData.birthDate)) {
            return false;
        }
        if (this.cellPhoneDDD != basicData.cellPhoneDDD) {
            int i7 = ColorUtils;
            int i8 = i7 + 27;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i7 + 119;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (this.cellPhone != basicData.cellPhone) {
            return false;
        }
        if (this.phoneDDD != basicData.phoneDDD) {
            int i12 = ColorUtils + 25;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (this.phone != basicData.phone) {
            return false;
        }
        if (Intrinsics.areEqual(this.email, basicData.email)) {
            return true;
        }
        int i14 = ColorUtils + 51;
        IsEnabledMessageCompanion = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final BasicData copy(@Json(name = "nome") String name, @Json(name = "dataNascimento") String birthDate, @Json(name = "dddCelular") int cellPhoneDDD, @Json(name = "celular") long cellPhone, @Json(name = "dddTelefone") int phoneDDD, @Json(name = "telefone") long phone, @Json(name = Scopes.EMAIL) String email) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(birthDate, "");
        Intrinsics.checkNotNullParameter(email, "");
        BasicData basicData = new BasicData(name, birthDate, cellPhoneDDD, cellPhone, phoneDDD, phone, email);
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 95 / 0;
        }
        return basicData;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.email;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.phone;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.phoneDDD;
        int i6 = i3 + 71;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BasicData> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BasicData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            BasicData[] basicDataArrColorUtils = ColorUtils(i);
            if (i4 == 0) {
                int i5 = 84 / 0;
            }
            int i6 = ColorUtils + 117;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return basicDataArrColorUtils;
        }

        private static BasicData[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 105;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            BasicData[] basicDataArr = new BasicData[i];
            int i6 = i4 + 33;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return basicDataArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BasicData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            BasicData basicDataFlutterError = FlutterError(parcel);
            int i4 = FlutterError + 41;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return basicDataFlutterError;
            }
            throw null;
        }

        private static BasicData FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            BasicData basicData = new BasicData(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readLong(), parcel.readString());
            int i2 = FlutterError + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 52 / 0;
            }
            return basicData;
        }
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cellPhone;
        }
        int i3 = 24 / 0;
        return this.cellPhone;
    }

    public final int component3() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 117;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.cellPhoneDDD;
            int i5 = 26 / 0;
        } else {
            i = this.cellPhoneDDD;
        }
        int i6 = i4 + 37;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.birthDate;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return str;
    }

    public static /* synthetic */ BasicData copy$default(BasicData basicData, String str, String str2, int i, long j, int i2, long j2, String str3, int i3, Object obj) {
        String str4;
        String str5;
        long j3;
        int i4;
        long j4;
        String str6;
        int i5 = 2 % 2;
        int i6 = ColorUtils + 21;
        int i7 = i6 % 128;
        IsEnabledMessageCompanion = i7;
        if (i6 % 2 == 0 ? (i3 & 1) == 0 : (i3 & 1) == 0) {
            str4 = str;
        } else {
            int i8 = i7 + 121;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str4 = basicData.name;
        }
        if ((i3 & 2) != 0) {
            int i10 = ColorUtils + 99;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            str5 = basicData.birthDate;
        } else {
            str5 = str2;
        }
        int i12 = (i3 & 4) != 0 ? basicData.cellPhoneDDD : i;
        if ((i3 & 8) != 0) {
            int i13 = IsEnabledMessageCompanion + 5;
            ColorUtils = i13 % 128;
            if (i13 % 2 == 0) {
                j3 = basicData.cellPhone;
                int i14 = 66 / 0;
            } else {
                j3 = basicData.cellPhone;
            }
        } else {
            j3 = j;
        }
        if ((i3 & 16) != 0) {
            int i15 = ColorUtils + 3;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            i4 = basicData.phoneDDD;
        } else {
            i4 = i2;
        }
        Object obj2 = null;
        if ((i3 & 32) != 0) {
            int i17 = ColorUtils + 63;
            IsEnabledMessageCompanion = i17 % 128;
            if (i17 % 2 != 0) {
                long j5 = basicData.phone;
                obj2.hashCode();
                throw null;
            }
            j4 = basicData.phone;
        } else {
            j4 = j2;
        }
        if ((i3 & 64) != 0) {
            int i18 = IsEnabledMessageCompanion + 51;
            ColorUtils = i18 % 128;
            if (i18 % 2 == 0) {
                String str7 = basicData.email;
                throw null;
            }
            str6 = basicData.email;
        } else {
            str6 = str3;
        }
        return basicData.copy(str4, str5, i12, j3, i4, j4, str6);
    }

    static {
        int i = ColorUtilsCompanion + 83;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
