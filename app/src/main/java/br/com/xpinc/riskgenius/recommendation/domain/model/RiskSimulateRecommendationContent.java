package br.com.xpinc.riskgenius.recommendation.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJD\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskSimulateRecommendationContent;", "", "", "title", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;", "portfolioRiskBeforeOperation", "portfolioRiskAfterOperation", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfile;", "investorProfile", "advisory", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfile;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;", "component3", "component4", "()Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfile;", "component5", "copy", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfile;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskSimulateRecommendationContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/RiskOperationContent;", "getPortfolioRiskBeforeOperation", "getPortfolioRiskAfterOperation", "Lbr/com/xpinc/riskgenius/recommendation/domain/model/InvestorProfile;", "getInvestorProfile", "getAdvisory"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RiskSimulateRecommendationContent {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String advisory;
    private final InvestorProfile investorProfile;
    private final RiskOperationContent portfolioRiskAfterOperation;
    private final RiskOperationContent portfolioRiskBeforeOperation;
    private final String title;

    public RiskSimulateRecommendationContent(String str, RiskOperationContent riskOperationContent, RiskOperationContent riskOperationContent2, InvestorProfile investorProfile, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(riskOperationContent, "");
        Intrinsics.checkNotNullParameter(riskOperationContent2, "");
        Intrinsics.checkNotNullParameter(investorProfile, "");
        this.title = str;
        this.portfolioRiskBeforeOperation = riskOperationContent;
        this.portfolioRiskAfterOperation = riskOperationContent2;
        this.investorProfile = investorProfile;
        this.advisory = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        RiskOperationContent riskOperationContent = this.portfolioRiskBeforeOperation;
        RiskOperationContent riskOperationContent2 = this.portfolioRiskAfterOperation;
        InvestorProfile investorProfile = this.investorProfile;
        String str2 = this.advisory;
        StringBuilder sb = new StringBuilder("RiskSimulateRecommendationContent(title=");
        sb.append(str);
        sb.append(", portfolioRiskBeforeOperation=");
        sb.append(riskOperationContent);
        sb.append(", portfolioRiskAfterOperation=");
        sb.append(riskOperationContent2);
        sb.append(", investorProfile=");
        sb.append(investorProfile);
        sb.append(", advisory=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.title.hashCode();
        int iHashCode2 = this.portfolioRiskBeforeOperation.hashCode();
        int iHashCode3 = this.portfolioRiskAfterOperation.hashCode();
        int iHashCode4 = this.investorProfile.hashCode();
        String str = this.advisory;
        if (str == null) {
            int i3 = FlutterError + 39;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode5 = str.hashCode();
            int i5 = IsEnabledMessageCompanion + 77;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode5;
        }
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final RiskOperationContent getPortfolioRiskBeforeOperation() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        RiskOperationContent riskOperationContent = this.portfolioRiskBeforeOperation;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return riskOperationContent;
    }

    public final RiskOperationContent getPortfolioRiskAfterOperation() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        RiskOperationContent riskOperationContent = this.portfolioRiskAfterOperation;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return riskOperationContent;
        }
        throw null;
    }

    public final InvestorProfile getInvestorProfile() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        InvestorProfile investorProfile = this.investorProfile;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 / 0;
        }
        return investorProfile;
    }

    public final String getAdvisory() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.advisory;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if ((r7 instanceof br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        r1 = r1 + 35;
        br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r7 = (br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.title, r7.title) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        r7 = br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion + 9;
        br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r6.portfolioRiskBeforeOperation, r7.portfolioRiskBeforeOperation)) == true) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.portfolioRiskAfterOperation, r7.portfolioRiskAfterOperation) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        r7 = br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion + 69;
        br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if ((r7 % 2) == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.investorProfile, r7.investorProfile) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.advisory, r7.advisory) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        r7 = br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion + 53;
        br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r3 = r3 + 117;
        br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError
            int r2 = r1 + 71
            int r3 = r2 % 128
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L15
            r2 = 6
            int r2 = r2 / r5
            if (r6 != r7) goto L1f
            goto L17
        L15:
            if (r6 != r7) goto L1f
        L17:
            int r3 = r3 + 117
            int r7 = r3 % 128
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r7
            int r3 = r3 % r0
            return r4
        L1f:
            boolean r2 = r7 instanceof br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent
            if (r2 != 0) goto L2b
            int r1 = r1 + 35
            int r7 = r1 % 128
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion = r7
            int r1 = r1 % r0
            return r5
        L2b:
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent r7 = (br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent) r7
            java.lang.String r1 = r6.title
            java.lang.String r2 = r7.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L41
            int r7 = br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion
            int r7 = r7 + 9
            int r1 = r7 % 128
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r1
            int r7 = r7 % r0
            return r5
        L41:
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskOperationContent r1 = r6.portfolioRiskBeforeOperation
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskOperationContent r2 = r7.portfolioRiskBeforeOperation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r4
            if (r1 == r4) goto L7a
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskOperationContent r1 = r6.portfolioRiskAfterOperation
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskOperationContent r2 = r7.portfolioRiskAfterOperation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L63
            int r7 = br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion
            int r7 = r7 + 69
            int r1 = r7 % 128
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L62
            return r4
        L62:
            return r5
        L63:
            br.com.xpinc.riskgenius.recommendation.domain.model.InvestorProfile r0 = r6.investorProfile
            br.com.xpinc.riskgenius.recommendation.domain.model.InvestorProfile r1 = r7.investorProfile
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L6e
            return r5
        L6e:
            java.lang.String r0 = r6.advisory
            java.lang.String r7 = r7.advisory
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r7 != 0) goto L79
            return r5
        L79:
            return r4
        L7a:
            int r7 = br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.IsEnabledMessageCompanion
            int r7 = r7 + 53
            int r1 = r7 % 128
            br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.FlutterError = r1
            int r7 = r7 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent.equals(java.lang.Object):boolean");
    }

    public final RiskSimulateRecommendationContent copy(String title, RiskOperationContent portfolioRiskBeforeOperation, RiskOperationContent portfolioRiskAfterOperation, InvestorProfile investorProfile, String advisory) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(portfolioRiskBeforeOperation, "");
        Intrinsics.checkNotNullParameter(portfolioRiskAfterOperation, "");
        Intrinsics.checkNotNullParameter(investorProfile, "");
        RiskSimulateRecommendationContent riskSimulateRecommendationContent = new RiskSimulateRecommendationContent(title, portfolioRiskBeforeOperation, portfolioRiskAfterOperation, investorProfile, advisory);
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskSimulateRecommendationContent;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.advisory;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InvestorProfile component4() {
        InvestorProfile investorProfile;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            investorProfile = this.investorProfile;
            int i4 = 64 / 0;
        } else {
            investorProfile = this.investorProfile;
        }
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return investorProfile;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RiskOperationContent component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.portfolioRiskAfterOperation;
        }
        throw null;
    }

    public final RiskOperationContent component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.portfolioRiskBeforeOperation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RiskSimulateRecommendationContent copy$default(RiskSimulateRecommendationContent riskSimulateRecommendationContent, String str, RiskOperationContent riskOperationContent, RiskOperationContent riskOperationContent2, InvestorProfile investorProfile, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = riskSimulateRecommendationContent.title;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            riskOperationContent = riskSimulateRecommendationContent.portfolioRiskBeforeOperation;
        }
        RiskOperationContent riskOperationContent3 = riskOperationContent;
        if ((i & 4) != 0) {
            riskOperationContent2 = riskSimulateRecommendationContent.portfolioRiskAfterOperation;
        }
        RiskOperationContent riskOperationContent4 = riskOperationContent2;
        if ((i & 8) != 0) {
            investorProfile = riskSimulateRecommendationContent.investorProfile;
        }
        InvestorProfile investorProfile2 = investorProfile;
        if ((i & 16) != 0) {
            int i5 = FlutterError + 65;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = riskSimulateRecommendationContent.advisory;
        }
        return riskSimulateRecommendationContent.copy(str3, riskOperationContent3, riskOperationContent4, investorProfile2, str2);
    }
}
