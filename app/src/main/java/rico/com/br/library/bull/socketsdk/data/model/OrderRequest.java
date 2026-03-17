package rico.com.br.library.bull.socketsdk.data.model;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.OrderRequest;
import rico.com.br.library.bull.socketsdk.domain.TypeOrderEnum;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b]\b\u0086\b\u0018\u0000 }2\u00020\u0001:\u0001}Bù\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b/\u0010.J\u0012\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b0\u0010.J\u0012\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b1\u0010.J\u0012\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b2\u0010.J\u0012\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b3\u0010.J\u0012\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b4\u0010.J\u0012\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b5\u0010.J\u0012\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b6\u0010.J\u0012\u00107\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b;\u0010.J\u0010\u0010<\u001a\u00020\u0019HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bB\u0010(J\u0012\u0010C\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bE\u0010DJ\u008a\u0002\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 HÆ\u0001¢\u0006\u0004\bF\u0010GJ\u001a\u0010I\u001a\u00020 2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bK\u0010&J\u0010\u0010L\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bL\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010M\u001a\u0004\bN\u0010&R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010O\u001a\u0004\bP\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010Q\u001a\u0004\bR\u0010*R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010S\u001a\u0004\bT\u0010,R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010U\u001a\u0004\bV\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010U\u001a\u0004\bW\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010U\u001a\u0004\bX\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010U\u001a\u0004\bY\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010U\u001a\u0004\bZ\u0010.R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010U\u001a\u0004\b[\u0010.R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010U\u001a\u0004\b\\\u0010.R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010U\u001a\u0004\b]\u0010.R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\b^\u0010.R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010_\u001a\u0004\b`\u00108R\"\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010a\u001a\u0004\bb\u0010:\"\u0004\bc\u0010dR$\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010U\u001a\u0004\be\u0010.\"\u0004\bf\u0010gR\"\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010h\u001a\u0004\bi\u0010=\"\u0004\bj\u0010kR\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010l\u001a\u0004\bm\u0010?\"\u0004\bn\u0010oR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010p\u001a\u0004\bq\u0010A\"\u0004\br\u0010sR$\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010O\u001a\u0004\bt\u0010(\"\u0004\bu\u0010vR$\u0010!\u001a\u0004\u0018\u00010 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010w\u001a\u0004\bx\u0010D\"\u0004\by\u0010zR$\u0010\"\u001a\u0004\u0018\u00010 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010w\u001a\u0004\b{\u0010D\"\u0004\b|\u0010z"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "", "", "clientCode", "", "stock", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "orderTicket", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "typeStop", "", "entryLimitPrice", "entryTriggerPrice", "stopLimitPrice", "stopTriggerPrice", "reductionLimitPrice", "reductionTriggerPrice", "objectiveLimitPrice", "objectiveTriggerPrice", "reductionQuantity", "Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "executionType", "Lrico/com/br/library/bull/socketsdk/data/model/Side;", "side", FirebaseAnalytics.Param.QUANTITY, "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "timeInForce", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "module", "Ljava/util/Date;", "validityDateUnix", "componentId", "", "skipCheckAuthorizerSuitability", "customByPassIntention", "<init>", "(ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;Lrico/com/br/library/bull/socketsdk/data/model/Side;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "component4", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "component5", "()Ljava/lang/Double;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "component15", "()Lrico/com/br/library/bull/socketsdk/data/model/Side;", "component16", "component17", "()Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "component18", "()Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "component19", "()Ljava/util/Date;", "component20", "component21", "()Ljava/lang/Boolean;", "component22", "copy", "(ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;Lrico/com/br/library/bull/socketsdk/data/model/Side;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getClientCode", "Ljava/lang/String;", "getStock", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "getOrderTicket", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "getTypeStop", "Ljava/lang/Double;", "getEntryLimitPrice", "getEntryTriggerPrice", "getStopLimitPrice", "getStopTriggerPrice", "getReductionLimitPrice", "getReductionTriggerPrice", "getObjectiveLimitPrice", "getObjectiveTriggerPrice", "getReductionQuantity", "Lrico/com/br/library/bull/socketsdk/data/model/StrategyExecution;", "getExecutionType", "Lrico/com/br/library/bull/socketsdk/data/model/Side;", "getSide", "setSide", "(Lrico/com/br/library/bull/socketsdk/data/model/Side;)V", "getQuantity", "setQuantity", "(Ljava/lang/Double;)V", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;", "getTimeInForce", "setTimeInForce", "(Lrico/com/br/library/bull/socketsdk/data/model/OrderTimeInForce;)V", "Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;", "getModule", "setModule", "(Lrico/com/br/library/bull/socketsdk/data/model/TradeModule;)V", "Ljava/util/Date;", "getValidityDateUnix", "setValidityDateUnix", "(Ljava/util/Date;)V", "getComponentId", "setComponentId", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getSkipCheckAuthorizerSuitability", "setSkipCheckAuthorizerSuitability", "(Ljava/lang/Boolean;)V", "getCustomByPassIntention", "setCustomByPassIntention", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrderRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int clientCode;
    private String componentId;
    private Boolean customByPassIntention;
    private final Double entryLimitPrice;
    private final Double entryTriggerPrice;
    private final StrategyExecution executionType;
    private TradeModule module;
    private final Double objectiveLimitPrice;
    private final Double objectiveTriggerPrice;
    private final OrderTicket orderTicket;
    private Double quantity;
    private final Double reductionLimitPrice;
    private final Double reductionQuantity;
    private final Double reductionTriggerPrice;
    private Side side;
    private Boolean skipCheckAuthorizerSuitability;
    private final String stock;
    private final Double stopLimitPrice;
    private final Double stopTriggerPrice;
    private OrderTimeInForce timeInForce;
    private final TypeStop typeStop;
    private Date validityDateUnix;

    public OrderRequest(int i, String str, OrderTicket orderTicket, TypeStop typeStop, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, StrategyExecution strategyExecution, Side side, Double d10, OrderTimeInForce orderTimeInForce, TradeModule tradeModule, Date date, String str2, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(orderTicket, "");
        Intrinsics.checkNotNullParameter(typeStop, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        Intrinsics.checkNotNullParameter(tradeModule, "");
        this.clientCode = i;
        this.stock = str;
        this.orderTicket = orderTicket;
        this.typeStop = typeStop;
        this.entryLimitPrice = d;
        this.entryTriggerPrice = d2;
        this.stopLimitPrice = d3;
        this.stopTriggerPrice = d4;
        this.reductionLimitPrice = d5;
        this.reductionTriggerPrice = d6;
        this.objectiveLimitPrice = d7;
        this.objectiveTriggerPrice = d8;
        this.reductionQuantity = d9;
        this.executionType = strategyExecution;
        this.side = side;
        this.quantity = d10;
        this.timeInForce = orderTimeInForce;
        this.module = tradeModule;
        this.validityDateUnix = date;
        this.componentId = str2;
        this.skipCheckAuthorizerSuitability = bool;
        this.customByPassIntention = bool2;
    }

    public /* synthetic */ OrderRequest(int i, String str, OrderTicket orderTicket, TypeStop typeStop, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, StrategyExecution strategyExecution, Side side, Double d10, OrderTimeInForce orderTimeInForce, TradeModule tradeModule, Date date, String str2, Boolean bool, Boolean bool2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, orderTicket, typeStop, (i2 & 16) != 0 ? null : d, (i2 & 32) != 0 ? null : d2, (i2 & 64) != 0 ? null : d3, (i2 & 128) != 0 ? null : d4, (i2 & 256) != 0 ? null : d5, (i2 & 512) != 0 ? null : d6, (i2 & 1024) != 0 ? null : d7, (i2 & 2048) != 0 ? null : d8, (i2 & 4096) != 0 ? null : d9, (i2 & 8192) != 0 ? null : strategyExecution, (i2 & 16384) != 0 ? Side.BUY : side, (32768 & i2) != 0 ? null : d10, (65536 & i2) != 0 ? OrderTimeInForce.DAY : orderTimeInForce, (131072 & i2) != 0 ? TradeModule.SWING_TRADE : tradeModule, (262144 & i2) != 0 ? null : date, (524288 & i2) != 0 ? null : str2, (1048576 & i2) != 0 ? Boolean.FALSE : bool, (i2 & 2097152) != 0 ? Boolean.FALSE : bool2);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\\\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0017\u0010\u0018Jl\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u008a\u0001\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u001e\u0010\u001f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest$Companion;", "", "<init>", "()V", "", "clientCode", "", "stock", "", "entryLimitPrice", "Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;", "componentId", "Lkotlin/Function1;", "Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "", "Lkotlin/ExtensionFunctionType;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "regular", "(ILjava/lang/String;DLrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;Lkotlin/jvm/functions/Function1;)Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;", "typeStop", "stopLimitPrice", "stopTriggerPrice", "stopStart", "(ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;DDLrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;Lkotlin/jvm/functions/Function1;)Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "objectiveLimitPrice", "objectiveTriggerPrice", "stopStartGain", "(ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;DDDDLrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;Lkotlin/jvm/functions/Function1;)Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "entryTriggerPrice", "strategy", "(ILjava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/TypeStop;DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;Lkotlin/jvm/functions/Function1;)Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderRequest regular$default(Companion companion, int i, String str, double d, TypeOrderEnum typeOrderEnum, Function1 function1, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                typeOrderEnum = null;
            }
            TypeOrderEnum typeOrderEnum2 = typeOrderEnum;
            if ((i2 & 16) != 0) {
                function1 = new Function1() { // from class: rico.com.br.library.bull.socketsdk.data.model.OrderRequest$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OrderRequest.Companion.regular$lambda$0((OrderRequest) obj2);
                    }
                };
            }
            return companion.regular(i, str, d, typeOrderEnum2, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit regular$lambda$0(OrderRequest orderRequest) {
            Intrinsics.checkNotNullParameter(orderRequest, "");
            return Unit.INSTANCE;
        }

        public final OrderRequest regular(int clientCode, String stock, double entryLimitPrice, TypeOrderEnum componentId, Function1<? super OrderRequest, Unit> build) {
            Intrinsics.checkNotNullParameter(stock, "");
            Intrinsics.checkNotNullParameter(build, "");
            TypeStop typeStop = TypeStop.NONE;
            OrderRequest orderRequest = new OrderRequest(clientCode, stock, OrderTicket.REGULAR, typeStop, Double.valueOf(entryLimitPrice), null, null, null, null, null, null, null, null, null, null, null, null, null, null, componentId != null ? componentId.IsEnabledMessage : null, null, null, 3669984, null);
            build.invoke(orderRequest);
            return orderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit stopStart$lambda$2(OrderRequest orderRequest) {
            Intrinsics.checkNotNullParameter(orderRequest, "");
            return Unit.INSTANCE;
        }

        public final OrderRequest stopStart(int clientCode, String stock, TypeStop typeStop, double stopLimitPrice, double stopTriggerPrice, TypeOrderEnum componentId, Function1<? super OrderRequest, Unit> build) {
            Intrinsics.checkNotNullParameter(stock, "");
            Intrinsics.checkNotNullParameter(typeStop, "");
            Intrinsics.checkNotNullParameter(build, "");
            OrderRequest orderRequest = new OrderRequest(clientCode, stock, OrderTicket.STOP_START, typeStop, null, null, Double.valueOf(stopLimitPrice), Double.valueOf(stopTriggerPrice), null, null, null, null, null, null, null, null, null, null, null, componentId != null ? componentId.IsEnabledMessage : null, null, null, 3669808, null);
            build.invoke(orderRequest);
            return orderRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit stopStartGain$lambda$4(OrderRequest orderRequest) {
            Intrinsics.checkNotNullParameter(orderRequest, "");
            return Unit.INSTANCE;
        }

        public final OrderRequest stopStartGain(int clientCode, String stock, TypeStop typeStop, double stopLimitPrice, double stopTriggerPrice, double objectiveLimitPrice, double objectiveTriggerPrice, TypeOrderEnum componentId, Function1<? super OrderRequest, Unit> build) {
            Intrinsics.checkNotNullParameter(stock, "");
            Intrinsics.checkNotNullParameter(typeStop, "");
            Intrinsics.checkNotNullParameter(build, "");
            OrderRequest orderRequest = new OrderRequest(clientCode, stock, OrderTicket.STOP_START_GAIN, typeStop, null, null, Double.valueOf(stopLimitPrice), Double.valueOf(stopTriggerPrice), null, null, Double.valueOf(objectiveLimitPrice), Double.valueOf(objectiveTriggerPrice), null, null, null, null, null, null, null, componentId != null ? componentId.IsEnabledMessage : null, null, null, 3666736, null);
            build.invoke(orderRequest);
            return orderRequest;
        }

        public final OrderRequest strategy(int clientCode, String stock, TypeStop typeStop, double entryLimitPrice, double entryTriggerPrice, Double stopLimitPrice, Double stopTriggerPrice, Double objectiveLimitPrice, Double objectiveTriggerPrice, TypeOrderEnum componentId, Function1<? super OrderRequest, Unit> build) {
            Intrinsics.checkNotNullParameter(stock, "");
            Intrinsics.checkNotNullParameter(typeStop, "");
            Intrinsics.checkNotNullParameter(build, "");
            OrderRequest orderRequest = new OrderRequest(clientCode, stock, OrderTicket.STRATEGIC, typeStop, Double.valueOf(entryLimitPrice), Double.valueOf(entryTriggerPrice), stopLimitPrice, stopTriggerPrice, null, null, objectiveLimitPrice, objectiveTriggerPrice, null, null, null, null, null, null, null, componentId != null ? componentId.IsEnabledMessage : null, null, null, 3666688, null);
            build.invoke(orderRequest);
            return orderRequest;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = this.clientCode;
        String str = this.stock;
        OrderTicket orderTicket = this.orderTicket;
        TypeStop typeStop = this.typeStop;
        Double d = this.entryLimitPrice;
        Double d2 = this.entryTriggerPrice;
        Double d3 = this.stopLimitPrice;
        Double d4 = this.stopTriggerPrice;
        Double d5 = this.reductionLimitPrice;
        Double d6 = this.reductionTriggerPrice;
        Double d7 = this.objectiveLimitPrice;
        Double d8 = this.objectiveTriggerPrice;
        Double d9 = this.reductionQuantity;
        StrategyExecution strategyExecution = this.executionType;
        Side side = this.side;
        Double d10 = this.quantity;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        TradeModule tradeModule = this.module;
        Date date = this.validityDateUnix;
        String str2 = this.componentId;
        Boolean bool = this.skipCheckAuthorizerSuitability;
        Boolean bool2 = this.customByPassIntention;
        StringBuilder sb = new StringBuilder("OrderRequest(clientCode=");
        sb.append(i);
        sb.append(", stock=");
        sb.append(str);
        sb.append(", orderTicket=");
        sb.append(orderTicket);
        sb.append(", typeStop=");
        sb.append(typeStop);
        sb.append(", entryLimitPrice=");
        sb.append(d);
        sb.append(", entryTriggerPrice=");
        sb.append(d2);
        sb.append(", stopLimitPrice=");
        sb.append(d3);
        sb.append(", stopTriggerPrice=");
        sb.append(d4);
        sb.append(", reductionLimitPrice=");
        sb.append(d5);
        sb.append(", reductionTriggerPrice=");
        sb.append(d6);
        sb.append(", objectiveLimitPrice=");
        sb.append(d7);
        sb.append(", objectiveTriggerPrice=");
        sb.append(d8);
        sb.append(", reductionQuantity=");
        sb.append(d9);
        sb.append(", executionType=");
        sb.append(strategyExecution);
        sb.append(", side=");
        sb.append(side);
        sb.append(", quantity=");
        sb.append(d10);
        sb.append(", timeInForce=");
        sb.append(orderTimeInForce);
        sb.append(", module=");
        sb.append(tradeModule);
        sb.append(", validityDateUnix=");
        sb.append(date);
        sb.append(", componentId=");
        sb.append(str2);
        sb.append(", skipCheckAuthorizerSuitability=");
        sb.append(bool);
        sb.append(", customByPassIntention=");
        sb.append(bool2);
        sb.append(")");
        return sb.toString();
    }

    public final void setValidityDateUnix(Date date) {
        this.validityDateUnix = date;
    }

    public final void setTimeInForce(OrderTimeInForce orderTimeInForce) {
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        this.timeInForce = orderTimeInForce;
    }

    public final void setSkipCheckAuthorizerSuitability(Boolean bool) {
        this.skipCheckAuthorizerSuitability = bool;
    }

    public final void setSide(Side side) {
        Intrinsics.checkNotNullParameter(side, "");
        this.side = side;
    }

    public final void setQuantity(Double d) {
        this.quantity = d;
    }

    public final void setModule(TradeModule tradeModule) {
        Intrinsics.checkNotNullParameter(tradeModule, "");
        this.module = tradeModule;
    }

    public final void setCustomByPassIntention(Boolean bool) {
        this.customByPassIntention = bool;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final int hashCode() {
        int i = this.clientCode;
        int iHashCode = this.stock.hashCode();
        int iHashCode2 = this.orderTicket.hashCode();
        int iHashCode3 = this.typeStop.hashCode();
        Double d = this.entryLimitPrice;
        int iHashCode4 = d == null ? 0 : d.hashCode();
        Double d2 = this.entryTriggerPrice;
        int iHashCode5 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.stopLimitPrice;
        int iHashCode6 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.stopTriggerPrice;
        int iHashCode7 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.reductionLimitPrice;
        int iHashCode8 = d5 == null ? 0 : d5.hashCode();
        Double d6 = this.reductionTriggerPrice;
        int iHashCode9 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.objectiveLimitPrice;
        int iHashCode10 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.objectiveTriggerPrice;
        int iHashCode11 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.reductionQuantity;
        int iHashCode12 = d9 == null ? 0 : d9.hashCode();
        StrategyExecution strategyExecution = this.executionType;
        int iHashCode13 = strategyExecution == null ? 0 : strategyExecution.hashCode();
        int iHashCode14 = this.side.hashCode();
        Double d10 = this.quantity;
        int iHashCode15 = d10 == null ? 0 : d10.hashCode();
        int iHashCode16 = this.timeInForce.hashCode();
        int iHashCode17 = this.module.hashCode();
        Date date = this.validityDateUnix;
        int iHashCode18 = date == null ? 0 : date.hashCode();
        String str = this.componentId;
        int iHashCode19 = str == null ? 0 : str.hashCode();
        Boolean bool = this.skipCheckAuthorizerSuitability;
        int iHashCode20 = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.customByPassIntention;
        return (((((((((((((((((((((((((((((((((((((((((i * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Date getValidityDateUnix() {
        return this.validityDateUnix;
    }

    public final TypeStop getTypeStop() {
        return this.typeStop;
    }

    public final OrderTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final Double getStopTriggerPrice() {
        return this.stopTriggerPrice;
    }

    public final Double getStopLimitPrice() {
        return this.stopLimitPrice;
    }

    public final String getStock() {
        return this.stock;
    }

    public final Boolean getSkipCheckAuthorizerSuitability() {
        return this.skipCheckAuthorizerSuitability;
    }

    public final Side getSide() {
        return this.side;
    }

    public final Double getReductionTriggerPrice() {
        return this.reductionTriggerPrice;
    }

    public final Double getReductionQuantity() {
        return this.reductionQuantity;
    }

    public final Double getReductionLimitPrice() {
        return this.reductionLimitPrice;
    }

    public final Double getQuantity() {
        return this.quantity;
    }

    public final OrderTicket getOrderTicket() {
        return this.orderTicket;
    }

    public final Double getObjectiveTriggerPrice() {
        return this.objectiveTriggerPrice;
    }

    public final Double getObjectiveLimitPrice() {
        return this.objectiveLimitPrice;
    }

    public final TradeModule getModule() {
        return this.module;
    }

    public final StrategyExecution getExecutionType() {
        return this.executionType;
    }

    public final Double getEntryTriggerPrice() {
        return this.entryTriggerPrice;
    }

    public final Double getEntryLimitPrice() {
        return this.entryLimitPrice;
    }

    public final Boolean getCustomByPassIntention() {
        return this.customByPassIntention;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final int getClientCode() {
        return this.clientCode;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderRequest)) {
            return false;
        }
        OrderRequest orderRequest = (OrderRequest) other;
        return this.clientCode == orderRequest.clientCode && Intrinsics.areEqual(this.stock, orderRequest.stock) && this.orderTicket == orderRequest.orderTicket && this.typeStop == orderRequest.typeStop && Intrinsics.areEqual((Object) this.entryLimitPrice, (Object) orderRequest.entryLimitPrice) && Intrinsics.areEqual((Object) this.entryTriggerPrice, (Object) orderRequest.entryTriggerPrice) && Intrinsics.areEqual((Object) this.stopLimitPrice, (Object) orderRequest.stopLimitPrice) && Intrinsics.areEqual((Object) this.stopTriggerPrice, (Object) orderRequest.stopTriggerPrice) && Intrinsics.areEqual((Object) this.reductionLimitPrice, (Object) orderRequest.reductionLimitPrice) && Intrinsics.areEqual((Object) this.reductionTriggerPrice, (Object) orderRequest.reductionTriggerPrice) && Intrinsics.areEqual((Object) this.objectiveLimitPrice, (Object) orderRequest.objectiveLimitPrice) && Intrinsics.areEqual((Object) this.objectiveTriggerPrice, (Object) orderRequest.objectiveTriggerPrice) && Intrinsics.areEqual((Object) this.reductionQuantity, (Object) orderRequest.reductionQuantity) && this.executionType == orderRequest.executionType && this.side == orderRequest.side && Intrinsics.areEqual((Object) this.quantity, (Object) orderRequest.quantity) && this.timeInForce == orderRequest.timeInForce && this.module == orderRequest.module && Intrinsics.areEqual(this.validityDateUnix, orderRequest.validityDateUnix) && Intrinsics.areEqual(this.componentId, orderRequest.componentId) && Intrinsics.areEqual(this.skipCheckAuthorizerSuitability, orderRequest.skipCheckAuthorizerSuitability) && Intrinsics.areEqual(this.customByPassIntention, orderRequest.customByPassIntention);
    }

    public final OrderRequest copy(int clientCode, String stock, OrderTicket orderTicket, TypeStop typeStop, Double entryLimitPrice, Double entryTriggerPrice, Double stopLimitPrice, Double stopTriggerPrice, Double reductionLimitPrice, Double reductionTriggerPrice, Double objectiveLimitPrice, Double objectiveTriggerPrice, Double reductionQuantity, StrategyExecution executionType, Side side, Double quantity, OrderTimeInForce timeInForce, TradeModule module, Date validityDateUnix, String componentId, Boolean skipCheckAuthorizerSuitability, Boolean customByPassIntention) {
        Intrinsics.checkNotNullParameter(stock, "");
        Intrinsics.checkNotNullParameter(orderTicket, "");
        Intrinsics.checkNotNullParameter(typeStop, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(timeInForce, "");
        Intrinsics.checkNotNullParameter(module, "");
        return new OrderRequest(clientCode, stock, orderTicket, typeStop, entryLimitPrice, entryTriggerPrice, stopLimitPrice, stopTriggerPrice, reductionLimitPrice, reductionTriggerPrice, objectiveLimitPrice, objectiveTriggerPrice, reductionQuantity, executionType, side, quantity, timeInForce, module, validityDateUnix, componentId, skipCheckAuthorizerSuitability, customByPassIntention);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getReductionLimitPrice() {
        return this.reductionLimitPrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getStopTriggerPrice() {
        return this.stopTriggerPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getStopLimitPrice() {
        return this.stopLimitPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getEntryTriggerPrice() {
        return this.entryTriggerPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getEntryLimitPrice() {
        return this.entryLimitPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TypeStop getTypeStop() {
        return this.typeStop;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrderTicket getOrderTicket() {
        return this.orderTicket;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Boolean getCustomByPassIntention() {
        return this.customByPassIntention;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getSkipCheckAuthorizerSuitability() {
        return this.skipCheckAuthorizerSuitability;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStock() {
        return this.stock;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Date getValidityDateUnix() {
        return this.validityDateUnix;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final TradeModule getModule() {
        return this.module;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final OrderTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Side getSide() {
        return this.side;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final StrategyExecution getExecutionType() {
        return this.executionType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getReductionQuantity() {
        return this.reductionQuantity;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getObjectiveTriggerPrice() {
        return this.objectiveTriggerPrice;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getObjectiveLimitPrice() {
        return this.objectiveLimitPrice;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getReductionTriggerPrice() {
        return this.reductionTriggerPrice;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getClientCode() {
        return this.clientCode;
    }
}
