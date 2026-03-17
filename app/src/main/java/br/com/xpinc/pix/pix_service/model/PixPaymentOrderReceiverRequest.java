package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverRequest;", "", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverKeyRequest;", Constants.KEY, "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverQrCodeRequest;", "qrCode", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverBankAccountRequest;", "bankAccount", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverKeyRequest;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverQrCodeRequest;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverBankAccountRequest;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverKeyRequest;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverQrCodeRequest;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverBankAccountRequest;", "copy", "(Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverKeyRequest;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverQrCodeRequest;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverBankAccountRequest;)Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverKeyRequest;", "getKey", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverQrCodeRequest;", "getQrCode", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverBankAccountRequest;", "getBankAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixPaymentOrderReceiverRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final PixPaymentOrderReceiverBankAccountRequest bankAccount;
    private final PixPaymentOrderReceiverKeyRequest key;
    private final PixPaymentOrderReceiverQrCodeRequest qrCode;

    public PixPaymentOrderReceiverRequest(@Json(name = Constants.KEY) PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest, @Json(name = "qrCode") PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest, @Json(name = "bankAccount") PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest) {
        this.key = pixPaymentOrderReceiverKeyRequest;
        this.qrCode = pixPaymentOrderReceiverQrCodeRequest;
        this.bankAccount = pixPaymentOrderReceiverBankAccountRequest;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixPaymentOrderReceiverRequest(PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest, PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest, PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 23;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 99 / 0;
            }
            int i4 = 2 % 2;
            pixPaymentOrderReceiverKeyRequest = null;
        }
        pixPaymentOrderReceiverQrCodeRequest = (i & 2) != 0 ? null : pixPaymentOrderReceiverQrCodeRequest;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            pixPaymentOrderReceiverBankAccountRequest = null;
        }
        this(pixPaymentOrderReceiverKeyRequest, pixPaymentOrderReceiverQrCodeRequest, pixPaymentOrderReceiverBankAccountRequest);
    }

    public final String toString() {
        int i = 2 % 2;
        PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest = this.key;
        PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest = this.qrCode;
        PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest = this.bankAccount;
        StringBuilder sb = new StringBuilder("PixPaymentOrderReceiverRequest(key=");
        sb.append(pixPaymentOrderReceiverKeyRequest);
        sb.append(", qrCode=");
        sb.append(pixPaymentOrderReceiverQrCodeRequest);
        sb.append(", bankAccount=");
        sb.append(pixPaymentOrderReceiverBankAccountRequest);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int iHashCode = 0;
        int iHashCode2 = (i2 % 2 == 0 ? (pixPaymentOrderReceiverKeyRequest = this.key) != null : (pixPaymentOrderReceiverKeyRequest = this.key) != null) ? pixPaymentOrderReceiverKeyRequest.hashCode() : 0;
        PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest = this.qrCode;
        int iHashCode3 = pixPaymentOrderReceiverQrCodeRequest == null ? 0 : pixPaymentOrderReceiverQrCodeRequest.hashCode();
        PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest = this.bankAccount;
        if (pixPaymentOrderReceiverBankAccountRequest != null) {
            int i3 = IsEnabledMessage + 119;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = pixPaymentOrderReceiverBankAccountRequest.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final PixPaymentOrderReceiverQrCodeRequest getQrCode() {
        PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest;
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            pixPaymentOrderReceiverQrCodeRequest = this.qrCode;
            int i4 = 40 / 0;
        } else {
            pixPaymentOrderReceiverQrCodeRequest = this.qrCode;
        }
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return pixPaymentOrderReceiverQrCodeRequest;
        }
        throw null;
    }

    public final PixPaymentOrderReceiverKeyRequest getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest = this.key;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return pixPaymentOrderReceiverKeyRequest;
        }
        throw null;
    }

    public final PixPaymentOrderReceiverBankAccountRequest getBankAccount() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest = this.bankAccount;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixPaymentOrderReceiverBankAccountRequest;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixPaymentOrderReceiverRequest)) {
            return false;
        }
        PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest = (PixPaymentOrderReceiverRequest) other;
        if (!Intrinsics.areEqual(this.key, pixPaymentOrderReceiverRequest.key)) {
            int i4 = FlutterError + 35;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 39 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.qrCode, pixPaymentOrderReceiverRequest.qrCode)) {
            return false;
        }
        if (Intrinsics.areEqual(this.bankAccount, pixPaymentOrderReceiverRequest.bankAccount)) {
            return true;
        }
        int i6 = FlutterError + 57;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PixPaymentOrderReceiverRequest copy(@Json(name = Constants.KEY) PixPaymentOrderReceiverKeyRequest key, @Json(name = "qrCode") PixPaymentOrderReceiverQrCodeRequest qrCode, @Json(name = "bankAccount") PixPaymentOrderReceiverBankAccountRequest bankAccount) {
        int i = 2 % 2;
        PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest = new PixPaymentOrderReceiverRequest(key, qrCode, bankAccount);
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixPaymentOrderReceiverRequest;
    }

    public final PixPaymentOrderReceiverBankAccountRequest component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest = this.bankAccount;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return pixPaymentOrderReceiverBankAccountRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixPaymentOrderReceiverQrCodeRequest component2() {
        PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            pixPaymentOrderReceiverQrCodeRequest = this.qrCode;
            int i4 = 25 / 0;
        } else {
            pixPaymentOrderReceiverQrCodeRequest = this.qrCode;
        }
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pixPaymentOrderReceiverQrCodeRequest;
    }

    public final PixPaymentOrderReceiverKeyRequest component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest = this.key;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return pixPaymentOrderReceiverKeyRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixPaymentOrderReceiverRequest copy$default(PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest, PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest, PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest, PixPaymentOrderReceiverBankAccountRequest pixPaymentOrderReceiverBankAccountRequest, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 43;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            pixPaymentOrderReceiverKeyRequest = pixPaymentOrderReceiverRequest.key;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 17;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            pixPaymentOrderReceiverQrCodeRequest = pixPaymentOrderReceiverRequest.qrCode;
        }
        if ((i & 4) != 0) {
            pixPaymentOrderReceiverBankAccountRequest = pixPaymentOrderReceiverRequest.bankAccount;
            int i7 = FlutterError + 7;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return pixPaymentOrderReceiverRequest.copy(pixPaymentOrderReceiverKeyRequest, pixPaymentOrderReceiverQrCodeRequest, pixPaymentOrderReceiverBankAccountRequest);
    }

    public PixPaymentOrderReceiverRequest() {
        this(null, null, null, 7, null);
    }
}
