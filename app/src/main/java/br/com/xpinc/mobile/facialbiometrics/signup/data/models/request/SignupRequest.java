package br.com.xpinc.mobile.facialbiometrics.signup.data.models.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;", "", "", "faceScan", "auditTrailImage", "lowQualityAuditTrailImage", "antiFraudId", "productAggregateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFaceScan", "getAuditTrailImage", "getLowQualityAuditTrailImage", "getAntiFraudId", "getProductAggregateId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SignupRequest {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String antiFraudId;
    private final String auditTrailImage;
    private final String faceScan;
    private final String lowQualityAuditTrailImage;
    private final String productAggregateId;

    public SignupRequest(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.faceScan = str;
        this.auditTrailImage = str2;
        this.lowQualityAuditTrailImage = str3;
        this.antiFraudId = str4;
        this.productAggregateId = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.faceScan;
        String str2 = this.auditTrailImage;
        String str3 = this.lowQualityAuditTrailImage;
        String str4 = this.antiFraudId;
        String str5 = this.productAggregateId;
        StringBuilder sb = new StringBuilder("SignupRequest(faceScan=");
        sb.append(str);
        sb.append(", auditTrailImage=");
        sb.append(str2);
        sb.append(", lowQualityAuditTrailImage=");
        sb.append(str3);
        sb.append(", antiFraudId=");
        sb.append(str4);
        sb.append(", productAggregateId=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.faceScan.hashCode() * 31) + this.auditTrailImage.hashCode()) * 31) + this.lowQualityAuditTrailImage.hashCode()) * 31) + this.antiFraudId.hashCode()) * 31) + this.productAggregateId.hashCode();
        int i4 = FlutterError + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.productAggregateId;
        int i4 = i2 + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getLowQualityAuditTrailImage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.lowQualityAuditTrailImage;
        int i4 = i2 + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getFaceScan() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.faceScan;
        int i4 = i3 + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return str;
    }

    public final String getAuditTrailImage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.auditTrailImage;
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAntiFraudId() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.antiFraudId;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 3;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SignupRequest)) {
            return false;
        }
        SignupRequest signupRequest = (SignupRequest) other;
        if (!Intrinsics.areEqual(this.faceScan, signupRequest.faceScan) || !Intrinsics.areEqual(this.auditTrailImage, signupRequest.auditTrailImage)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.lowQualityAuditTrailImage, signupRequest.lowQualityAuditTrailImage)) {
            int i7 = ColorUtilsCompanion + 107;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.antiFraudId, signupRequest.antiFraudId))) {
            return Intrinsics.areEqual(this.productAggregateId, signupRequest.productAggregateId);
        }
        int i9 = FlutterError + 33;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final SignupRequest copy(String faceScan, String auditTrailImage, String lowQualityAuditTrailImage, String antiFraudId, String productAggregateId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(faceScan, "");
        Intrinsics.checkNotNullParameter(auditTrailImage, "");
        Intrinsics.checkNotNullParameter(lowQualityAuditTrailImage, "");
        Intrinsics.checkNotNullParameter(antiFraudId, "");
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        SignupRequest signupRequest = new SignupRequest(faceScan, auditTrailImage, lowQualityAuditTrailImage, antiFraudId, productAggregateId);
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        return signupRequest;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.productAggregateId;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 89 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.antiFraudId;
        int i5 = i3 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.lowQualityAuditTrailImage;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.auditTrailImage;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.faceScan;
        }
        throw null;
    }

    public static /* synthetic */ SignupRequest copy$default(SignupRequest signupRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = signupRequest.faceScan;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = signupRequest.auditTrailImage;
            if (i4 != 0) {
                int i5 = 35 / 0;
            }
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = signupRequest.lowQualityAuditTrailImage;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            int i6 = ColorUtilsCompanion + 41;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str9 = signupRequest.antiFraudId;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str4 = signupRequest.antiFraudId;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            int i7 = ColorUtilsCompanion + 103;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str5 = signupRequest.productAggregateId;
            if (i8 == 0) {
                int i9 = 99 / 0;
            }
        }
        return signupRequest.copy(str6, str7, str8, str10, str5);
    }
}
