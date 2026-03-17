package br.com.xpinc.finance.activation.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "", "Lbr/com/xpinc/finance/activation/service/model/BannerTypeResponse;", "bannerType", "<init>", "(Lbr/com/xpinc/finance/activation/service/model/BannerTypeResponse;)V", "component1", "()Lbr/com/xpinc/finance/activation/service/model/BannerTypeResponse;", "copy", "(Lbr/com/xpinc/finance/activation/service/model/BannerTypeResponse;)Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/activation/service/model/BannerTypeResponse;", "getBannerType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BannerResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final BannerTypeResponse bannerType;

    public BannerResponse(BannerTypeResponse bannerTypeResponse) {
        Intrinsics.checkNotNullParameter(bannerTypeResponse, "");
        this.bannerType = bannerTypeResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        BannerTypeResponse bannerTypeResponse = this.bannerType;
        StringBuilder sb = new StringBuilder("BannerResponse(bannerType=");
        sb.append(bannerTypeResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.bannerType.hashCode();
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final BannerTypeResponse getBannerType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        BannerTypeResponse bannerTypeResponse = this.bannerType;
        int i4 = i2 + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bannerTypeResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof BannerResponse)) {
            return false;
        }
        if (this.bannerType == ((BannerResponse) other).bannerType) {
            return true;
        }
        int i3 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i3 % 128;
        return i3 % 2 == 0;
    }

    public final BannerResponse copy(BannerTypeResponse bannerType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bannerType, "");
        BannerResponse bannerResponse = new BannerResponse(bannerType);
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bannerResponse;
    }

    public final BannerTypeResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        BannerTypeResponse bannerTypeResponse = this.bannerType;
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 61 / 0;
        }
        return bannerTypeResponse;
    }

    public static /* synthetic */ BannerResponse copy$default(BannerResponse bannerResponse, BannerTypeResponse bannerTypeResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 119;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 63;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            bannerTypeResponse = bannerResponse.bannerType;
        }
        return bannerResponse.copy(bannerTypeResponse);
    }
}
