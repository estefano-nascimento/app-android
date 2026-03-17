package br.com.xpinc.trading.orderdetail.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/model/QuoteDetailResponse;", "", "", "minOrderQuantity", "", "shortSecurity", "<init>", "(DLjava/lang/String;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "copy", "(DLjava/lang/String;)Lbr/com/xpinc/trading/orderdetail/data/model/QuoteDetailResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getMinOrderQuantity", "Ljava/lang/String;", "getShortSecurity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuoteDetailResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final double minOrderQuantity;
    private final String shortSecurity;

    public QuoteDetailResponse(@Json(name = "MinOrderQuantity") double d, @Json(name = "ShortSecurity") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.minOrderQuantity = d;
        this.shortSecurity = str;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.minOrderQuantity;
        String str = this.shortSecurity;
        StringBuilder sb = new StringBuilder("QuoteDetailResponse(minOrderQuantity=");
        sb.append(d);
        sb.append(", shortSecurity=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? (UByte$$ExternalSyntheticBackport0.m(this.minOrderQuantity) % 118) % this.shortSecurity.hashCode() : (UByte$$ExternalSyntheticBackport0.m(this.minOrderQuantity) * 31) + this.shortSecurity.hashCode();
    }

    public final String getShortSecurity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.shortSecurity;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getMinOrderQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minOrderQuantity;
        }
        int i3 = 86 / 0;
        return this.minOrderQuantity;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 109;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof QuoteDetailResponse)) {
            int i3 = IsEnabledMessage + 109;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        QuoteDetailResponse quoteDetailResponse = (QuoteDetailResponse) other;
        if (Double.compare(this.minOrderQuantity, quoteDetailResponse.minOrderQuantity) == 0) {
            return Intrinsics.areEqual(this.shortSecurity, quoteDetailResponse.shortSecurity);
        }
        int i5 = IsEnabledMessage + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final QuoteDetailResponse copy(@Json(name = "MinOrderQuantity") double minOrderQuantity, @Json(name = "ShortSecurity") String shortSecurity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(shortSecurity, "");
        QuoteDetailResponse quoteDetailResponse = new QuoteDetailResponse(minOrderQuantity, shortSecurity);
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return quoteDetailResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.shortSecurity;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component1() {
        double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.minOrderQuantity;
            int i4 = 63 / 0;
        } else {
            d = this.minOrderQuantity;
        }
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public static /* synthetic */ QuoteDetailResponse copy$default(QuoteDetailResponse quoteDetailResponse, double d, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 19;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            d = quoteDetailResponse.minOrderQuantity;
            int i6 = i4 + 53;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            str = quoteDetailResponse.shortSecurity;
        }
        return quoteDetailResponse.copy(d, str);
    }
}
