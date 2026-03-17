package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0011"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequest;", "", "", "correlationId", "scheduleDate", "", "saveBeneficiary", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "purpose", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "()Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;)Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId", "getScheduleDate", "Ljava/lang/Boolean;", "getSaveBeneficiary", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "getPurpose"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixPaymentOrderRequest {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String correlationId;
    private final PixQrCodePurposeResponse purpose;
    private final Boolean saveBeneficiary;
    private final String scheduleDate;

    public PixPaymentOrderRequest(String str, String str2, Boolean bool, PixQrCodePurposeResponse pixQrCodePurposeResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        this.correlationId = str;
        this.scheduleDate = str2;
        this.saveBeneficiary = bool;
        this.purpose = pixQrCodePurposeResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixPaymentOrderRequest(String str, String str2, Boolean bool, PixQrCodePurposeResponse pixQrCodePurposeResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                bool = Boolean.FALSE;
                int i3 = 50 / 0;
            } else {
                bool = Boolean.FALSE;
            }
            int i4 = 2 % 2;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 15;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 109;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            pixQrCodePurposeResponse = null;
        }
        this(str, str2, bool, pixQrCodePurposeResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        String str2 = this.scheduleDate;
        Boolean bool = this.saveBeneficiary;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        StringBuilder sb = new StringBuilder("PixPaymentOrderRequest(correlationId=");
        sb.append(str);
        sb.append(", scheduleDate=");
        sb.append(str2);
        sb.append(", saveBeneficiary=");
        sb.append(bool);
        sb.append(", purpose=");
        sb.append(pixQrCodePurposeResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        String str;
        int iHashCode2;
        int i;
        int iHashCode3;
        int i2 = 2 % 2;
        int i3 = FlutterError + 3;
        IsEnabledMessage = i3 % 128;
        int iHashCode4 = 1;
        if (i3 % 2 == 0) {
            iHashCode = this.correlationId.hashCode();
            str = this.scheduleDate;
            if (str == null) {
                i = 1;
                iHashCode2 = i;
                iHashCode3 = 0;
            } else {
                iHashCode2 = 1;
                iHashCode3 = str.hashCode();
            }
        } else {
            iHashCode = this.correlationId.hashCode();
            str = this.scheduleDate;
            if (str == null) {
                i = 0;
                iHashCode2 = i;
                iHashCode3 = 0;
            } else {
                iHashCode2 = 0;
                iHashCode3 = str.hashCode();
            }
        }
        Boolean bool = this.saveBeneficiary;
        if (bool == null) {
            int i4 = FlutterError + 45;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                iHashCode4 = 0;
            }
        } else {
            iHashCode4 = bool.hashCode();
        }
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        if (pixQrCodePurposeResponse != null) {
            iHashCode2 = pixQrCodePurposeResponse.hashCode();
            int i5 = IsEnabledMessage + 7;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 / 3;
            }
        }
        return (((((iHashCode * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode2;
    }

    public final String getScheduleDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.scheduleDate;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getSaveBeneficiary() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.saveBeneficiary;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final PixQrCodePurposeResponse getPurpose() {
        PixQrCodePurposeResponse pixQrCodePurposeResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            pixQrCodePurposeResponse = this.purpose;
            int i4 = 6 / 0;
        } else {
            pixQrCodePurposeResponse = this.purpose;
        }
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return pixQrCodePurposeResponse;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof PixPaymentOrderRequest)) {
            return false;
        }
        PixPaymentOrderRequest pixPaymentOrderRequest = (PixPaymentOrderRequest) other;
        if (!Intrinsics.areEqual(this.correlationId, pixPaymentOrderRequest.correlationId)) {
            int i6 = FlutterError + 123;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.scheduleDate, pixPaymentOrderRequest.scheduleDate)) {
            int i8 = FlutterError + 37;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.saveBeneficiary, pixPaymentOrderRequest.saveBeneficiary) || this.purpose != pixPaymentOrderRequest.purpose) {
            return false;
        }
        int i10 = IsEnabledMessage + 45;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return true;
    }

    public final PixPaymentOrderRequest copy(String correlationId, String scheduleDate, Boolean saveBeneficiary, PixQrCodePurposeResponse purpose) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        PixPaymentOrderRequest pixPaymentOrderRequest = new PixPaymentOrderRequest(correlationId, scheduleDate, saveBeneficiary, purpose);
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixPaymentOrderRequest;
    }

    public final PixQrCodePurposeResponse component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.purpose;
        }
        throw null;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.saveBeneficiary;
        int i4 = i3 + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.scheduleDate;
        int i4 = i3 + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return str;
    }

    public static /* synthetic */ PixPaymentOrderRequest copy$default(PixPaymentOrderRequest pixPaymentOrderRequest, String str, String str2, Boolean bool, PixQrCodePurposeResponse pixQrCodePurposeResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = pixPaymentOrderRequest.correlationId;
        }
        if ((i & 2) != 0) {
            str2 = pixPaymentOrderRequest.scheduleDate;
        }
        if ((i & 4) != 0) {
            bool = pixPaymentOrderRequest.saveBeneficiary;
        }
        if ((i & 8) != 0) {
            pixQrCodePurposeResponse = pixPaymentOrderRequest.purpose;
        }
        PixPaymentOrderRequest pixPaymentOrderRequestCopy = pixPaymentOrderRequest.copy(str, str2, bool, pixQrCodePurposeResponse);
        int i5 = FlutterError + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
        return pixPaymentOrderRequestCopy;
    }
}
