package rico.com.br.library.bull.socketsdk.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0010\u0010#\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b#\u0010 J\u0010\u0010$\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b%\u0010 J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0018J\u0010\u0010'\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b'\u0010 J\u0010\u0010(\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b(\u0010 J\u0010\u0010)\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b)\u0010 J\u009e\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b3\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010 R\u001a\u0010\f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b>\u0010 R\u001a\u0010\r\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b?\u0010 R\u001a\u0010\u000e\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b@\u0010 R\u001a\u0010\u000f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\bA\u0010 R\u001a\u0010\u0010\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\bB\u0010 R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\bC\u0010\u0018R\u001a\u0010\u0012\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\bD\u0010 R\u001a\u0010\u0013\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010<\u001a\u0004\bE\u0010 R\u001a\u0010\u0014\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\bF\u0010 "}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "", "", "clientCode", "", "stock", "Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "exchange", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "module", "", FirebaseAnalytics.Param.QUANTITY, "gainLoss", "gainLossReported", "gainLossProjected", "average", "openingQuantity", "availableQuantity", "btcQuantity", "totalQuantity", "projectedQuantity", "<init>", "(JLjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/Exchange;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;DDDDDDJDDD)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "component4", "()Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "component5", "()D", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(JLjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/Exchange;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;DDDDDDJDDD)Lrico/com/br/library/bull/socketsdk/data/model/Custody;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getClientCode", "Ljava/lang/String;", "getStock", "Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "getExchange", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "getModule", "D", "getQuantity", "getGainLoss", "getGainLossReported", "getGainLossProjected", "getAverage", "getOpeningQuantity", "getAvailableQuantity", "getBtcQuantity", "getTotalQuantity", "getProjectedQuantity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Custody {
    private final long availableQuantity;
    private final double average;
    private final double btcQuantity;
    private final long clientCode;
    private final Exchange exchange;
    private final double gainLoss;
    private final double gainLossProjected;
    private final double gainLossReported;
    private final TradeModule module;
    private final double openingQuantity;
    private final double projectedQuantity;
    private final double quantity;
    private final String stock;
    private final double totalQuantity;

    public Custody(long j, String str, Exchange exchange, TradeModule tradeModule, double d, double d2, double d3, double d4, double d5, double d6, long j2, double d7, double d8, double d9) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(tradeModule, "");
        this.clientCode = j;
        this.stock = str;
        this.exchange = exchange;
        this.module = tradeModule;
        this.quantity = d;
        this.gainLoss = d2;
        this.gainLossReported = d3;
        this.gainLossProjected = d4;
        this.average = d5;
        this.openingQuantity = d6;
        this.availableQuantity = j2;
        this.btcQuantity = d7;
        this.totalQuantity = d8;
        this.projectedQuantity = d9;
    }

    public final String toString() {
        long j = this.clientCode;
        String str = this.stock;
        Exchange exchange = this.exchange;
        TradeModule tradeModule = this.module;
        double d = this.quantity;
        double d2 = this.gainLoss;
        double d3 = this.gainLossReported;
        double d4 = this.gainLossProjected;
        double d5 = this.average;
        double d6 = this.openingQuantity;
        long j2 = this.availableQuantity;
        double d7 = this.btcQuantity;
        double d8 = this.totalQuantity;
        double d9 = this.projectedQuantity;
        StringBuilder sb = new StringBuilder("Custody(clientCode=");
        sb.append(j);
        sb.append(", stock=");
        sb.append(str);
        sb.append(", exchange=");
        sb.append(exchange);
        sb.append(", module=");
        sb.append(tradeModule);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", gainLoss=");
        sb.append(d2);
        sb.append(", gainLossReported=");
        sb.append(d3);
        sb.append(", gainLossProjected=");
        sb.append(d4);
        sb.append(", average=");
        sb.append(d5);
        sb.append(", openingQuantity=");
        sb.append(d6);
        sb.append(", availableQuantity=");
        sb.append(j2);
        sb.append(", btcQuantity=");
        sb.append(d7);
        sb.append(", totalQuantity=");
        sb.append(d8);
        sb.append(", projectedQuantity=");
        sb.append(d9);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.clientCode);
        int iHashCode = this.stock.hashCode();
        Exchange exchange = this.exchange;
        return (((((((((((((((((((((((((iM * 31) + iHashCode) * 31) + (exchange == null ? 0 : exchange.hashCode())) * 31) + this.module.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.gainLoss)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.gainLossReported)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.gainLossProjected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.average)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.openingQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.availableQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.btcQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.totalQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.projectedQuantity);
    }

    public final double getTotalQuantity() {
        return this.totalQuantity;
    }

    public final String getStock() {
        return this.stock;
    }

    public final double getQuantity() {
        return this.quantity;
    }

    public final double getProjectedQuantity() {
        return this.projectedQuantity;
    }

    public final double getOpeningQuantity() {
        return this.openingQuantity;
    }

    public final TradeModule getModule() {
        return this.module;
    }

    public final double getGainLossReported() {
        return this.gainLossReported;
    }

    public final double getGainLossProjected() {
        return this.gainLossProjected;
    }

    public final double getGainLoss() {
        return this.gainLoss;
    }

    public final Exchange getExchange() {
        return this.exchange;
    }

    public final long getClientCode() {
        return this.clientCode;
    }

    public final double getBtcQuantity() {
        return this.btcQuantity;
    }

    public final double getAverage() {
        return this.average;
    }

    public final long getAvailableQuantity() {
        return this.availableQuantity;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Custody)) {
            return false;
        }
        Custody custody = (Custody) other;
        return this.clientCode == custody.clientCode && Intrinsics.areEqual(this.stock, custody.stock) && this.exchange == custody.exchange && this.module == custody.module && Double.compare(this.quantity, custody.quantity) == 0 && Double.compare(this.gainLoss, custody.gainLoss) == 0 && Double.compare(this.gainLossReported, custody.gainLossReported) == 0 && Double.compare(this.gainLossProjected, custody.gainLossProjected) == 0 && Double.compare(this.average, custody.average) == 0 && Double.compare(this.openingQuantity, custody.openingQuantity) == 0 && this.availableQuantity == custody.availableQuantity && Double.compare(this.btcQuantity, custody.btcQuantity) == 0 && Double.compare(this.totalQuantity, custody.totalQuantity) == 0 && Double.compare(this.projectedQuantity, custody.projectedQuantity) == 0;
    }

    public final Custody copy(long clientCode, String stock, Exchange exchange, TradeModule module, double quantity, double gainLoss, double gainLossReported, double gainLossProjected, double average, double openingQuantity, long availableQuantity, double btcQuantity, double totalQuantity, double projectedQuantity) {
        Intrinsics.checkNotNullParameter(stock, "");
        Intrinsics.checkNotNullParameter(module, "");
        return new Custody(clientCode, stock, exchange, module, quantity, gainLoss, gainLossReported, gainLossProjected, average, openingQuantity, availableQuantity, btcQuantity, totalQuantity, projectedQuantity);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getAverage() {
        return this.average;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getGainLossProjected() {
        return this.gainLossProjected;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getGainLossReported() {
        return this.gainLossReported;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getGainLoss() {
        return this.gainLoss;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TradeModule getModule() {
        return this.module;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Exchange getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStock() {
        return this.stock;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getProjectedQuantity() {
        return this.projectedQuantity;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getTotalQuantity() {
        return this.totalQuantity;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getBtcQuantity() {
        return this.btcQuantity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getAvailableQuantity() {
        return this.availableQuantity;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getOpeningQuantity() {
        return this.openingQuantity;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getClientCode() {
        return this.clientCode;
    }
}
