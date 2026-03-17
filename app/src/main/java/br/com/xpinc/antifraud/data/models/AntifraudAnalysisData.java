package br.com.xpinc.antifraud.data.models;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011JV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b%\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b&\u0010\u0011"}, d2 = {"Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "", "", "flow", "product", "", "productAggregateId", AppsFlyerProperties.CHANNEL, "fingerprintSessionId", "facialBiometricsId", "otp", "<init>", "(IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "copy", "(IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getFlow", "getProduct", "Ljava/lang/String;", "getProductAggregateId", "getChannel", "getFingerprintSessionId", "getFacialBiometricsId", "getOtp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudAnalysisData {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final int channel;
    private final String facialBiometricsId;
    private final String fingerprintSessionId;
    private final int flow;
    private final String otp;
    private final int product;
    private final String productAggregateId;

    public AntifraudAnalysisData(int i, int i2, String str, int i3, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.flow = i;
        this.product = i2;
        this.productAggregateId = str;
        this.channel = i3;
        this.fingerprintSessionId = str2;
        this.facialBiometricsId = str3;
        this.otp = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudAnalysisData(int i, int i2, String str, int i3, String str2, String str3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        Object obj = null;
        if ((i4 & 32) != 0) {
            int i5 = ColorUtils + 23;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = 2 % 2;
            str5 = "";
        } else {
            str5 = str3;
        }
        if ((i4 & 64) != 0) {
            int i7 = ColorUtils + 59;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str6 = "";
        } else {
            str6 = str4;
        }
        this(i, i2, str, i3, str2, str5, str6);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.flow;
        int i3 = this.product;
        String str = this.productAggregateId;
        int i4 = this.channel;
        String str2 = this.fingerprintSessionId;
        String str3 = this.facialBiometricsId;
        String str4 = this.otp;
        StringBuilder sb = new StringBuilder("AntifraudAnalysisData(flow=");
        sb.append(i2);
        sb.append(", product=");
        sb.append(i3);
        sb.append(", productAggregateId=");
        sb.append(str);
        sb.append(", channel=");
        sb.append(i4);
        sb.append(", fingerprintSessionId=");
        sb.append(str2);
        sb.append(", facialBiometricsId=");
        sb.append(str3);
        sb.append(", otp=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtils + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.flow * 31) + this.product) * 31) + this.productAggregateId.hashCode()) * 31) + this.channel) * 31) + this.fingerprintSessionId.hashCode()) * 31) + this.facialBiometricsId.hashCode()) * 31) + this.otp.hashCode();
        int i4 = ColorUtils + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.productAggregateId;
        int i4 = i3 + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getProduct() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.product;
        int i6 = i3 + 65;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getFlow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.flow;
        }
        throw null;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getFacialBiometricsId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.facialBiometricsId;
            int i4 = 93 / 0;
        } else {
            str = this.facialBiometricsId;
        }
        int i5 = i2 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getChannel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.channel;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AntifraudAnalysisData)) {
            int i4 = ColorUtils + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AntifraudAnalysisData antifraudAnalysisData = (AntifraudAnalysisData) other;
        if (this.flow != antifraudAnalysisData.flow) {
            int i6 = ColorUtils + 75;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.product != antifraudAnalysisData.product) {
            int i8 = ColorUtils + 53;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.productAggregateId, antifraudAnalysisData.productAggregateId)) {
            int i9 = ColorUtilsCompanion + 3;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.channel != antifraudAnalysisData.channel || (!Intrinsics.areEqual(this.fingerprintSessionId, antifraudAnalysisData.fingerprintSessionId))) {
            return false;
        }
        if (Intrinsics.areEqual(this.facialBiometricsId, antifraudAnalysisData.facialBiometricsId)) {
            return Intrinsics.areEqual(this.otp, antifraudAnalysisData.otp);
        }
        int i11 = ColorUtilsCompanion + 69;
        ColorUtils = i11 % 128;
        return i11 % 2 == 0;
    }

    public final AntifraudAnalysisData copy(int flow, int product, String productAggregateId, int channel, String fingerprintSessionId, String facialBiometricsId, String otp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        Intrinsics.checkNotNullParameter(facialBiometricsId, "");
        Intrinsics.checkNotNullParameter(otp, "");
        AntifraudAnalysisData antifraudAnalysisData = new AntifraudAnalysisData(flow, product, productAggregateId, channel, fingerprintSessionId, facialBiometricsId, otp);
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return antifraudAnalysisData;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.facialBiometricsId;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.channel;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.productAggregateId;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.product;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.flow;
        int i6 = i2 + 39;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ AntifraudAnalysisData copy$default(AntifraudAnalysisData antifraudAnalysisData, int i, int i2, String str, int i3, String str2, String str3, String str4, int i4, Object obj) {
        int i5;
        int i6;
        String str5;
        String str6;
        int i7 = 2 % 2;
        if ((i4 & 1) != 0) {
            int i8 = ColorUtilsCompanion + 97;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            i5 = antifraudAnalysisData.flow;
        } else {
            i5 = i;
        }
        if ((i4 & 2) != 0) {
            int i10 = ColorUtilsCompanion + 75;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = antifraudAnalysisData.product;
                throw null;
            }
            i6 = antifraudAnalysisData.product;
        } else {
            i6 = i2;
        }
        if ((i4 & 4) != 0) {
            int i12 = ColorUtils + 117;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            str5 = antifraudAnalysisData.productAggregateId;
        } else {
            str5 = str;
        }
        int i14 = (i4 & 8) != 0 ? antifraudAnalysisData.channel : i3;
        if ((i4 & 16) != 0) {
            int i15 = ColorUtilsCompanion + 107;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
            str6 = antifraudAnalysisData.fingerprintSessionId;
            if (i16 == 0) {
                int i17 = 42 / 0;
            }
        } else {
            str6 = str2;
        }
        return antifraudAnalysisData.copy(i5, i6, str5, i14, str6, (i4 & 32) != 0 ? antifraudAnalysisData.facialBiometricsId : str3, (i4 & 64) != 0 ? antifraudAnalysisData.otp : str4);
    }
}
