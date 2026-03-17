package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012JN\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b'\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b(\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b)\u0010\u0012"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;", "Lbr/com/xpinc/pix/pix_service/model/BiometryAuthRequest;", "", "value", "Lbr/com/xpinc/pix/pix_service/model/LimitType;", "type", "", "transactionId", "appKey", "otpCode", "taxIdNumber", "<init>", "(DLbr/com/xpinc/pix/pix_service/model/LimitType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()D", "component2", "()Lbr/com/xpinc/pix/pix_service/model/LimitType;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "copy", "(DLbr/com/xpinc/pix/pix_service/model/LimitType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getValue", "Lbr/com/xpinc/pix/pix_service/model/LimitType;", "getType", "Ljava/lang/String;", "getTransactionId", "getAppKey", "getOtpCode", "getTaxIdNumber"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChangePixLimitsRequest extends BiometryAuthRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String appKey;
    private final String otpCode;
    private final String taxIdNumber;
    private final String transactionId;
    private final LimitType type;
    private final double value;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChangePixLimitsRequest(double d, LimitType limitType, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        if ((i & 16) != 0) {
            int i2 = FlutterError + 113;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 13 / 0;
            }
            str5 = "";
        } else {
            str5 = str3;
        }
        if ((i & 32) != 0) {
            int i4 = IsEnabledMessage + 13;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str6 = null;
        } else {
            str6 = str4;
        }
        this(d, limitType, str, str2, str5, str6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangePixLimitsRequest(double d, LimitType limitType, String str, String str2, String str3, String str4) {
        super(str, str2, str3);
        Intrinsics.checkNotNullParameter(limitType, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.value = d;
        this.type = limitType;
        this.transactionId = str;
        this.appKey = str2;
        this.otpCode = str3;
        this.taxIdNumber = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.value;
        LimitType limitType = this.type;
        String str = this.transactionId;
        String str2 = this.appKey;
        String str3 = this.otpCode;
        String str4 = this.taxIdNumber;
        StringBuilder sb = new StringBuilder("ChangePixLimitsRequest(value=");
        sb.append(d);
        sb.append(", type=");
        sb.append(limitType);
        sb.append(", transactionId=");
        sb.append(str);
        sb.append(", appKey=");
        sb.append(str2);
        sb.append(", otpCode=");
        sb.append(str3);
        sb.append(", taxIdNumber=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.value);
        int iHashCode2 = this.type.hashCode();
        int iHashCode3 = this.transactionId.hashCode();
        int iHashCode4 = this.appKey.hashCode();
        int iHashCode5 = this.otpCode.hashCode();
        String str = this.taxIdNumber;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = IsEnabledMessage + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = (((((((((iM * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode;
        int i5 = FlutterError + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LimitType getType() {
        LimitType limitType;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            limitType = this.type;
            int i4 = 27 / 0;
        } else {
            limitType = this.type;
        }
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return limitType;
        }
        throw null;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return str;
    }

    public final String getTaxIdNumber() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taxIdNumber;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getOtpCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.otpCode;
        }
        throw null;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getAppKey() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.appKey;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangePixLimitsRequest)) {
            return false;
        }
        ChangePixLimitsRequest changePixLimitsRequest = (ChangePixLimitsRequest) other;
        if (Double.compare(this.value, changePixLimitsRequest.value) != 0) {
            int i2 = FlutterError + 25;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (this.type != changePixLimitsRequest.type || !Intrinsics.areEqual(this.transactionId, changePixLimitsRequest.transactionId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.appKey, changePixLimitsRequest.appKey)) {
            int i3 = IsEnabledMessage + 71;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.otpCode, changePixLimitsRequest.otpCode)) {
            return Intrinsics.areEqual(this.taxIdNumber, changePixLimitsRequest.taxIdNumber);
        }
        int i5 = IsEnabledMessage + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final ChangePixLimitsRequest copy(double value, LimitType type, String transactionId, String appKey, String otpCode, String taxIdNumber) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(transactionId, "");
        Intrinsics.checkNotNullParameter(appKey, "");
        Intrinsics.checkNotNullParameter(otpCode, "");
        ChangePixLimitsRequest changePixLimitsRequest = new ChangePixLimitsRequest(value, type, transactionId, appKey, otpCode, taxIdNumber);
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return changePixLimitsRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.taxIdNumber;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.otpCode;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.appKey;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.transactionId;
        }
        throw null;
    }

    public final LimitType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        LimitType limitType = this.type;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return limitType;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.value;
        int i4 = i3 + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public static /* synthetic */ ChangePixLimitsRequest copy$default(ChangePixLimitsRequest changePixLimitsRequest, double d, LimitType limitType, String str, String str2, String str3, String str4, int i, Object obj) {
        String str5;
        String str6;
        String str7;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 101;
        int i4 = i3 % 128;
        FlutterError = i4;
        double d2 = (i3 % 2 == 0 || (i & 1) == 0) ? d : changePixLimitsRequest.value;
        LimitType limitType2 = (i & 2) != 0 ? changePixLimitsRequest.type : limitType;
        String str8 = (i & 4) != 0 ? changePixLimitsRequest.transactionId : str;
        if ((i & 8) != 0) {
            int i5 = i4 + 123;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str5 = changePixLimitsRequest.appKey;
        } else {
            str5 = str2;
        }
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessage + 19;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                String str9 = changePixLimitsRequest.otpCode;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str6 = changePixLimitsRequest.otpCode;
        } else {
            str6 = str3;
        }
        if ((i & 32) != 0) {
            str7 = changePixLimitsRequest.taxIdNumber;
            int i8 = FlutterError + 21;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        } else {
            str7 = str4;
        }
        return changePixLimitsRequest.copy(d2, limitType2, str8, str5, str6, str7);
    }
}
