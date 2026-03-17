package br.com.xpinc.credit.rotativeloan.data.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanPaymentResumeRequest;", "", "", "proposalCode", "paymentValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanPaymentResumeRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getProposalCode", "getPaymentValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentResumeRequest {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String paymentValue;
    private final String proposalCode;

    public RotativeLoanPaymentResumeRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.proposalCode = str;
        this.paymentValue = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.proposalCode;
        String str2 = this.paymentValue;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentResumeRequest(proposalCode=");
        sb.append(str);
        sb.append(", paymentValue=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.proposalCode.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.proposalCode.hashCode();
        String str = this.paymentValue;
        int iHashCode2 = (iHashCode * 31) + (str == null ? 0 : str.hashCode());
        int i3 = IsEnabledMessage + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 64 / 0;
        }
        return iHashCode2;
    }

    public final String getProposalCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.proposalCode;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return str;
    }

    public final String getPaymentValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.paymentValue;
        int i4 = i2 + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 43;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(other instanceof RotativeLoanPaymentResumeRequest)) {
            int i6 = i3 + 109;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
        RotativeLoanPaymentResumeRequest rotativeLoanPaymentResumeRequest = (RotativeLoanPaymentResumeRequest) other;
        if (Intrinsics.areEqual(this.proposalCode, rotativeLoanPaymentResumeRequest.proposalCode)) {
            return Intrinsics.areEqual(this.paymentValue, rotativeLoanPaymentResumeRequest.paymentValue);
        }
        int i7 = IsEnabledMessage + 103;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final RotativeLoanPaymentResumeRequest copy(String proposalCode, String paymentValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(proposalCode, "");
        RotativeLoanPaymentResumeRequest rotativeLoanPaymentResumeRequest = new RotativeLoanPaymentResumeRequest(proposalCode, paymentValue);
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentResumeRequest;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.paymentValue;
            int i4 = 95 / 0;
        } else {
            str = this.paymentValue;
        }
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.proposalCode;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanPaymentResumeRequest copy$default(RotativeLoanPaymentResumeRequest rotativeLoanPaymentResumeRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 65;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = rotativeLoanPaymentResumeRequest.proposalCode;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 71;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = rotativeLoanPaymentResumeRequest.paymentValue;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = rotativeLoanPaymentResumeRequest.paymentValue;
        }
        return rotativeLoanPaymentResumeRequest.copy(str, str2);
    }
}
