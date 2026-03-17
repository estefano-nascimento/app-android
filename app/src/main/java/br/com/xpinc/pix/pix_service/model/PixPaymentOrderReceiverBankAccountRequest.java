package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverBankAccountRequest;", "", "", "ispb", "agency", "account", "taxIdNumber", "fullName", "Lbr/com/xpinc/pix/pix_service/model/PixAccountType;", "accountType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixAccountType;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/pix/pix_service/model/PixAccountType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixAccountType;)Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverBankAccountRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIspb", "getAgency", "getAccount", "getTaxIdNumber", "getFullName", "Lbr/com/xpinc/pix/pix_service/model/PixAccountType;", "getAccountType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixPaymentOrderReceiverBankAccountRequest {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String account;
    private final PixAccountType accountType;
    private final String agency;
    private final String fullName;
    private final String ispb;
    private final String taxIdNumber;

    public PixPaymentOrderReceiverBankAccountRequest(@Json(name = "participant") String str, @Json(name = "branch") String str2, @Json(name = "account") String str3, @Json(name = "taxIdNumber") String str4, @Json(name = "fullName") String str5, @Json(name = "accountType") PixAccountType pixAccountType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(pixAccountType, "");
        this.ispb = str;
        this.agency = str2;
        this.account = str3;
        this.taxIdNumber = str4;
        this.fullName = str5;
        this.accountType = pixAccountType;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ispb;
        String str2 = this.agency;
        String str3 = this.account;
        String str4 = this.taxIdNumber;
        String str5 = this.fullName;
        PixAccountType pixAccountType = this.accountType;
        StringBuilder sb = new StringBuilder("PixPaymentOrderReceiverBankAccountRequest(ispb=");
        sb.append(str);
        sb.append(", agency=");
        sb.append(str2);
        sb.append(", account=");
        sb.append(str3);
        sb.append(", taxIdNumber=");
        sb.append(str4);
        sb.append(", fullName=");
        sb.append(str5);
        sb.append(", accountType=");
        sb.append(pixAccountType);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.ispb.hashCode() * 31) + this.agency.hashCode()) * 31) + this.account.hashCode()) * 31) + this.taxIdNumber.hashCode()) * 31) + this.fullName.hashCode()) * 31) + this.accountType.hashCode();
        int i4 = FlutterError + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.taxIdNumber;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return str;
    }

    public final String getIspb() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ispb;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fullName;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final PixAccountType getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixAccountType pixAccountType = this.accountType;
        int i4 = i2 + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixAccountType;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.account;
        int i4 = i2 + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixPaymentOrderReceiverBankAccountRequest)) {
            int i4 = FlutterError + 93;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest = (PixPaymentOrderReceiverBankAccountRequest) other;
        if (!Intrinsics.areEqual(this.ispb, pixPaymentOrderReceiverBankAccountRequest.ispb)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.agency, pixPaymentOrderReceiverBankAccountRequest.agency)) {
            int i5 = FlutterError + 91;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.account, pixPaymentOrderReceiverBankAccountRequest.account)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.taxIdNumber, pixPaymentOrderReceiverBankAccountRequest.taxIdNumber))) {
            return Intrinsics.areEqual(this.fullName, pixPaymentOrderReceiverBankAccountRequest.fullName) && this.accountType == pixPaymentOrderReceiverBankAccountRequest.accountType;
        }
        int i7 = FlutterError + 31;
        int i8 = i7 % 128;
        ColorUtilsCompanion = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 125;
        FlutterError = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 85 / 0;
        }
        return false;
    }

    public final PixPaymentOrderReceiverBankAccountRequest copy(@Json(name = "participant") String ispb, @Json(name = "branch") String agency, @Json(name = "account") String account, @Json(name = "taxIdNumber") String taxIdNumber, @Json(name = "fullName") String fullName, @Json(name = "accountType") PixAccountType accountType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(ispb, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest = new PixPaymentOrderReceiverBankAccountRequest(ispb, agency, account, taxIdNumber, fullName, accountType);
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 37 / 0;
        }
        return pixPaymentOrderReceiverBankAccountRequest;
    }

    public final PixAccountType component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        PixAccountType pixAccountType = this.accountType;
        int i4 = i3 + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixAccountType;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fullName;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.taxIdNumber;
        int i4 = i2 + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.account;
            int i4 = 14 / 0;
        } else {
            str = this.account;
        }
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agency;
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.ispb;
        int i4 = i3 + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ PixPaymentOrderReceiverBankAccountRequest copy$default(PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest, String str, String str2, String str3, String str4, String str5, PixAccountType pixAccountType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = pixPaymentOrderReceiverBankAccountRequest.ispb;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = pixPaymentOrderReceiverBankAccountRequest.agency;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i3 = FlutterError + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str3 = pixPaymentOrderReceiverBankAccountRequest.account;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = pixPaymentOrderReceiverBankAccountRequest.taxIdNumber;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 81;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str5 = pixPaymentOrderReceiverBankAccountRequest.fullName;
            int i8 = i5 + 51;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            int i10 = FlutterError + 3;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            pixAccountType = pixPaymentOrderReceiverBankAccountRequest.accountType;
        }
        return pixPaymentOrderReceiverBankAccountRequest.copy(str6, str7, str8, str9, str10, pixAccountType);
    }
}
