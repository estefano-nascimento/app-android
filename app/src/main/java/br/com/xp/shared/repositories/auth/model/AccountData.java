package br.com.xp.shared.repositories.auth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0013J\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0013J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0013J\u0010\u0010%\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ~\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\u000b\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\u00022\b\b\u0003\u0010\u000f\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0005¢\u0006\u0004\b(\u0010\u001cJ\u0010\u0010)\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b)\u0010\u001cJ\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0013J\u001d\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0005¢\u0006\u0004\b/\u00100R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u00104R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b5\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b7\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b8\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b9\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010 R\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b<\u0010 R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b=\u0010\u0013R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b>\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b?\u0010\u0013R\u001a\u0010\u000f\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b@\u0010\u001c"}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/AccountData;", "Landroid/os/Parcelable;", "", "name", "agencyCode", "", "bankCode", "cpfCoOwner", "accountCheckDigit", "", "jointAccount", "primaryAccount", "nameCoOwner", "accountNumber", "accountType", "idBank", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getAccountTypeString", "()Ljava/lang/String;", "toSelectedAccountFormat", "", "other", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "component3", "()I", "component4", "component5", "component6", "()Z", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xp/shared/repositories/auth/model/AccountData;", "describeContents", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getAgencyCode", "I", "getBankCode", "getCpfCoOwner", "getAccountCheckDigit", "Z", "getJointAccount", "getPrimaryAccount", "getNameCoOwner", "getAccountNumber", "getAccountType", "getIdBank"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountData implements Parcelable {
    public static final Parcelable.Creator<AccountData> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getAccountTypeString() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.repositories.auth.model.AccountData.FlutterError
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xp.shared.repositories.auth.model.AccountData.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r1 = r6.accountType
            int r2 = r1.hashCode()
            r3 = 67
            if (r2 == r3) goto L61
            int r3 = br.com.xp.shared.repositories.auth.model.AccountData.FlutterError
            int r4 = r3 + 91
            int r5 = r4 % 128
            br.com.xp.shared.repositories.auth.model.AccountData.ColorUtils = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L26
            r4 = 126(0x7e, float:1.77E-43)
            if (r2 == r4) goto L4d
            goto L2a
        L26:
            r4 = 73
            if (r2 == r4) goto L4d
        L2a:
            int r3 = r3 + 13
            int r4 = r3 % 128
            br.com.xp.shared.repositories.auth.model.AccountData.ColorUtils = r4
            int r3 = r3 % r0
            r0 = 78
            if (r2 == r0) goto L44
            r0 = 80
            if (r2 != r0) goto L69
            java.lang.String r0 = "P"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L69
            java.lang.String r0 = "Conta Poupança"
            goto L6e
        L44:
            java.lang.String r0 = "N"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L69
            goto L6c
        L4d:
            java.lang.String r2 = "I"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L69
            int r1 = br.com.xp.shared.repositories.auth.model.AccountData.ColorUtils
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xp.shared.repositories.auth.model.AccountData.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r0 = "Conta Investimento"
            goto L6e
        L61:
            java.lang.String r0 = "C"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
        L69:
            java.lang.String r0 = "Outro"
            goto L6e
        L6c:
            java.lang.String r0 = "Conta Corrente"
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.repositories.auth.model.AccountData.getAccountTypeString():java.lang.String");
    }

    public final String toSelectedAccountFormat() {
        String str;
        int i = 2 % 2;
        String str2 = this.accountType;
        int iHashCode = str2.hashCode();
        if (iHashCode != 67) {
            int i2 = FlutterError + 45;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            if (iHashCode != 73) {
                if (iHashCode != 78) {
                    int i5 = i3 + 3;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0 ? iHashCode == 80 : iHashCode == 74) {
                        if (str2.equals("P")) {
                            return "CP";
                        }
                    }
                } else {
                    str = CoreConstants.Wrapper.Type.NONE;
                }
            } else if (str2.equals("I")) {
                return "CI";
            }
            return "CC";
        }
        str = CoreConstants.Wrapper.Type.CORDOVA;
        str2.equals(str);
        return "CC";
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            boolean z = other instanceof AccountData;
            throw null;
        }
        if (!(other instanceof AccountData) || !Intrinsics.areEqual(((AccountData) other).accountNumber, this.accountNumber)) {
            return false;
        }
        int i3 = FlutterError + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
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
        int i4 = FlutterError + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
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
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((((this.name.hashCode() * 31) + this.agencyCode.hashCode()) * 31) + this.bankCode) * 31) + this.cpfCoOwner.hashCode()) * 31) + this.accountCheckDigit.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.jointAccount)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.primaryAccount)) * 31) + this.nameCoOwner.hashCode()) * 31) + this.accountNumber.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.idBank;
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean getPrimaryAccount() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.primaryAccount;
            int i4 = 20 / 0;
        } else {
            z = this.primaryAccount;
        }
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getNameCoOwner() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nameCoOwner;
        int i5 = i2 + 77;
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
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public final boolean getJointAccount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.jointAccount;
        int i4 = i2 + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return z;
    }

    public final int getIdBank() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.idBank;
        int i6 = i2 + 35;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCpfCoOwner() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.cpfCoOwner;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getBankCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.bankCode;
        int i6 = i3 + 25;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAgencyCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.agencyCode;
        int i4 = i2 + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountType;
        }
        throw null;
    }

    public final String getAccountNumber() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountNumber;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountCheckDigit() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.accountCheckDigit;
            int i4 = 7 / 0;
        } else {
            str = this.accountCheckDigit;
        }
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2 == 0 ? 1 : 0;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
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
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return accountData;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountNumber;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nameCoOwner;
        }
        throw null;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.primaryAccount;
        }
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.jointAccount;
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return z;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.accountCheckDigit;
        int i4 = i2 + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return str;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.cpfCoOwner;
            int i4 = 32 / 0;
        } else {
            str = this.cpfCoOwner;
        }
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.bankCode;
        if (i3 != 0) {
            int i5 = 0 / 0;
        }
        return i4;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AccountData> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AccountData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 91;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            AccountData[] accountDataArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = IsEnabledMessageCompanion + 7;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 88 / 0;
            }
            return accountDataArrIsEnabledMessageCompanion;
        }

        private static AccountData[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 43;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            AccountData[] accountDataArr = new AccountData[i];
            int i6 = i4 + 13;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return accountDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AccountData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessageCompanion(parcel);
                throw null;
            }
            AccountData accountDataIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i3 = IsEnabledMessageCompanion + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return accountDataIsEnabledMessageCompanion;
        }

        private static AccountData IsEnabledMessageCompanion(Parcel parcel) {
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
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                int i5 = IsEnabledMessageCompanion + 63;
                FlutterError = i5 % 128;
                z2 = !(i5 % 2 != 0);
            } else {
                z2 = false;
            }
            return new AccountData(string, string2, i2, string3, string4, z, z2, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.agencyCode;
        int i4 = i2 + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.idBank;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ AccountData copy$default(AccountData accountData, String str, String str2, int i, String str3, String str4, boolean z, boolean z2, String str5, String str6, String str7, int i2, int i3, Object obj) {
        String str8;
        boolean z3;
        boolean z4;
        String str9;
        String str10;
        int i4 = 2 % 2;
        String str11 = (i3 & 1) != 0 ? accountData.name : str;
        String str12 = (i3 & 2) != 0 ? accountData.agencyCode : str2;
        int i5 = (i3 & 4) != 0 ? accountData.bankCode : i;
        Object obj2 = null;
        if ((i3 & 8) != 0) {
            int i6 = ColorUtils + 49;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str13 = accountData.cpfCoOwner;
                obj2.hashCode();
                throw null;
            }
            str8 = accountData.cpfCoOwner;
        } else {
            str8 = str3;
        }
        String str14 = (i3 & 16) != 0 ? accountData.accountCheckDigit : str4;
        if ((i3 & 32) != 0) {
            int i7 = ColorUtils + 105;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                boolean z5 = accountData.jointAccount;
                throw null;
            }
            z3 = accountData.jointAccount;
        } else {
            z3 = z;
        }
        if ((i3 & 64) != 0) {
            int i8 = FlutterError + 29;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                z4 = accountData.primaryAccount;
                int i9 = 60 / 0;
            } else {
                z4 = accountData.primaryAccount;
            }
        } else {
            z4 = z2;
        }
        if ((i3 & 128) != 0) {
            int i10 = ColorUtils + 99;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                str9 = accountData.nameCoOwner;
                int i11 = 37 / 0;
            } else {
                str9 = accountData.nameCoOwner;
            }
        } else {
            str9 = str5;
        }
        String str15 = (i3 & 256) != 0 ? accountData.accountNumber : str6;
        if ((i3 & 512) != 0) {
            int i12 = ColorUtils + 15;
            FlutterError = i12 % 128;
            if (i12 % 2 == 0) {
                String str16 = accountData.accountType;
                obj2.hashCode();
                throw null;
            }
            str10 = accountData.accountType;
        } else {
            str10 = str7;
        }
        return accountData.copy(str11, str12, i5, str8, str14, z3, z4, str9, str15, str10, (i3 & 1024) != 0 ? accountData.idBank : i2);
    }

    static {
        int i = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
