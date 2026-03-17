package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.request;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;", "", "", "faceScan", "auditTrailImage", "lowQualityAuditTrailImage", "", "OTP", "productAggregateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()J", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFaceScan", "getAuditTrailImage", "getLowQualityAuditTrailImage", "J", "getOTP", "getProductAggregateId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VerifyRequest {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final long OTP;
    private final String auditTrailImage;
    private final String faceScan;
    private final String lowQualityAuditTrailImage;
    private final String productAggregateId;

    public VerifyRequest(String str, String str2, String str3, long j, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.faceScan = str;
        this.auditTrailImage = str2;
        this.lowQualityAuditTrailImage = str3;
        this.OTP = j;
        this.productAggregateId = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.faceScan;
        String str2 = this.auditTrailImage;
        String str3 = this.lowQualityAuditTrailImage;
        long j = this.OTP;
        String str4 = this.productAggregateId;
        StringBuilder sb = new StringBuilder("VerifyRequest(faceScan=");
        sb.append(str);
        sb.append(", auditTrailImage=");
        sb.append(str2);
        sb.append(", lowQualityAuditTrailImage=");
        sb.append(str3);
        sb.append(", OTP=");
        sb.append(j);
        sb.append(", productAggregateId=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.faceScan.hashCode() * 31) + this.auditTrailImage.hashCode()) * 31) + this.lowQualityAuditTrailImage.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.OTP)) * 31) + this.productAggregateId.hashCode();
        int i4 = ColorUtilsCompanion + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.productAggregateId;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return str;
    }

    public final long getOTP() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.OTP;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLowQualityAuditTrailImage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lowQualityAuditTrailImage;
        }
        throw null;
    }

    public final String getFaceScan() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.faceScan;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAuditTrailImage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.auditTrailImage;
        int i4 = i2 + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyRequest)) {
            int i2 = ColorUtilsCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        VerifyRequest verifyRequest = (VerifyRequest) other;
        if (!Intrinsics.areEqual(this.faceScan, verifyRequest.faceScan)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.auditTrailImage, verifyRequest.auditTrailImage)) {
            int i4 = ColorUtils + 121;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.lowQualityAuditTrailImage, verifyRequest.lowQualityAuditTrailImage)) {
            int i6 = ColorUtils + 9;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (this.OTP == verifyRequest.OTP) {
            return Intrinsics.areEqual(this.productAggregateId, verifyRequest.productAggregateId);
        }
        int i7 = ColorUtils + 87;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final VerifyRequest copy(String faceScan, String auditTrailImage, String lowQualityAuditTrailImage, long OTP, String productAggregateId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(faceScan, "");
        Intrinsics.checkNotNullParameter(auditTrailImage, "");
        Intrinsics.checkNotNullParameter(lowQualityAuditTrailImage, "");
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        VerifyRequest verifyRequest = new VerifyRequest(faceScan, auditTrailImage, lowQualityAuditTrailImage, OTP, productAggregateId);
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
        return verifyRequest;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.productAggregateId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.OTP;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.lowQualityAuditTrailImage;
        int i5 = i3 + 87;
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
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.auditTrailImage;
        int i4 = i3 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.faceScan;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ VerifyRequest copy$default(VerifyRequest verifyRequest, String str, String str2, String str3, long j, String str4, int i, Object obj) {
        String str5;
        String str6;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 || (i & 1) == 0) {
            str5 = str;
        } else {
            int i5 = i4 + 85;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str5 = verifyRequest.faceScan;
        }
        String str7 = (i & 2) != 0 ? verifyRequest.auditTrailImage : str2;
        if ((i & 4) != 0) {
            int i7 = i4 + 89;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str6 = verifyRequest.lowQualityAuditTrailImage;
        } else {
            str6 = str3;
        }
        return verifyRequest.copy(str5, str7, str6, (i & 8) != 0 ? verifyRequest.OTP : j, (i & 16) != 0 ? verifyRequest.productAggregateId : str4);
    }
}
