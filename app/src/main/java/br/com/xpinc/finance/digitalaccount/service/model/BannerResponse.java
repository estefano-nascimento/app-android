package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/BannerResponse;", "", "Lbr/com/xpinc/finance/digitalaccount/service/model/BannerTypeResponse;", "bannerType", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/model/BannerTypeResponse;)V", "component1", "()Lbr/com/xpinc/finance/digitalaccount/service/model/BannerTypeResponse;", "copy", "(Lbr/com/xpinc/finance/digitalaccount/service/model/BannerTypeResponse;)Lbr/com/xpinc/finance/digitalaccount/service/model/BannerResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/digitalaccount/service/model/BannerTypeResponse;", "getBannerType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BannerResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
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
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.bannerType.hashCode();
            throw null;
        }
        int iHashCode = this.bannerType.hashCode();
        int i3 = IsEnabledMessage + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final BannerTypeResponse getBannerType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        BannerTypeResponse bannerTypeResponse = this.bannerType;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return bannerTypeResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 7;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof BannerResponse) || this.bannerType != ((BannerResponse) other).bannerType) {
            return false;
        }
        int i7 = i3 + 39;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final BannerResponse copy(BannerTypeResponse bannerType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bannerType, "");
        BannerResponse bannerResponse = new BannerResponse(bannerType);
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return bannerResponse;
        }
        throw null;
    }

    public final BannerTypeResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bannerType;
        }
        throw null;
    }

    public static /* synthetic */ BannerResponse copy$default(BannerResponse bannerResponse, BannerTypeResponse bannerTypeResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 115;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            bannerTypeResponse = bannerResponse.bannerType;
        }
        return bannerResponse.copy(bannerTypeResponse);
    }
}
