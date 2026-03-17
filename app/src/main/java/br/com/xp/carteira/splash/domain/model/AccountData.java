package br.com.xp.carteira.splash.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0013J\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0013J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0013J\u0010\u0010%\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ~\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\u000b\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\u00022\b\b\u0003\u0010\u000f\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0005¢\u0006\u0004\b(\u0010\u001cJ\u0010\u0010)\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b)\u0010\u001cJ\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0013J\u001d\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0005¢\u0006\u0004\b/\u00100R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u00104R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b5\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b7\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b8\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b9\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010 R\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b<\u0010 R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b=\u0010\u0013R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b>\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b?\u0010\u0013R\u001a\u0010\u000f\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b@\u0010\u001c"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/AccountData;", "Landroid/os/Parcelable;", "", "name", "agencyCode", "", "bankCode", "cpfCoOwner", "accountCheckDigit", "", "jointAccount", "primaryAccount", "nameCoOwner", "accountNumber", "accountType", "idBank", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getAccountTypeString", "()Ljava/lang/String;", "toSelectedAccountFormat", "", "other", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "component3", "()I", "component4", "component5", "component6", "()Z", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xp/carteira/splash/domain/model/AccountData;", "describeContents", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getAgencyCode", "I", "getBankCode", "getCpfCoOwner", "getAccountCheckDigit", "Z", "getJointAccount", "getPrimaryAccount", "getNameCoOwner", "getAccountNumber", "getAccountType", "getIdBank"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountData implements Parcelable {
    public static final Parcelable.Creator<AccountData> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String accountCheckDigit;
    private final String accountNumber;
    private final String accountType;
    private final String agencyCode;
    private final int bankCode;
    private final String cpfCoOwner;
    private final int idBank;
    private final boolean jointAccount;
    private String name;
    private final String nameCoOwner;
    private final boolean primaryAccount;

    public AccountData(@Json(name = "nomeBanco") String str, @Json(name = "codigoAgencia") String str2, @Json(name = "codigoBanco") int i, @Json(name = "cpfcotitular") String str3, @Json(name = "digitoVerificadorConta") String str4, @Json(name = "flagContaConjunta") boolean z, @Json(name = "flagContaPrincipal") boolean z2, @Json(name = "nomeCoTitular") String str5, @Json(name = "numeroConta") String str6, @Json(name = "tipoConta") String str7, @Json(name = "idBanco") int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.name = str;
        this.agencyCode = str2;
        this.bankCode = i;
        this.cpfCoOwner = str3;
        this.accountCheckDigit = str4;
        this.jointAccount = z;
        this.primaryAccount = z2;
        this.nameCoOwner = str5;
        this.accountNumber = str6;
        this.accountType = str7;
        this.idBank = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getAccountTypeString() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.splash.domain.model.AccountData.FlutterError
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xp.carteira.splash.domain.model.AccountData.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L19
            java.lang.String r1 = r4.accountType
            int r2 = r1.hashCode()
            r3 = 83
            if (r2 == r3) goto L60
            goto L23
        L19:
            java.lang.String r1 = r4.accountType
            int r2 = r1.hashCode()
            r3 = 67
            if (r2 == r3) goto L60
        L23:
            r3 = 73
            if (r2 == r3) goto L55
            r3 = 78
            if (r2 == r3) goto L4c
            r3 = 80
            if (r2 != r3) goto L68
            int r2 = br.com.xp.carteira.splash.domain.model.AccountData.IsEnabledMessage
            int r2 = r2 + 125
            int r3 = r2 % 128
            br.com.xp.carteira.splash.domain.model.AccountData.FlutterError = r3
            int r2 = r2 % r0
            java.lang.String r0 = "P"
            boolean r0 = r1.equals(r0)
            if (r2 == 0) goto L47
            r1 = 14
            int r1 = r1 / 0
            if (r0 == 0) goto L68
            goto L49
        L47:
            if (r0 == 0) goto L68
        L49:
            java.lang.String r0 = "Conta Poupança"
            goto L6d
        L4c:
            java.lang.String r0 = "N"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L68
            goto L6b
        L55:
            java.lang.String r0 = "I"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L68
            java.lang.String r0 = "Conta Investimento"
            goto L6d
        L60:
            java.lang.String r0 = "C"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6b
        L68:
            java.lang.String r0 = "Outro"
            goto L6d
        L6b:
            java.lang.String r0 = "Conta Corrente"
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.domain.model.AccountData.getAccountTypeString():java.lang.String");
    }

    public final String toSelectedAccountFormat() {
        String str;
        int iHashCode;
        String str2;
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0 ? (iHashCode = (str = this.accountType).hashCode()) == 67 : (iHashCode = (str = this.accountType).hashCode()) == 51) {
            str2 = CoreConstants.Wrapper.Type.CORDOVA;
        } else {
            if (iHashCode == 73) {
                if (str.equals("I")) {
                    return "CI";
                }
                int i3 = FlutterError + 117;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return "CC";
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (iHashCode != 78) {
                int i4 = FlutterError + 63;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    if (iHashCode != 121) {
                        return "CC";
                    }
                } else if (iHashCode != 80) {
                    return "CC";
                }
                return !str.equals("P") ? "CC" : "CP";
            }
            str2 = CoreConstants.Wrapper.Type.NONE;
        }
        str.equals(str2);
        return "CC";
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            boolean z = other instanceof AccountData;
            throw null;
        }
        if (other instanceof AccountData) {
            int i4 = i2 + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            String str = ((AccountData) other).accountNumber;
            if (i5 == 0) {
                Intrinsics.areEqual(str, this.accountNumber);
                obj.hashCode();
                throw null;
            }
            if (Intrinsics.areEqual(str, this.accountNumber)) {
                int i6 = IsEnabledMessage + 107;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        dest.writeString(this.agencyCode);
        dest.writeInt(this.bankCode);
        dest.writeString(this.cpfCoOwner);
        dest.writeString(this.accountCheckDigit);
        dest.writeInt(this.jointAccount ? 1 : 0);
        dest.writeInt(this.primaryAccount ? 1 : 0);
        dest.writeString(this.nameCoOwner);
        dest.writeString(this.accountNumber);
        dest.writeString(this.accountType);
        dest.writeInt(this.idBank);
        int i4 = IsEnabledMessage + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.agencyCode;
        int i2 = this.bankCode;
        String str3 = this.cpfCoOwner;
        String str4 = this.accountCheckDigit;
        boolean z = this.jointAccount;
        boolean z2 = this.primaryAccount;
        String str5 = this.nameCoOwner;
        String str6 = this.accountNumber;
        String str7 = this.accountType;
        int i3 = this.idBank;
        StringBuilder sb = new StringBuilder("AccountData(name=");
        sb.append(str);
        sb.append(", agencyCode=");
        sb.append(str2);
        sb.append(", bankCode=");
        sb.append(i2);
        sb.append(", cpfCoOwner=");
        sb.append(str3);
        sb.append(", accountCheckDigit=");
        sb.append(str4);
        sb.append(", jointAccount=");
        sb.append(z);
        sb.append(", primaryAccount=");
        sb.append(z2);
        sb.append(", nameCoOwner=");
        sb.append(str5);
        sb.append(", accountNumber=");
        sb.append(str6);
        sb.append(", accountType=");
        sb.append(str7);
        sb.append(", idBank=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((((this.name.hashCode() * 31) + this.agencyCode.hashCode()) * 31) + this.bankCode) * 31) + this.cpfCoOwner.hashCode()) * 31) + this.accountCheckDigit.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.jointAccount)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.primaryAccount)) * 31) + this.nameCoOwner.hashCode()) * 31) + this.accountNumber.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.idBank;
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return iHashCode;
    }

    public final boolean getPrimaryAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.primaryAccount;
        int i4 = i3 + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String getNameCoOwner() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nameCoOwner;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getJointAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.jointAccount;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int getIdBank() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 1;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0) {
            i = this.idBank;
            int i5 = 42 / 0;
        } else {
            i = this.idBank;
        }
        int i6 = i4 + 113;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCpfCoOwner() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.cpfCoOwner;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.bankCode;
        int i6 = i3 + 3;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getAgencyCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agencyCode;
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accountType;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public final String getAccountNumber() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountNumber;
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountCheckDigit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.accountCheckDigit;
        int i4 = i3 + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final AccountData copy(@Json(name = "nomeBanco") String name, @Json(name = "codigoAgencia") String agencyCode, @Json(name = "codigoBanco") int bankCode, @Json(name = "cpfcotitular") String cpfCoOwner, @Json(name = "digitoVerificadorConta") String accountCheckDigit, @Json(name = "flagContaConjunta") boolean jointAccount, @Json(name = "flagContaPrincipal") boolean primaryAccount, @Json(name = "nomeCoTitular") String nameCoOwner, @Json(name = "numeroConta") String accountNumber, @Json(name = "tipoConta") String accountType, @Json(name = "idBanco") int idBank) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(agencyCode, "");
        Intrinsics.checkNotNullParameter(cpfCoOwner, "");
        Intrinsics.checkNotNullParameter(accountCheckDigit, "");
        Intrinsics.checkNotNullParameter(nameCoOwner, "");
        Intrinsics.checkNotNullParameter(accountNumber, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        AccountData accountData = new AccountData(name, agencyCode, bankCode, cpfCoOwner, accountCheckDigit, jointAccount, primaryAccount, nameCoOwner, accountNumber, accountType, idBank);
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return accountData;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.accountNumber;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nameCoOwner;
        }
        throw null;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.primaryAccount;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.jointAccount;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountCheckDigit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.cpfCoOwner;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.bankCode;
        int i6 = i3 + 83;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AccountData> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AccountData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 47;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                newArray(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            AccountData[] accountDataArrNewArray = newArray(i);
            int i4 = ColorUtilsCompanion + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return accountDataArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccountData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            AccountData[] accountDataArr = new AccountData[i];
            int i6 = i3 + 71;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return accountDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AccountData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AccountData accountDataCreateFromParcel = createFromParcel(parcel);
            int i4 = FlutterError + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return accountDataCreateFromParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccountData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i3 = ColorUtilsCompanion + 27;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                z = true;
            } else {
                int i5 = ColorUtilsCompanion + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                z = false;
            }
            if (parcel.readInt() != 0) {
                int i7 = FlutterError + 31;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                z2 = true;
            } else {
                z2 = false;
            }
            return new AccountData(string, string2, i2, string3, string4, z, z2, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.agencyCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.idBank;
        }
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountType;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return str;
    }

    public static /* synthetic */ AccountData copy$default(AccountData accountData, String str, String str2, int i, String str3, String str4, boolean z, boolean z2, String str5, String str6, String str7, int i2, int i3, Object obj) {
        String str8;
        int i4;
        String str9;
        String str10;
        boolean z3;
        String str11;
        String str12;
        int i5 = 2 % 2;
        String str13 = (i3 & 1) != 0 ? accountData.name : str;
        Object obj2 = null;
        if ((i3 & 2) != 0) {
            int i6 = IsEnabledMessage + 125;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                String str14 = accountData.agencyCode;
                throw null;
            }
            str8 = accountData.agencyCode;
        } else {
            str8 = str2;
        }
        if ((i3 & 4) != 0) {
            int i7 = FlutterError + 119;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i4 = accountData.bankCode;
        } else {
            i4 = i;
        }
        if ((i3 & 8) != 0) {
            int i9 = FlutterError + 101;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                String str15 = accountData.cpfCoOwner;
                throw null;
            }
            str9 = accountData.cpfCoOwner;
        } else {
            str9 = str3;
        }
        if ((i3 & 16) != 0) {
            int i10 = IsEnabledMessage + 85;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            str10 = accountData.accountCheckDigit;
        } else {
            str10 = str4;
        }
        if ((i3 & 32) != 0) {
            int i12 = IsEnabledMessage + 51;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                boolean z4 = accountData.jointAccount;
                obj2.hashCode();
                throw null;
            }
            z3 = accountData.jointAccount;
        } else {
            z3 = z;
        }
        boolean z5 = (i3 & 64) != 0 ? accountData.primaryAccount : z2;
        if ((i3 & 128) != 0) {
            str11 = accountData.nameCoOwner;
            int i13 = IsEnabledMessage + 97;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
        } else {
            str11 = str5;
        }
        String str16 = (i3 & 256) != 0 ? accountData.accountNumber : str6;
        if ((i3 & 512) != 0) {
            str12 = accountData.accountType;
            int i15 = IsEnabledMessage + 7;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
        } else {
            str12 = str7;
        }
        return accountData.copy(str13, str8, i4, str9, str10, z3, z5, str11, str16, str12, (i3 & 1024) != 0 ? accountData.idBank : i2);
    }

    static {
        int i = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
