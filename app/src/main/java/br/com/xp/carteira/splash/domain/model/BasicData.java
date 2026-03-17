package br.com.xp.carteira.splash.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.google.android.gms.common.Scopes;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJV\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00072\b\b\u0003\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0012J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u001d\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b/\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b0\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b1\u0010\u000f"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/BasicData;", "Landroid/os/Parcelable;", "", "name", "birthDate", "", "cellPhoneDDD", "", "cellPhone", "phoneDDD", "phone", Scopes.EMAIL, "<init>", "(Ljava/lang/String;Ljava/lang/String;IJIJLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()J", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;IJIJLjava/lang/String;)Lbr/com/xp/carteira/splash/domain/model/BasicData;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "getBirthDate", "I", "getCellPhoneDDD", "J", "getCellPhone", "getPhoneDDD", "getPhone", "getEmail"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BasicData implements Parcelable {
    public static final Parcelable.Creator<BasicData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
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
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        dest.writeString(this.birthDate);
        dest.writeInt(this.cellPhoneDDD);
        dest.writeLong(this.cellPhone);
        dest.writeInt(this.phoneDDD);
        dest.writeLong(this.phone);
        dest.writeString(this.email);
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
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
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.name.hashCode() * 31) + this.birthDate.hashCode()) * 31) + this.cellPhoneDDD) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.cellPhone)) * 31) + this.phoneDDD) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.phone)) * 31) + this.email.hashCode();
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getPhoneDDD() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.phoneDDD;
        int i6 = i3 + 105;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final long getPhone() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.phone;
        }
        int i3 = 48 / 0;
        return this.phone;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getEmail() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.email;
        int i4 = i2 + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getCellPhoneDDD() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.cellPhoneDDD;
        int i6 = i3 + 43;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 8 / 0;
        }
        return i5;
    }

    public final long getCellPhone() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cellPhone;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBirthDate() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.birthDate;
            int i4 = 57 / 0;
        } else {
            str = this.birthDate;
        }
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 1;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof BasicData)) {
            int i3 = ColorUtils + 27;
            ColorUtilsCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        BasicData basicData = (BasicData) other;
        if (!Intrinsics.areEqual(this.name, basicData.name) || !Intrinsics.areEqual(this.birthDate, basicData.birthDate)) {
            return false;
        }
        if (this.cellPhoneDDD != basicData.cellPhoneDDD) {
            int i4 = ColorUtilsCompanion + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.cellPhone != basicData.cellPhone) {
            return false;
        }
        if (this.phoneDDD != basicData.phoneDDD) {
            int i6 = ColorUtils + 101;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.phone != basicData.phone) {
            int i8 = ColorUtils + 59;
            ColorUtilsCompanion = i8 % 128;
            return i8 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.email, basicData.email)) {
            return true;
        }
        int i9 = ColorUtils + 97;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final BasicData copy(@Json(name = "nome") String name, @Json(name = "dataNascimento") String birthDate, @Json(name = "dddCelular") int cellPhoneDDD, @Json(name = "celular") long cellPhone, @Json(name = "dddTelefone") int phoneDDD, @Json(name = "telefone") long phone, @Json(name = Scopes.EMAIL) String email) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(birthDate, "");
        Intrinsics.checkNotNullParameter(email, "");
        BasicData basicData = new BasicData(name, birthDate, cellPhoneDDD, cellPhone, phoneDDD, phone, email);
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return basicData;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.email;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.phone;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.phoneDDD;
            int i5 = 73 / 0;
        } else {
            i = this.phoneDDD;
        }
        int i6 = i3 + 89;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BasicData> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BasicData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 109;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return newArray(i);
            }
            newArray(i);
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 35;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            BasicData[] basicDataArr = new BasicData[i];
            int i6 = i3 + 29;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return basicDataArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BasicData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            BasicData basicDataCreateFromParcel = createFromParcel(parcel);
            int i4 = ColorUtils + 79;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return basicDataCreateFromParcel;
            }
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            BasicData basicData = new BasicData(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readLong(), parcel.readString());
            int i2 = ColorUtils + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return basicData;
        }
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cellPhone;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.cellPhoneDDD;
        int i6 = i2 + 69;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.birthDate;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ BasicData copy$default(BasicData basicData, String str, String str2, int i, long j, int i2, long j2, String str3, int i3, Object obj) {
        String str4;
        int i4;
        long j3;
        int i5;
        String str5;
        int i6 = 2 % 2;
        Object obj2 = null;
        if ((i3 & 1) != 0) {
            int i7 = ColorUtils + 7;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str6 = basicData.name;
                throw null;
            }
            str4 = basicData.name;
        } else {
            str4 = str;
        }
        String str7 = (i3 & 2) != 0 ? basicData.birthDate : str2;
        if ((i3 & 4) != 0) {
            int i8 = ColorUtils + 113;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                i4 = basicData.cellPhoneDDD;
                int i9 = 14 / 0;
            } else {
                i4 = basicData.cellPhoneDDD;
            }
        } else {
            i4 = i;
        }
        if ((i3 & 8) != 0) {
            int i10 = ColorUtils + 109;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                long j4 = basicData.cellPhone;
                obj2.hashCode();
                throw null;
            }
            j3 = basicData.cellPhone;
        } else {
            j3 = j;
        }
        if ((i3 & 16) != 0) {
            int i11 = ColorUtils + 93;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            i5 = basicData.phoneDDD;
        } else {
            i5 = i2;
        }
        long j5 = (i3 & 32) != 0 ? basicData.phone : j2;
        if ((i3 & 64) != 0) {
            int i13 = ColorUtilsCompanion + 87;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            str5 = basicData.email;
        } else {
            str5 = str3;
        }
        return basicData.copy(str4, str7, i4, j3, i5, j5, str5);
    }

    static {
        int i = FlutterError + 71;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
