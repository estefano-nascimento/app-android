package br.com.xpinc.riskgenius.core.databind;

import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.riskgenius.simulate.domain.model.CardScoreContent;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/core/databind/BindingAdapter;", "", "<init>", "()V", "Lbr/com/xpinc/soma/riskgenius/SomaCardRisk;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/soma/riskgenius/SomaCardRisk;Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapter {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final BindingAdapter INSTANCE = new BindingAdapter();
    private static int IsEnabledMessage = 1;

    private BindingAdapter() {
    }

    public static void ColorUtilsCompanion(SomaCardRisk somaCardRisk, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaCardRisk, "");
        Intrinsics.checkNotNullParameter(cardRiskContent, "");
        somaCardRisk.setTitle(cardRiskContent.getTitle());
        CardScoreContent cardScore = cardRiskContent.getCardScore();
        if (cardScore == null) {
            somaCardRisk.FlutterError(false);
            return;
        }
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        somaCardRisk.setPolicyLimitValue(cardScore.getInvestorProfile().getPolicy().getLimit());
        somaCardRisk.setPolicyLimitTitle(cardScore.getInvestorProfile().getPolicy().getName());
        somaCardRisk.setPolicyLimitFormattedValue(cardScore.getInvestorProfile().getPolicy().getLimitLabel());
        somaCardRisk.setPolicyLimitIconRef(cardScore.getInvestorProfile().getPolicy().getIcon());
        somaCardRisk.setProfileLimitValue(cardScore.getInvestorProfile().getProfile().getLimit());
        somaCardRisk.setProfileLimitTitle(cardScore.getInvestorProfile().getProfile().getName());
        somaCardRisk.setProfileLimitFormattedValue(cardScore.getInvestorProfile().getProfile().getLimitLabel());
        somaCardRisk.setProfileLimitIconRef(cardScore.getInvestorProfile().getProfile().getIcon());
        somaCardRisk.setBeforeValue(cardScore.getPortfolioRiskBeforeOperation().getValue());
        somaCardRisk.setBeforeFormattedValue(cardScore.getPortfolioRiskBeforeOperation().getLabel());
        somaCardRisk.setAfterValue(cardScore.getPortfolioRiskAfterOperation().getValue());
        somaCardRisk.setAfterFormattedValue(cardScore.getPortfolioRiskAfterOperation().getLabel());
        somaCardRisk.FlutterError(true);
    }

    static {
        int i = ColorUtils + 1;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
