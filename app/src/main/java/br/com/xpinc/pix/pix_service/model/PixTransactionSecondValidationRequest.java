package br.com.xpinc.pix.pix_service.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJb\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b,\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixTransactionSecondValidationRequest;", "Lbr/com/xpinc/pix/pix_service/model/BiometryAuthRequest;", "", "fingerprintSessionId", "", "amount", "comments", "correlationId", Constants.REASON, "transactionId", "appKey", "otpCode", "<init>", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixTransactionSecondValidationRequest;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFingerprintSessionId", "D", "getAmount", "getComments", "getCorrelationId", "getReason", "getTransactionId", "getAppKey", "getOtpCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixTransactionSecondValidationRequest extends BiometryAuthRequest {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final double amount;
    private final String appKey;
    private final String comments;
    private final String correlationId;
    private final String fingerprintSessionId;
    private final String otpCode;
    private final String reason;
    private final String transactionId;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixTransactionSecondValidationRequest(String str, double d, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        if ((i & 16) != 0) {
            int i2 = FlutterError + 17;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 125;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str8 = null;
        } else {
            str8 = str4;
        }
        if ((i & 64) != 0) {
            int i8 = ColorUtils + 51;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 94 / 0;
            }
            int i10 = 2 % 2;
            str9 = "";
        } else {
            str9 = str6;
        }
        if ((i & 128) != 0) {
            int i11 = 2 % 2;
            str10 = "";
        } else {
            str10 = str7;
        }
        this(str, d, str2, str3, str8, str5, str9, str10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixTransactionSecondValidationRequest(String str, double d, String str2, String str3, String str4, String str5, String str6, String str7) {
        super(str5, str6, str7);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.fingerprintSessionId = str;
        this.amount = d;
        this.comments = str2;
        this.correlationId = str3;
        this.reason = str4;
        this.transactionId = str5;
        this.appKey = str6;
        this.otpCode = str7;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fingerprintSessionId;
        double d = this.amount;
        String str2 = this.comments;
        String str3 = this.correlationId;
        String str4 = this.reason;
        String str5 = this.transactionId;
        String str6 = this.appKey;
        String str7 = this.otpCode;
        StringBuilder sb = new StringBuilder("PixTransactionSecondValidationRequest(fingerprintSessionId=");
        sb.append(str);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", comments=");
        sb.append(str2);
        sb.append(", correlationId=");
        sb.append(str3);
        sb.append(", reason=");
        sb.append(str4);
        sb.append(", transactionId=");
        sb.append(str5);
        sb.append(", appKey=");
        sb.append(str6);
        sb.append(", otpCode=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.fingerprintSessionId.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iHashCode3 = this.comments.hashCode();
        int iHashCode4 = this.correlationId.hashCode();
        String str = this.reason;
        if (str == null) {
            int i4 = FlutterError + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((((((((iHashCode2 * 31) + iM) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + this.transactionId.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.otpCode.hashCode();
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.transactionId;
        }
        throw null;
    }

    public final String getReason() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reason;
        }
        throw null;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getOtpCode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otpCode;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fingerprintSessionId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getComments() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.comments;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.pix.pix_service.model.BiometryAuthRequest
    public final String getAppKey() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.appKey;
            int i4 = 22 / 0;
        } else {
            str = this.appKey;
        }
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getAmount() {
        double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.amount;
            int i4 = 11 / 0;
        } else {
            d = this.amount;
        }
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixTransactionSecondValidationRequest)) {
            return false;
        }
        PixTransactionSecondValidationRequest pixTransactionSecondValidationRequest = (PixTransactionSecondValidationRequest) other;
        if (!Intrinsics.areEqual(this.fingerprintSessionId, pixTransactionSecondValidationRequest.fingerprintSessionId)) {
            return false;
        }
        if (Double.compare(this.amount, pixTransactionSecondValidationRequest.amount) != 0) {
            int i4 = FlutterError + 61;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.comments, pixTransactionSecondValidationRequest.comments)) {
            int i6 = ColorUtils + 3;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.correlationId, pixTransactionSecondValidationRequest.correlationId) || !Intrinsics.areEqual(this.reason, pixTransactionSecondValidationRequest.reason) || !Intrinsics.areEqual(this.transactionId, pixTransactionSecondValidationRequest.transactionId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.appKey, pixTransactionSecondValidationRequest.appKey)) {
            return Intrinsics.areEqual(this.otpCode, pixTransactionSecondValidationRequest.otpCode);
        }
        int i8 = FlutterError + 99;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final PixTransactionSecondValidationRequest copy(String fingerprintSessionId, double amount, String comments, String correlationId, String reason, String transactionId, String appKey, String otpCode) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        Intrinsics.checkNotNullParameter(comments, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(transactionId, "");
        Intrinsics.checkNotNullParameter(appKey, "");
        Intrinsics.checkNotNullParameter(otpCode, "");
        PixTransactionSecondValidationRequest pixTransactionSecondValidationRequest = new PixTransactionSecondValidationRequest(fingerprintSessionId, amount, comments, correlationId, reason, transactionId, appKey, otpCode);
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixTransactionSecondValidationRequest;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otpCode;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.appKey;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.transactionId;
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reason;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.comments;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.amount;
        int i4 = i2 + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fingerprintSessionId;
        }
        throw null;
    }

    public static /* synthetic */ PixTransactionSecondValidationRequest copy$default(PixTransactionSecondValidationRequest pixTransactionSecondValidationRequest, String str, double d, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str8 = pixTransactionSecondValidationRequest.fingerprintSessionId;
            int i3 = ColorUtils + 103;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str8 = str;
        }
        double d2 = (i & 2) != 0 ? pixTransactionSecondValidationRequest.amount : d;
        String str12 = (i & 4) != 0 ? pixTransactionSecondValidationRequest.comments : str2;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str9 = pixTransactionSecondValidationRequest.correlationId;
        } else {
            str9 = str3;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtils + 21;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                String str13 = pixTransactionSecondValidationRequest.reason;
                throw null;
            }
            str10 = pixTransactionSecondValidationRequest.reason;
        } else {
            str10 = str4;
        }
        if ((i & 32) != 0) {
            int i8 = FlutterError + 65;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str11 = pixTransactionSecondValidationRequest.transactionId;
        } else {
            str11 = str5;
        }
        return pixTransactionSecondValidationRequest.copy(str8, d2, str12, str9, str10, str11, (i & 64) != 0 ? pixTransactionSecondValidationRequest.appKey : str6, (i & 128) != 0 ? pixTransactionSecondValidationRequest.otpCode : str7);
    }
}
