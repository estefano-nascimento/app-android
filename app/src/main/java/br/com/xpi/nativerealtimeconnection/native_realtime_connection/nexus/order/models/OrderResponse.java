package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bQ\b\u0086\b\u0018\u0000 t2\u00020\u0001:\u0001tB¡\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u001b\u001a\u00020\r\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001d\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b,\u0010+J\u0012\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b/\u0010.J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010(J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010(J\u0010\u00102\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b2\u0010+J\u0012\u00103\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b5\u00104J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u0010(J\u0012\u00107\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b7\u00104J\u0012\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b8\u00104J\u0012\u00109\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b9\u00104J\u0010\u0010:\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b:\u0010+J\u0010\u0010;\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b;\u0010(J\u0012\u0010<\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b>\u0010=J\u0012\u0010?\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b?\u0010=J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b@\u0010(J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010(J\u0010\u0010B\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bB\u0010(J\u0012\u0010C\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010(J\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u0010(J\u0012\u0010G\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bG\u0010(J\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u0010(J\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010(J\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010(Jæ\u0002\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#HÆ\u0001¢\u0006\u0004\bK\u0010LJ\u001a\u0010N\u001a\u00020\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bP\u0010+J\u0010\u0010Q\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bQ\u0010(R\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010R\u001a\u0004\bS\u0010DR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010T\u001a\u0004\bU\u00104R\u001c\u0010 \u001a\u0004\u0018\u00010\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010V\u001a\u0004\bW\u0010=R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010V\u001a\u0004\bX\u0010=R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010V\u001a\u0004\bY\u0010=R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010Z\u001a\u0004\b[\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\\\u001a\u0004\b]\u0010.R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010Z\u001a\u0004\b^\u0010(R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010_\u001a\u0004\b`\u0010+R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\\\u001a\u0004\ba\u0010.R\u0014\u0010\u001b\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010_R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010T\u001a\u0004\bb\u00104R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010T\u001a\u0004\bc\u00104R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\bd\u0010(R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010Z\u001a\u0004\be\u0010(R\u001a\u0010\u001c\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010Z\u001a\u0004\bf\u0010(R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010T\u001a\u0004\bg\u00104R\u001a\u0010\u000f\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010_\u001a\u0004\bh\u0010+R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010Z\u001a\u0004\bi\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010Z\u001a\u0004\bj\u0010(R\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010_R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010ZR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010T\u001a\u0004\bk\u00104R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010Z\u001a\u0004\bl\u0010(R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010Z\u001a\u0004\bm\u0010(R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Z\u001a\u0004\bn\u0010(R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010Z\u001a\u0004\bo\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010Z\u001a\u0004\bp\u0010(R\u0016\u0010!\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010ZR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010Z\u001a\u0004\bq\u0010(R\u0011\u0010s\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\br\u0010("}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderResponse;", "", "", "clOrdId", "uniqueId", "orderId", "origClOrdID", "expireDate", "sendingTime", "recordTime", "transactTime", "tradeDate", "statusId", "", "internalStatus", FirebaseAnalytics.Param.QUANTITY, "cumQuantity", "leavesQuantity", "timeInForce", "symbol", "sideId", "", FirebaseAnalytics.Param.PRICE, "averagePrice", "stopPrice", "objectiveLimitPrice", "objectiveTriggerPrice", "moduleId", "platform", "", "canResend", "canModify", "canCancel", "typeId", "text", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/AuthorizerInfoResponse;", "authorizerInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/AuthorizerInfoResponse;)V", "component1", "()Ljava/lang/String;", "component10", "component11", "()I", "component12", "component13", "()Ljava/lang/Integer;", "component14", "component15", "component16", "component17", "component18", "()Ljava/lang/Double;", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "()Ljava/lang/Boolean;", "component26", "component27", "component28", "component29", "component3", "component30", "()Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/AuthorizerInfoResponse;", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/AuthorizerInfoResponse;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/AuthorizerInfoResponse;", "getAuthorizerInfo", "Ljava/lang/Double;", "getAveragePrice", "Ljava/lang/Boolean;", "getCanCancel", "getCanModify", "getCanResend", "Ljava/lang/String;", "getClOrdId", "Ljava/lang/Integer;", "getCumQuantity", "getExpireDate", "I", "getInternalStatus", "getLeavesQuantity", "getObjectiveLimitPrice", "getObjectiveTriggerPrice", "getOrderId", "getOrigClOrdID", "getPlatform", "getPrice", "getQuantity", "getRecordTime", "getSendingTime", "getStopPrice", "getSymbol", "getText", "getTimeInForce", "getTradeDate", "getTransactTime", "getUniqueId", "getUniqueOrderId", "uniqueOrderId", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OrderResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("authorizerInfo")
    private final AuthorizerInfoResponse authorizerInfo;

    @SerializedName("averagePrice")
    private final Double averagePrice;

    @SerializedName("canCancel")
    private final Boolean canCancel;

    @SerializedName("canModify")
    private final Boolean canModify;

    @SerializedName("canResend")
    private final Boolean canResend;

    @SerializedName("clOrdId")
    private final String clOrdId;

    @SerializedName("cumQuantity")
    private final Integer cumQuantity;

    @SerializedName("expireDate")
    private final String expireDate;

    @SerializedName("internalStatus")
    private final int internalStatus;

    @SerializedName("leavesQuantity")
    private final Integer leavesQuantity;

    @SerializedName("module")
    private final int moduleId;

    @SerializedName("objectiveLimitPrice")
    private final Double objectiveLimitPrice;

    @SerializedName("objectiveTriggerPrice")
    private final Double objectiveTriggerPrice;

    @SerializedName("orderId")
    private final String orderId;

    @SerializedName("origClOrdID")
    private final String origClOrdID;

    @SerializedName("platform")
    private final String platform;

    @SerializedName(FirebaseAnalytics.Param.PRICE)
    private final Double price;

    @SerializedName(FirebaseAnalytics.Param.QUANTITY)
    private final int quantity;

    @SerializedName("recordTime")
    private final String recordTime;

    @SerializedName("sendingTime")
    private final String sendingTime;

    @SerializedName("side")
    private final int sideId;

    @SerializedName("status")
    private final String statusId;

    @SerializedName("stopPrice")
    private final Double stopPrice;

    @SerializedName("symbol")
    private final String symbol;

    @SerializedName("text")
    private final String text;

    @SerializedName("timeInForce")
    private final String timeInForce;

    @SerializedName("tradeDate")
    private final String tradeDate;

    @SerializedName("transactTime")
    private final String transactTime;

    @SerializedName("ordType")
    private final String typeId;

    @SerializedName("uniqueId")
    private final String uniqueId;

    public OrderResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, Integer num, Integer num2, String str11, String str12, int i3, Double d, Double d2, Double d3, Double d4, Double d5, int i4, String str13, Boolean bool, Boolean bool2, Boolean bool3, String str14, String str15, AuthorizerInfoResponse authorizerInfoResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str12, "");
        Intrinsics.checkNotNullParameter(str13, "");
        this.clOrdId = str;
        this.uniqueId = str2;
        this.orderId = str3;
        this.origClOrdID = str4;
        this.expireDate = str5;
        this.sendingTime = str6;
        this.recordTime = str7;
        this.transactTime = str8;
        this.tradeDate = str9;
        this.statusId = str10;
        this.internalStatus = i;
        this.quantity = i2;
        this.cumQuantity = num;
        this.leavesQuantity = num2;
        this.timeInForce = str11;
        this.symbol = str12;
        this.sideId = i3;
        this.price = d;
        this.averagePrice = d2;
        this.stopPrice = d3;
        this.objectiveLimitPrice = d4;
        this.objectiveTriggerPrice = d5;
        this.moduleId = i4;
        this.platform = str13;
        this.canResend = bool;
        this.canModify = bool2;
        this.canCancel = bool3;
        this.typeId = str14;
        this.text = str15;
        this.authorizerInfo = authorizerInfoResponse;
    }

    public final String getUniqueOrderId() {
        return Companion.IsEnabledMessageCompanion(this.orderId, this.clOrdId, this.internalStatus);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderResponse$Companion;", "", "<init>", "()V", "", "p0", "p1", "", "p2", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static String IsEnabledMessageCompanion(String p0, String p1, int p2) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p2 != 8 && p2 != 22) {
                return p0;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append('-');
            sb.append(p1);
            return sb.toString();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderResponse(clOrdId=");
        sb.append(this.clOrdId);
        sb.append(", uniqueId=");
        sb.append(this.uniqueId);
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(", origClOrdID=");
        sb.append(this.origClOrdID);
        sb.append(", expireDate=");
        sb.append(this.expireDate);
        sb.append(", sendingTime=");
        sb.append(this.sendingTime);
        sb.append(", recordTime=");
        sb.append(this.recordTime);
        sb.append(", transactTime=");
        sb.append(this.transactTime);
        sb.append(", tradeDate=");
        sb.append(this.tradeDate);
        sb.append(", statusId=");
        sb.append(this.statusId);
        sb.append(", internalStatus=");
        sb.append(this.internalStatus);
        sb.append(", quantity=");
        sb.append(this.quantity);
        sb.append(", cumQuantity=");
        sb.append(this.cumQuantity);
        sb.append(", leavesQuantity=");
        sb.append(this.leavesQuantity);
        sb.append(", timeInForce=");
        sb.append(this.timeInForce);
        sb.append(", symbol=");
        sb.append(this.symbol);
        sb.append(", sideId=");
        sb.append(this.sideId);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", averagePrice=");
        sb.append(this.averagePrice);
        sb.append(", stopPrice=");
        sb.append(this.stopPrice);
        sb.append(", objectiveLimitPrice=");
        sb.append(this.objectiveLimitPrice);
        sb.append(", objectiveTriggerPrice=");
        sb.append(this.objectiveTriggerPrice);
        sb.append(", moduleId=");
        sb.append(this.moduleId);
        sb.append(", platform=");
        sb.append(this.platform);
        sb.append(", canResend=");
        sb.append(this.canResend);
        sb.append(", canModify=");
        sb.append(this.canModify);
        sb.append(", canCancel=");
        sb.append(this.canCancel);
        sb.append(", typeId=");
        sb.append(this.typeId);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", authorizerInfo=");
        sb.append(this.authorizerInfo);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.clOrdId.hashCode();
        int iHashCode2 = this.uniqueId.hashCode();
        int iHashCode3 = this.orderId.hashCode();
        String str = this.origClOrdID;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.expireDate;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.sendingTime;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.recordTime;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.transactTime;
        int iHashCode8 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.tradeDate;
        int iHashCode9 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.statusId;
        int iHashCode10 = str7 == null ? 0 : str7.hashCode();
        int i = this.internalStatus;
        int i2 = this.quantity;
        Integer num = this.cumQuantity;
        int iHashCode11 = num == null ? 0 : num.hashCode();
        Integer num2 = this.leavesQuantity;
        int iHashCode12 = num2 == null ? 0 : num2.hashCode();
        String str8 = this.timeInForce;
        int iHashCode13 = str8 == null ? 0 : str8.hashCode();
        int iHashCode14 = this.symbol.hashCode();
        int i3 = this.sideId;
        Double d = this.price;
        int iHashCode15 = d == null ? 0 : d.hashCode();
        Double d2 = this.averagePrice;
        int iHashCode16 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.stopPrice;
        int iHashCode17 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.objectiveLimitPrice;
        int iHashCode18 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.objectiveTriggerPrice;
        int iHashCode19 = d5 == null ? 0 : d5.hashCode();
        int i4 = this.moduleId;
        int iHashCode20 = this.platform.hashCode();
        Boolean bool = this.canResend;
        int iHashCode21 = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.canModify;
        int iHashCode22 = bool2 == null ? 0 : bool2.hashCode();
        Boolean bool3 = this.canCancel;
        int iHashCode23 = bool3 == null ? 0 : bool3.hashCode();
        String str9 = this.typeId;
        int iHashCode24 = str9 == null ? 0 : str9.hashCode();
        String str10 = this.text;
        int iHashCode25 = str10 == null ? 0 : str10.hashCode();
        AuthorizerInfoResponse authorizerInfoResponse = this.authorizerInfo;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + i) * 31) + i2) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + i3) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + i4) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + (authorizerInfoResponse != null ? authorizerInfoResponse.hashCode() : 0);
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final String getTransactTime() {
        return this.transactTime;
    }

    public final String getTradeDate() {
        return this.tradeDate;
    }

    public final String getTimeInForce() {
        return this.timeInForce;
    }

    public final String getText() {
        return this.text;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final Double getStopPrice() {
        return this.stopPrice;
    }

    public final String getSendingTime() {
        return this.sendingTime;
    }

    public final String getRecordTime() {
        return this.recordTime;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getOrigClOrdID() {
        return this.origClOrdID;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final Double getObjectiveTriggerPrice() {
        return this.objectiveTriggerPrice;
    }

    public final Double getObjectiveLimitPrice() {
        return this.objectiveLimitPrice;
    }

    public final Integer getLeavesQuantity() {
        return this.leavesQuantity;
    }

    public final int getInternalStatus() {
        return this.internalStatus;
    }

    public final String getExpireDate() {
        return this.expireDate;
    }

    public final Integer getCumQuantity() {
        return this.cumQuantity;
    }

    public final String getClOrdId() {
        return this.clOrdId;
    }

    public final Boolean getCanResend() {
        return this.canResend;
    }

    public final Boolean getCanModify() {
        return this.canModify;
    }

    public final Boolean getCanCancel() {
        return this.canCancel;
    }

    public final Double getAveragePrice() {
        return this.averagePrice;
    }

    public final AuthorizerInfoResponse getAuthorizerInfo() {
        return this.authorizerInfo;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderResponse)) {
            return false;
        }
        OrderResponse orderResponse = (OrderResponse) other;
        return Intrinsics.areEqual(this.clOrdId, orderResponse.clOrdId) && Intrinsics.areEqual(this.uniqueId, orderResponse.uniqueId) && Intrinsics.areEqual(this.orderId, orderResponse.orderId) && Intrinsics.areEqual(this.origClOrdID, orderResponse.origClOrdID) && Intrinsics.areEqual(this.expireDate, orderResponse.expireDate) && Intrinsics.areEqual(this.sendingTime, orderResponse.sendingTime) && Intrinsics.areEqual(this.recordTime, orderResponse.recordTime) && Intrinsics.areEqual(this.transactTime, orderResponse.transactTime) && Intrinsics.areEqual(this.tradeDate, orderResponse.tradeDate) && Intrinsics.areEqual(this.statusId, orderResponse.statusId) && this.internalStatus == orderResponse.internalStatus && this.quantity == orderResponse.quantity && Intrinsics.areEqual(this.cumQuantity, orderResponse.cumQuantity) && Intrinsics.areEqual(this.leavesQuantity, orderResponse.leavesQuantity) && Intrinsics.areEqual(this.timeInForce, orderResponse.timeInForce) && Intrinsics.areEqual(this.symbol, orderResponse.symbol) && this.sideId == orderResponse.sideId && Intrinsics.areEqual((Object) this.price, (Object) orderResponse.price) && Intrinsics.areEqual((Object) this.averagePrice, (Object) orderResponse.averagePrice) && Intrinsics.areEqual((Object) this.stopPrice, (Object) orderResponse.stopPrice) && Intrinsics.areEqual((Object) this.objectiveLimitPrice, (Object) orderResponse.objectiveLimitPrice) && Intrinsics.areEqual((Object) this.objectiveTriggerPrice, (Object) orderResponse.objectiveTriggerPrice) && this.moduleId == orderResponse.moduleId && Intrinsics.areEqual(this.platform, orderResponse.platform) && Intrinsics.areEqual(this.canResend, orderResponse.canResend) && Intrinsics.areEqual(this.canModify, orderResponse.canModify) && Intrinsics.areEqual(this.canCancel, orderResponse.canCancel) && Intrinsics.areEqual(this.typeId, orderResponse.typeId) && Intrinsics.areEqual(this.text, orderResponse.text) && Intrinsics.areEqual(this.authorizerInfo, orderResponse.authorizerInfo);
    }

    public final OrderResponse copy(String clOrdId, String uniqueId, String orderId, String origClOrdID, String expireDate, String sendingTime, String recordTime, String transactTime, String tradeDate, String statusId, int internalStatus, int quantity, Integer cumQuantity, Integer leavesQuantity, String timeInForce, String symbol, int sideId, Double price, Double averagePrice, Double stopPrice, Double objectiveLimitPrice, Double objectiveTriggerPrice, int moduleId, String platform, Boolean canResend, Boolean canModify, Boolean canCancel, String typeId, String text, AuthorizerInfoResponse authorizerInfo) {
        Intrinsics.checkNotNullParameter(clOrdId, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(platform, "");
        return new OrderResponse(clOrdId, uniqueId, orderId, origClOrdID, expireDate, sendingTime, recordTime, transactTime, tradeDate, statusId, internalStatus, quantity, cumQuantity, leavesQuantity, timeInForce, symbol, sideId, price, averagePrice, stopPrice, objectiveLimitPrice, objectiveTriggerPrice, moduleId, platform, canResend, canModify, canCancel, typeId, text, authorizerInfo);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTradeDate() {
        return this.tradeDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTransactTime() {
        return this.transactTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRecordTime() {
        return this.recordTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSendingTime() {
        return this.sendingTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExpireDate() {
        return this.expireDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrigClOrdID() {
        return this.origClOrdID;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final AuthorizerInfoResponse getAuthorizerInfo() {
        return this.authorizerInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getCanCancel() {
        return this.canCancel;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Boolean getCanModify() {
        return this.canModify;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getCanResend() {
        return this.canResend;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Double getObjectiveTriggerPrice() {
        return this.objectiveTriggerPrice;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Double getObjectiveLimitPrice() {
        return this.objectiveLimitPrice;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getStopPrice() {
        return this.stopPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Double getAveragePrice() {
        return this.averagePrice;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTimeInForce() {
        return this.timeInForce;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getLeavesQuantity() {
        return this.leavesQuantity;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getCumQuantity() {
        return this.cumQuantity;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getInternalStatus() {
        return this.internalStatus;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClOrdId() {
        return this.clOrdId;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    private final String getTypeId() {
        return this.typeId;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    private final int getModuleId() {
        return this.moduleId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    private final int getSideId() {
        return this.sideId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final String getStatusId() {
        return this.statusId;
    }

    @JvmStatic
    public static final String buildVirtualUniqueOrderId(String str, String str2, int i) {
        return Companion.IsEnabledMessageCompanion(str, str2, i);
    }
}
