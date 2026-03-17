package br.com.xpinc.stock.exchange.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010#J\u0012\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u0010#J\u0012\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b4\u0010#J\u0012\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b5\u0010#J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u0010#J\u008c\u0002\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b7\u00108J\r\u0010:\u001a\u000209¢\u0006\u0004\b:\u0010;J\u001a\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u000209HÖ\u0001¢\u0006\u0004\bA\u0010;J\u0010\u0010B\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bB\u0010!J\u001d\u0010G\u001a\u00020F2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u000209¢\u0006\u0004\bG\u0010HR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010LR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010M\u001a\u0004\bN\u0010#\"\u0004\bO\u0010PR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010M\u001a\u0004\bQ\u0010#\"\u0004\bR\u0010PR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010I\u001a\u0004\bS\u0010!\"\u0004\bT\u0010LR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010I\u001a\u0004\bU\u0010!\"\u0004\bV\u0010LR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010I\u001a\u0004\bW\u0010!\"\u0004\bX\u0010LR$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010M\u001a\u0004\bY\u0010#\"\u0004\bZ\u0010PR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010M\u001a\u0004\b[\u0010#\"\u0004\b\\\u0010PR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010M\u001a\u0004\b]\u0010#\"\u0004\b^\u0010PR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010M\u001a\u0004\b_\u0010#\"\u0004\b`\u0010PR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010M\u001a\u0004\ba\u0010#\"\u0004\bb\u0010PR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010M\u001a\u0004\bc\u0010#\"\u0004\bd\u0010PR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010M\u001a\u0004\be\u0010#\"\u0004\bf\u0010PR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010M\u001a\u0004\bg\u0010#\"\u0004\bh\u0010PR$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010M\u001a\u0004\bi\u0010#\"\u0004\bj\u0010PR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010M\u001a\u0004\bk\u0010#\"\u0004\bl\u0010PR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010M\u001a\u0004\bm\u0010#\"\u0004\bn\u0010PR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010M\u001a\u0004\bo\u0010#\"\u0004\bp\u0010PR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010M\u001a\u0004\bq\u0010#\"\u0004\br\u0010PR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010M\u001a\u0004\bs\u0010#\"\u0004\bt\u0010PR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010M\u001a\u0004\bu\u0010#\"\u0004\bv\u0010P"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshot;", "Landroid/os/Parcelable;", "", "name", "", "lastPrice", "netChange", "status", "tradeTime", "tradeDate", "previousClosing", "opening", "high", "low", "bestBuyPrice", "bestSellPrice", "bestBuyQty", "bestSellQty", "financialVolume", "numberOfTrades", "theoreticalOpeningPrice", "theoreticalOpeningQty", "vwap", "tradeDateTimeUnix", "optionMaturityDateUnix", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "securityList", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "toDomain", "(Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshot;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "getLastPrice", "setLastPrice", "(Ljava/lang/Double;)V", "getNetChange", "setNetChange", "getStatus", "setStatus", "getTradeTime", "setTradeTime", "getTradeDate", "setTradeDate", "getPreviousClosing", "setPreviousClosing", "getOpening", "setOpening", "getHigh", "setHigh", "getLow", "setLow", "getBestBuyPrice", "setBestBuyPrice", "getBestSellPrice", "setBestSellPrice", "getBestBuyQty", "setBestBuyQty", "getBestSellQty", "setBestSellQty", "getFinancialVolume", "setFinancialVolume", "getNumberOfTrades", "setNumberOfTrades", "getTheoreticalOpeningPrice", "setTheoreticalOpeningPrice", "getTheoreticalOpeningQty", "setTheoreticalOpeningQty", "getVwap", "setVwap", "getTradeDateTimeUnix", "setTradeDateTimeUnix", "getOptionMaturityDateUnix", "setOptionMaturityDateUnix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuoteSnapshot implements Parcelable {
    public static final Parcelable.Creator<QuoteSnapshot> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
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

    public QuoteSnapshot(String str, Double d, Double d2, String str2, String str3, String str4, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17) {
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.exchange.domain.model.Quote toDomain(br.com.xpinc.stock.exchange.domain.model.SecurityList r63) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.model.QuoteSnapshot.toDomain(br.com.xpinc.stock.exchange.domain.model.SecurityList):br.com.xpinc.stock.exchange.domain.model.Quote");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.name);
        Double d = this.lastPrice;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.netChange;
        if (d2 == null) {
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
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
            dest.writeInt(0);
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
        }
        Double d11 = this.financialVolume;
        if (d11 == null) {
            int i4 = ColorUtils + 29;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Double d12 = this.numberOfTrades;
        if (d12 == null) {
            dest.writeInt(0);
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
            int i5 = IsEnabledMessageCompanion + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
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
        if (d17 != null) {
            dest.writeInt(1);
            dest.writeDouble(d17.doubleValue());
            return;
        }
        int i7 = ColorUtils + 13;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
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
        StringBuilder sb = new StringBuilder("QuoteSnapshot(name=");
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
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setVwap(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.vwap = d;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setTradeTime(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.tradeTime = str;
        if (i4 != 0) {
            int i5 = 8 / 0;
        }
        int i6 = i2 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setTradeDateTimeUnix(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.tradeDateTimeUnix = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setTradeDate(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.tradeDate = str;
        int i5 = i2 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTheoreticalOpeningQty(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.theoreticalOpeningQty = d;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
    }

    public final void setTheoreticalOpeningPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.theoreticalOpeningPrice = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setStatus(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.status = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.previousClosing = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setOptionMaturityDateUnix(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.optionMaturityDateUnix = d;
        if (i4 == 0) {
            int i5 = 49 / 0;
        }
        int i6 = i3 + 123;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOpening(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.opening = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setNumberOfTrades(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.numberOfTrades = d;
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
    }

    public final void setNetChange(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.netChange = d;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.name = str;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLow(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.low = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLastPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.lastPrice = d;
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
    }

    public final void setHigh(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.high = d;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
    }

    public final void setFinancialVolume(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.financialVolume = d;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
    }

    public final void setBestSellQty(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.bestSellQty = d;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBestSellPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.bestSellPrice = d;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setBestBuyQty(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.bestBuyQty = d;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setBestBuyPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.bestBuyPrice = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int i2;
        int iHashCode5;
        int i3;
        int i4;
        int i5;
        int iHashCode6;
        int i6;
        int iHashCode7;
        int i7;
        int iHashCode8;
        int i8 = 2 % 2;
        String str = this.name;
        int iHashCode9 = str == null ? 0 : str.hashCode();
        Double d = this.lastPrice;
        int iHashCode10 = d == null ? 0 : d.hashCode();
        Double d2 = this.netChange;
        if (d2 == null) {
            int i9 = IsEnabledMessageCompanion + 11;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d2.hashCode();
        }
        String str2 = this.status;
        int iHashCode11 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.tradeTime;
        int iHashCode12 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.tradeDate;
        int iHashCode13 = str4 == null ? 0 : str4.hashCode();
        Double d3 = this.previousClosing;
        int iHashCode14 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.opening;
        int iHashCode15 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.high;
        if (d5 == null) {
            int i11 = IsEnabledMessageCompanion + 59;
            ColorUtils = i11 % 128;
            iHashCode2 = i11 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = d5.hashCode();
        }
        Double d6 = this.low;
        int iHashCode16 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.bestBuyPrice;
        if (d7 == null) {
            int i12 = IsEnabledMessageCompanion + 19;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = d7.hashCode();
        }
        Double d8 = this.bestSellPrice;
        int iHashCode17 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.bestBuyQty;
        int iHashCode18 = d9 == null ? 0 : d9.hashCode();
        Double d10 = this.bestSellQty;
        if (d10 == null) {
            int i14 = IsEnabledMessageCompanion + 95;
            i = iHashCode18;
            ColorUtils = i14 % 128;
            iHashCode4 = i14 % 2 == 0 ? 1 : 0;
        } else {
            i = iHashCode18;
            iHashCode4 = d10.hashCode();
        }
        Double d11 = this.financialVolume;
        if (d11 == null) {
            int i15 = ColorUtils + 35;
            i2 = iHashCode4;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            iHashCode5 = 0;
        } else {
            i2 = iHashCode4;
            iHashCode5 = d11.hashCode();
        }
        Double d12 = this.numberOfTrades;
        int iHashCode19 = d12 == null ? 0 : d12.hashCode();
        Double d13 = this.theoreticalOpeningPrice;
        if (d13 == null) {
            int i17 = IsEnabledMessageCompanion + 85;
            i3 = iHashCode19;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
            i4 = 0;
        } else {
            i3 = iHashCode19;
            int iHashCode20 = d13.hashCode();
            int i19 = ColorUtils + 123;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            i4 = iHashCode20;
        }
        Double d14 = this.theoreticalOpeningQty;
        if (d14 == null) {
            int i21 = IsEnabledMessageCompanion + 61;
            i5 = i4;
            ColorUtils = i21 % 128;
            int i22 = i21 % 2;
            iHashCode6 = 0;
        } else {
            i5 = i4;
            iHashCode6 = d14.hashCode();
        }
        Double d15 = this.vwap;
        if (d15 == null) {
            int i23 = ColorUtils + 79;
            i6 = iHashCode6;
            IsEnabledMessageCompanion = i23 % 128;
            iHashCode7 = i23 % 2 != 0 ? 1 : 0;
        } else {
            i6 = iHashCode6;
            iHashCode7 = d15.hashCode();
        }
        Double d16 = this.tradeDateTimeUnix;
        if (d16 == null) {
            int i24 = IsEnabledMessageCompanion + 23;
            i7 = iHashCode7;
            ColorUtils = i24 % 128;
            int i25 = i24 % 2;
            iHashCode8 = 0;
        } else {
            i7 = iHashCode7;
            iHashCode8 = d16.hashCode();
        }
        Double d17 = this.optionMaturityDateUnix;
        return (((((((((((((((((((((((((((((((((((((((iHashCode9 * 31) + iHashCode10) * 31) + iHashCode) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode2) * 31) + iHashCode16) * 31) + iHashCode3) * 31) + iHashCode17) * 31) + i) * 31) + i2) * 31) + iHashCode5) * 31) + i3) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + iHashCode8) * 31) + (d17 != null ? d17.hashCode() : 0);
    }

    public final Double getVwap() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.vwap;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getTradeTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.tradeTime;
        int i5 = i3 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getTradeDateTimeUnix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tradeDateTimeUnix;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTradeDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.tradeDate;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getTheoreticalOpeningQty() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.theoreticalOpeningQty;
        }
        throw null;
    }

    public final Double getTheoreticalOpeningPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.theoreticalOpeningPrice;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        throw null;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.previousClosing;
        int i4 = i2 + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
        return d;
    }

    public final Double getOptionMaturityDateUnix() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.optionMaturityDateUnix;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getOpening() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.opening;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getNumberOfTrades() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.numberOfTrades;
        int i4 = i2 + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getNetChange() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.netChange;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getLow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.low;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getLastPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.lastPrice;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return d;
    }

    public final Double getHigh() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.high;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getFinancialVolume() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            d = this.financialVolume;
            int i4 = 4 / 0;
        } else {
            d = this.financialVolume;
        }
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getBestSellQty() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.bestSellQty;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getBestSellPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.bestSellPrice;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getBestBuyQty() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            d = this.bestBuyQty;
            int i4 = 69 / 0;
        } else {
            d = this.bestBuyQty;
        }
        int i5 = i3 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getBestBuyPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.bestBuyPrice;
        int i4 = i3 + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof QuoteSnapshot)) {
            return false;
        }
        QuoteSnapshot quoteSnapshot = (QuoteSnapshot) other;
        if (!Intrinsics.areEqual(this.name, quoteSnapshot.name) || !Intrinsics.areEqual((Object) this.lastPrice, (Object) quoteSnapshot.lastPrice) || !Intrinsics.areEqual((Object) this.netChange, (Object) quoteSnapshot.netChange) || !Intrinsics.areEqual(this.status, quoteSnapshot.status) || !Intrinsics.areEqual(this.tradeTime, quoteSnapshot.tradeTime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tradeDate, quoteSnapshot.tradeDate)) {
            int i4 = IsEnabledMessageCompanion + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.previousClosing, (Object) quoteSnapshot.previousClosing) || !Intrinsics.areEqual((Object) this.opening, (Object) quoteSnapshot.opening) || !Intrinsics.areEqual((Object) this.high, (Object) quoteSnapshot.high)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.low, (Object) quoteSnapshot.low)) {
            int i6 = ColorUtils + 61;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.bestBuyPrice, (Object) quoteSnapshot.bestBuyPrice)) {
            int i8 = ColorUtils + 5;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.bestSellPrice, (Object) quoteSnapshot.bestSellPrice) || !Intrinsics.areEqual((Object) this.bestBuyQty, (Object) quoteSnapshot.bestBuyQty)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.bestSellQty, (Object) quoteSnapshot.bestSellQty)) {
            int i10 = ColorUtils + 71;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.financialVolume, (Object) quoteSnapshot.financialVolume)) {
            int i12 = IsEnabledMessageCompanion + 103;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.numberOfTrades, (Object) quoteSnapshot.numberOfTrades)) {
            int i14 = ColorUtils + 65;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.theoreticalOpeningPrice, (Object) quoteSnapshot.theoreticalOpeningPrice) || !Intrinsics.areEqual((Object) this.theoreticalOpeningQty, (Object) quoteSnapshot.theoreticalOpeningQty)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.vwap, (Object) quoteSnapshot.vwap)) {
            int i16 = ColorUtils + 33;
            IsEnabledMessageCompanion = i16 % 128;
            return i16 % 2 != 0;
        }
        if (Intrinsics.areEqual((Object) this.tradeDateTimeUnix, (Object) quoteSnapshot.tradeDateTimeUnix)) {
            return Intrinsics.areEqual((Object) this.optionMaturityDateUnix, (Object) quoteSnapshot.optionMaturityDateUnix);
        }
        int i17 = ColorUtils + 13;
        int i18 = i17 % 128;
        IsEnabledMessageCompanion = i18;
        boolean z = i17 % 2 != 0;
        int i19 = i18 + 7;
        ColorUtils = i19 % 128;
        int i20 = i19 % 2;
        return z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final QuoteSnapshot copy(String name, Double lastPrice, Double netChange, String status, String tradeTime, String tradeDate, Double previousClosing, Double opening, Double high, Double low, Double bestBuyPrice, Double bestSellPrice, Double bestBuyQty, Double bestSellQty, Double financialVolume, Double numberOfTrades, Double theoreticalOpeningPrice, Double theoreticalOpeningQty, Double vwap, Double tradeDateTimeUnix, Double optionMaturityDateUnix) {
        int i = 2 % 2;
        QuoteSnapshot quoteSnapshot = new QuoteSnapshot(name, lastPrice, netChange, status, tradeTime, tradeDate, previousClosing, opening, high, low, bestBuyPrice, bestSellPrice, bestBuyQty, bestSellQty, financialVolume, numberOfTrades, theoreticalOpeningPrice, theoreticalOpeningQty, vwap, tradeDateTimeUnix, optionMaturityDateUnix);
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quoteSnapshot;
    }

    public final Double component9() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            d = this.high;
            int i4 = 58 / 0;
        } else {
            d = this.high;
        }
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.opening;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosing;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradeDate;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.tradeTime;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.status;
        int i4 = i2 + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.netChange;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component21() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.optionMaturityDateUnix;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component20() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.tradeDateTimeUnix;
            int i4 = 76 / 0;
        } else {
            d = this.tradeDateTimeUnix;
        }
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lastPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component19() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.vwap;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return d;
    }

    public final Double component18() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.theoreticalOpeningQty;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.theoreticalOpeningPrice;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.numberOfTrades;
        }
        throw null;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.financialVolume;
        int i5 = i3 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.bestSellQty;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return d;
    }

    public final Double component13() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            d = this.bestBuyQty;
            int i4 = 70 / 0;
        } else {
            d = this.bestBuyQty;
        }
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return d;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuoteSnapshot> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ QuoteSnapshot[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 107;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            QuoteSnapshot[] quoteSnapshotArrNewArray = newArray(i);
            int i5 = IsEnabledMessage + 67;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return quoteSnapshotArrNewArray;
            }
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuoteSnapshot[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 17;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            QuoteSnapshot[] quoteSnapshotArr = new QuoteSnapshot[i];
            int i6 = i3 + 27;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return quoteSnapshotArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ QuoteSnapshot createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            QuoteSnapshot quoteSnapshotCreateFromParcel = createFromParcel(parcel);
            int i4 = IsEnabledMessage + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return quoteSnapshotCreateFromParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuoteSnapshot createFromParcel(Parcel parcel) {
            Double dValueOf;
            Double dValueOf2;
            Double dValueOf3;
            Double dValueOf4;
            Double dValueOf5;
            Double dValueOf6;
            Double dValueOf7;
            Double dValueOf8;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                int i2 = IsEnabledMessage + 89;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf9 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Double dValueOf10 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf11 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i4 = IsEnabledMessage + 43;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 58 / 0;
                }
                dValueOf2 = null;
            } else {
                dValueOf2 = Double.valueOf(parcel.readDouble());
                int i6 = IsEnabledMessage + 103;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            Double dValueOf12 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i8 = IsEnabledMessage + 21;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                dValueOf3 = null;
            } else {
                dValueOf3 = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf13 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i10 = ColorUtils + 5;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                dValueOf4 = null;
            } else {
                dValueOf4 = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf14 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i12 = ColorUtils + 55;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
                dValueOf5 = null;
            } else {
                dValueOf5 = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf15 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i14 = IsEnabledMessage + 109;
                ColorUtils = i14 % 128;
                if (i14 % 2 != 0) {
                    throw null;
                }
                dValueOf6 = null;
            } else {
                dValueOf6 = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf16 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf17 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i15 = ColorUtils + 23;
                IsEnabledMessage = i15 % 128;
                int i16 = i15 % 2;
                dValueOf7 = null;
            } else {
                dValueOf7 = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() == 0) {
                int i17 = IsEnabledMessage + 57;
                ColorUtils = i17 % 128;
                if (i17 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                dValueOf8 = null;
            } else {
                dValueOf8 = Double.valueOf(parcel.readDouble());
            }
            return new QuoteSnapshot(string, dValueOf, dValueOf9, string2, string3, string4, dValueOf10, dValueOf11, dValueOf2, dValueOf12, dValueOf3, dValueOf13, dValueOf4, dValueOf14, dValueOf5, dValueOf15, dValueOf6, dValueOf16, dValueOf17, dValueOf7, dValueOf8);
        }
    }

    public final Double component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.bestSellPrice;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.bestBuyPrice;
        int i4 = i3 + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return d;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.low;
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        throw null;
    }

    public static /* synthetic */ QuoteSnapshot copy$default(QuoteSnapshot quoteSnapshot, String str, Double d, Double d2, String str2, String str3, String str4, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, int i, Object obj) {
        String str5;
        Double d18;
        Double d19;
        Double d20;
        Double d21;
        Double d22;
        Double d23;
        Double d24;
        Double d25;
        Double d26;
        Double d27;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str5 = quoteSnapshot.name;
            int i3 = IsEnabledMessageCompanion + 89;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str5 = str;
        }
        Double d28 = (i & 2) != 0 ? quoteSnapshot.lastPrice : d;
        Double d29 = (i & 4) != 0 ? quoteSnapshot.netChange : d2;
        String str6 = (i & 8) != 0 ? quoteSnapshot.status : str2;
        String str7 = (i & 16) != 0 ? quoteSnapshot.tradeTime : str3;
        String str8 = (i & 32) != 0 ? quoteSnapshot.tradeDate : str4;
        Double d30 = (i & 64) != 0 ? quoteSnapshot.previousClosing : d3;
        Object obj2 = null;
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessageCompanion + 5;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                Double d31 = quoteSnapshot.opening;
                obj2.hashCode();
                throw null;
            }
            d18 = quoteSnapshot.opening;
        } else {
            d18 = d4;
        }
        Double d32 = (i & 256) != 0 ? quoteSnapshot.high : d5;
        if ((i & 512) != 0) {
            int i6 = ColorUtils + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            d19 = quoteSnapshot.low;
        } else {
            d19 = d6;
        }
        if ((i & 1024) != 0) {
            int i8 = IsEnabledMessageCompanion + 81;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                Double d33 = quoteSnapshot.bestBuyPrice;
                throw null;
            }
            d20 = quoteSnapshot.bestBuyPrice;
        } else {
            d20 = d7;
        }
        Double d34 = (i & 2048) != 0 ? quoteSnapshot.bestSellPrice : d8;
        Double d35 = (i & 4096) != 0 ? quoteSnapshot.bestBuyQty : d9;
        if ((i & 8192) != 0) {
            int i9 = ColorUtils + 91;
            d21 = d35;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                d22 = quoteSnapshot.bestSellQty;
                int i10 = 44 / 0;
            } else {
                d22 = quoteSnapshot.bestSellQty;
            }
        } else {
            d21 = d35;
            d22 = d10;
        }
        Double d36 = (i & 16384) != 0 ? quoteSnapshot.financialVolume : d11;
        Double d37 = (i & 32768) != 0 ? quoteSnapshot.numberOfTrades : d12;
        Double d38 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? quoteSnapshot.theoreticalOpeningPrice : d13;
        if ((i & 131072) != 0) {
            d24 = d38;
            int i11 = ColorUtils + 47;
            d23 = d22;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                Double d39 = quoteSnapshot.theoreticalOpeningQty;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            d25 = quoteSnapshot.theoreticalOpeningQty;
        } else {
            d23 = d22;
            d24 = d38;
            d25 = d14;
        }
        Double d40 = (262144 & i) != 0 ? quoteSnapshot.vwap : d15;
        Double d41 = (i & 524288) != 0 ? quoteSnapshot.tradeDateTimeUnix : d16;
        if ((i & 1048576) != 0) {
            int i12 = IsEnabledMessageCompanion + 123;
            d26 = d41;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            d27 = quoteSnapshot.optionMaturityDateUnix;
        } else {
            d26 = d41;
            d27 = d17;
        }
        return quoteSnapshot.copy(str5, d28, d29, str6, str7, str8, d30, d18, d32, d19, d20, d34, d21, d23, d36, d37, d24, d25, d40, d26, d27);
    }

    static {
        int i = IsEnabledMessage + 35;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
