package br.com.xpinc.riskgenius.simulate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\\\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b3\u0010\u0018"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;", "", "Lbr/com/xpinc/riskgenius/simulate/model/BottomSheetContentVO;", "bottomSheet", "Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;", "portfolioRiskBeforeOperation", "portfolioRiskAfterOperation", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;", "investorProfile", "Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;", "alert", "Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;", FirebaseAnalytics.Param.TERM, "disclaimer", "<init>", "(Lbr/com/xpinc/riskgenius/simulate/model/BottomSheetContentVO;Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;)V", "component1", "()Lbr/com/xpinc/riskgenius/simulate/model/BottomSheetContentVO;", "component2", "()Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;", "component3", "component4", "()Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;", "component5", "()Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;", "component6", "()Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;", "component7", "copy", "(Lbr/com/xpinc/riskgenius/simulate/model/BottomSheetContentVO;Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;)Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/riskgenius/simulate/model/BottomSheetContentVO;", "getBottomSheet", "Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;", "getPortfolioRiskBeforeOperation", "getPortfolioRiskAfterOperation", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;", "getInvestorProfile", "Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;", "getAlert", "Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;", "getTerm", "getDisclaimer"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimulateContentVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final TextContentVO alert;
    private final BottomSheetContentVO bottomSheet;
    private final TextContentVO disclaimer;
    private final InvestorProfileVO investorProfile;
    private final RiskOperationContentVO portfolioRiskAfterOperation;
    private final RiskOperationContentVO portfolioRiskBeforeOperation;
    private final TermContentVO term;

    public SimulateContentVO(BottomSheetContentVO bottomSheetContentVO, RiskOperationContentVO riskOperationContentVO, RiskOperationContentVO riskOperationContentVO2, InvestorProfileVO investorProfileVO, TextContentVO textContentVO, TermContentVO termContentVO, TextContentVO textContentVO2) {
        Intrinsics.checkNotNullParameter(bottomSheetContentVO, "");
        Intrinsics.checkNotNullParameter(riskOperationContentVO, "");
        Intrinsics.checkNotNullParameter(riskOperationContentVO2, "");
        Intrinsics.checkNotNullParameter(investorProfileVO, "");
        this.bottomSheet = bottomSheetContentVO;
        this.portfolioRiskBeforeOperation = riskOperationContentVO;
        this.portfolioRiskAfterOperation = riskOperationContentVO2;
        this.investorProfile = investorProfileVO;
        this.alert = textContentVO;
        this.term = termContentVO;
        this.disclaimer = textContentVO2;
    }

    public final String toString() {
        int i = 2 % 2;
        BottomSheetContentVO bottomSheetContentVO = this.bottomSheet;
        RiskOperationContentVO riskOperationContentVO = this.portfolioRiskBeforeOperation;
        RiskOperationContentVO riskOperationContentVO2 = this.portfolioRiskAfterOperation;
        InvestorProfileVO investorProfileVO = this.investorProfile;
        TextContentVO textContentVO = this.alert;
        TermContentVO termContentVO = this.term;
        TextContentVO textContentVO2 = this.disclaimer;
        StringBuilder sb = new StringBuilder("SimulateContentVO(bottomSheet=");
        sb.append(bottomSheetContentVO);
        sb.append(", portfolioRiskBeforeOperation=");
        sb.append(riskOperationContentVO);
        sb.append(", portfolioRiskAfterOperation=");
        sb.append(riskOperationContentVO2);
        sb.append(", investorProfile=");
        sb.append(investorProfileVO);
        sb.append(", alert=");
        sb.append(textContentVO);
        sb.append(", term=");
        sb.append(termContentVO);
        sb.append(", disclaimer=");
        sb.append(textContentVO2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.bottomSheet.hashCode();
        int iHashCode3 = this.portfolioRiskBeforeOperation.hashCode();
        int iHashCode4 = this.portfolioRiskAfterOperation.hashCode();
        int iHashCode5 = this.investorProfile.hashCode();
        TextContentVO textContentVO = this.alert;
        int iHashCode6 = 0;
        if (textContentVO == null) {
            int i4 = IsEnabledMessageCompanion + 113;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = textContentVO.hashCode();
        }
        TermContentVO termContentVO = this.term;
        int iHashCode7 = termContentVO == null ? 0 : termContentVO.hashCode();
        TextContentVO textContentVO2 = this.disclaimer;
        if (textContentVO2 != null) {
            iHashCode6 = textContentVO2.hashCode();
            int i6 = ColorUtils + 87;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode6;
    }

    public final TermContentVO getTerm() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        TermContentVO termContentVO = this.term;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return termContentVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RiskOperationContentVO getPortfolioRiskBeforeOperation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        RiskOperationContentVO riskOperationContentVO = this.portfolioRiskBeforeOperation;
        int i4 = i2 + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return riskOperationContentVO;
    }

    public final RiskOperationContentVO getPortfolioRiskAfterOperation() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        RiskOperationContentVO riskOperationContentVO = this.portfolioRiskAfterOperation;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return riskOperationContentVO;
    }

    public final InvestorProfileVO getInvestorProfile() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InvestorProfileVO investorProfileVO = this.investorProfile;
        int i4 = i2 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return investorProfileVO;
    }

    public final TextContentVO getDisclaimer() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        TextContentVO textContentVO = this.disclaimer;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return textContentVO;
    }

    public final BottomSheetContentVO getBottomSheet() {
        BottomSheetContentVO bottomSheetContentVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            bottomSheetContentVO = this.bottomSheet;
            int i4 = 59 / 0;
        } else {
            bottomSheetContentVO = this.bottomSheet;
        }
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bottomSheetContentVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TextContentVO getAlert() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        TextContentVO textContentVO = this.alert;
        int i4 = i2 + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return textContentVO;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimulateContentVO)) {
            return false;
        }
        SimulateContentVO simulateContentVO = (SimulateContentVO) other;
        if (!Intrinsics.areEqual(this.bottomSheet, simulateContentVO.bottomSheet)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.portfolioRiskBeforeOperation, simulateContentVO.portfolioRiskBeforeOperation)) {
            int i4 = IsEnabledMessageCompanion + 57;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.portfolioRiskAfterOperation, simulateContentVO.portfolioRiskAfterOperation) || !Intrinsics.areEqual(this.investorProfile, simulateContentVO.investorProfile)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.alert, simulateContentVO.alert)) {
            int i6 = IsEnabledMessageCompanion + 21;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.term, simulateContentVO.term)) {
            int i7 = IsEnabledMessageCompanion + 107;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.disclaimer, simulateContentVO.disclaimer)) {
            return true;
        }
        int i9 = ColorUtils + 43;
        IsEnabledMessageCompanion = i9 % 128;
        return i9 % 2 == 0;
    }

    public final SimulateContentVO copy(BottomSheetContentVO bottomSheet, RiskOperationContentVO portfolioRiskBeforeOperation, RiskOperationContentVO portfolioRiskAfterOperation, InvestorProfileVO investorProfile, TextContentVO alert, TermContentVO termContentVO, TextContentVO disclaimer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bottomSheet, "");
        Intrinsics.checkNotNullParameter(portfolioRiskBeforeOperation, "");
        Intrinsics.checkNotNullParameter(portfolioRiskAfterOperation, "");
        Intrinsics.checkNotNullParameter(investorProfile, "");
        SimulateContentVO simulateContentVO = new SimulateContentVO(bottomSheet, portfolioRiskBeforeOperation, portfolioRiskAfterOperation, investorProfile, alert, termContentVO, disclaimer);
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return simulateContentVO;
        }
        throw null;
    }

    public final TextContentVO component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        TextContentVO textContentVO = this.disclaimer;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return textContentVO;
        }
        throw null;
    }

    public final TermContentVO component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        TermContentVO termContentVO = this.term;
        int i4 = i3 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return termContentVO;
    }

    public final TextContentVO component5() {
        TextContentVO textContentVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            textContentVO = this.alert;
            int i4 = 14 / 0;
        } else {
            textContentVO = this.alert;
        }
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return textContentVO;
        }
        throw null;
    }

    public final InvestorProfileVO component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InvestorProfileVO investorProfileVO = this.investorProfile;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
        return investorProfileVO;
    }

    public final RiskOperationContentVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RiskOperationContentVO riskOperationContentVO = this.portfolioRiskAfterOperation;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return riskOperationContentVO;
    }

    public final RiskOperationContentVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RiskOperationContentVO riskOperationContentVO = this.portfolioRiskBeforeOperation;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return riskOperationContentVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BottomSheetContentVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        BottomSheetContentVO bottomSheetContentVO = this.bottomSheet;
        int i4 = i3 + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetContentVO;
    }

    public static /* synthetic */ SimulateContentVO copy$default(SimulateContentVO simulateContentVO, BottomSheetContentVO bottomSheetContentVO, RiskOperationContentVO riskOperationContentVO, RiskOperationContentVO riskOperationContentVO2, InvestorProfileVO investorProfileVO, TextContentVO textContentVO, TermContentVO termContentVO, TextContentVO textContentVO2, int i, Object obj) {
        RiskOperationContentVO riskOperationContentVO3;
        TermContentVO termContentVO2;
        TextContentVO textContentVO3;
        int i2 = 2 % 2;
        BottomSheetContentVO bottomSheetContentVO2 = (i & 1) != 0 ? simulateContentVO.bottomSheet : bottomSheetContentVO;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 49;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                riskOperationContentVO3 = simulateContentVO.portfolioRiskBeforeOperation;
                int i4 = 12 / 0;
            } else {
                riskOperationContentVO3 = simulateContentVO.portfolioRiskBeforeOperation;
            }
        } else {
            riskOperationContentVO3 = riskOperationContentVO;
        }
        RiskOperationContentVO riskOperationContentVO4 = (i & 4) != 0 ? simulateContentVO.portfolioRiskAfterOperation : riskOperationContentVO2;
        InvestorProfileVO investorProfileVO2 = (i & 8) != 0 ? simulateContentVO.investorProfile : investorProfileVO;
        TextContentVO textContentVO4 = (i & 16) != 0 ? simulateContentVO.alert : textContentVO;
        if ((i & 32) != 0) {
            int i5 = ColorUtils + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            termContentVO2 = simulateContentVO.term;
        } else {
            termContentVO2 = termContentVO;
        }
        if ((i & 64) != 0) {
            int i7 = IsEnabledMessageCompanion + 9;
            int i8 = i7 % 128;
            ColorUtils = i8;
            int i9 = i7 % 2;
            textContentVO3 = simulateContentVO.disclaimer;
            int i10 = i8 + 13;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            textContentVO3 = textContentVO2;
        }
        return simulateContentVO.copy(bottomSheetContentVO2, riskOperationContentVO3, riskOperationContentVO4, investorProfileVO2, textContentVO4, termContentVO2, textContentVO3);
    }
}
