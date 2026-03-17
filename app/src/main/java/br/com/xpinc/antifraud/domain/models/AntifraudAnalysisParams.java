package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b!\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisParams;", "", "", "productId", "", "productAggregateId", "flow", "fingerprintSessionId", "facialBiometricsId", "otp", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisParams;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getProductId", "Ljava/lang/String;", "getProductAggregateId", "getFlow", "getFingerprintSessionId", "getFacialBiometricsId", "getOtp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudAnalysisParams {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String facialBiometricsId;
    private final String fingerprintSessionId;
    private final int flow;
    private final String otp;
    private final String productAggregateId;
    private final int productId;

    public AntifraudAnalysisParams(int i, String str, int i2, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.productId = i;
        this.productAggregateId = str;
        this.flow = i2;
        this.fingerprintSessionId = str2;
        this.facialBiometricsId = str3;
        this.otp = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudAnalysisParams(int i, String str, int i2, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        if ((i3 & 16) != 0) {
            int i4 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str5 = "";
        } else {
            str5 = str3;
        }
        if ((i3 & 32) != 0) {
            int i6 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 / 0;
            }
            int i8 = 2 % 2;
            str6 = "";
        } else {
            str6 = str4;
        }
        this(i, str, i2, str2, str5, str6);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.productId;
        String str = this.productAggregateId;
        int i3 = this.flow;
        String str2 = this.fingerprintSessionId;
        String str3 = this.facialBiometricsId;
        String str4 = this.otp;
        StringBuilder sb = new StringBuilder("AntifraudAnalysisParams(productId=");
        sb.append(i2);
        sb.append(", productAggregateId=");
        sb.append(str);
        sb.append(", flow=");
        sb.append(i3);
        sb.append(", fingerprintSessionId=");
        sb.append(str2);
        sb.append(", facialBiometricsId=");
        sb.append(str3);
        sb.append(", otp=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.productId * 31) + this.productAggregateId.hashCode()) * 31) + this.flow) * 31) + this.fingerprintSessionId.hashCode()) * 31) + this.facialBiometricsId.hashCode()) * 31) + this.otp.hashCode();
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getProductId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.productId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.productAggregateId;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otp;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getFlow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.flow;
        int i6 = i3 + 71;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.fingerprintSessionId;
        int i4 = i3 + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getFacialBiometricsId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.facialBiometricsId;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AntifraudAnalysisParams)) {
            int i4 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AntifraudAnalysisParams antifraudAnalysisParams = (AntifraudAnalysisParams) other;
        if (this.productId != antifraudAnalysisParams.productId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.productAggregateId, antifraudAnalysisParams.productAggregateId)) {
            int i6 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 == 0;
        }
        if (this.flow != antifraudAnalysisParams.flow) {
            return false;
        }
        if (!Intrinsics.areEqual(this.fingerprintSessionId, antifraudAnalysisParams.fingerprintSessionId)) {
            int i7 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.facialBiometricsId, antifraudAnalysisParams.facialBiometricsId)) {
            return Intrinsics.areEqual(this.otp, antifraudAnalysisParams.otp);
        }
        int i8 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final AntifraudAnalysisParams copy(int productId, String productAggregateId, int flow, String fingerprintSessionId, String facialBiometricsId, String otp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        Intrinsics.checkNotNullParameter(facialBiometricsId, "");
        Intrinsics.checkNotNullParameter(otp, "");
        AntifraudAnalysisParams antifraudAnalysisParams = new AntifraudAnalysisParams(productId, productAggregateId, flow, fingerprintSessionId, facialBiometricsId, otp);
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudAnalysisParams;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.facialBiometricsId;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.fingerprintSessionId;
        int i4 = i2 + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.flow;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.productAggregateId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.productId;
        int i6 = i3 + 15;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 6 / 0;
        }
        return i5;
    }

    public static /* synthetic */ AntifraudAnalysisParams copy$default(AntifraudAnalysisParams antifraudAnalysisParams, int i, String str, int i2, String str2, String str3, String str4, int i3, Object obj) {
        int i4 = 2 % 2;
        Object obj2 = null;
        if ((i3 & 1) != 0) {
            int i5 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = antifraudAnalysisParams.productId;
                obj2.hashCode();
                throw null;
            }
            i = antifraudAnalysisParams.productId;
        }
        int i7 = i;
        if ((i3 & 2) != 0) {
            str = antifraudAnalysisParams.productAggregateId;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            int i8 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            i2 = antifraudAnalysisParams.flow;
        }
        int i10 = i2;
        if ((i3 & 8) != 0) {
            int i11 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 == 0) {
                String str6 = antifraudAnalysisParams.fingerprintSessionId;
                throw null;
            }
            str2 = antifraudAnalysisParams.fingerprintSessionId;
        }
        String str7 = str2;
        if ((i3 & 16) != 0) {
            str3 = antifraudAnalysisParams.facialBiometricsId;
        }
        String str8 = str3;
        if ((i3 & 32) != 0) {
            str4 = antifraudAnalysisParams.otp;
        }
        return antifraudAnalysisParams.copy(i7, str5, i10, str7, str8, str4);
    }
}
