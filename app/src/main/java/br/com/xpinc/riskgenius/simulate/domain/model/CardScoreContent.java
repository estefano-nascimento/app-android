package br.com.xpinc.riskgenius.simulate.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\r"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;", "", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;", "portfolioRiskBeforeOperation", "portfolioRiskAfterOperation", "Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;", "investorProfile", "<init>", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;)V", "component1", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;", "component2", "component3", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;", "copy", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;)Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;", "getPortfolioRiskBeforeOperation", "getPortfolioRiskAfterOperation", "Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;", "getInvestorProfile"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardScoreContent {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final InvestorProfile investorProfile;
    private final RiskOperationContent portfolioRiskAfterOperation;
    private final RiskOperationContent portfolioRiskBeforeOperation;

    public CardScoreContent(RiskOperationContent riskOperationContent, RiskOperationContent riskOperationContent2, InvestorProfile investorProfile) {
        Intrinsics.checkNotNullParameter(riskOperationContent, "");
        Intrinsics.checkNotNullParameter(riskOperationContent2, "");
        Intrinsics.checkNotNullParameter(investorProfile, "");
        this.portfolioRiskBeforeOperation = riskOperationContent;
        this.portfolioRiskAfterOperation = riskOperationContent2;
        this.investorProfile = investorProfile;
    }

    public final String toString() {
        int i = 2 % 2;
        RiskOperationContent riskOperationContent = this.portfolioRiskBeforeOperation;
        RiskOperationContent riskOperationContent2 = this.portfolioRiskAfterOperation;
        InvestorProfile investorProfile = this.investorProfile;
        StringBuilder sb = new StringBuilder("CardScoreContent(portfolioRiskBeforeOperation=");
        sb.append(riskOperationContent);
        sb.append(", portfolioRiskAfterOperation=");
        sb.append(riskOperationContent2);
        sb.append(", investorProfile=");
        sb.append(investorProfile);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.portfolioRiskBeforeOperation.hashCode() * 31) + this.portfolioRiskAfterOperation.hashCode()) * 31) + this.investorProfile.hashCode();
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final RiskOperationContent getPortfolioRiskBeforeOperation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        RiskOperationContent riskOperationContent = this.portfolioRiskBeforeOperation;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 35 / 0;
        }
        return riskOperationContent;
    }

    public final RiskOperationContent getPortfolioRiskAfterOperation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RiskOperationContent riskOperationContent = this.portfolioRiskAfterOperation;
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return riskOperationContent;
    }

    public final InvestorProfile getInvestorProfile() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InvestorProfile investorProfile = this.investorProfile;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return investorProfile;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(!(other instanceof CardScoreContent))) {
            CardScoreContent cardScoreContent = (CardScoreContent) other;
            return Intrinsics.areEqual(this.portfolioRiskBeforeOperation, cardScoreContent.portfolioRiskBeforeOperation) && Intrinsics.areEqual(this.portfolioRiskAfterOperation, cardScoreContent.portfolioRiskAfterOperation) && Intrinsics.areEqual(this.investorProfile, cardScoreContent.investorProfile);
        }
        int i6 = i2 + 125;
        IsEnabledMessageCompanion = i6 % 128;
        return !(i6 % 2 != 0);
    }

    public final CardScoreContent copy(RiskOperationContent portfolioRiskBeforeOperation, RiskOperationContent portfolioRiskAfterOperation, InvestorProfile investorProfile) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskBeforeOperation, "");
        Intrinsics.checkNotNullParameter(portfolioRiskAfterOperation, "");
        Intrinsics.checkNotNullParameter(investorProfile, "");
        CardScoreContent cardScoreContent = new CardScoreContent(portfolioRiskBeforeOperation, portfolioRiskAfterOperation, investorProfile);
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cardScoreContent;
    }

    public final InvestorProfile component3() {
        InvestorProfile investorProfile;
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            investorProfile = this.investorProfile;
            int i4 = 68 / 0;
        } else {
            investorProfile = this.investorProfile;
        }
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return investorProfile;
    }

    public final RiskOperationContent component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        RiskOperationContent riskOperationContent = this.portfolioRiskAfterOperation;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return riskOperationContent;
    }

    public final RiskOperationContent component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        RiskOperationContent riskOperationContent = this.portfolioRiskBeforeOperation;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return riskOperationContent;
    }

    public static /* synthetic */ CardScoreContent copy$default(CardScoreContent cardScoreContent, RiskOperationContent riskOperationContent, RiskOperationContent riskOperationContent2, InvestorProfile investorProfile, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 27;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 47;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            riskOperationContent = cardScoreContent.portfolioRiskBeforeOperation;
        }
        if ((i & 2) != 0) {
            riskOperationContent2 = cardScoreContent.portfolioRiskAfterOperation;
        }
        if ((i & 4) != 0) {
            investorProfile = cardScoreContent.investorProfile;
        }
        return cardScoreContent.copy(riskOperationContent, riskOperationContent2, investorProfile);
    }
}
