package rico.com.br.library.bull.socketsdk.data.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J`\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b)\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b*\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0019R\u001a\u0010\f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b-\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b.\u0010\u0015"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;", "", "", "canTrade", "", "symbol", "", "investmentLimit", "portfolioRisk", "portfolioRiskWithOperation", "", "policyLimit", "profileLimit", "elapsedTimeMS", "<init>", "(ZLjava/lang/String;FFFIIF)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "()F", "component4", "component5", "component6", "()I", "component7", "component8", "copy", "(ZLjava/lang/String;FFFIIF)Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Z", "getCanTrade", "Ljava/lang/String;", "getSymbol", CoreConstants.Wrapper.Type.FLUTTER, "getInvestmentLimit", "getPortfolioRisk", "getPortfolioRiskWithOperation", "I", "getPolicyLimit", "getProfileLimit", "getElapsedTimeMS"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GenioSimulateResponse {
    private final boolean canTrade;
    private final float elapsedTimeMS;
    private final float investmentLimit;
    private final int policyLimit;
    private final float portfolioRisk;
    private final float portfolioRiskWithOperation;
    private final int profileLimit;
    private final String symbol;

    public GenioSimulateResponse(boolean z, String str, float f, float f2, float f3, int i, int i2, float f4) {
        Intrinsics.checkNotNullParameter(str, "");
        this.canTrade = z;
        this.symbol = str;
        this.investmentLimit = f;
        this.portfolioRisk = f2;
        this.portfolioRiskWithOperation = f3;
        this.policyLimit = i;
        this.profileLimit = i2;
        this.elapsedTimeMS = f4;
    }

    public final String toString() {
        boolean z = this.canTrade;
        String str = this.symbol;
        float f = this.investmentLimit;
        float f2 = this.portfolioRisk;
        float f3 = this.portfolioRiskWithOperation;
        int i = this.policyLimit;
        int i2 = this.profileLimit;
        float f4 = this.elapsedTimeMS;
        StringBuilder sb = new StringBuilder("GenioSimulateResponse(canTrade=");
        sb.append(z);
        sb.append(", symbol=");
        sb.append(str);
        sb.append(", investmentLimit=");
        sb.append(f);
        sb.append(", portfolioRisk=");
        sb.append(f2);
        sb.append(", portfolioRiskWithOperation=");
        sb.append(f3);
        sb.append(", policyLimit=");
        sb.append(i);
        sb.append(", profileLimit=");
        sb.append(i2);
        sb.append(", elapsedTimeMS=");
        sb.append(f4);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((UByte$$ExternalSyntheticBackport0.m(this.canTrade) * 31) + this.symbol.hashCode()) * 31) + Float.floatToIntBits(this.investmentLimit)) * 31) + Float.floatToIntBits(this.portfolioRisk)) * 31) + Float.floatToIntBits(this.portfolioRiskWithOperation)) * 31) + this.policyLimit) * 31) + this.profileLimit) * 31) + Float.floatToIntBits(this.elapsedTimeMS);
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final int getProfileLimit() {
        return this.profileLimit;
    }

    public final float getPortfolioRiskWithOperation() {
        return this.portfolioRiskWithOperation;
    }

    public final float getPortfolioRisk() {
        return this.portfolioRisk;
    }

    public final int getPolicyLimit() {
        return this.policyLimit;
    }

    public final float getInvestmentLimit() {
        return this.investmentLimit;
    }

    public final float getElapsedTimeMS() {
        return this.elapsedTimeMS;
    }

    public final boolean getCanTrade() {
        return this.canTrade;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenioSimulateResponse)) {
            return false;
        }
        GenioSimulateResponse genioSimulateResponse = (GenioSimulateResponse) other;
        return this.canTrade == genioSimulateResponse.canTrade && Intrinsics.areEqual(this.symbol, genioSimulateResponse.symbol) && Float.compare(this.investmentLimit, genioSimulateResponse.investmentLimit) == 0 && Float.compare(this.portfolioRisk, genioSimulateResponse.portfolioRisk) == 0 && Float.compare(this.portfolioRiskWithOperation, genioSimulateResponse.portfolioRiskWithOperation) == 0 && this.policyLimit == genioSimulateResponse.policyLimit && this.profileLimit == genioSimulateResponse.profileLimit && Float.compare(this.elapsedTimeMS, genioSimulateResponse.elapsedTimeMS) == 0;
    }

    public final GenioSimulateResponse copy(boolean canTrade, String symbol, float investmentLimit, float portfolioRisk, float portfolioRiskWithOperation, int policyLimit, int profileLimit, float elapsedTimeMS) {
        Intrinsics.checkNotNullParameter(symbol, "");
        return new GenioSimulateResponse(canTrade, symbol, investmentLimit, portfolioRisk, portfolioRiskWithOperation, policyLimit, profileLimit, elapsedTimeMS);
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getElapsedTimeMS() {
        return this.elapsedTimeMS;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getProfileLimit() {
        return this.profileLimit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPolicyLimit() {
        return this.policyLimit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPortfolioRiskWithOperation() {
        return this.portfolioRiskWithOperation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPortfolioRisk() {
        return this.portfolioRisk;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getInvestmentLimit() {
        return this.investmentLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCanTrade() {
        return this.canTrade;
    }
}
