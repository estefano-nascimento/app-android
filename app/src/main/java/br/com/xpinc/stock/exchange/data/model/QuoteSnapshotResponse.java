package br.com.xpinc.stock.exchange.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010#J\u0012\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u0010#J\u0012\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b4\u0010#J\u0012\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b5\u0010#J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u0010#J\u008c\u0002\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b7\u00108J\r\u0010:\u001a\u000209¢\u0006\u0004\b:\u0010;J\u001a\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u000209HÖ\u0001¢\u0006\u0004\bA\u0010;J\u0010\u0010B\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bB\u0010!J\u001d\u0010G\u001a\u00020F2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u000209¢\u0006\u0004\bG\u0010HR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010LR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010M\u001a\u0004\bN\u0010#\"\u0004\bO\u0010PR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010M\u001a\u0004\bQ\u0010#\"\u0004\bR\u0010PR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010I\u001a\u0004\bS\u0010!\"\u0004\bT\u0010LR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010I\u001a\u0004\bU\u0010!\"\u0004\bV\u0010LR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010I\u001a\u0004\bW\u0010!\"\u0004\bX\u0010LR$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010M\u001a\u0004\bY\u0010#\"\u0004\bZ\u0010PR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010M\u001a\u0004\b[\u0010#\"\u0004\b\\\u0010PR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010M\u001a\u0004\b]\u0010#\"\u0004\b^\u0010PR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010M\u001a\u0004\b_\u0010#\"\u0004\b`\u0010PR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010M\u001a\u0004\ba\u0010#\"\u0004\bb\u0010PR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010M\u001a\u0004\bc\u0010#\"\u0004\bd\u0010PR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010M\u001a\u0004\be\u0010#\"\u0004\bf\u0010PR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010M\u001a\u0004\bg\u0010#\"\u0004\bh\u0010PR$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010M\u001a\u0004\bi\u0010#\"\u0004\bj\u0010PR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010M\u001a\u0004\bk\u0010#\"\u0004\bl\u0010PR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010M\u001a\u0004\bm\u0010#\"\u0004\bn\u0010PR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010M\u001a\u0004\bo\u0010#\"\u0004\bp\u0010PR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010M\u001a\u0004\bq\u0010#\"\u0004\br\u0010PR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010M\u001a\u0004\bs\u0010#\"\u0004\bt\u0010PR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010M\u001a\u0004\bu\u0010#\"\u0004\bv\u0010P"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshotResponse;", "Landroid/os/Parcelable;", "", "name", "", "lastPrice", "netChange", "status", "tradeTime", "tradeDate", "previousClosing", "opening", "high", "low", "bestBuyPrice", "bestSellPrice", "bestBuyQty", "bestSellQty", "financialVolume", "numberOfTrades", "theoreticalOpeningPrice", "theoreticalOpeningQty", "vwap", "tradeDateTimeUnix", "optionMaturityDateUnix", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "securityList", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "toDomain", "(Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshotResponse;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "getLastPrice", "setLastPrice", "(Ljava/lang/Double;)V", "getNetChange", "setNetChange", "getStatus", "setStatus", "getTradeTime", "setTradeTime", "getTradeDate", "setTradeDate", "getPreviousClosing", "setPreviousClosing", "getOpening", "setOpening", "getHigh", "setHigh", "getLow", "setLow", "getBestBuyPrice", "setBestBuyPrice", "getBestSellPrice", "setBestSellPrice", "getBestBuyQty", "setBestBuyQty", "getBestSellQty", "setBestSellQty", "getFinancialVolume", "setFinancialVolume", "getNumberOfTrades", "setNumberOfTrades", "getTheoreticalOpeningPrice", "setTheoreticalOpeningPrice", "getTheoreticalOpeningQty", "setTheoreticalOpeningQty", "getVwap", "setVwap", "getTradeDateTimeUnix", "setTradeDateTimeUnix", "getOptionMaturityDateUnix", "setOptionMaturityDateUnix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuoteSnapshotResponse implements Parcelable {
    public static final Parcelable.Creator<QuoteSnapshotResponse> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private Double bestBuyPrice;
    private Double bestBuyQty;
    private Double bestSellPrice;
    private Double bestSellQty;
    private Double financialVolume;
    private Double high;
    private Double lastPrice;
    private Double low;
    private String name;
    private Double netChange;
    private Double numberOfTrades;
    private Double opening;
    private Double optionMaturityDateUnix;
    private Double previousClosing;
    private String status;
    private Double theoreticalOpeningPrice;
    private Double theoreticalOpeningQty;
    private String tradeDate;
    private Double tradeDateTimeUnix;
    private String tradeTime;
    private Double vwap;

    public QuoteSnapshotResponse(String str, Double d, Double d2, String str2, String str3, String str4, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17) {
        this.name = str;
        this.lastPrice = d;
        this.netChange = d2;
        this.status = str2;
        this.tradeTime = str3;
        this.tradeDate = str4;
        this.previousClosing = d3;
        this.opening = d4;
        this.high = d5;
        this.low = d6;
        this.bestBuyPrice = d7;
        this.bestSellPrice = d8;
        this.bestBuyQty = d9;
        this.bestSellQty = d10;
        this.financialVolume = d11;
        this.numberOfTrades = d12;
        this.theoreticalOpeningPrice = d13;
        this.theoreticalOpeningQty = d14;
        this.vwap = d15;
        this.tradeDateTimeUnix = d16;
        this.optionMaturityDateUnix = d17;
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.exchange.domain.model.Quote toDomain(br.com.xpinc.stock.exchange.domain.model.SecurityList r64) {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse.toDomain(br.com.xpinc.stock.exchange.domain.model.SecurityList):br.com.xpinc.stock.exchange.domain.model.Quote");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        Double d = this.lastPrice;
        if (d == null) {
            dest.writeInt(0);
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.netChange;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        dest.writeString(this.status);
        dest.writeString(this.tradeTime);
        dest.writeString(this.tradeDate);
        Double d3 = this.previousClosing;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Double d4 = this.opening;
        if (d4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d4.doubleValue());
        }
        Double d5 = this.high;
        if (d5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d5.doubleValue());
        }
        Double d6 = this.low;
        if (d6 == null) {
            int i4 = ColorUtils + 91;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeDouble(d6.doubleValue());
        }
        Double d7 = this.bestBuyPrice;
        if (d7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d7.doubleValue());
        }
        Double d8 = this.bestSellPrice;
        if (d8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d8.doubleValue());
        }
        Double d9 = this.bestBuyQty;
        if (d9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d9.doubleValue());
        }
        Double d10 = this.bestSellQty;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
            int i5 = FlutterError + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        Double d11 = this.financialVolume;
        if (d11 == null) {
            int i7 = ColorUtils + 41;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Double d12 = this.numberOfTrades;
        if (d12 == null) {
            int i9 = FlutterError + 87;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        Double d13 = this.theoreticalOpeningPrice;
        if (d13 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d13.doubleValue());
        }
        Double d14 = this.theoreticalOpeningQty;
        if (d14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d14.doubleValue());
        }
        Double d15 = this.vwap;
        if (d15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d15.doubleValue());
        }
        Double d16 = this.tradeDateTimeUnix;
        if (d16 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d16.doubleValue());
        }
        Double d17 = this.optionMaturityDateUnix;
        if (d17 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d17.doubleValue());
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        Double d = this.lastPrice;
        Double d2 = this.netChange;
        String str2 = this.status;
        String str3 = this.tradeTime;
        String str4 = this.tradeDate;
        Double d3 = this.previousClosing;
        Double d4 = this.opening;
        Double d5 = this.high;
        Double d6 = this.low;
        Double d7 = this.bestBuyPrice;
        Double d8 = this.bestSellPrice;
        Double d9 = this.bestBuyQty;
        Double d10 = this.bestSellQty;
        Double d11 = this.financialVolume;
        Double d12 = this.numberOfTrades;
        Double d13 = this.theoreticalOpeningPrice;
        Double d14 = this.theoreticalOpeningQty;
        Double d15 = this.vwap;
        Double d16 = this.tradeDateTimeUnix;
        Double d17 = this.optionMaturityDateUnix;
        StringBuilder sb = new StringBuilder("QuoteSnapshotResponse(name=");
        sb.append(str);
        sb.append(", lastPrice=");
        sb.append(d);
        sb.append(", netChange=");
        sb.append(d2);
        sb.append(", status=");
        sb.append(str2);
        sb.append(", tradeTime=");
        sb.append(str3);
        sb.append(", tradeDate=");
        sb.append(str4);
        sb.append(", previousClosing=");
        sb.append(d3);
        sb.append(", opening=");
        sb.append(d4);
        sb.append(", high=");
        sb.append(d5);
        sb.append(", low=");
        sb.append(d6);
        sb.append(", bestBuyPrice=");
        sb.append(d7);
        sb.append(", bestSellPrice=");
        sb.append(d8);
        sb.append(", bestBuyQty=");
        sb.append(d9);
        sb.append(", bestSellQty=");
        sb.append(d10);
        sb.append(", financialVolume=");
        sb.append(d11);
        sb.append(", numberOfTrades=");
        sb.append(d12);
        sb.append(", theoreticalOpeningPrice=");
        sb.append(d13);
        sb.append(", theoreticalOpeningQty=");
        sb.append(d14);
        sb.append(", vwap=");
        sb.append(d15);
        sb.append(", tradeDateTimeUnix=");
        sb.append(d16);
        sb.append(", optionMaturityDateUnix=");
        sb.append(d17);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setVwap(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.vwap = d;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTradeTime(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.tradeTime = str;
        int i5 = i2 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
    }

    public final void setTradeDateTimeUnix(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.tradeDateTimeUnix = d;
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setTradeDate(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.tradeDate = str;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setTheoreticalOpeningQty(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.theoreticalOpeningQty = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTheoreticalOpeningPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.theoreticalOpeningPrice = d;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
    }

    public final void setStatus(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.status = str;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.previousClosing = d;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 37 / 0;
        }
    }

    public final void setOptionMaturityDateUnix(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.optionMaturityDateUnix = d;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOpening(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.opening = d;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNumberOfTrades(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.numberOfTrades = d;
        if (i4 == 0) {
            int i5 = 68 / 0;
        }
        int i6 = i3 + 5;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 34 / 0;
        }
    }

    public final void setNetChange(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.netChange = d;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.name = str;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setLow(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.low = d;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLastPrice(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.lastPrice = d;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setHigh(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.high = d;
        if (i4 == 0) {
            int i5 = 78 / 0;
        }
        int i6 = i3 + 45;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setFinancialVolume(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.financialVolume = d;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
    }

    public final void setBestSellQty(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.bestSellQty = d;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBestSellPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.bestSellPrice = d;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBestBuyQty(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.bestBuyQty = d;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBestBuyPrice(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.bestBuyPrice = d;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i;
        int iHashCode6;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 105;
        FlutterError = i3 % 128;
        int iHashCode7 = (i3 % 2 != 0 ? (str = this.name) != null : (str = this.name) != null) ? str.hashCode() : 0;
        Double d = this.lastPrice;
        if (d == null) {
            int i4 = FlutterError;
            int i5 = i4 + 21;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 123;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.netChange;
        if (d2 == null) {
            int i9 = FlutterError + 41;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d2.hashCode();
        }
        String str2 = this.status;
        if (str2 == null) {
            int i11 = FlutterError + 79;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str2.hashCode();
        }
        String str3 = this.tradeTime;
        int iHashCode8 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.tradeDate;
        int iHashCode9 = str4 == null ? 0 : str4.hashCode();
        Double d3 = this.previousClosing;
        int iHashCode10 = 1;
        if (d3 == null) {
            int i13 = FlutterError + 27;
            ColorUtils = i13 % 128;
            iHashCode4 = i13 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode4 = d3.hashCode();
        }
        Double d4 = this.opening;
        int iHashCode11 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.high;
        int iHashCode12 = d5 == null ? 0 : d5.hashCode();
        Double d6 = this.low;
        int iHashCode13 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.bestBuyPrice;
        int iHashCode14 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.bestSellPrice;
        if (d8 == null) {
            int i14 = ColorUtils + 45;
            FlutterError = i14 % 128;
            if (i14 % 2 != 0) {
                iHashCode10 = 0;
            }
        } else {
            iHashCode10 = d8.hashCode();
        }
        Double d9 = this.bestBuyQty;
        if (d9 == null) {
            int i15 = ColorUtils + 45;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = d9.hashCode();
        }
        Double d10 = this.bestSellQty;
        int iHashCode15 = d10 == null ? 0 : d10.hashCode();
        Double d11 = this.financialVolume;
        int iHashCode16 = d11 == null ? 0 : d11.hashCode();
        Double d12 = this.numberOfTrades;
        if (d12 == null) {
            int i17 = FlutterError + 13;
            i = iHashCode15;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
            iHashCode6 = 0;
        } else {
            i = iHashCode15;
            iHashCode6 = d12.hashCode();
        }
        Double d13 = this.theoreticalOpeningPrice;
        int iHashCode17 = d13 == null ? 0 : d13.hashCode();
        Double d14 = this.theoreticalOpeningQty;
        int iHashCode18 = d14 == null ? 0 : d14.hashCode();
        Double d15 = this.vwap;
        int iHashCode19 = d15 == null ? 0 : d15.hashCode();
        Double d16 = this.tradeDateTimeUnix;
        int iHashCode20 = d16 == null ? 0 : d16.hashCode();
        Double d17 = this.optionMaturityDateUnix;
        return (((((((((((((((((((((((((((((((((((((((iHashCode7 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode4) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode10) * 31) + iHashCode5) * 31) + i) * 31) + iHashCode16) * 31) + iHashCode6) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + (d17 != null ? d17.hashCode() : 0);
    }

    public final Double getVwap() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.vwap;
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return d;
    }

    public final String getTradeTime() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradeTime;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double getTradeDateTimeUnix() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.tradeDateTimeUnix;
        int i4 = i3 + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String getTradeDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tradeDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getTheoreticalOpeningQty() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.theoreticalOpeningQty;
        int i4 = i2 + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getTheoreticalOpeningPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.theoreticalOpeningPrice;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.status;
        int i4 = i3 + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.previousClosing;
        }
        throw null;
    }

    public final Double getOptionMaturityDateUnix() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.optionMaturityDateUnix;
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        return d;
    }

    public final Double getOpening() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.opening;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return d;
    }

    public final Double getNumberOfTrades() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.numberOfTrades;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getNetChange() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.netChange;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getLow() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.low;
            int i4 = 89 / 0;
        } else {
            d = this.low;
        }
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getLastPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.lastPrice;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return d;
    }

    public final Double getHigh() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            d = this.high;
            int i4 = 52 / 0;
        } else {
            d = this.high;
        }
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getFinancialVolume() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.financialVolume;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getBestSellQty() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.bestSellQty;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getBestSellPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.bestSellPrice;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        return d;
    }

    public final Double getBestBuyQty() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.bestBuyQty;
        int i4 = i3 + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getBestBuyPrice() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.bestBuyPrice;
            int i4 = 30 / 0;
        } else {
            d = this.bestBuyPrice;
        }
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof QuoteSnapshotResponse)) {
            return false;
        }
        QuoteSnapshotResponse quoteSnapshotResponse = (QuoteSnapshotResponse) other;
        if (!Intrinsics.areEqual(this.name, quoteSnapshotResponse.name)) {
            int i4 = ColorUtils + 11;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual((Object) this.lastPrice, (Object) quoteSnapshotResponse.lastPrice) && Intrinsics.areEqual((Object) this.netChange, (Object) quoteSnapshotResponse.netChange) && Intrinsics.areEqual(this.status, quoteSnapshotResponse.status) && Intrinsics.areEqual(this.tradeTime, quoteSnapshotResponse.tradeTime)) {
            if (!Intrinsics.areEqual(this.tradeDate, quoteSnapshotResponse.tradeDate)) {
                int i5 = FlutterError + 93;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.previousClosing, (Object) quoteSnapshotResponse.previousClosing) || !Intrinsics.areEqual((Object) this.opening, (Object) quoteSnapshotResponse.opening) || !Intrinsics.areEqual((Object) this.high, (Object) quoteSnapshotResponse.high)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.low, (Object) quoteSnapshotResponse.low)) {
                int i7 = FlutterError + 89;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.bestBuyPrice, (Object) quoteSnapshotResponse.bestBuyPrice) || !Intrinsics.areEqual((Object) this.bestSellPrice, (Object) quoteSnapshotResponse.bestSellPrice) || !Intrinsics.areEqual((Object) this.bestBuyQty, (Object) quoteSnapshotResponse.bestBuyQty) || !Intrinsics.areEqual((Object) this.bestSellQty, (Object) quoteSnapshotResponse.bestSellQty) || !Intrinsics.areEqual((Object) this.financialVolume, (Object) quoteSnapshotResponse.financialVolume) || !Intrinsics.areEqual((Object) this.numberOfTrades, (Object) quoteSnapshotResponse.numberOfTrades) || !Intrinsics.areEqual((Object) this.theoreticalOpeningPrice, (Object) quoteSnapshotResponse.theoreticalOpeningPrice)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.theoreticalOpeningQty, (Object) quoteSnapshotResponse.theoreticalOpeningQty)) {
                int i9 = ColorUtils + 97;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.vwap, (Object) quoteSnapshotResponse.vwap)) {
                int i11 = ColorUtils + 105;
                FlutterError = i11 % 128;
                return i11 % 2 == 0;
            }
            if (!Intrinsics.areEqual((Object) this.tradeDateTimeUnix, (Object) quoteSnapshotResponse.tradeDateTimeUnix)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.optionMaturityDateUnix, (Object) quoteSnapshotResponse.optionMaturityDateUnix)) {
                int i12 = ColorUtils + 125;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                return false;
            }
            int i14 = FlutterError + 73;
            ColorUtils = i14 % 128;
            if (i14 % 2 == 0) {
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final QuoteSnapshotResponse copy(String name, Double lastPrice, Double netChange, String status, String tradeTime, String tradeDate, Double previousClosing, Double opening, Double high, Double low, Double bestBuyPrice, Double bestSellPrice, Double bestBuyQty, Double bestSellQty, Double financialVolume, Double numberOfTrades, Double theoreticalOpeningPrice, Double theoreticalOpeningQty, Double vwap, Double tradeDateTimeUnix, Double optionMaturityDateUnix) {
        int i = 2 % 2;
        QuoteSnapshotResponse quoteSnapshotResponse = new QuoteSnapshotResponse(name, lastPrice, netChange, status, tradeTime, tradeDate, previousClosing, opening, high, low, bestBuyPrice, bestSellPrice, bestBuyQty, bestSellQty, financialVolume, numberOfTrades, theoreticalOpeningPrice, theoreticalOpeningQty, vwap, tradeDateTimeUnix, optionMaturityDateUnix);
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return quoteSnapshotResponse;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.high;
        int i4 = i2 + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.opening;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.previousClosing;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return d;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.tradeDate;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradeTime;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.status;
        int i4 = i3 + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return str;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.netChange;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return d;
    }

    public final Double component21() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.optionMaturityDateUnix;
            int i4 = 4 / 0;
        } else {
            d = this.optionMaturityDateUnix;
        }
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return d;
    }

    public final Double component20() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.tradeDateTimeUnix;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return d;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lastPrice;
        }
        throw null;
    }

    public final Double component19() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.vwap;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component18() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.theoreticalOpeningQty;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.theoreticalOpeningPrice;
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.numberOfTrades;
        }
        throw null;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.financialVolume;
        int i4 = i3 + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.bestSellQty;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double component13() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.bestBuyQty;
        int i4 = i2 + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuoteSnapshotResponse> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ QuoteSnapshotResponse[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 49;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                newArray(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            QuoteSnapshotResponse[] quoteSnapshotResponseArrNewArray = newArray(i);
            int i4 = IsEnabledMessageCompanion + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 35 / 0;
            }
            return quoteSnapshotResponseArrNewArray;
        }

        @Override // android.os.Parcelable.Creator
        public final QuoteSnapshotResponse[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 93;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            QuoteSnapshotResponse[] quoteSnapshotResponseArr = new QuoteSnapshotResponse[i];
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return quoteSnapshotResponseArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ QuoteSnapshotResponse createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            QuoteSnapshotResponse quoteSnapshotResponseCreateFromParcel = createFromParcel(parcel);
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 83 / 0;
            }
            return quoteSnapshotResponseCreateFromParcel;
        }

        @Override // android.os.Parcelable.Creator
        public final QuoteSnapshotResponse createFromParcel(Parcel parcel) {
            Double dValueOf;
            Double d;
            Double dValueOf2;
            Double dValueOf3;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 == 0) {
                parcel.readString();
                parcel.readInt();
                d.hashCode();
                throw null;
            }
            String string = parcel.readString();
            Double dValueOf4 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i4 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 48 / 0;
                }
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Double dValueOf5 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf6 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i6 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
                d = null;
            } else {
                Double dValueOf7 = Double.valueOf(parcel.readDouble());
                int i7 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                d = dValueOf7;
            }
            Double dValueOf8 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf9 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf10 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf11 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf12 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf13 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf14 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i9 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
                dValueOf2 = null;
            } else {
                dValueOf2 = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf15 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i10 = ColorUtilsCompanion + 5;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                dValueOf3 = null;
            } else {
                dValueOf3 = Double.valueOf(parcel.readDouble());
            }
            return new QuoteSnapshotResponse(string, dValueOf4, dValueOf, string2, string3, string4, dValueOf5, dValueOf6, d, dValueOf8, dValueOf9, dValueOf10, dValueOf11, dValueOf12, dValueOf13, dValueOf14, dValueOf2, dValueOf15, dValueOf3, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }
    }

    public final Double component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.bestSellPrice;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.bestBuyPrice;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Double d = this.low;
        int i4 = i2 + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ QuoteSnapshotResponse copy$default(QuoteSnapshotResponse quoteSnapshotResponse, String str, Double d, Double d2, String str2, String str3, String str4, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, int i, Object obj) {
        Double d18;
        String str5;
        Double d19;
        Double d20;
        Double d21;
        Double d22;
        Double d23;
        Double d24;
        int i2 = 2 % 2;
        String str6 = (i & 1) != 0 ? quoteSnapshotResponse.name : str;
        Double d25 = (i & 2) != 0 ? quoteSnapshotResponse.lastPrice : d;
        if ((i & 4) != 0) {
            int i3 = FlutterError + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            d18 = quoteSnapshotResponse.netChange;
        } else {
            d18 = d2;
        }
        String str7 = (i & 8) != 0 ? quoteSnapshotResponse.status : str2;
        if ((i & 16) != 0) {
            int i5 = FlutterError + 15;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                str5 = quoteSnapshotResponse.tradeTime;
                int i6 = 41 / 0;
            } else {
                str5 = quoteSnapshotResponse.tradeTime;
            }
        } else {
            str5 = str3;
        }
        String str8 = (i & 32) != 0 ? quoteSnapshotResponse.tradeDate : str4;
        Double d26 = (i & 64) != 0 ? quoteSnapshotResponse.previousClosing : d3;
        if ((i & 128) != 0) {
            d19 = quoteSnapshotResponse.opening;
            int i7 = FlutterError + 65;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        } else {
            d19 = d4;
        }
        Double d27 = (i & 256) != 0 ? quoteSnapshotResponse.high : d5;
        Double d28 = (i & 512) != 0 ? quoteSnapshotResponse.low : d6;
        Double d29 = (i & 1024) != 0 ? quoteSnapshotResponse.bestBuyPrice : d7;
        Double d30 = (i & 2048) != 0 ? quoteSnapshotResponse.bestSellPrice : d8;
        Double d31 = (i & 4096) != 0 ? quoteSnapshotResponse.bestBuyQty : d9;
        if ((i & 8192) != 0) {
            int i9 = ColorUtils + 13;
            d20 = d31;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                d21 = quoteSnapshotResponse.bestSellQty;
                int i10 = 47 / 0;
            } else {
                d21 = quoteSnapshotResponse.bestSellQty;
            }
        } else {
            d20 = d31;
            d21 = d10;
        }
        Double d32 = (i & 16384) != 0 ? quoteSnapshotResponse.financialVolume : d11;
        if ((i & 32768) != 0) {
            d23 = d32;
            int i11 = FlutterError + 7;
            d22 = d21;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            d24 = quoteSnapshotResponse.numberOfTrades;
            if (i12 != 0) {
                int i13 = 97 / 0;
            }
        } else {
            d22 = d21;
            d23 = d32;
            d24 = d12;
        }
        return quoteSnapshotResponse.copy(str6, d25, d18, str7, str5, str8, d26, d19, d27, d28, d29, d30, d20, d22, d23, d24, (65536 & i) != 0 ? quoteSnapshotResponse.theoreticalOpeningPrice : d13, (i & 131072) != 0 ? quoteSnapshotResponse.theoreticalOpeningQty : d14, (i & 262144) != 0 ? quoteSnapshotResponse.vwap : d15, (i & 524288) != 0 ? quoteSnapshotResponse.tradeDateTimeUnix : d16, (i & 1048576) != 0 ? quoteSnapshotResponse.optionMaturityDateUnix : d17);
    }

    static {
        int i = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
