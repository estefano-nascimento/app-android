package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverQrCodeRequest;", "", "", "value", "cityCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverQrCodeRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue", "getCityCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixPaymentOrderReceiverQrCodeRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String cityCode;
    private final String value;

    public PixPaymentOrderReceiverQrCodeRequest(@Json(name = "value") String str, @Json(name = "cityCode") String str2) {
        this.value = str;
        this.cityCode = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixPaymentOrderReceiverQrCodeRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 39;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 33;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        String str2 = this.cityCode;
        StringBuilder sb = new StringBuilder("PixPaymentOrderReceiverQrCodeRequest(value=");
        sb.append(str);
        sb.append(", cityCode=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.cityCode;
        if (str2 != null) {
            iHashCode = str2.hashCode();
            int i4 = FlutterError + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCityCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cityCode;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 93;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof PixPaymentOrderReceiverQrCodeRequest)) {
            return false;
        }
        PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest = (PixPaymentOrderReceiverQrCodeRequest) other;
        if (!Intrinsics.areEqual(this.value, pixPaymentOrderReceiverQrCodeRequest.value)) {
            int i3 = IsEnabledMessage + 107;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.cityCode, pixPaymentOrderReceiverQrCodeRequest.cityCode)) {
            int i5 = IsEnabledMessage + 1;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        int i7 = IsEnabledMessage + 29;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final PixPaymentOrderReceiverQrCodeRequest copy(@Json(name = "value") String value, @Json(name = "cityCode") String cityCode) {
        int i = 2 % 2;
        PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest = new PixPaymentOrderReceiverQrCodeRequest(value, cityCode);
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return pixPaymentOrderReceiverQrCodeRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.cityCode;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixPaymentOrderReceiverQrCodeRequest copy$default(PixPaymentOrderReceiverQrCodeRequest pixPaymentOrderReceiverQrCodeRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = pixPaymentOrderReceiverQrCodeRequest.value;
            int i3 = IsEnabledMessage + 25;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 / 5;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 5;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = pixPaymentOrderReceiverQrCodeRequest.cityCode;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = pixPaymentOrderReceiverQrCodeRequest.cityCode;
        }
        return pixPaymentOrderReceiverQrCodeRequest.copy(str, str2);
    }

    public PixPaymentOrderReceiverQrCodeRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
