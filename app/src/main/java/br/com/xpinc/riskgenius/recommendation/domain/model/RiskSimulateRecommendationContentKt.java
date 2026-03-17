package br.com.xpinc.riskgenius.recommendation.domain.model;

import br.com.xpinc.riskgenius.simulate.model.InvestorProfileContentVO;
import br.com.xpinc.riskgenius.simulate.model.InvestorProfileVO;
import br.com.xpinc.riskgenius.simulate.model.RiskOperationContentVO;
import br.com.xpinc.riskgenius.simulate.model.SimulateContentVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskSimulateRecommendationContent;", "ColorUtilsCompanion", "(Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;)Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskSimulateRecommendationContent;", "Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;", "IsEnabledMessage", "(Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;)Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfile;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;)Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfile;", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfileContent;", "FlutterError", "(Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;)Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfileContent;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RiskSimulateRecommendationContentKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final RiskSimulateRecommendationContent ColorUtilsCompanion(SimulateContentVO simulateContentVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simulateContentVO, "");
        RiskSimulateRecommendationContent riskSimulateRecommendationContent = new RiskSimulateRecommendationContent(simulateContentVO.getBottomSheet().getTitle(), IsEnabledMessage(simulateContentVO.getPortfolioRiskBeforeOperation()), IsEnabledMessage(simulateContentVO.getPortfolioRiskAfterOperation()), ColorUtils(simulateContentVO.getInvestorProfile()), null);
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return riskSimulateRecommendationContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final RiskOperationContent IsEnabledMessage(RiskOperationContentVO riskOperationContentVO) {
        int i = 2 % 2;
        RiskOperationContent riskOperationContent = new RiskOperationContent(riskOperationContentVO.getLabel(), riskOperationContentVO.getValue());
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return riskOperationContent;
    }

    private static final InvestorProfile ColorUtils(InvestorProfileVO investorProfileVO) {
        int i = 2 % 2;
        InvestorProfile investorProfile = new InvestorProfile(FlutterError(investorProfileVO.getPolicy()), FlutterError(investorProfileVO.getProfile()));
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return investorProfile;
        }
        throw null;
    }

    private static final InvestorProfileContent FlutterError(InvestorProfileContentVO investorProfileContentVO) {
        int i = 2 % 2;
        InvestorProfileContent investorProfileContent = new InvestorProfileContent(investorProfileContentVO.getLimit(), investorProfileContentVO.getLimitLabel(), investorProfileContentVO.getName(), investorProfileContentVO.getIcon());
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return investorProfileContent;
    }
}
