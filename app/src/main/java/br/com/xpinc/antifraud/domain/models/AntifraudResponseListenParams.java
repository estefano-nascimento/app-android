package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenParams;", "", "", "productId", "", "productAggregateId", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenParams;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getProductId", "Ljava/lang/String;", "getProductAggregateId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudResponseListenParams {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String productAggregateId;
    private final int productId;

    public AntifraudResponseListenParams(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.productId = i;
        this.productAggregateId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.productId;
        String str = this.productAggregateId;
        StringBuilder sb = new StringBuilder("AntifraudResponseListenParams(productId=");
        sb.append(i2);
        sb.append(", productAggregateId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.productId * 72) / this.productAggregateId.hashCode() : (this.productId * 31) + this.productAggregateId.hashCode();
        int i3 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final int getProductId() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.productId;
            int i5 = 88 / 0;
        } else {
            i = this.productId;
        }
        int i6 = i3 + 51;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getProductAggregateId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.productAggregateId;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntifraudResponseListenParams)) {
            return false;
        }
        AntifraudResponseListenParams antifraudResponseListenParams = (AntifraudResponseListenParams) other;
        if (this.productId != antifraudResponseListenParams.productId) {
            return false;
        }
        if (Intrinsics.areEqual(this.productAggregateId, antifraudResponseListenParams.productAggregateId)) {
            return true;
        }
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final AntifraudResponseListenParams copy(int productId, String productAggregateId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productAggregateId, "");
        AntifraudResponseListenParams antifraudResponseListenParams = new AntifraudResponseListenParams(productId, productAggregateId);
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudResponseListenParams;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.productAggregateId;
            int i4 = 28 / 0;
        } else {
            str = this.productAggregateId;
        }
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.productId;
        int i6 = i3 + 61;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 87 / 0;
        }
        return i5;
    }

    public static /* synthetic */ AntifraudResponseListenParams copy$default(AntifraudResponseListenParams antifraudResponseListenParams, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = antifraudResponseListenParams.productId;
            int i4 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i2 & 2) != 0) {
            int i6 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = antifraudResponseListenParams.productAggregateId;
        }
        return antifraudResponseListenParams.copy(i, str);
    }
}
