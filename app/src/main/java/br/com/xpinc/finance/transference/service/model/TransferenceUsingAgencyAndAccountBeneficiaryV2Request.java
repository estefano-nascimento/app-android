package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJr\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b$\u0010\u0018J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b0\u0010\u0012R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b1\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b3\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountBeneficiaryV2Request;", "", "", "nickname", "name", "document", "", "personType", "accountType", "", "financialInstitution", "agencyCode", "account", "", "saveContact", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IJLjava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "()I", "component6", "()J", "component7", "component8", "component9", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IJLjava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountBeneficiaryV2Request;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getNickname", "getName", "getDocument", "Ljava/lang/Integer;", "getPersonType", "I", "getAccountType", "J", "getFinancialInstitution", "getAgencyCode", "getAccount", "Z", "getSaveContact"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceUsingAgencyAndAccountBeneficiaryV2Request {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String account;
    private final int accountType;
    private final String agencyCode;
    private final String document;
    private final long financialInstitution;
    private final String name;
    private final String nickname;
    private final Integer personType;
    private final boolean saveContact;

    public TransferenceUsingAgencyAndAccountBeneficiaryV2Request(String str, String str2, String str3, Integer num, int i, long j, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.nickname = str;
        this.name = str2;
        this.document = str3;
        this.personType = num;
        this.accountType = i;
        this.financialInstitution = j;
        this.agencyCode = str4;
        this.account = str5;
        this.saveContact = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransferenceUsingAgencyAndAccountBeneficiaryV2Request(String str, String str2, String str3, Integer num, int i, long j, String str4, String str5, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        String str8;
        Integer num2;
        if ((i2 & 1) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 75;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 3;
            } else {
                int i8 = 2 % 2;
            }
            str6 = null;
        } else {
            str6 = str;
        }
        if ((i2 & 2) != 0) {
            int i9 = 2 % 2;
            str7 = null;
        } else {
            str7 = str2;
        }
        if ((i2 & 4) != 0) {
            int i10 = FlutterError + 51;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 2 % 2;
            }
            str8 = null;
        } else {
            str8 = str3;
        }
        if ((i2 & 8) != 0) {
            int i12 = FlutterError + 119;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            int i14 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        this(str6, str7, str8, num2, i, j, str4, str5, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.nickname;
        String str2 = this.name;
        String str3 = this.document;
        Integer num = this.personType;
        int i2 = this.accountType;
        long j = this.financialInstitution;
        String str4 = this.agencyCode;
        String str5 = this.account;
        boolean z = this.saveContact;
        StringBuilder sb = new StringBuilder("TransferenceUsingAgencyAndAccountBeneficiaryV2Request(nickname=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", document=");
        sb.append(str3);
        sb.append(", personType=");
        sb.append(num);
        sb.append(", accountType=");
        sb.append(i2);
        sb.append(", financialInstitution=");
        sb.append(j);
        sb.append(", agencyCode=");
        sb.append(str4);
        sb.append(", account=");
        sb.append(str5);
        sb.append(", saveContact=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.nickname;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.name;
        if (str2 == null) {
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
            int i4 = FlutterError + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str3 = this.document;
        if (str3 == null) {
            int i6 = ColorUtilsCompanion + 27;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        Integer num = this.personType;
        if (num != null) {
            iHashCode3 = num.hashCode();
            int i8 = FlutterError + 109;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return (((((((((((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.accountType) * 31) + UByte$$ExternalSyntheticBackport0.m(this.financialInstitution)) * 31) + this.agencyCode.hashCode()) * 31) + this.account.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.saveContact);
    }

    public final boolean getSaveContact() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.saveContact;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getPersonType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.personType;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getNickname() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.nickname;
        int i4 = i3 + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final long getFinancialInstitution() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.financialInstitution;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.document;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return str;
    }

    public final String getAgencyCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agencyCode;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.accountType;
        if (i3 != 0) {
            int i5 = 0 / 0;
        }
        return i4;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 59;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof TransferenceUsingAgencyAndAccountBeneficiaryV2Request)) {
            int i3 = FlutterError + 63;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request = (TransferenceUsingAgencyAndAccountBeneficiaryV2Request) other;
        if (!Intrinsics.areEqual(this.nickname, transferenceUsingAgencyAndAccountBeneficiaryV2Request.nickname)) {
            int i5 = FlutterError + 91;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.name, transferenceUsingAgencyAndAccountBeneficiaryV2Request.name) || !Intrinsics.areEqual(this.document, transferenceUsingAgencyAndAccountBeneficiaryV2Request.document)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.personType, transferenceUsingAgencyAndAccountBeneficiaryV2Request.personType)) {
            int i6 = ColorUtilsCompanion + 89;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        if (this.accountType != transferenceUsingAgencyAndAccountBeneficiaryV2Request.accountType || this.financialInstitution != transferenceUsingAgencyAndAccountBeneficiaryV2Request.financialInstitution) {
            return false;
        }
        if (!Intrinsics.areEqual(this.agencyCode, transferenceUsingAgencyAndAccountBeneficiaryV2Request.agencyCode)) {
            int i7 = FlutterError + 13;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.account, transferenceUsingAgencyAndAccountBeneficiaryV2Request.account)) {
            int i9 = ColorUtilsCompanion + 53;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.saveContact == transferenceUsingAgencyAndAccountBeneficiaryV2Request.saveContact) {
            return true;
        }
        int i11 = ColorUtilsCompanion + 49;
        FlutterError = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 1 / 0;
        }
        return false;
    }

    public final TransferenceUsingAgencyAndAccountBeneficiaryV2Request copy(String nickname, String name, String document, Integer personType, int accountType, long financialInstitution, String agencyCode, String account, boolean saveContact) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(agencyCode, "");
        Intrinsics.checkNotNullParameter(account, "");
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request = new TransferenceUsingAgencyAndAccountBeneficiaryV2Request(nickname, name, document, personType, accountType, financialInstitution, agencyCode, account, saveContact);
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return transferenceUsingAgencyAndAccountBeneficiaryV2Request;
        }
        throw null;
    }

    public final boolean component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.saveContact;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.account;
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.agencyCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        long j = this.financialInstitution;
        int i4 = i2 + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.personType;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.document;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.nickname;
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return str;
    }

    public static /* synthetic */ TransferenceUsingAgencyAndAccountBeneficiaryV2Request copy$default(TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request, String str, String str2, String str3, Integer num, int i, long j, String str4, String str5, boolean z, int i2, Object obj) {
        String str6;
        String str7;
        String str8;
        boolean z2;
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = ColorUtilsCompanion + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str6 = transferenceUsingAgencyAndAccountBeneficiaryV2Request.nickname;
        } else {
            str6 = str;
        }
        if ((i2 & 2) != 0) {
            int i6 = FlutterError + 91;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str9 = transferenceUsingAgencyAndAccountBeneficiaryV2Request.name;
                throw null;
            }
            str7 = transferenceUsingAgencyAndAccountBeneficiaryV2Request.name;
        } else {
            str7 = str2;
        }
        String str10 = (i2 & 4) != 0 ? transferenceUsingAgencyAndAccountBeneficiaryV2Request.document : str3;
        Integer num2 = (i2 & 8) != 0 ? transferenceUsingAgencyAndAccountBeneficiaryV2Request.personType : num;
        int i7 = (i2 & 16) != 0 ? transferenceUsingAgencyAndAccountBeneficiaryV2Request.accountType : i;
        long j2 = (i2 & 32) != 0 ? transferenceUsingAgencyAndAccountBeneficiaryV2Request.financialInstitution : j;
        String str11 = (i2 & 64) != 0 ? transferenceUsingAgencyAndAccountBeneficiaryV2Request.agencyCode : str4;
        if ((i2 & 128) != 0) {
            int i8 = FlutterError + 77;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            str8 = transferenceUsingAgencyAndAccountBeneficiaryV2Request.account;
        } else {
            str8 = str5;
        }
        if ((i2 & 256) != 0) {
            int i10 = FlutterError + 15;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            z2 = transferenceUsingAgencyAndAccountBeneficiaryV2Request.saveContact;
        } else {
            z2 = z;
        }
        return transferenceUsingAgencyAndAccountBeneficiaryV2Request.copy(str6, str7, str10, num2, i7, j2, str11, str8, z2);
    }
}
