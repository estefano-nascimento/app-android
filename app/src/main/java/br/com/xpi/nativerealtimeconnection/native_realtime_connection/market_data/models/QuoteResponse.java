package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\bC\n\u0002\u0010\u000b\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b-\u0010,J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010/J\u0012\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b2\u0010,J\u0012\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b3\u0010,J\u0012\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b4\u0010,J\u0012\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b5\u0010,J\u0012\u00106\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b6\u0010,J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010/J\u0012\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b8\u0010,J\u0012\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b9\u0010,J\u0012\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b:\u0010,J\u0012\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b;\u0010,J\u0012\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b<\u0010,J\u0012\u0010=\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b=\u0010,J\u0012\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b>\u0010,J\u0012\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b?\u0010,J\u0012\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b@\u0010,J\u0012\u0010A\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bA\u0010,J\u0012\u0010B\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bB\u0010/J\u0012\u0010C\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bC\u0010/J\u0012\u0010D\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bD\u0010,J\u0012\u0010E\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bE\u0010/J\u0012\u0010F\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bF\u0010/J\u0012\u0010G\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bG\u0010/J\u0012\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bH\u0010/J\u0012\u0010I\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bI\u0010/J\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010*J\u0018\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bM\u0010,J¢\u0003\u0010N\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\bN\u0010OJ\u001a\u0010R\u001a\u00020Q2\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bT\u0010UJ\u0015\u0010V\u001a\u00020\u00002\u0006\u0010P\u001a\u00020\u0000¢\u0006\u0004\bV\u0010WJ\u0010\u0010X\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bX\u0010/R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0007¢\u0006\f\n\u0004\b\u0018\u0010Y\u001a\u0004\bZ\u0010,R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010Y\u001a\u0004\b[\u0010,R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010Y\u001a\u0004\b\\\u0010,R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010Y\u001a\u0004\b]\u0010,R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010Y\u001a\u0004\b^\u0010,R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010Y\u001a\u0004\b_\u0010,R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010Y\u001a\u0004\b`\u0010,R\u001c\u0010$\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010Y\u001a\u0004\ba\u0010,R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010Y\u001a\u0004\bb\u0010,R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010Y\u001a\u0004\bc\u0010,R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010Y\u001a\u0004\bd\u0010,R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010e\u001a\u0004\bf\u0010*R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010Y\u001a\u0004\bg\u0010,R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010Y\u001a\u0004\bh\u0010,R\u001c\u0010&\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010i\u001a\u0004\bj\u0010/R\u001c\u0010#\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010i\u001a\u0004\bk\u0010/R\u001c\u0010\"\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010Y\u001a\u0004\bl\u0010,R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010m\u001a\u0004\bn\u0010LR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010i\u001a\u0004\bo\u0010/R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010i\u001a\u0004\bp\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010e\u001a\u0004\bq\u0010*R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010i\u001a\u0004\br\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010i\u001a\u0004\bs\u0010/R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010i\u001a\u0004\bt\u0010/R\u001c\u0010 \u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010Y\u001a\u0004\bu\u0010,R\u001c\u0010!\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010Y\u001a\u0004\bv\u0010,R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010i\u001a\u0004\bw\u0010/R\u001c\u0010%\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010i\u001a\u0004\bx\u0010/R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010i\u001a\u0004\by\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010i\u001a\u0004\bz\u0010/R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010Y\u001a\u0004\b{\u0010,R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010Y\u001a\u0004\b|\u0010,R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010Y\u001a\u0004\b}\u0010,"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;", "", "", "msgSeqNum", "", "sendingTime", "symbol", "securityExchange", "securityId", "tickDirection", "securityIdSource", "", "rptSeqs", "", "lastPrice", "lastQty", "netChange", "tradeDate", "tradeTime", "status", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "high", "low", "close", "bestBuyPrice", "bestBuyQty", "bestSellPrice", "bestSellQty", "vwap", "tradeVolume", "financialVolume", "trades", "theoreticalOpeningPrice", "theoreticalOpeningQty", "previousClosingPrice", "previousClosingDate", "imbalanceQty", "tradeCondition", "openingTradingTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component10", "()Ljava/lang/Double;", "component11", "component12", "()Ljava/lang/String;", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "merge", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;", "toString", "Ljava/lang/Double;", "getBestBuyPrice", "getBestBuyQty", "getBestSellPrice", "getBestSellQty", "getClose", "getFinancialVolume", "getHigh", "getImbalanceQty", "getLastPrice", "getLastQty", "getLow", "Ljava/lang/Integer;", "getMsgSeqNum", "getNetChange", "getOpen", "Ljava/lang/String;", "getOpeningTradingTime", "getPreviousClosingDate", "getPreviousClosingPrice", "Ljava/util/List;", "getRptSeqs", "getSecurityExchange", "getSecurityId", "getSecurityIdSource", "getSendingTime", "getStatus", "getSymbol", "getTheoreticalOpeningPrice", "getTheoreticalOpeningQty", "getTickDirection", "getTradeCondition", "getTradeDate", "getTradeTime", "getTradeVolume", "getTrades", "getVwap"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class QuoteResponse {
    private final Double bestBuyPrice;
    private final Double bestBuyQty;
    private final Double bestSellPrice;
    private final Double bestSellQty;
    private final Double close;
    private final Double financialVolume;
    private final Double high;
    private final Double imbalanceQty;
    private final Double lastPrice;
    private final Double lastQty;
    private final Double low;
    private final Integer msgSeqNum;
    private final Double netChange;
    private final Double open;
    private final String openingTradingTime;
    private final String previousClosingDate;
    private final Double previousClosingPrice;
    private final List<Integer> rptSeqs;
    private final String securityExchange;
    private final String securityId;
    private final Integer securityIdSource;
    private final String sendingTime;
    private final String status;
    private final String symbol;
    private final Double theoreticalOpeningPrice;
    private final Double theoreticalOpeningQty;
    private final String tickDirection;
    private final String tradeCondition;
    private final String tradeDate;
    private final String tradeTime;
    private final Double tradeVolume;
    private final Double trades;
    private final Double vwap;

    public QuoteResponse(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, List<Integer> list, Double d, Double d2, Double d3, String str6, String str7, String str8, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, Double d18, String str9, Double d19, String str10, String str11) {
        this.msgSeqNum = num;
        this.sendingTime = str;
        this.symbol = str2;
        this.securityExchange = str3;
        this.securityId = str4;
        this.tickDirection = str5;
        this.securityIdSource = num2;
        this.rptSeqs = list;
        this.lastPrice = d;
        this.lastQty = d2;
        this.netChange = d3;
        this.tradeDate = str6;
        this.tradeTime = str7;
        this.status = str8;
        this.open = d4;
        this.high = d5;
        this.low = d6;
        this.close = d7;
        this.bestBuyPrice = d8;
        this.bestBuyQty = d9;
        this.bestSellPrice = d10;
        this.bestSellQty = d11;
        this.vwap = d12;
        this.tradeVolume = d13;
        this.financialVolume = d14;
        this.trades = d15;
        this.theoreticalOpeningPrice = d16;
        this.theoreticalOpeningQty = d17;
        this.previousClosingPrice = d18;
        this.previousClosingDate = str9;
        this.imbalanceQty = d19;
        this.tradeCondition = str10;
        this.openingTradingTime = str11;
    }

    public /* synthetic */ QuoteResponse(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, List list, Double d, Double d2, Double d3, String str6, String str7, String str8, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, Double d18, String str9, Double d19, String str10, String str11, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : list, (i & 256) != 0 ? null : d, (i & 512) != 0 ? null : d2, (i & 1024) != 0 ? null : d3, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8, (i & 16384) != 0 ? null : d4, (i & 32768) != 0 ? null : d5, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : d6, (i & 131072) != 0 ? null : d7, (i & 262144) != 0 ? null : d8, (i & 524288) != 0 ? null : d9, (i & 1048576) != 0 ? null : d10, (i & 2097152) != 0 ? null : d11, (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? null : d12, (i & 8388608) != 0 ? null : d13, (i & 16777216) != 0 ? null : d14, (i & 33554432) != 0 ? null : d15, (i & 67108864) != 0 ? null : d16, (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : d17, (i & 268435456) != 0 ? null : d18, (i & 536870912) != 0 ? null : str9, (i & 1073741824) != 0 ? null : d19, (i & Integer.MIN_VALUE) != 0 ? null : str10, (i2 & 1) != 0 ? null : str11);
    }

    public final QuoteResponse merge(QuoteResponse other) {
        Intrinsics.checkNotNullParameter(other, "");
        Integer num = other.msgSeqNum;
        if (num == null) {
            num = this.msgSeqNum;
        }
        Integer num2 = num;
        String str = other.sendingTime;
        if (str == null) {
            str = this.sendingTime;
        }
        String str2 = str;
        String str3 = other.symbol;
        if (str3 == null) {
            str3 = this.symbol;
        }
        String str4 = str3;
        String str5 = other.securityExchange;
        if (str5 == null) {
            str5 = this.securityExchange;
        }
        String str6 = str5;
        String str7 = other.securityId;
        if (str7 == null) {
            str7 = this.securityId;
        }
        String str8 = str7;
        String str9 = other.tickDirection;
        if (str9 == null) {
            str9 = this.tickDirection;
        }
        String str10 = str9;
        Integer num3 = other.securityIdSource;
        if (num3 == null) {
            num3 = this.securityIdSource;
        }
        Integer num4 = num3;
        List<Integer> list = other.rptSeqs;
        if (list == null) {
            list = this.rptSeqs;
        }
        List<Integer> list2 = list;
        Double d = other.lastPrice;
        if (d == null) {
            d = this.lastPrice;
        }
        Double d2 = d;
        Double d3 = other.lastQty;
        if (d3 == null) {
            d3 = this.lastQty;
        }
        Double d4 = d3;
        Double d5 = other.netChange;
        if (d5 == null) {
            d5 = this.netChange;
        }
        Double d6 = d5;
        String str11 = other.tradeDate;
        if (str11 == null) {
            str11 = this.tradeDate;
        }
        String str12 = str11;
        String str13 = other.tradeTime;
        if (str13 == null) {
            str13 = this.tradeTime;
        }
        String str14 = str13;
        String str15 = other.status;
        if (str15 == null) {
            str15 = this.status;
        }
        String str16 = str15;
        Double d7 = other.open;
        if (d7 == null) {
            d7 = this.open;
        }
        Double d8 = d7;
        Double d9 = other.high;
        if (d9 == null) {
            d9 = this.high;
        }
        Double d10 = d9;
        Double d11 = other.low;
        if (d11 == null) {
            d11 = this.low;
        }
        Double d12 = d11;
        Double d13 = other.close;
        if (d13 == null) {
            d13 = this.close;
        }
        Double d14 = d13;
        Double d15 = other.bestBuyPrice;
        if (d15 == null) {
            d15 = this.bestBuyPrice;
        }
        Double d16 = d15;
        Double d17 = other.bestBuyQty;
        if (d17 == null) {
            d17 = this.bestBuyQty;
        }
        Double d18 = d17;
        Double d19 = other.bestSellPrice;
        if (d19 == null) {
            d19 = this.bestSellPrice;
        }
        Double d20 = d19;
        Double d21 = other.bestSellQty;
        if (d21 == null) {
            d21 = this.bestSellQty;
        }
        Double d22 = d21;
        Double d23 = other.vwap;
        if (d23 == null) {
            d23 = this.vwap;
        }
        Double d24 = d23;
        Double d25 = other.tradeVolume;
        if (d25 == null) {
            d25 = this.tradeVolume;
        }
        Double d26 = d25;
        Double d27 = other.financialVolume;
        if (d27 == null) {
            d27 = this.financialVolume;
        }
        Double d28 = d27;
        Double d29 = other.trades;
        if (d29 == null) {
            d29 = this.trades;
        }
        Double d30 = d29;
        Double d31 = other.theoreticalOpeningPrice;
        if (d31 == null) {
            d31 = this.theoreticalOpeningPrice;
        }
        Double d32 = d31;
        Double d33 = other.theoreticalOpeningQty;
        if (d33 == null) {
            d33 = this.theoreticalOpeningQty;
        }
        Double d34 = d33;
        Double d35 = other.previousClosingPrice;
        if (d35 == null) {
            d35 = this.previousClosingPrice;
        }
        Double d36 = d35;
        String str17 = other.previousClosingDate;
        if (str17 == null) {
            str17 = this.previousClosingDate;
        }
        String str18 = str17;
        Double d37 = other.imbalanceQty;
        if (d37 == null) {
            d37 = this.imbalanceQty;
        }
        Double d38 = d37;
        String str19 = other.tradeCondition;
        if (str19 == null) {
            str19 = this.tradeCondition;
        }
        String str20 = str19;
        String str21 = other.openingTradingTime;
        if (str21 == null) {
            str21 = this.openingTradingTime;
        }
        return new QuoteResponse(num2, str2, str4, str6, str8, str10, num4, list2, d2, d4, d6, str12, str14, str16, d8, d10, d12, d14, d16, d18, d20, d22, d24, d26, d28, d30, d32, d34, d36, str18, d38, str20, str21);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuoteResponse(msgSeqNum=");
        sb.append(this.msgSeqNum);
        sb.append(", sendingTime=");
        sb.append(this.sendingTime);
        sb.append(", symbol=");
        sb.append(this.symbol);
        sb.append(", securityExchange=");
        sb.append(this.securityExchange);
        sb.append(", securityId=");
        sb.append(this.securityId);
        sb.append(", tickDirection=");
        sb.append(this.tickDirection);
        sb.append(", securityIdSource=");
        sb.append(this.securityIdSource);
        sb.append(", rptSeqs=");
        sb.append(this.rptSeqs);
        sb.append(", lastPrice=");
        sb.append(this.lastPrice);
        sb.append(", lastQty=");
        sb.append(this.lastQty);
        sb.append(", netChange=");
        sb.append(this.netChange);
        sb.append(", tradeDate=");
        sb.append(this.tradeDate);
        sb.append(", tradeTime=");
        sb.append(this.tradeTime);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", open=");
        sb.append(this.open);
        sb.append(", high=");
        sb.append(this.high);
        sb.append(", low=");
        sb.append(this.low);
        sb.append(", close=");
        sb.append(this.close);
        sb.append(", bestBuyPrice=");
        sb.append(this.bestBuyPrice);
        sb.append(", bestBuyQty=");
        sb.append(this.bestBuyQty);
        sb.append(", bestSellPrice=");
        sb.append(this.bestSellPrice);
        sb.append(", bestSellQty=");
        sb.append(this.bestSellQty);
        sb.append(", vwap=");
        sb.append(this.vwap);
        sb.append(", tradeVolume=");
        sb.append(this.tradeVolume);
        sb.append(", financialVolume=");
        sb.append(this.financialVolume);
        sb.append(", trades=");
        sb.append(this.trades);
        sb.append(", theoreticalOpeningPrice=");
        sb.append(this.theoreticalOpeningPrice);
        sb.append(", theoreticalOpeningQty=");
        sb.append(this.theoreticalOpeningQty);
        sb.append(", previousClosingPrice=");
        sb.append(this.previousClosingPrice);
        sb.append(", previousClosingDate=");
        sb.append(this.previousClosingDate);
        sb.append(", imbalanceQty=");
        sb.append(this.imbalanceQty);
        sb.append(", tradeCondition=");
        sb.append(this.tradeCondition);
        sb.append(", openingTradingTime=");
        sb.append(this.openingTradingTime);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Integer num = this.msgSeqNum;
        int iHashCode = num == null ? 0 : num.hashCode();
        String str = this.sendingTime;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.symbol;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.securityExchange;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.securityId;
        int iHashCode5 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.tickDirection;
        int iHashCode6 = str5 == null ? 0 : str5.hashCode();
        Integer num2 = this.securityIdSource;
        int iHashCode7 = num2 == null ? 0 : num2.hashCode();
        List<Integer> list = this.rptSeqs;
        int iHashCode8 = list == null ? 0 : list.hashCode();
        Double d = this.lastPrice;
        int iHashCode9 = d == null ? 0 : d.hashCode();
        Double d2 = this.lastQty;
        int iHashCode10 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.netChange;
        int iHashCode11 = d3 == null ? 0 : d3.hashCode();
        String str6 = this.tradeDate;
        int iHashCode12 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.tradeTime;
        int iHashCode13 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.status;
        int iHashCode14 = str8 == null ? 0 : str8.hashCode();
        Double d4 = this.open;
        int iHashCode15 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.high;
        int iHashCode16 = d5 == null ? 0 : d5.hashCode();
        Double d6 = this.low;
        int iHashCode17 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.close;
        int iHashCode18 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.bestBuyPrice;
        int iHashCode19 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.bestBuyQty;
        int iHashCode20 = d9 == null ? 0 : d9.hashCode();
        Double d10 = this.bestSellPrice;
        int iHashCode21 = d10 == null ? 0 : d10.hashCode();
        Double d11 = this.bestSellQty;
        int iHashCode22 = d11 == null ? 0 : d11.hashCode();
        Double d12 = this.vwap;
        int iHashCode23 = d12 == null ? 0 : d12.hashCode();
        Double d13 = this.tradeVolume;
        int iHashCode24 = d13 == null ? 0 : d13.hashCode();
        Double d14 = this.financialVolume;
        int iHashCode25 = d14 == null ? 0 : d14.hashCode();
        Double d15 = this.trades;
        int iHashCode26 = d15 == null ? 0 : d15.hashCode();
        Double d16 = this.theoreticalOpeningPrice;
        int iHashCode27 = d16 == null ? 0 : d16.hashCode();
        Double d17 = this.theoreticalOpeningQty;
        int iHashCode28 = d17 == null ? 0 : d17.hashCode();
        Double d18 = this.previousClosingPrice;
        int iHashCode29 = d18 == null ? 0 : d18.hashCode();
        String str9 = this.previousClosingDate;
        int iHashCode30 = str9 == null ? 0 : str9.hashCode();
        Double d19 = this.imbalanceQty;
        int iHashCode31 = d19 == null ? 0 : d19.hashCode();
        String str10 = this.tradeCondition;
        int iHashCode32 = str10 == null ? 0 : str10.hashCode();
        String str11 = this.openingTradingTime;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + iHashCode26) * 31) + iHashCode27) * 31) + iHashCode28) * 31) + iHashCode29) * 31) + iHashCode30) * 31) + iHashCode31) * 31) + iHashCode32) * 31) + (str11 != null ? str11.hashCode() : 0);
    }

    public final Double getVwap() {
        return this.vwap;
    }

    public final Double getTrades() {
        return this.trades;
    }

    public final Double getTradeVolume() {
        return this.tradeVolume;
    }

    public final String getTradeTime() {
        return this.tradeTime;
    }

    public final String getTradeDate() {
        return this.tradeDate;
    }

    public final String getTradeCondition() {
        return this.tradeCondition;
    }

    public final String getTickDirection() {
        return this.tickDirection;
    }

    public final Double getTheoreticalOpeningQty() {
        return this.theoreticalOpeningQty;
    }

    public final Double getTheoreticalOpeningPrice() {
        return this.theoreticalOpeningPrice;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSendingTime() {
        return this.sendingTime;
    }

    public final Integer getSecurityIdSource() {
        return this.securityIdSource;
    }

    public final String getSecurityId() {
        return this.securityId;
    }

    public final String getSecurityExchange() {
        return this.securityExchange;
    }

    public final List<Integer> getRptSeqs() {
        return this.rptSeqs;
    }

    public final Double getPreviousClosingPrice() {
        return this.previousClosingPrice;
    }

    public final String getPreviousClosingDate() {
        return this.previousClosingDate;
    }

    public final String getOpeningTradingTime() {
        return this.openingTradingTime;
    }

    public final Double getOpen() {
        return this.open;
    }

    public final Double getNetChange() {
        return this.netChange;
    }

    public final Integer getMsgSeqNum() {
        return this.msgSeqNum;
    }

    public final Double getLow() {
        return this.low;
    }

    public final Double getLastQty() {
        return this.lastQty;
    }

    public final Double getLastPrice() {
        return this.lastPrice;
    }

    public final Double getImbalanceQty() {
        return this.imbalanceQty;
    }

    public final Double getHigh() {
        return this.high;
    }

    public final Double getFinancialVolume() {
        return this.financialVolume;
    }

    public final Double getClose() {
        return this.close;
    }

    public final Double getBestSellQty() {
        return this.bestSellQty;
    }

    public final Double getBestSellPrice() {
        return this.bestSellPrice;
    }

    public final Double getBestBuyQty() {
        return this.bestBuyQty;
    }

    public final Double getBestBuyPrice() {
        return this.bestBuyPrice;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuoteResponse)) {
            return false;
        }
        QuoteResponse quoteResponse = (QuoteResponse) other;
        return Intrinsics.areEqual(this.msgSeqNum, quoteResponse.msgSeqNum) && Intrinsics.areEqual(this.sendingTime, quoteResponse.sendingTime) && Intrinsics.areEqual(this.symbol, quoteResponse.symbol) && Intrinsics.areEqual(this.securityExchange, quoteResponse.securityExchange) && Intrinsics.areEqual(this.securityId, quoteResponse.securityId) && Intrinsics.areEqual(this.tickDirection, quoteResponse.tickDirection) && Intrinsics.areEqual(this.securityIdSource, quoteResponse.securityIdSource) && Intrinsics.areEqual(this.rptSeqs, quoteResponse.rptSeqs) && Intrinsics.areEqual((Object) this.lastPrice, (Object) quoteResponse.lastPrice) && Intrinsics.areEqual((Object) this.lastQty, (Object) quoteResponse.lastQty) && Intrinsics.areEqual((Object) this.netChange, (Object) quoteResponse.netChange) && Intrinsics.areEqual(this.tradeDate, quoteResponse.tradeDate) && Intrinsics.areEqual(this.tradeTime, quoteResponse.tradeTime) && Intrinsics.areEqual(this.status, quoteResponse.status) && Intrinsics.areEqual((Object) this.open, (Object) quoteResponse.open) && Intrinsics.areEqual((Object) this.high, (Object) quoteResponse.high) && Intrinsics.areEqual((Object) this.low, (Object) quoteResponse.low) && Intrinsics.areEqual((Object) this.close, (Object) quoteResponse.close) && Intrinsics.areEqual((Object) this.bestBuyPrice, (Object) quoteResponse.bestBuyPrice) && Intrinsics.areEqual((Object) this.bestBuyQty, (Object) quoteResponse.bestBuyQty) && Intrinsics.areEqual((Object) this.bestSellPrice, (Object) quoteResponse.bestSellPrice) && Intrinsics.areEqual((Object) this.bestSellQty, (Object) quoteResponse.bestSellQty) && Intrinsics.areEqual((Object) this.vwap, (Object) quoteResponse.vwap) && Intrinsics.areEqual((Object) this.tradeVolume, (Object) quoteResponse.tradeVolume) && Intrinsics.areEqual((Object) this.financialVolume, (Object) quoteResponse.financialVolume) && Intrinsics.areEqual((Object) this.trades, (Object) quoteResponse.trades) && Intrinsics.areEqual((Object) this.theoreticalOpeningPrice, (Object) quoteResponse.theoreticalOpeningPrice) && Intrinsics.areEqual((Object) this.theoreticalOpeningQty, (Object) quoteResponse.theoreticalOpeningQty) && Intrinsics.areEqual((Object) this.previousClosingPrice, (Object) quoteResponse.previousClosingPrice) && Intrinsics.areEqual(this.previousClosingDate, quoteResponse.previousClosingDate) && Intrinsics.areEqual((Object) this.imbalanceQty, (Object) quoteResponse.imbalanceQty) && Intrinsics.areEqual(this.tradeCondition, quoteResponse.tradeCondition) && Intrinsics.areEqual(this.openingTradingTime, quoteResponse.openingTradingTime);
    }

    public final QuoteResponse copy(Integer msgSeqNum, String sendingTime, String symbol, String securityExchange, String securityId, String tickDirection, Integer securityIdSource, List<Integer> rptSeqs, Double lastPrice, Double lastQty, Double netChange, String tradeDate, String tradeTime, String status, Double open, Double high, Double low, Double close, Double bestBuyPrice, Double bestBuyQty, Double bestSellPrice, Double bestSellQty, Double vwap, Double tradeVolume, Double financialVolume, Double trades, Double theoreticalOpeningPrice, Double theoreticalOpeningQty, Double previousClosingPrice, String previousClosingDate, Double imbalanceQty, String tradeCondition, String openingTradingTime) {
        return new QuoteResponse(msgSeqNum, sendingTime, symbol, securityExchange, securityId, tickDirection, securityIdSource, rptSeqs, lastPrice, lastQty, netChange, tradeDate, tradeTime, status, open, high, low, close, bestBuyPrice, bestBuyQty, bestSellPrice, bestSellQty, vwap, tradeVolume, financialVolume, trades, theoreticalOpeningPrice, theoreticalOpeningQty, previousClosingPrice, previousClosingDate, imbalanceQty, tradeCondition, openingTradingTime);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getLastPrice() {
        return this.lastPrice;
    }

    public final List<Integer> component8() {
        return this.rptSeqs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSecurityIdSource() {
        return this.securityIdSource;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTickDirection() {
        return this.tickDirection;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSecurityId() {
        return this.securityId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecurityExchange() {
        return this.securityExchange;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getOpeningTradingTime() {
        return this.openingTradingTime;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getTradeCondition() {
        return this.tradeCondition;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Double getImbalanceQty() {
        return this.imbalanceQty;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getPreviousClosingDate() {
        return this.previousClosingDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Double getPreviousClosingPrice() {
        return this.previousClosingPrice;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Double getTheoreticalOpeningQty() {
        return this.theoreticalOpeningQty;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Double getTheoreticalOpeningPrice() {
        return this.theoreticalOpeningPrice;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Double getTrades() {
        return this.trades;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Double getFinancialVolume() {
        return this.financialVolume;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Double getTradeVolume() {
        return this.tradeVolume;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Double getVwap() {
        return this.vwap;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Double getBestSellQty() {
        return this.bestSellQty;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Double getBestSellPrice() {
        return this.bestSellPrice;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getBestBuyQty() {
        return this.bestBuyQty;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSendingTime() {
        return this.sendingTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Double getBestBuyPrice() {
        return this.bestBuyPrice;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Double getClose() {
        return this.close;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Double getLow() {
        return this.low;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getHigh() {
        return this.high;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Double getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTradeTime() {
        return this.tradeTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTradeDate() {
        return this.tradeDate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getNetChange() {
        return this.netChange;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getLastQty() {
        return this.lastQty;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMsgSeqNum() {
        return this.msgSeqNum;
    }

    public QuoteResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 1, null);
    }
}
