package br.com.xpinc.finance.transference.service.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJv\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b-\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b.\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b5\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "", "", "amount", "", "correlationId", "receiptComment", "requesterFingerPrint", "schedulingDate", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountBeneficiaryV2Request;", "beneficiary", "", "useOverdraft", "amountOverdraft", "amountOverdraftBefore", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountBeneficiaryV2Request;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountBeneficiaryV2Request;", "component7", "()Ljava/lang/Boolean;", "component8", "()Ljava/lang/Double;", "component9", "copy", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountBeneficiaryV2Request;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getAmount", "Ljava/lang/String;", "getCorrelationId", "getReceiptComment", "getRequesterFingerPrint", "getSchedulingDate", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountBeneficiaryV2Request;", "getBeneficiary", "Ljava/lang/Boolean;", "getUseOverdraft", "Ljava/lang/Double;", "getAmountOverdraft", "getAmountOverdraftBefore"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceUsingAgencyAndAccountV2Request {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double amount;
    private final Double amountOverdraft;
    private final Double amountOverdraftBefore;
    private final TransferenceUsingAgencyAndAccountBeneficiaryV2Request beneficiary;
    private final String correlationId;
    private final String receiptComment;
    private final String requesterFingerPrint;
    private final String schedulingDate;
    private final Boolean useOverdraft;

    public TransferenceUsingAgencyAndAccountV2Request(double d, String str, String str2, String str3, String str4, TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request, Boolean bool, Double d2, Double d3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountBeneficiaryV2Request, "");
        this.amount = d;
        this.correlationId = str;
        this.receiptComment = str2;
        this.requesterFingerPrint = str3;
        this.schedulingDate = str4;
        this.beneficiary = transferenceUsingAgencyAndAccountBeneficiaryV2Request;
        this.useOverdraft = bool;
        this.amountOverdraft = d2;
        this.amountOverdraftBefore = d3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransferenceUsingAgencyAndAccountV2Request(double d, String str, String str2, String str3, String str4, TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request, Boolean bool, Double d2, Double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        Boolean bool2;
        Double dValueOf;
        Double d4;
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            str5 = null;
        } else {
            str5 = str2;
        }
        String str6 = (i & 8) != 0 ? null : str3;
        String str7 = (i & 16) != 0 ? null : str4;
        if ((i & 64) != 0) {
            int i3 = 2 % 2;
            bool2 = Boolean.FALSE;
        } else {
            bool2 = bool;
        }
        if ((i & 128) != 0) {
            int i4 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        } else {
            dValueOf = d2;
        }
        if ((i & 256) != 0) {
            Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            int i7 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 2;
            }
            d4 = dValueOf2;
        } else {
            d4 = d3;
        }
        this(d, str, str5, str6, str7, transferenceUsingAgencyAndAccountBeneficiaryV2Request, bool2, dValueOf, d4);
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.amount;
        String str = this.correlationId;
        String str2 = this.receiptComment;
        String str3 = this.requesterFingerPrint;
        String str4 = this.schedulingDate;
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request = this.beneficiary;
        Boolean bool = this.useOverdraft;
        Double d2 = this.amountOverdraft;
        Double d3 = this.amountOverdraftBefore;
        StringBuilder sb = new StringBuilder("TransferenceUsingAgencyAndAccountV2Request(amount=");
        sb.append(d);
        sb.append(", correlationId=");
        sb.append(str);
        sb.append(", receiptComment=");
        sb.append(str2);
        sb.append(", requesterFingerPrint=");
        sb.append(str3);
        sb.append(", schedulingDate=");
        sb.append(str4);
        sb.append(", beneficiary=");
        sb.append(transferenceUsingAgencyAndAccountBeneficiaryV2Request);
        sb.append(", useOverdraft=");
        sb.append(bool);
        sb.append(", amountOverdraft=");
        sb.append(d2);
        sb.append(", amountOverdraftBefore=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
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
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iHashCode3 = this.correlationId.hashCode();
        String str = this.receiptComment;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.requesterFingerPrint;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.schedulingDate;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        int iHashCode7 = this.beneficiary.hashCode();
        Boolean bool = this.useOverdraft;
        if (bool == null) {
            int i4 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i4 % 128;
            iHashCode2 = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = bool.hashCode();
        }
        Double d = this.amountOverdraft;
        int iHashCode8 = d == null ? 0 : d.hashCode();
        Double d2 = this.amountOverdraftBefore;
        if (d2 != null) {
            int i5 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode4 = d2.hashCode();
        }
        return (((((((((((((((iM * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode4;
    }

    public final Boolean getUseOverdraft() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.useOverdraft;
        int i4 = i3 + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final String getSchedulingDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.schedulingDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getRequesterFingerPrint() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.requesterFingerPrint;
        int i4 = i2 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getReceiptComment() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiptComment;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getCorrelationId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.correlationId;
            int i4 = 98 / 0;
        } else {
            str = this.correlationId;
        }
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final TransferenceUsingAgencyAndAccountBeneficiaryV2Request getBeneficiary() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request = this.beneficiary;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return transferenceUsingAgencyAndAccountBeneficiaryV2Request;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getAmountOverdraftBefore() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountOverdraftBefore;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getAmountOverdraft() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountOverdraft;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferenceUsingAgencyAndAccountV2Request)) {
            int i2 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request = (TransferenceUsingAgencyAndAccountV2Request) other;
        if (Double.compare(this.amount, transferenceUsingAgencyAndAccountV2Request.amount) != 0) {
            int i4 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.correlationId, transferenceUsingAgencyAndAccountV2Request.correlationId)) {
            int i6 = IsEnabledMessage + 93;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 99;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.receiptComment, transferenceUsingAgencyAndAccountV2Request.receiptComment) || !Intrinsics.areEqual(this.requesterFingerPrint, transferenceUsingAgencyAndAccountV2Request.requesterFingerPrint) || !Intrinsics.areEqual(this.schedulingDate, transferenceUsingAgencyAndAccountV2Request.schedulingDate)) {
            return false;
        }
        if (Intrinsics.areEqual(this.beneficiary, transferenceUsingAgencyAndAccountV2Request.beneficiary)) {
            return Intrinsics.areEqual(this.useOverdraft, transferenceUsingAgencyAndAccountV2Request.useOverdraft) && Intrinsics.areEqual((Object) this.amountOverdraft, (Object) transferenceUsingAgencyAndAccountV2Request.amountOverdraft) && !(Intrinsics.areEqual((Object) this.amountOverdraftBefore, (Object) transferenceUsingAgencyAndAccountV2Request.amountOverdraftBefore) ^ true);
        }
        int i11 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i11 % 128;
        return i11 % 2 != 0;
    }

    public final TransferenceUsingAgencyAndAccountV2Request copy(double amount, String correlationId, String receiptComment, String requesterFingerPrint, String schedulingDate, TransferenceUsingAgencyAndAccountBeneficiaryV2Request beneficiary, Boolean useOverdraft, Double amountOverdraft, Double amountOverdraftBefore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(beneficiary, "");
        TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request = new TransferenceUsingAgencyAndAccountV2Request(amount, correlationId, receiptComment, requesterFingerPrint, schedulingDate, beneficiary, useOverdraft, amountOverdraft, amountOverdraftBefore);
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountV2Request;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.amountOverdraftBefore;
        int i4 = i3 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.amountOverdraft;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.useOverdraft;
        int i4 = i3 + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final TransferenceUsingAgencyAndAccountBeneficiaryV2Request component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request = this.beneficiary;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return transferenceUsingAgencyAndAccountBeneficiaryV2Request;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.schedulingDate;
            int i4 = 96 / 0;
        } else {
            str = this.schedulingDate;
        }
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 37 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.requesterFingerPrint;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.receiptComment;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ TransferenceUsingAgencyAndAccountV2Request copy$default(TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, double d, String str, String str2, String str3, String str4, TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request, Boolean bool, Double d2, Double d3, int i, Object obj) {
        Double d4;
        Double d5;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 105;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        double d6 = (i & 1) != 0 ? transferenceUsingAgencyAndAccountV2Request.amount : d;
        String str5 = (i & 2) != 0 ? transferenceUsingAgencyAndAccountV2Request.correlationId : str;
        String str6 = (i & 4) != 0 ? transferenceUsingAgencyAndAccountV2Request.receiptComment : str2;
        String str7 = (i & 8) != 0 ? transferenceUsingAgencyAndAccountV2Request.requesterFingerPrint : str3;
        String str8 = (i & 16) != 0 ? transferenceUsingAgencyAndAccountV2Request.schedulingDate : str4;
        TransferenceUsingAgencyAndAccountBeneficiaryV2Request transferenceUsingAgencyAndAccountBeneficiaryV2Request2 = (i & 32) != 0 ? transferenceUsingAgencyAndAccountV2Request.beneficiary : transferenceUsingAgencyAndAccountBeneficiaryV2Request;
        Boolean bool2 = (i & 64) != 0 ? transferenceUsingAgencyAndAccountV2Request.useOverdraft : bool;
        if ((i & 128) != 0) {
            int i6 = i4 + 89;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                d4 = transferenceUsingAgencyAndAccountV2Request.amountOverdraft;
                int i7 = 36 / 0;
            } else {
                d4 = transferenceUsingAgencyAndAccountV2Request.amountOverdraft;
            }
        } else {
            d4 = d2;
        }
        if ((i & 256) != 0) {
            int i8 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            d5 = transferenceUsingAgencyAndAccountV2Request.amountOverdraftBefore;
        } else {
            d5 = d3;
        }
        return transferenceUsingAgencyAndAccountV2Request.copy(d6, str5, str6, str7, str8, transferenceUsingAgencyAndAccountBeneficiaryV2Request2, bool2, d4, d5);
    }
}
