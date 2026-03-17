package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b#\u0010\u000e"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/BiometryAuthRequest;", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "keyType", "", "validationId", "transactionId", "appKey", "otpCode", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyRequest;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getKeyType", "Ljava/lang/String;", "getValidationId", "getTransactionId", "getAppKey", "getOtpCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RegisterPixKeyRequest extends BiometryAuthRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String appKey;
    private final KeyOptionTypes keyType;
    private final String otpCode;
    private final String transactionId;
    private final String validationId;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RegisterPixKeyRequest(KeyOptionTypes keyOptionTypes, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 95;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str5 = null;
        } else {
            str5 = str;
        }
        this(keyOptionTypes, str5, str2, str3, str4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterPixKeyRequest(KeyOptionTypes keyOptionTypes, String str, String str2, String str3, String str4) {
        super(str2, str3, str4);
        Intrinsics.checkNotNullParameter(keyOptionTypes, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.keyType = keyOptionTypes;
        this.validationId = str;
        this.transactionId = str2;
        this.appKey = str3;
        this.otpCode = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        KeyOptionTypes keyOptionTypes = this.keyType;
        String str = this.validationId;
        String str2 = this.transactionId;
        String str3 = this.appKey;
        String str4 = this.otpCode;
        StringBuilder sb = new StringBuilder("RegisterPixKeyRequest(keyType=");
        sb.append(keyOptionTypes);
        sb.append(", validationId=");
        sb.append(str);
        sb.append(", transactionId=");
        sb.append(str2);
        sb.append(", appKey=");
        sb.append(str3);
        sb.append(", otpCode=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.keyType.hashCode();
        String str = this.validationId;
        if (str == null) {
            int i4 = IsEnabledMessage + 71;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode) * 31) + this.transactionId.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.otpCode.hashCode();
    }

    public final String getValidationId() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.validationId;
        int i4 = i3 + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getOtpCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.otpCode;
        }
        throw null;
    }

    public final KeyOptionTypes getKeyType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        KeyOptionTypes keyOptionTypes = this.keyType;
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return keyOptionTypes;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getAppKey() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.appKey;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 85;
            int i7 = i6 % 128;
            FlutterError = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 109;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return true;
        }
        if (!(other instanceof RegisterPixKeyRequest)) {
            int i11 = i4 + 61;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        RegisterPixKeyRequest registerPixKeyRequest = (RegisterPixKeyRequest) other;
        if (this.keyType != registerPixKeyRequest.keyType) {
            int i13 = i2 + 53;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.validationId, registerPixKeyRequest.validationId)) {
            int i15 = IsEnabledMessage + 107;
            FlutterError = i15 % 128;
            return !(i15 % 2 != 0);
        }
        if (Intrinsics.areEqual(this.transactionId, registerPixKeyRequest.transactionId)) {
            return Intrinsics.areEqual(this.appKey, registerPixKeyRequest.appKey) && Intrinsics.areEqual(this.otpCode, registerPixKeyRequest.otpCode);
        }
        int i16 = FlutterError + 65;
        IsEnabledMessage = i16 % 128;
        if (i16 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RegisterPixKeyRequest copy(KeyOptionTypes keyType, String validationId, String transactionId, String appKey, String otpCode) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(keyType, "");
        Intrinsics.checkNotNullParameter(transactionId, "");
        Intrinsics.checkNotNullParameter(appKey, "");
        Intrinsics.checkNotNullParameter(otpCode, "");
        RegisterPixKeyRequest registerPixKeyRequest = new RegisterPixKeyRequest(keyType, validationId, transactionId, appKey, otpCode);
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return registerPixKeyRequest;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.otpCode;
        int i4 = i3 + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.appKey;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.validationId;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return str;
    }

    public final KeyOptionTypes component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.keyType;
        }
        throw null;
    }

    public static /* synthetic */ RegisterPixKeyRequest copy$default(RegisterPixKeyRequest registerPixKeyRequest, KeyOptionTypes keyOptionTypes, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            keyOptionTypes = registerPixKeyRequest.keyType;
        }
        KeyOptionTypes keyOptionTypes2 = keyOptionTypes;
        if ((i & 2) != 0) {
            str = registerPixKeyRequest.validationId;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage + 69;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str6 = registerPixKeyRequest.transactionId;
                throw null;
            }
            str2 = registerPixKeyRequest.transactionId;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            int i4 = IsEnabledMessage + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str3 = registerPixKeyRequest.appKey;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            int i6 = FlutterError + 109;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str4 = registerPixKeyRequest.otpCode;
        }
        return registerPixKeyRequest.copy(keyOptionTypes2, str5, str7, str8, str4);
    }
}
