package br.com.xp.carteira.splash.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.extensions.CNPJUtilsKt;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\fJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b&\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b'\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b(\u0010\fR\u001a\u0010\b\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b)\u0010\f"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/CompanyAccount;", "Landroid/os/Parcelable;", "Lbr/com/xp/carteira/splash/domain/model/Account;", "", "document", "tradingName", "tradingAccount", "type", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFormattedDocument", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/carteira/splash/domain/model/CompanyAccount;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDocument", "getTradingName", "getTradingAccount", "getType", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CompanyAccount implements Parcelable, Account {
    public static final Parcelable.Creator<CompanyAccount> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String document;
    private final String name;
    private final String tradingAccount;
    private final String tradingName;
    private final String type;

    public CompanyAccount(@Json(name = "cnpj") String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.document = str;
        this.tradingName = str2;
        this.tradingAccount = str3;
        this.type = str4;
        this.name = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CompanyAccount(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        String str8;
        String str9 = (i & 1) != 0 ? "" : str;
        String str10 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            int i2 = FlutterError + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str6 = "";
        } else {
            str6 = str3;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 81;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 95 / 0;
            }
            str7 = "";
        } else {
            str7 = str4;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtilsCompanion + 5;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            str8 = "";
        } else {
            str8 = str5;
        }
        this(str9, str10, str6, str7, str8);
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getFormattedDocument() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            CNPJUtilsKt.IsEnabledMessageCompanion(getDocument());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessageCompanion = CNPJUtilsKt.IsEnabledMessageCompanion(getDocument());
        int i3 = FlutterError + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.document);
        dest.writeString(this.tradingName);
        dest.writeString(this.tradingAccount);
        dest.writeString(this.type);
        dest.writeString(this.name);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.document;
        String str2 = this.tradingName;
        String str3 = this.tradingAccount;
        String str4 = this.type;
        String str5 = this.name;
        StringBuilder sb = new StringBuilder("CompanyAccount(document=");
        sb.append(str);
        sb.append(", tradingName=");
        sb.append(str2);
        sb.append(", tradingAccount=");
        sb.append(str3);
        sb.append(", type=");
        sb.append(str4);
        sb.append(", name=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.document.hashCode() * 31) + this.tradingName.hashCode()) * 31) + this.tradingAccount.hashCode()) * 31) + this.type.hashCode()) * 31) + this.name.hashCode();
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return iHashCode;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getTradingName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.tradingName;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getTradingAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.tradingAccount;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.Account
    public final String getDocument() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 45;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof CompanyAccount)) {
            int i8 = i2 + 55;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        CompanyAccount companyAccount = (CompanyAccount) other;
        if (!Intrinsics.areEqual(this.document, companyAccount.document)) {
            int i10 = ColorUtilsCompanion + 111;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.tradingName, companyAccount.tradingName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tradingAccount, companyAccount.tradingAccount)) {
            int i11 = ColorUtilsCompanion + 53;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.type, companyAccount.type)) {
            return false;
        }
        if (Intrinsics.areEqual(this.name, companyAccount.name)) {
            return true;
        }
        int i13 = FlutterError + 37;
        ColorUtilsCompanion = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final CompanyAccount copy(@Json(name = "cnpj") String document, String tradingName, String tradingAccount, String type, String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(tradingName, "");
        Intrinsics.checkNotNullParameter(tradingAccount, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(name, "");
        CompanyAccount companyAccount = new CompanyAccount(document, tradingName, tradingAccount, type, name);
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 21 / 0;
        }
        return companyAccount;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CompanyAccount> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CompanyAccount[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                newArray(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            CompanyAccount[] companyAccountArrNewArray = newArray(i);
            int i4 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return companyAccountArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CompanyAccount[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 85;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            CompanyAccount[] companyAccountArr = new CompanyAccount[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 69;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return companyAccountArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CompanyAccount createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            CompanyAccount companyAccountCreateFromParcel = createFromParcel(parcel);
            int i4 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return companyAccountCreateFromParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CompanyAccount createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CompanyAccount companyAccount = new CompanyAccount(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return companyAccount;
        }
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.tradingAccount;
            int i4 = 32 / 0;
        } else {
            str = this.tradingAccount;
        }
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradingName;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.document;
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
        return str;
    }

    public static /* synthetic */ CompanyAccount copy$default(CompanyAccount companyAccount, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 29;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = companyAccount.document;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 113;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = companyAccount.tradingName;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = companyAccount.tradingAccount;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = companyAccount.type;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = companyAccount.name;
            int i7 = FlutterError + 31;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 3 / 5;
            }
        }
        return companyAccount.copy(str6, str7, str8, str9, str5);
    }

    public CompanyAccount() {
        this(null, null, null, null, null, 31, null);
    }

    static {
        int i = ColorUtils + 33;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
