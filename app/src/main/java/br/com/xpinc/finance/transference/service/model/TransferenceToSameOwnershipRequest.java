package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJT\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b$\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b%\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TransferenceToSameOwnershipRequest;", "", "", "amount", "", "correlationId", "requesterFingerPrint", "schedulingDate", "otp", "receiptComment", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/TransferenceToSameOwnershipRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getAmount", "Ljava/lang/String;", "getCorrelationId", "getRequesterFingerPrint", "getSchedulingDate", "getOtp", "getReceiptComment"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceToSameOwnershipRequest {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final double amount;
    private final String correlationId;
    private final String otp;
    private final String receiptComment;
    private final String requesterFingerPrint;
    private final String schedulingDate;

    public TransferenceToSameOwnershipRequest(double d, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str4, "");
        this.amount = d;
        this.correlationId = str;
        this.requesterFingerPrint = str2;
        this.schedulingDate = str3;
        this.otp = str4;
        this.receiptComment = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransferenceToSameOwnershipRequest(double d, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        Object obj = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str6 = null;
        } else {
            str6 = str;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str7 = null;
        } else {
            str7 = str2;
        }
        this(d, str6, str7, str3, str4, (i & 32) != 0 ? null : str5);
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.amount;
        String str = this.correlationId;
        String str2 = this.requesterFingerPrint;
        String str3 = this.schedulingDate;
        String str4 = this.otp;
        String str5 = this.receiptComment;
        StringBuilder sb = new StringBuilder("TransferenceToSameOwnershipRequest(amount=");
        sb.append(d);
        sb.append(", correlationId=");
        sb.append(str);
        sb.append(", requesterFingerPrint=");
        sb.append(str2);
        sb.append(", schedulingDate=");
        sb.append(str3);
        sb.append(", otp=");
        sb.append(str4);
        sb.append(", receiptComment=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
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
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        String str = this.correlationId;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.requesterFingerPrint;
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.schedulingDate;
        if (str3 == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
            int i6 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 / 2;
            }
        }
        int iHashCode5 = this.otp.hashCode();
        String str4 = this.receiptComment;
        if (str4 != null) {
            int i8 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode4 = str4.hashCode();
            if (i9 == 0) {
                int i10 = 71 / 0;
            }
        } else {
            iHashCode4 = 0;
        }
        int i11 = (((((((((iM * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode4;
        int i12 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 75 / 0;
        }
        return i11;
    }

    public final String getSchedulingDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.schedulingDate;
        int i4 = i3 + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return str;
    }

    public final String getRequesterFingerPrint() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requesterFingerPrint;
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getReceiptComment() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiptComment;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.otp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        return str;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof TransferenceToSameOwnershipRequest)) {
            return false;
        }
        TransferenceToSameOwnershipRequest transferenceToSameOwnershipRequest = (TransferenceToSameOwnershipRequest) other;
        if (Double.compare(this.amount, transferenceToSameOwnershipRequest.amount) != 0) {
            int i6 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.correlationId, transferenceToSameOwnershipRequest.correlationId) || !Intrinsics.areEqual(this.requesterFingerPrint, transferenceToSameOwnershipRequest.requesterFingerPrint) || !Intrinsics.areEqual(this.schedulingDate, transferenceToSameOwnershipRequest.schedulingDate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.otp, transferenceToSameOwnershipRequest.otp)) {
            int i7 = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.receiptComment, transferenceToSameOwnershipRequest.receiptComment)) {
            return true;
        }
        int i8 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 != 0;
    }

    public final TransferenceToSameOwnershipRequest copy(double amount, String correlationId, String requesterFingerPrint, String schedulingDate, String otp, String receiptComment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otp, "");
        TransferenceToSameOwnershipRequest transferenceToSameOwnershipRequest = new TransferenceToSameOwnershipRequest(amount, correlationId, requesterFingerPrint, schedulingDate, otp, receiptComment);
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceToSameOwnershipRequest;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiptComment;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.schedulingDate;
        int i4 = i3 + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.requesterFingerPrint;
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ TransferenceToSameOwnershipRequest copy$default(TransferenceToSameOwnershipRequest transferenceToSameOwnershipRequest, double d, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        String str6;
        String str7;
        String str8;
        int i2 = 2 % 2;
        double d2 = (i & 1) != 0 ? transferenceToSameOwnershipRequest.amount : d;
        String str9 = (i & 2) != 0 ? transferenceToSameOwnershipRequest.correlationId : str;
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str10 = transferenceToSameOwnershipRequest.requesterFingerPrint;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str6 = transferenceToSameOwnershipRequest.requesterFingerPrint;
        } else {
            str6 = str2;
        }
        if ((i & 8) != 0) {
            int i4 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                str7 = transferenceToSameOwnershipRequest.schedulingDate;
                int i5 = 76 / 0;
            } else {
                str7 = transferenceToSameOwnershipRequest.schedulingDate;
            }
        } else {
            str7 = str3;
        }
        String str11 = (i & 16) != 0 ? transferenceToSameOwnershipRequest.otp : str4;
        if ((i & 32) != 0) {
            int i6 = ColorUtilsCompanion + 93;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str8 = transferenceToSameOwnershipRequest.receiptComment;
        } else {
            str8 = str5;
        }
        return transferenceToSameOwnershipRequest.copy(d2, str9, str6, str7, str11, str8);
    }
}
