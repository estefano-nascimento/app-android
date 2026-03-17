package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "", "", "showActivationBanner", "showWaitListBanner", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "type", "<init>", "(ZZLbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;)V", "component1", "()Z", "component2", "component3", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "copy", "(ZZLbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getShowActivationBanner", "getShowWaitListBanner", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Banner {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean showActivationBanner;
    private final boolean showWaitListBanner;
    private final InvestmentAccountHomeBanner type;

    public Banner(boolean z, boolean z2, InvestmentAccountHomeBanner investmentAccountHomeBanner) {
        Intrinsics.checkNotNullParameter(investmentAccountHomeBanner, "");
        this.showActivationBanner = z;
        this.showWaitListBanner = z2;
        this.type = investmentAccountHomeBanner;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.showActivationBanner;
        boolean z2 = this.showWaitListBanner;
        InvestmentAccountHomeBanner investmentAccountHomeBanner = this.type;
        StringBuilder sb = new StringBuilder("Banner(showActivationBanner=");
        sb.append(z);
        sb.append(", showWaitListBanner=");
        sb.append(z2);
        sb.append(", type=");
        sb.append(investmentAccountHomeBanner);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.showActivationBanner);
        return (i3 != 0 ? ((iM / 84) - UByte$$ExternalSyntheticBackport0.m(this.showWaitListBanner)) >> 87 : ((iM * 31) + UByte$$ExternalSyntheticBackport0.m(this.showWaitListBanner)) * 31) + this.type.hashCode();
    }

    public final InvestmentAccountHomeBanner getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InvestmentAccountHomeBanner investmentAccountHomeBanner = this.type;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return investmentAccountHomeBanner;
    }

    public final boolean getShowWaitListBanner() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.showWaitListBanner;
            int i4 = 68 / 0;
        } else {
            z = this.showWaitListBanner;
        }
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean getShowActivationBanner() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showActivationBanner;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Banner)) {
            int i5 = i2 + 99;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Banner banner = (Banner) other;
        if (this.showActivationBanner != banner.showActivationBanner) {
            int i7 = i2 + 3;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.showWaitListBanner == banner.showWaitListBanner) {
            return this.type == banner.type;
        }
        int i9 = i2 + 21;
        IsEnabledMessageCompanion = i9 % 128;
        return i9 % 2 != 0;
    }

    public final Banner copy(boolean showActivationBanner, boolean showWaitListBanner, InvestmentAccountHomeBanner type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Banner banner = new Banner(showActivationBanner, showWaitListBanner, type);
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return banner;
        }
        throw null;
    }

    public final InvestmentAccountHomeBanner component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InvestmentAccountHomeBanner investmentAccountHomeBanner = this.type;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return investmentAccountHomeBanner;
    }

    public final boolean component2() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.showWaitListBanner;
            int i4 = 92 / 0;
        } else {
            z = this.showWaitListBanner;
        }
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showActivationBanner;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Banner copy$default(Banner banner, boolean z, boolean z2, InvestmentAccountHomeBanner investmentAccountHomeBanner, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 99;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            z = banner.showActivationBanner;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 63;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                z2 = banner.showWaitListBanner;
                int i7 = 6 / 0;
            } else {
                z2 = banner.showWaitListBanner;
            }
        }
        if ((i & 4) != 0) {
            int i8 = i4 + 109;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                InvestmentAccountHomeBanner investmentAccountHomeBanner2 = banner.type;
                throw null;
            }
            investmentAccountHomeBanner = banner.type;
        }
        return banner.copy(z, z2, investmentAccountHomeBanner);
    }
}
