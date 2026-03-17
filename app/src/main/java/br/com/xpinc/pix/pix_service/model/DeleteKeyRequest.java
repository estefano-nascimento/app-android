package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/OtpAuthRequest;", "", "keyValue", "otpCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKeyValue", "getOtpCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DeleteKeyRequest extends OtpAuthRequest {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String keyValue;
    private final String otpCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteKeyRequest(String str, String str2) {
        super(str2);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.keyValue = str;
        this.otpCode = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.keyValue;
        String str2 = this.otpCode;
        StringBuilder sb = new StringBuilder("DeleteKeyRequest(keyValue=");
        sb.append(str);
        sb.append(", otpCode=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.keyValue.hashCode();
        return i3 == 0 ? (iHashCode + 18) << this.otpCode.hashCode() : (iHashCode * 31) + this.otpCode.hashCode();
    }

    @Override // br.com.xpinc.pix.pix_service.model.OtpAuthRequest
    public final String getOtpCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.otpCode;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKeyValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.keyValue;
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof DeleteKeyRequest)) {
            int i4 = FlutterError + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        DeleteKeyRequest deleteKeyRequest = (DeleteKeyRequest) other;
        if (!Intrinsics.areEqual(this.keyValue, deleteKeyRequest.keyValue) || !Intrinsics.areEqual(this.otpCode, deleteKeyRequest.otpCode)) {
            return false;
        }
        int i6 = FlutterError + 85;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final DeleteKeyRequest copy(String keyValue, String otpCode) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(keyValue, "");
        Intrinsics.checkNotNullParameter(otpCode, "");
        DeleteKeyRequest deleteKeyRequest = new DeleteKeyRequest(keyValue, otpCode);
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return deleteKeyRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.otpCode;
        int i4 = i3 + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.keyValue;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DeleteKeyRequest copy$default(DeleteKeyRequest deleteKeyRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = deleteKeyRequest.keyValue;
            int i3 = IsEnabledMessage + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 19;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = deleteKeyRequest.otpCode;
        }
        return deleteKeyRequest.copy(str, str2);
    }
}
