package br.com.xp.carteira.splash.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import br.com.xpinc.mobile.commons.extensions.CPFUtilsKt;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jd\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b#\u0010\u001eJ\u0010\u0010$\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b$\u0010\u0010J\u001d\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b-\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b.\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b/\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b0\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b1\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b2\u0010\u0010R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b\f\u0010\u0019"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/PersonalAccount;", "Landroid/os/Parcelable;", "Lbr/com/xp/carteira/splash/domain/model/Account;", "", "document", "tradingName", "type", "name", "tradingAccount", "registerDate", "recadDate", "", "isRicoBrand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getFormattedDocument", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xp/carteira/splash/domain/model/PersonalAccount;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDocument", "getTradingName", "getType", "getName", "getTradingAccount", "getRegisterDate", "getRecadDate", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PersonalAccount implements Parcelable, Account {
    public static final Parcelable.Creator<PersonalAccount> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private final String document;
    private final boolean isRicoBrand;
    private final String name;
    private final String recadDate;
    private final String registerDate;
    private final String tradingAccount;
    private final String tradingName;
    private final String type;

    public PersonalAccount(String str, String str2, String str3, String str4, @Json(name = "cdCliente") String str5, @Json(name = "dataCadastro") String str6, @Json(name = "dataRecadastramento") String str7, @Json(name = "rico") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.document = str;
        this.tradingName = str2;
        this.type = str3;
        this.name = str4;
        this.tradingAccount = str5;
        this.registerDate = str6;
        this.recadDate = str7;
        this.isRicoBrand = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PersonalAccount(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12 = null;
        String str13 = "";
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 13;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str12.hashCode();
                throw null;
            }
            int i4 = i2 + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str8 = "";
        } else {
            str8 = str;
        }
        String str14 = (i & 2) != 0 ? "" : str2;
        boolean z2 = false;
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 7;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 0 / 0;
            }
            str9 = "";
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            int i9 = FlutterError + 21;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                str12.hashCode();
                throw null;
            }
            str10 = "";
        } else {
            str10 = str4;
        }
        if ((i & 16) != 0) {
            int i10 = ColorUtils + 43;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
        } else {
            str13 = str5;
        }
        if ((i & 32) != 0) {
            int i13 = FlutterError + 23;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            str11 = null;
        } else {
            str11 = str6;
        }
        if ((i & 64) != 0) {
            int i15 = ColorUtils + 83;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
        } else {
            str12 = str7;
        }
        if ((i & 128) != 0) {
            int i17 = 2 % 2;
        } else {
            z2 = z;
        }
        this(str8, str14, str9, str10, str13, str11, str12, z2);
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getFormattedDocument() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            CPFUtilsKt.ColorUtils(getDocument());
            throw null;
        }
        String strColorUtils = CPFUtilsKt.ColorUtils(getDocument());
        int i3 = ColorUtils + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 88 / 0;
        }
        return strColorUtils;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.document);
        dest.writeString(this.tradingName);
        dest.writeString(this.type);
        dest.writeString(this.name);
        dest.writeString(this.tradingAccount);
        dest.writeString(this.registerDate);
        dest.writeString(this.recadDate);
        dest.writeInt(this.isRicoBrand ? 1 : 0);
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.document;
        String str2 = this.tradingName;
        String str3 = this.type;
        String str4 = this.name;
        String str5 = this.tradingAccount;
        String str6 = this.registerDate;
        String str7 = this.recadDate;
        boolean z = this.isRicoBrand;
        StringBuilder sb = new StringBuilder("PersonalAccount(document=");
        sb.append(str);
        sb.append(", tradingName=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(str3);
        sb.append(", name=");
        sb.append(str4);
        sb.append(", tradingAccount=");
        sb.append(str5);
        sb.append(", registerDate=");
        sb.append(str6);
        sb.append(", recadDate=");
        sb.append(str7);
        sb.append(", isRicoBrand=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isRicoBrand() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isRicoBrand;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.document.hashCode();
        int iHashCode3 = this.tradingName.hashCode();
        int iHashCode4 = this.type.hashCode();
        int iHashCode5 = this.name.hashCode();
        int iHashCode6 = this.tradingAccount.hashCode();
        String str = this.registerDate;
        if (str == null) {
            int i4 = FlutterError + 37;
            ColorUtils = i4 % 128;
            iHashCode = i4 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.recadDate;
        return (((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.isRicoBrand);
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getTradingName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradingName;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getTradingAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.tradingAccount;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getRegisterDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.registerDate;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getRecadDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.recadDate;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getDocument() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.document;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalAccount)) {
            return false;
        }
        PersonalAccount personalAccount = (PersonalAccount) other;
        if (!Intrinsics.areEqual(this.document, personalAccount.document)) {
            int i2 = FlutterError + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.tradingName, personalAccount.tradingName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.type, personalAccount.type)) {
            int i4 = FlutterError + 63;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, personalAccount.name) || !Intrinsics.areEqual(this.tradingAccount, personalAccount.tradingAccount) || !Intrinsics.areEqual(this.registerDate, personalAccount.registerDate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.recadDate, personalAccount.recadDate)) {
            int i6 = ColorUtils;
            int i7 = i6 + 99;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 49;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.isRicoBrand == personalAccount.isRicoBrand) {
            return true;
        }
        int i11 = FlutterError;
        int i12 = i11 + 51;
        ColorUtils = i12 % 128;
        int i13 = i12 % 2;
        int i14 = i11 + 75;
        ColorUtils = i14 % 128;
        if (i14 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final PersonalAccount copy(String document, String tradingName, String type, String name, @Json(name = "cdCliente") String tradingAccount, @Json(name = "dataCadastro") String registerDate, @Json(name = "dataRecadastramento") String recadDate, @Json(name = "rico") boolean isRicoBrand) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(tradingName, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(tradingAccount, "");
        PersonalAccount personalAccount = new PersonalAccount(document, tradingName, type, name, tradingAccount, registerDate, recadDate, isRicoBrand);
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return personalAccount;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isRicoBrand;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.recadDate;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.registerDate;
            int i4 = 8 / 0;
        } else {
            str = this.registerDate;
        }
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tradingAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.name;
            int i4 = 36 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PersonalAccount> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PersonalAccount[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 103;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            PersonalAccount[] personalAccountArrNewArray = newArray(i);
            int i5 = ColorUtils + 93;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return personalAccountArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PersonalAccount[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 61;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            PersonalAccount[] personalAccountArr = new PersonalAccount[i];
            int i6 = i4 + 49;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return personalAccountArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PersonalAccount createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return createFromParcel(parcel);
            }
            createFromParcel(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PersonalAccount createFromParcel(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                int i4 = FlutterError + 65;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                z = false;
            }
            return new PersonalAccount(string, string2, string3, string4, string5, string6, string7, z);
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tradingName;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PersonalAccount copy$default(PersonalAccount personalAccount, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i, Object obj) {
        String str8;
        String str9;
        boolean z2;
        int i2 = 2 % 2;
        String str10 = (i & 1) != 0 ? personalAccount.document : str;
        String str11 = (i & 2) != 0 ? personalAccount.tradingName : str2;
        if ((i & 4) != 0) {
            int i3 = ColorUtils + 67;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                String str12 = personalAccount.type;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str8 = personalAccount.type;
        } else {
            str8 = str3;
        }
        String str13 = (i & 8) != 0 ? personalAccount.name : str4;
        String str14 = (i & 16) != 0 ? personalAccount.tradingAccount : str5;
        if ((i & 32) != 0) {
            int i4 = ColorUtils + 51;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                str9 = personalAccount.registerDate;
                int i5 = 91 / 0;
            } else {
                str9 = personalAccount.registerDate;
            }
        } else {
            str9 = str6;
        }
        String str15 = (i & 64) != 0 ? personalAccount.recadDate : str7;
        if ((i & 128) != 0) {
            int i6 = ColorUtils + 29;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            z2 = personalAccount.isRicoBrand;
        } else {
            z2 = z;
        }
        return personalAccount.copy(str10, str11, str8, str13, str14, str9, str15, z2);
    }

    public PersonalAccount() {
        this(null, null, null, null, null, null, null, false, 255, null);
    }

    static {
        int i = IsEnabledMessage + 95;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 45 / 0;
        }
    }
}
