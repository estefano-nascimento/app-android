package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/QrCodeSummaryResponse;", "", "", "fullName", "taxIdNumber", "bankName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/QrCodeSummaryResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFullName", "getTaxIdNumber", "getBankName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QrCodeSummaryResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String bankName;
    private final String fullName;
    private final String taxIdNumber;

    public QrCodeSummaryResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.fullName = str;
        this.taxIdNumber = str2;
        this.bankName = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fullName;
        String str2 = this.taxIdNumber;
        String str3 = this.bankName;
        StringBuilder sb = new StringBuilder("QrCodeSummaryResponse(fullName=");
        sb.append(str);
        sb.append(", taxIdNumber=");
        sb.append(str2);
        sb.append(", bankName=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.fullName.hashCode() * 31) + this.taxIdNumber.hashCode()) * 31) + this.bankName.hashCode();
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.taxIdNumber;
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return str;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.fullName;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.bankName;
        int i4 = i3 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i2 + 109;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof QrCodeSummaryResponse)) {
            return false;
        }
        QrCodeSummaryResponse qrCodeSummaryResponse = (QrCodeSummaryResponse) other;
        if (!Intrinsics.areEqual(this.fullName, qrCodeSummaryResponse.fullName)) {
            return false;
        }
        if (Intrinsics.areEqual(this.taxIdNumber, qrCodeSummaryResponse.taxIdNumber)) {
            return Intrinsics.areEqual(this.bankName, qrCodeSummaryResponse.bankName);
        }
        int i7 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final QrCodeSummaryResponse copy(String fullName, String taxIdNumber, String bankName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(taxIdNumber, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        QrCodeSummaryResponse qrCodeSummaryResponse = new QrCodeSummaryResponse(fullName, taxIdNumber, bankName);
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return qrCodeSummaryResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankName;
        int i4 = i3 + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.taxIdNumber;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fullName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ QrCodeSummaryResponse copy$default(QrCodeSummaryResponse qrCodeSummaryResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = qrCodeSummaryResponse.fullName;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                str2 = qrCodeSummaryResponse.taxIdNumber;
                int i4 = 97 / 0;
            } else {
                str2 = qrCodeSummaryResponse.taxIdNumber;
            }
        }
        if ((i & 4) != 0) {
            str3 = qrCodeSummaryResponse.bankName;
            int i5 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return qrCodeSummaryResponse.copy(str, str2, str3);
    }
}
