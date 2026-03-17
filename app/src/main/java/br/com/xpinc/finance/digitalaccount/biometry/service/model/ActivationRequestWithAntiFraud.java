package br.com.xpinc.finance.digitalaccount.biometry.service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;", "", "", "antiFraudId", "productAggregateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAntiFraudId", "getProductAggregateId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActivationRequestWithAntiFraud {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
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
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.antiFraudId.hashCode() * 58) / this.productAggregateId.hashCode() : (this.antiFraudId.hashCode() * 31) + this.productAggregateId.hashCode();
        int i3 = IsEnabledMessage + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 45 / 0;
        }
        return iHashCode;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.productAggregateId;
        }
        throw null;
    }

    public final String getAntiFraudId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.antiFraudId;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivationRequestWithAntiFraud)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.antiFraudId, ((ActivationRequestWithAntiFraud) other).antiFraudId)) {
            int i2 = ColorUtils + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.productAggregateId, r6.productAggregateId)) {
            int i4 = ColorUtils + 81;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ColorUtils + 63;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final ActivationRequestWithAntiFraud copy(@Json(name = "antifraudId") String antiFraudId, @Json(name = "productAggregateId") String productAggregateId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudId, "");
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        ActivationRequestWithAntiFraud activationRequestWithAntiFraud = new ActivationRequestWithAntiFraud(antiFraudId, productAggregateId);
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return activationRequestWithAntiFraud;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.productAggregateId;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.antiFraudId;
        int i5 = i2 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return str;
    }

    public static /* synthetic */ ActivationRequestWithAntiFraud copy$default(ActivationRequestWithAntiFraud activationRequestWithAntiFraud, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = activationRequestWithAntiFraud.antiFraudId;
        }
        if ((i & 2) != 0) {
            str2 = activationRequestWithAntiFraud.productAggregateId;
        }
        ActivationRequestWithAntiFraud activationRequestWithAntiFraudCopy = activationRequestWithAntiFraud.copy(str, str2);
        int i5 = ColorUtils + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return activationRequestWithAntiFraudCopy;
    }
}
