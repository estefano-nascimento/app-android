package br.com.xpinc.finance.activation.service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;", "", "", "antiFraudId", "productAggregateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAntiFraudId", "getProductAggregateId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActivationRequestWithAntiFraud {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String antiFraudId;
    private final String productAggregateId;

    public ActivationRequestWithAntiFraud(@Json(name = "antifraudId") String str, @Json(name = "productAggregateId") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.antiFraudId = str;
        this.productAggregateId = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.antiFraudId;
        String str2 = this.productAggregateId;
        StringBuilder sb = new StringBuilder("ActivationRequestWithAntiFraud(antiFraudId=");
        sb.append(str);
        sb.append(", productAggregateId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.antiFraudId.hashCode() * 31) + this.productAggregateId.hashCode();
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.productAggregateId;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAntiFraudId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.antiFraudId;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i2 + 9;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        Object obj = null;
        if (!(other instanceof ActivationRequestWithAntiFraud)) {
            int i9 = i2 + 83;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            int i11 = i2 + 33;
            FlutterError = i11 % 128;
            if (i11 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        ActivationRequestWithAntiFraud activationRequestWithAntiFraud = (ActivationRequestWithAntiFraud) other;
        if (!Intrinsics.areEqual(this.antiFraudId, activationRequestWithAntiFraud.antiFraudId) || !Intrinsics.areEqual(this.productAggregateId, activationRequestWithAntiFraud.productAggregateId)) {
            return false;
        }
        int i12 = ColorUtils + 123;
        FlutterError = i12 % 128;
        if (i12 % 2 != 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    public final ActivationRequestWithAntiFraud copy(@Json(name = "antifraudId") String antiFraudId, @Json(name = "productAggregateId") String productAggregateId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudId, "");
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        ActivationRequestWithAntiFraud activationRequestWithAntiFraud = new ActivationRequestWithAntiFraud(antiFraudId, productAggregateId);
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return activationRequestWithAntiFraud;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.productAggregateId;
        int i4 = i3 + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.antiFraudId;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ActivationRequestWithAntiFraud copy$default(ActivationRequestWithAntiFraud activationRequestWithAntiFraud, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = activationRequestWithAntiFraud.antiFraudId;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            String str3 = activationRequestWithAntiFraud.productAggregateId;
            int i6 = i3 + 101;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str2 = str3;
        }
        return activationRequestWithAntiFraud.copy(str, str2);
    }
}
