package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b$\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b%\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/ToThirdPartyAccountWithdrawalRequest;", "", "Lbr/com/xpinc/finance/transference/service/model/TransferDetails;", "transferDetails", "Lbr/com/xpinc/finance/transference/service/model/Beneficiary;", "beneficiary", "", "fingerprint", "otp", "facialRecognition", "<init>", "(Lbr/com/xpinc/finance/transference/service/model/TransferDetails;Lbr/com/xpinc/finance/transference/service/model/Beneficiary;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/finance/transference/service/model/TransferDetails;", "component2", "()Lbr/com/xpinc/finance/transference/service/model/Beneficiary;", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(Lbr/com/xpinc/finance/transference/service/model/TransferDetails;Lbr/com/xpinc/finance/transference/service/model/Beneficiary;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/ToThirdPartyAccountWithdrawalRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/finance/transference/service/model/TransferDetails;", "getTransferDetails", "Lbr/com/xpinc/finance/transference/service/model/Beneficiary;", "getBeneficiary", "Ljava/lang/String;", "getFingerprint", "getOtp", "getFacialRecognition"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToThirdPartyAccountWithdrawalRequest {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Beneficiary beneficiary;
    private final String facialRecognition;
    private final String fingerprint;
    private final String otp;
    private final TransferDetails transferDetails;

    public ToThirdPartyAccountWithdrawalRequest(TransferDetails transferDetails, Beneficiary beneficiary, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(transferDetails, "");
        Intrinsics.checkNotNullParameter(beneficiary, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.transferDetails = transferDetails;
        this.beneficiary = beneficiary;
        this.fingerprint = str;
        this.otp = str2;
        this.facialRecognition = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        TransferDetails transferDetails = this.transferDetails;
        Beneficiary beneficiary = this.beneficiary;
        String str = this.fingerprint;
        String str2 = this.otp;
        String str3 = this.facialRecognition;
        StringBuilder sb = new StringBuilder("ToThirdPartyAccountWithdrawalRequest(transferDetails=");
        sb.append(transferDetails);
        sb.append(", beneficiary=");
        sb.append(beneficiary);
        sb.append(", fingerprint=");
        sb.append(str);
        sb.append(", otp=");
        sb.append(str2);
        sb.append(", facialRecognition=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.transferDetails.hashCode() * 31) + this.beneficiary.hashCode()) * 31) + this.fingerprint.hashCode()) * 31) + this.otp.hashCode()) * 31) + this.facialRecognition.hashCode();
        int i4 = ColorUtils + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final TransferDetails getTransferDetails() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TransferDetails transferDetails = this.transferDetails;
        int i4 = i2 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transferDetails;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getFingerprint() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.fingerprint;
        int i4 = i2 + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getFacialRecognition() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.facialRecognition;
        int i4 = i3 + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Beneficiary getBeneficiary() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Beneficiary beneficiary = this.beneficiary;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 35 / 0;
        }
        return beneficiary;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 23;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof ToThirdPartyAccountWithdrawalRequest)) {
            return false;
        }
        ToThirdPartyAccountWithdrawalRequest toThirdPartyAccountWithdrawalRequest = (ToThirdPartyAccountWithdrawalRequest) other;
        if (!Intrinsics.areEqual(this.transferDetails, toThirdPartyAccountWithdrawalRequest.transferDetails)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.beneficiary, toThirdPartyAccountWithdrawalRequest.beneficiary)) {
            int i3 = IsEnabledMessageCompanion + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.fingerprint, toThirdPartyAccountWithdrawalRequest.fingerprint) || !Intrinsics.areEqual(this.otp, toThirdPartyAccountWithdrawalRequest.otp)) {
            return false;
        }
        if (Intrinsics.areEqual(this.facialRecognition, toThirdPartyAccountWithdrawalRequest.facialRecognition)) {
            return true;
        }
        int i5 = ColorUtils + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final ToThirdPartyAccountWithdrawalRequest copy(TransferDetails transferDetails, Beneficiary beneficiary, String fingerprint, String otp, String facialRecognition) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferDetails, "");
        Intrinsics.checkNotNullParameter(beneficiary, "");
        Intrinsics.checkNotNullParameter(fingerprint, "");
        Intrinsics.checkNotNullParameter(otp, "");
        Intrinsics.checkNotNullParameter(facialRecognition, "");
        ToThirdPartyAccountWithdrawalRequest toThirdPartyAccountWithdrawalRequest = new ToThirdPartyAccountWithdrawalRequest(transferDetails, beneficiary, fingerprint, otp, facialRecognition);
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return toThirdPartyAccountWithdrawalRequest;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.facialRecognition;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otp;
        int i5 = i2 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.fingerprint;
            int i4 = 0 / 0;
        } else {
            str = this.fingerprint;
        }
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Beneficiary component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Beneficiary beneficiary = this.beneficiary;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return beneficiary;
        }
        throw null;
    }

    public final TransferDetails component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        TransferDetails transferDetails = this.transferDetails;
        int i4 = i3 + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return transferDetails;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ToThirdPartyAccountWithdrawalRequest copy$default(ToThirdPartyAccountWithdrawalRequest toThirdPartyAccountWithdrawalRequest, TransferDetails transferDetails, Beneficiary beneficiary, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            transferDetails = toThirdPartyAccountWithdrawalRequest.transferDetails;
        }
        TransferDetails transferDetails2 = transferDetails;
        if ((i & 2) != 0) {
            beneficiary = toThirdPartyAccountWithdrawalRequest.beneficiary;
        }
        Beneficiary beneficiary2 = beneficiary;
        if ((i & 4) != 0) {
            int i5 = i3 + 27;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                String str4 = toThirdPartyAccountWithdrawalRequest.fingerprint;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = toThirdPartyAccountWithdrawalRequest.fingerprint;
        }
        String str5 = str;
        if ((i & 8) != 0) {
            str2 = toThirdPartyAccountWithdrawalRequest.otp;
        }
        String str6 = str2;
        if ((i & 16) != 0) {
            int i6 = ColorUtils + 25;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str3 = toThirdPartyAccountWithdrawalRequest.facialRecognition;
        }
        return toThirdPartyAccountWithdrawalRequest.copy(transferDetails2, beneficiary2, str5, str6, str3);
    }
}
