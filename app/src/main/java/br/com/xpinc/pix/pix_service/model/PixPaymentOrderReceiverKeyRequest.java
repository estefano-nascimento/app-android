package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverKeyRequest;", "", "", "taxIdNumber", "fullName", "value", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverKeyRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTaxIdNumber", "getFullName", "getValue", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixPaymentOrderReceiverKeyRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String fullName;
    private final String taxIdNumber;
    private final KeyOptionTypes type;
    private final String value;

    public PixPaymentOrderReceiverKeyRequest(@Json(name = "taxIdNumber") String str, @Json(name = "fullName") String str2, @Json(name = "value") String str3, @Json(name = "type") KeyOptionTypes keyOptionTypes) {
        this.taxIdNumber = str;
        this.fullName = str2;
        this.value = str3;
        this.type = keyOptionTypes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixPaymentOrderReceiverKeyRequest(String str, String str2, String str3, KeyOptionTypes keyOptionTypes, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 35;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i6 = 2 % 2;
            str3 = null;
        }
        if ((i & 8) != 0) {
            int i7 = FlutterError + 65;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 4 % 3;
            } else {
                int i9 = 2 % 2;
            }
            keyOptionTypes = null;
        }
        this(str, str2, str3, keyOptionTypes);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.taxIdNumber;
        String str2 = this.fullName;
        String str3 = this.value;
        KeyOptionTypes keyOptionTypes = this.type;
        StringBuilder sb = new StringBuilder("PixPaymentOrderReceiverKeyRequest(taxIdNumber=");
        sb.append(str);
        sb.append(", fullName=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", type=");
        sb.append(keyOptionTypes);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int iHashCode2 = 0;
        int iHashCode3 = (i2 % 2 != 0 ? (str = this.taxIdNumber) != null : (str = this.taxIdNumber) != null) ? str.hashCode() : 0;
        String str2 = this.fullName;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.value;
        if (str3 == null) {
            int i3 = FlutterError + 41;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        KeyOptionTypes keyOptionTypes = this.type;
        if (keyOptionTypes != null) {
            int i5 = FlutterError + 115;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                keyOptionTypes.hashCode();
                throw null;
            }
            iHashCode2 = keyOptionTypes.hashCode();
        }
        return (((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KeyOptionTypes getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        KeyOptionTypes keyOptionTypes = this.type;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return keyOptionTypes;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.taxIdNumber;
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        return str;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.fullName;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixPaymentOrderReceiverKeyRequest)) {
            int i5 = i2 + 81;
            FlutterError = i5 % 128;
            return i5 % 2 == 0;
        }
        PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest = (PixPaymentOrderReceiverKeyRequest) other;
        if (Intrinsics.areEqual(this.taxIdNumber, pixPaymentOrderReceiverKeyRequest.taxIdNumber)) {
            return Intrinsics.areEqual(this.fullName, pixPaymentOrderReceiverKeyRequest.fullName) && Intrinsics.areEqual(this.value, pixPaymentOrderReceiverKeyRequest.value) && this.type == pixPaymentOrderReceiverKeyRequest.type;
        }
        int i6 = IsEnabledMessage + 89;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PixPaymentOrderReceiverKeyRequest copy(@Json(name = "taxIdNumber") String taxIdNumber, @Json(name = "fullName") String fullName, @Json(name = "value") String value, @Json(name = "type") KeyOptionTypes type) {
        int i = 2 % 2;
        PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest = new PixPaymentOrderReceiverKeyRequest(taxIdNumber, fullName, value, type);
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return pixPaymentOrderReceiverKeyRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final KeyOptionTypes component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        KeyOptionTypes keyOptionTypes = this.type;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return keyOptionTypes;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.fullName;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.taxIdNumber;
        int i4 = i2 + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ PixPaymentOrderReceiverKeyRequest copy$default(PixPaymentOrderReceiverKeyRequest pixPaymentOrderReceiverKeyRequest, String str, String str2, String str3, KeyOptionTypes keyOptionTypes, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 43;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 111;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = pixPaymentOrderReceiverKeyRequest.taxIdNumber;
        }
        if ((i & 2) != 0) {
            str2 = pixPaymentOrderReceiverKeyRequest.fullName;
        }
        if ((i & 4) != 0) {
            int i8 = i4 + 53;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str3 = pixPaymentOrderReceiverKeyRequest.value;
        }
        if ((i & 8) != 0) {
            int i10 = i4 + 99;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            keyOptionTypes = pixPaymentOrderReceiverKeyRequest.type;
        }
        return pixPaymentOrderReceiverKeyRequest.copy(str, str2, str3, keyOptionTypes);
    }

    public PixPaymentOrderReceiverKeyRequest() {
        this(null, null, null, null, 15, null);
    }
}
