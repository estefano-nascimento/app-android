package br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JL\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0016R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummary;", "", "", "patrimony", "totalInvested", "balanceAvailable", "balanceProjected", "", "referenceDate", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummaryFinancial;", "financial", "<init>", "(DDDDLjava/lang/String;Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummaryFinancial;)V", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "toUserPortfolio", "()Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "component1", "()D", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "()Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummaryFinancial;", "copy", "(DDDDLjava/lang/String;Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummaryFinancial;)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummary;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getPatrimony", "getTotalInvested", "getBalanceAvailable", "getBalanceProjected", "Ljava/lang/String;", "getReferenceDate", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummaryFinancial;", "getFinancial"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WLMyPortfolioSummary {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double balanceAvailable;
    private final double balanceProjected;
    private final WLMyPortfolioSummaryFinancial financial;
    private final double patrimony;
    private final String referenceDate;
    private final double totalInvested;

    public WLMyPortfolioSummary(double d, double d2, double d3, double d4, String str, WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(wLMyPortfolioSummaryFinancial, "");
        this.patrimony = d;
        this.totalInvested = d2;
        this.balanceAvailable = d3;
        this.balanceProjected = d4;
        this.referenceDate = str;
        this.financial = wLMyPortfolioSummaryFinancial;
    }

    public final UserPortfolio toUserPortfolio() {
        int i = 2 % 2;
        double d = this.patrimony;
        double d2 = this.balanceAvailable;
        double d3 = this.balanceProjected;
        double totalForecast = this.financial.getTotalForecast();
        String str = this.referenceDate;
        double d1Position = this.financial.getD1Position();
        double d2Position = this.financial.getD2Position();
        double d3Position = this.financial.getD3Position();
        String d0PositionDate = this.financial.getD0PositionDate();
        String d1PositionDate = this.financial.getD1PositionDate();
        String d2PositionDate = this.financial.getD2PositionDate();
        String d3PositionDate = this.financial.getD3PositionDate();
        double pending = this.financial.getPending();
        double settlementTermValue = this.financial.getSettlementTermValue();
        double dayStock = this.financial.getDayStock();
        double dayOption = this.financial.getDayOption();
        UserPortfolio userPortfolio = new UserPortfolio(d, d2, d3, totalForecast, str, this.totalInvested, d3Position, d0PositionDate, d1PositionDate, d2PositionDate, d3PositionDate, pending, settlementTermValue, this.financial.getGuarantee(), d1Position, d2Position, dayStock, dayOption, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 786432, null);
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return userPortfolio;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.patrimony;
        double d2 = this.totalInvested;
        double d3 = this.balanceAvailable;
        double d4 = this.balanceProjected;
        String str = this.referenceDate;
        WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial = this.financial;
        StringBuilder sb = new StringBuilder("WLMyPortfolioSummary(patrimony=");
        sb.append(d);
        sb.append(", totalInvested=");
        sb.append(d2);
        sb.append(", balanceAvailable=");
        sb.append(d3);
        sb.append(", balanceProjected=");
        sb.append(d4);
        sb.append(", referenceDate=");
        sb.append(str);
        sb.append(", financial=");
        sb.append(wLMyPortfolioSummaryFinancial);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((UByte$$ExternalSyntheticBackport0.m(this.patrimony) * 31) + UByte$$ExternalSyntheticBackport0.m(this.totalInvested)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.balanceAvailable)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.balanceProjected)) * 31) + this.referenceDate.hashCode()) * 31) + this.financial.hashCode();
        int i4 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final double getTotalInvested() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.totalInvested;
        }
        int i3 = 2 / 0;
        return this.totalInvested;
    }

    public final String getReferenceDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.referenceDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getPatrimony() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.patrimony;
        }
        throw null;
    }

    public final WLMyPortfolioSummaryFinancial getFinancial() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.financial;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getBalanceProjected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.balanceProjected;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getBalanceAvailable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.balanceAvailable;
        }
        int i3 = 86 / 0;
        return this.balanceAvailable;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WLMyPortfolioSummary)) {
            int i5 = i3 + 31;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        WLMyPortfolioSummary wLMyPortfolioSummary = (WLMyPortfolioSummary) other;
        if (Double.compare(this.patrimony, wLMyPortfolioSummary.patrimony) != 0) {
            return false;
        }
        if (Double.compare(this.totalInvested, wLMyPortfolioSummary.totalInvested) != 0) {
            int i7 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Double.compare(this.balanceAvailable, wLMyPortfolioSummary.balanceAvailable) != 0) {
            int i9 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Double.compare(this.balanceProjected, wLMyPortfolioSummary.balanceProjected) != 0) {
            int i11 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i11 % 128;
            return i11 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.referenceDate, wLMyPortfolioSummary.referenceDate)) {
            if (Intrinsics.areEqual(this.financial, wLMyPortfolioSummary.financial)) {
                return true;
            }
            int i12 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        int i14 = IsEnabledMessage;
        int i15 = i14 + 73;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        int i17 = i14 + 123;
        IsEnabledMessageCompanion = i17 % 128;
        if (i17 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final WLMyPortfolioSummary copy(double patrimony, double totalInvested, double balanceAvailable, double balanceProjected, String referenceDate, WLMyPortfolioSummaryFinancial financial) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(referenceDate, "");
        Intrinsics.checkNotNullParameter(financial, "");
        WLMyPortfolioSummary wLMyPortfolioSummary = new WLMyPortfolioSummary(patrimony, totalInvested, balanceAvailable, balanceProjected, referenceDate, financial);
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return wLMyPortfolioSummary;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WLMyPortfolioSummaryFinancial component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial = this.financial;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return wLMyPortfolioSummaryFinancial;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.referenceDate;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.balanceProjected;
        int i5 = i2 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.balanceAvailable;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.totalInvested;
        int i5 = i3 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.patrimony;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ WLMyPortfolioSummary copy$default(WLMyPortfolioSummary wLMyPortfolioSummary, double d, double d2, double d3, double d4, String str, WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial, int i, Object obj) {
        double d5;
        double d6;
        String str2;
        WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            d5 = wLMyPortfolioSummary.patrimony;
        } else {
            d5 = d;
        }
        double d7 = (i & 2) != 0 ? wLMyPortfolioSummary.totalInvested : d2;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                double d8 = wLMyPortfolioSummary.balanceAvailable;
                obj2.hashCode();
                throw null;
            }
            d6 = wLMyPortfolioSummary.balanceAvailable;
        } else {
            d6 = d3;
        }
        double d9 = (i & 8) != 0 ? wLMyPortfolioSummary.balanceProjected : d4;
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = wLMyPortfolioSummary.referenceDate;
        } else {
            str2 = str;
        }
        if ((i & 32) != 0) {
            int i8 = IsEnabledMessage + 81;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial3 = wLMyPortfolioSummary.financial;
                obj2.hashCode();
                throw null;
            }
            wLMyPortfolioSummaryFinancial2 = wLMyPortfolioSummary.financial;
        } else {
            wLMyPortfolioSummaryFinancial2 = wLMyPortfolioSummaryFinancial;
        }
        return wLMyPortfolioSummary.copy(d5, d7, d6, d9, str2, wLMyPortfolioSummaryFinancial2);
    }
}
