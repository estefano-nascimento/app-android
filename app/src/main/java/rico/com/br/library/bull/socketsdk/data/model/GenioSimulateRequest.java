package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\"\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;", "", "", "accountId", "", "symbol", "", "ammount", "delta", "termId", "<init>", "(ILjava/lang/String;DDLjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()D", "component4", "component5", "copy", "(ILjava/lang/String;DDLjava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getAccountId", "Ljava/lang/String;", "getSymbol", "D", "getAmmount", "getDelta", "getTermId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GenioSimulateRequest {
    private final int accountId;
    private final double ammount;
    private final double delta;
    private final String symbol;
    private final String termId;

    public GenioSimulateRequest(int i, String str, double d, double d2, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.accountId = i;
        this.symbol = str;
        this.ammount = d;
        this.delta = d2;
        this.termId = str2;
    }

    public final String toString() {
        int i = this.accountId;
        String str = this.symbol;
        double d = this.ammount;
        double d2 = this.delta;
        String str2 = this.termId;
        StringBuilder sb = new StringBuilder("GenioSimulateRequest(accountId=");
        sb.append(i);
        sb.append(", symbol=");
        sb.append(str);
        sb.append(", ammount=");
        sb.append(d);
        sb.append(", delta=");
        sb.append(d2);
        sb.append(", termId=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((this.accountId * 31) + this.symbol.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ammount)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.delta)) * 31) + this.termId.hashCode();
    }

    public final String getTermId() {
        return this.termId;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final double getDelta() {
        return this.delta;
    }

    public final double getAmmount() {
        return this.ammount;
    }

    public final int getAccountId() {
        return this.accountId;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenioSimulateRequest)) {
            return false;
        }
        GenioSimulateRequest genioSimulateRequest = (GenioSimulateRequest) other;
        return this.accountId == genioSimulateRequest.accountId && Intrinsics.areEqual(this.symbol, genioSimulateRequest.symbol) && Double.compare(this.ammount, genioSimulateRequest.ammount) == 0 && Double.compare(this.delta, genioSimulateRequest.delta) == 0 && Intrinsics.areEqual(this.termId, genioSimulateRequest.termId);
    }

    public final GenioSimulateRequest copy(int accountId, String symbol, double ammount, double delta, String termId) {
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(termId, "");
        return new GenioSimulateRequest(accountId, symbol, ammount, delta, termId);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTermId() {
        return this.termId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getDelta() {
        return this.delta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getAmmount() {
        return this.ammount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAccountId() {
        return this.accountId;
    }

    public static /* synthetic */ GenioSimulateRequest copy$default(GenioSimulateRequest genioSimulateRequest, int i, String str, double d, double d2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = genioSimulateRequest.accountId;
        }
        if ((i2 & 2) != 0) {
            str = genioSimulateRequest.symbol;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            d = genioSimulateRequest.ammount;
        }
        double d3 = d;
        if ((i2 & 8) != 0) {
            d2 = genioSimulateRequest.delta;
        }
        double d4 = d2;
        if ((i2 & 16) != 0) {
            str2 = genioSimulateRequest.termId;
        }
        return genioSimulateRequest.copy(i, str3, d3, d4, str2);
    }
}
