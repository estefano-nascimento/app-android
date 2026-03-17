package br.com.xpinc.stock.exchange.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001B«\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010,J\u0012\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b0\u0010,J\u0012\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b1\u0010,J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010)J\u0010\u00103\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b3\u0010)J\u0012\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b4\u0010,J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u0010)J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u0010)J\u0010\u00107\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b9\u0010)J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u0010)J\u0010\u0010;\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b;\u0010)J\u0010\u0010<\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b@\u0010=J\u0012\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bA\u0010,J\u0012\u0010B\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bF\u0010,J\u0012\u0010G\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bG\u0010EJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bH\u0010EJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010)J\u0012\u0010J\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bL\u0010CJÊ\u0002\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0016¢\u0006\u0004\bO\u0010=J\u001a\u0010S\u001a\u00020R2\b\u0010Q\u001a\u0004\u0018\u00010PHÖ\u0003¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\bU\u0010=J\u0010\u0010V\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bV\u0010)J\u001d\u0010[\u001a\u00020Z2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u0016¢\u0006\u0004\b[\u0010\\R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010]\u001a\u0004\b^\u0010)R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010]\u001a\u0004\b_\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010`\u001a\u0004\ba\u0010,R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010b\u001a\u0004\bc\u0010.R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010`\u001a\u0004\bd\u0010,R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010`\u001a\u0004\be\u0010,R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010`\u001a\u0004\bf\u0010,R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010]\u001a\u0004\bg\u0010)R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010]\u001a\u0004\bh\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010`\u001a\u0004\bi\u0010,R\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010]\u001a\u0004\bj\u0010)R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010]\u001a\u0004\bk\u0010)R\u001a\u0010\u0012\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010l\u001a\u0004\bm\u00108R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010]\u001a\u0004\bn\u0010)R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010]\u001a\u0004\bo\u0010)R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010]\u001a\u0004\bp\u0010)R\u001a\u0010\u0017\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010q\u001a\u0004\br\u0010=R\u001a\u0010\u0019\u001a\u00020\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010s\u001a\u0004\bt\u0010?R\u001a\u0010\u001a\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010q\u001a\u0004\bu\u0010=R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010`\u001a\u0004\bv\u0010,R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010w\u001a\u0004\bx\u0010CR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010y\u001a\u0004\bz\u0010ER\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010`\u001a\u0004\b{\u0010,R\u001c\u0010 \u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010y\u001a\u0004\b|\u0010ER\u001c\u0010!\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010y\u001a\u0004\b}\u0010ER\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010]\u001a\u0004\b~\u0010)R\u001d\u0010$\u001a\u0004\u0018\u00010#8\u0007X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010KR\u001d\u0010%\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\r\n\u0004\b%\u0010w\u001a\u0005\b\u0081\u0001\u0010C"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;", "Landroid/os/Parcelable;", "", "stock", "description", "", "minOrderQuantity", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "exchange", "contractMultiplier", "priceDivisor", "multiplier", "securityType", "asset", "minPriceIncrement", "id", "idSource", "Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;", "status", "exchangeStatus", "stockStatus", "securityExchange", "", "decimalPlaces", "Lbr/com/xpinc/stock/exchange/domain/model/StockType;", "shortSecurityType", "shortSecuritySubType", "strikePrice", "", "maturityDate", "updateAction", "currencyIndex", "putOrCall", "exerciseStyle", "underlyingSymbol", "Ljava/util/Date;", "maturityDateUnix", "lastUpdateUnix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/Exchange;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILbr/com/xpinc/stock/exchange/domain/model/StockType;ILjava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "()Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;", "component14", "component15", "component16", "component17", "()I", "component18", "()Lbr/com/xpinc/stock/exchange/domain/model/StockType;", "component19", "component20", "component21", "()Ljava/lang/Long;", "component22", "()Ljava/lang/Integer;", "component23", "component24", "component25", "component26", "component27", "()Ljava/util/Date;", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/Exchange;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILbr/com/xpinc/stock/exchange/domain/model/StockType;ILjava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Long;)Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getStock", "getDescription", "Ljava/lang/Double;", "getMinOrderQuantity", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "getExchange", "getContractMultiplier", "getPriceDivisor", "getMultiplier", "getSecurityType", "getAsset", "getMinPriceIncrement", "getId", "getIdSource", "Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;", "getStatus", "getExchangeStatus", "getStockStatus", "getSecurityExchange", "I", "getDecimalPlaces", "Lbr/com/xpinc/stock/exchange/domain/model/StockType;", "getShortSecurityType", "getShortSecuritySubType", "getStrikePrice", "Ljava/lang/Long;", "getMaturityDate", "Ljava/lang/Integer;", "getUpdateAction", "getCurrencyIndex", "getPutOrCall", "getExerciseStyle", "getUnderlyingSymbol", "Ljava/util/Date;", "getMaturityDateUnix", "getLastUpdateUnix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockDetail implements Parcelable {
    public static final Parcelable.Creator<StockDetail> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String asset;
    private final Double contractMultiplier;
    private final Double currencyIndex;
    private final int decimalPlaces;
    private final String description;
    private final Exchange exchange;
    private final String exchangeStatus;
    private final Integer exerciseStyle;
    private final String id;
    private final String idSource;
    private final Long lastUpdateUnix;
    private final Long maturityDate;
    private final Date maturityDateUnix;
    private final Double minOrderQuantity;
    private final Double minPriceIncrement;
    private final Double multiplier;
    private final Double priceDivisor;
    private final Integer putOrCall;
    private final String securityExchange;
    private final String securityType;
    private final int shortSecuritySubType;
    private final StockType shortSecurityType;
    private final StockStatus status;
    private final String stock;
    private final String stockStatus;
    private final Double strikePrice;
    private final String underlyingSymbol;
    private final Integer updateAction;

    public StockDetail(String str, String str2, Double d, Exchange exchange, Double d2, Double d3, Double d4, String str3, String str4, Double d5, String str5, String str6, StockStatus stockStatus, String str7, String str8, String str9, int i, StockType stockType, int i2, Double d6, Long l, Integer num, Double d7, Integer num2, Integer num3, String str10, Date date, Long l2) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(stockStatus, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        Intrinsics.checkNotNullParameter(str9, "");
        Intrinsics.checkNotNullParameter(stockType, "");
        this.stock = str;
        this.description = str2;
        this.minOrderQuantity = d;
        this.exchange = exchange;
        this.contractMultiplier = d2;
        this.priceDivisor = d3;
        this.multiplier = d4;
        this.securityType = str3;
        this.asset = str4;
        this.minPriceIncrement = d5;
        this.id = str5;
        this.idSource = str6;
        this.status = stockStatus;
        this.exchangeStatus = str7;
        this.stockStatus = str8;
        this.securityExchange = str9;
        this.decimalPlaces = i;
        this.shortSecurityType = stockType;
        this.shortSecuritySubType = i2;
        this.strikePrice = d6;
        this.maturityDate = l;
        this.updateAction = num;
        this.currencyIndex = d7;
        this.putOrCall = num2;
        this.exerciseStyle = num3;
        this.underlyingSymbol = str10;
        this.maturityDateUnix = date;
        this.lastUpdateUnix = l2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockDetail(String str, String str2, Double d, Exchange exchange, Double d2, Double d3, Double d4, String str3, String str4, Double d5, String str5, String str6, StockStatus stockStatus, String str7, String str8, String str9, int i, StockType stockType, int i2, Double d6, Long l, Integer num, Double d7, Integer num2, Integer num3, String str10, Date date, Long l2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str11;
        Double d8;
        Double d9;
        Double d10;
        Double d11;
        Long l3;
        Double d12;
        Integer num4;
        String str12;
        Long l4;
        Object obj = null;
        String str13 = (i3 & 1) != 0 ? null : str;
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            str11 = null;
        } else {
            str11 = str2;
        }
        Double d13 = (i3 & 4) != 0 ? null : d;
        Exchange exchange2 = (i3 & 8) != 0 ? null : exchange;
        if ((i3 & 16) != 0) {
            int i5 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            d8 = null;
        } else {
            d8 = d2;
        }
        Double d14 = (i3 & 32) != 0 ? null : d3;
        if ((i3 & 64) != 0) {
            int i6 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 11 / 0;
            }
            d9 = null;
        } else {
            d9 = d4;
        }
        if ((i3 & 512) != 0) {
            int i8 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i9 = 2 % 2;
            d10 = null;
        } else {
            d10 = d5;
        }
        if ((524288 & i3) != 0) {
            int i10 = 2 % 2;
            d11 = null;
        } else {
            d11 = d6;
        }
        if ((1048576 & i3) != 0) {
            int i11 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            int i12 = 2 % 2;
            l3 = null;
        } else {
            l3 = l;
        }
        Integer num5 = (2097152 & i3) != 0 ? null : num;
        if ((4194304 & i3) != 0) {
            int i13 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            d12 = null;
        } else {
            d12 = d7;
        }
        if ((8388608 & i3) != 0) {
            int i15 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            num4 = null;
        } else {
            num4 = num2;
        }
        Integer num6 = (16777216 & i3) != 0 ? null : num3;
        if ((33554432 & i3) != 0) {
            int i16 = IsEnabledMessage + 57;
            int i17 = i16 % 128;
            IsEnabledMessageCompanion = i17;
            if (i16 % 2 == 0) {
                throw null;
            }
            int i18 = i17 + 11;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
            int i20 = 2 % 2;
            str12 = null;
        } else {
            str12 = str10;
        }
        Date date2 = (67108864 & i3) != 0 ? null : date;
        if ((i3 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0) {
            int i21 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i21 % 128;
            if (i21 % 2 == 0) {
                throw null;
            }
            int i22 = 2 % 2;
            l4 = null;
        } else {
            l4 = l2;
        }
        this(str13, str11, d13, exchange2, d8, d14, d9, str3, str4, d10, str5, str6, stockStatus, str7, str8, str9, i, stockType, i2, d11, l3, num5, d12, num4, num6, str12, date2, l4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.stock);
        dest.writeString(this.description);
        Double d = this.minOrderQuantity;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Exchange exchange = this.exchange;
        if (exchange == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(exchange.name());
        }
        Double d2 = this.contractMultiplier;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        Double d3 = this.priceDivisor;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Double d4 = this.multiplier;
        if (d4 == null) {
            int i4 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d4.doubleValue());
        }
        dest.writeString(this.securityType);
        dest.writeString(this.asset);
        Double d5 = this.minPriceIncrement;
        if (d5 == null) {
            dest.writeInt(0);
            int i6 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            dest.writeInt(1);
            dest.writeDouble(d5.doubleValue());
        }
        dest.writeString(this.id);
        dest.writeString(this.idSource);
        dest.writeString(this.status.name());
        dest.writeString(this.exchangeStatus);
        dest.writeString(this.stockStatus);
        dest.writeString(this.securityExchange);
        dest.writeInt(this.decimalPlaces);
        dest.writeString(this.shortSecurityType.name());
        dest.writeInt(this.shortSecuritySubType);
        Double d6 = this.strikePrice;
        if (d6 == null) {
            int i8 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d6.doubleValue());
        }
        Long l = this.maturityDate;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.updateAction;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Double d7 = this.currencyIndex;
        if (d7 == null) {
            int i10 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            dest.writeInt(0);
            int i12 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
        } else {
            dest.writeInt(1);
            dest.writeDouble(d7.doubleValue());
        }
        Integer num2 = this.putOrCall;
        if (num2 == null) {
            int i14 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.exerciseStyle;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
            int i15 = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
        }
        dest.writeString(this.underlyingSymbol);
        dest.writeSerializable(this.maturityDateUnix);
        Long l2 = this.lastUpdateUnix;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.stock;
        String str2 = this.description;
        Double d = this.minOrderQuantity;
        Exchange exchange = this.exchange;
        Double d2 = this.contractMultiplier;
        Double d3 = this.priceDivisor;
        Double d4 = this.multiplier;
        String str3 = this.securityType;
        String str4 = this.asset;
        Double d5 = this.minPriceIncrement;
        String str5 = this.id;
        String str6 = this.idSource;
        StockStatus stockStatus = this.status;
        String str7 = this.exchangeStatus;
        String str8 = this.stockStatus;
        String str9 = this.securityExchange;
        int i2 = this.decimalPlaces;
        StockType stockType = this.shortSecurityType;
        int i3 = this.shortSecuritySubType;
        Double d6 = this.strikePrice;
        Long l = this.maturityDate;
        Integer num = this.updateAction;
        Double d7 = this.currencyIndex;
        Integer num2 = this.putOrCall;
        Integer num3 = this.exerciseStyle;
        String str10 = this.underlyingSymbol;
        Date date = this.maturityDateUnix;
        Long l2 = this.lastUpdateUnix;
        StringBuilder sb = new StringBuilder("StockDetail(stock=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", minOrderQuantity=");
        sb.append(d);
        sb.append(", exchange=");
        sb.append(exchange);
        sb.append(", contractMultiplier=");
        sb.append(d2);
        sb.append(", priceDivisor=");
        sb.append(d3);
        sb.append(", multiplier=");
        sb.append(d4);
        sb.append(", securityType=");
        sb.append(str3);
        sb.append(", asset=");
        sb.append(str4);
        sb.append(", minPriceIncrement=");
        sb.append(d5);
        sb.append(", id=");
        sb.append(str5);
        sb.append(", idSource=");
        sb.append(str6);
        sb.append(", status=");
        sb.append(stockStatus);
        sb.append(", exchangeStatus=");
        sb.append(str7);
        sb.append(", stockStatus=");
        sb.append(str8);
        sb.append(", securityExchange=");
        sb.append(str9);
        sb.append(", decimalPlaces=");
        sb.append(i2);
        sb.append(", shortSecurityType=");
        sb.append(stockType);
        sb.append(", shortSecuritySubType=");
        sb.append(i3);
        sb.append(", strikePrice=");
        sb.append(d6);
        sb.append(", maturityDate=");
        sb.append(l);
        sb.append(", updateAction=");
        sb.append(num);
        sb.append(", currencyIndex=");
        sb.append(d7);
        sb.append(", putOrCall=");
        sb.append(num2);
        sb.append(", exerciseStyle=");
        sb.append(num3);
        sb.append(", underlyingSymbol=");
        sb.append(str10);
        sb.append(", maturityDateUnix=");
        sb.append(date);
        sb.append(", lastUpdateUnix=");
        sb.append(l2);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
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
        int iHashCode6;
        int i5 = 2 % 2;
        String str = this.stock;
        int iHashCode7 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        int iHashCode8 = str2 == null ? 0 : str2.hashCode();
        Double d = this.minOrderQuantity;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i6 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        Exchange exchange = this.exchange;
        int iHashCode9 = exchange == null ? 0 : exchange.hashCode();
        Double d2 = this.contractMultiplier;
        if (d2 == null) {
            int i8 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d2.hashCode();
        }
        Double d3 = this.priceDivisor;
        if (d3 == null) {
            int i10 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = d3.hashCode();
        }
        Double d4 = this.multiplier;
        int iHashCode10 = d4 == null ? 0 : d4.hashCode();
        int iHashCode11 = this.securityType.hashCode();
        int iHashCode12 = this.asset.hashCode();
        Double d5 = this.minPriceIncrement;
        int iHashCode13 = d5 == null ? 0 : d5.hashCode();
        int iHashCode14 = this.id.hashCode();
        int iHashCode15 = this.idSource.hashCode();
        int iHashCode16 = this.status.hashCode();
        int iHashCode17 = this.exchangeStatus.hashCode();
        int iHashCode18 = this.stockStatus.hashCode();
        int iHashCode19 = this.securityExchange.hashCode();
        int i12 = this.decimalPlaces;
        int iHashCode20 = this.shortSecurityType.hashCode();
        int i13 = this.shortSecuritySubType;
        Double d6 = this.strikePrice;
        int iHashCode21 = d6 == null ? 0 : d6.hashCode();
        Long l = this.maturityDate;
        int iHashCode22 = 1;
        if (l == null) {
            int i14 = IsEnabledMessage + 79;
            i = iHashCode17;
            IsEnabledMessageCompanion = i14 % 128;
            iHashCode4 = i14 % 2 == 0 ? 1 : 0;
        } else {
            i = iHashCode17;
            iHashCode4 = l.hashCode();
        }
        Integer num = this.updateAction;
        int iHashCode23 = num == null ? 0 : num.hashCode();
        Double d7 = this.currencyIndex;
        int iHashCode24 = d7 == null ? 0 : d7.hashCode();
        Integer num2 = this.putOrCall;
        if (num2 == null) {
            int i15 = IsEnabledMessageCompanion + 33;
            i2 = iHashCode4;
            IsEnabledMessage = i15 % 128;
            int i16 = i15 % 2;
            iHashCode5 = 0;
        } else {
            i2 = iHashCode4;
            iHashCode5 = num2.hashCode();
        }
        Integer num3 = this.exerciseStyle;
        if (num3 == null) {
            int i17 = IsEnabledMessage + 99;
            i3 = iHashCode5;
            IsEnabledMessageCompanion = i17 % 128;
            if (i17 % 2 != 0) {
                iHashCode22 = 0;
            }
        } else {
            i3 = iHashCode5;
            iHashCode22 = num3.hashCode();
        }
        String str3 = this.underlyingSymbol;
        int iHashCode25 = str3 == null ? 0 : str3.hashCode();
        Date date = this.maturityDateUnix;
        if (date == null) {
            int i18 = IsEnabledMessageCompanion + 123;
            i4 = iHashCode25;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
            iHashCode6 = 0;
        } else {
            i4 = iHashCode25;
            iHashCode6 = date.hashCode();
        }
        Long l2 = this.lastUpdateUnix;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode7 * 31) + iHashCode8) * 31) + iHashCode) * 31) + iHashCode9) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + i) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + i12) * 31) + iHashCode20) * 31) + i13) * 31) + iHashCode21) * 31) + i2) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + i3) * 31) + iHashCode22) * 31) + i4) * 31) + iHashCode6) * 31) + (l2 != null ? l2.hashCode() : 0);
    }

    public final Integer getUpdateAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.updateAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getUnderlyingSymbol() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.underlyingSymbol;
            int i4 = 61 / 0;
        } else {
            str = this.underlyingSymbol;
        }
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getStrikePrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.strikePrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStockStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stockStatus;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StockStatus getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        throw null;
    }

    public final StockType getShortSecurityType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockType stockType = this.shortSecurityType;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getShortSecuritySubType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.shortSecuritySubType;
        int i6 = i2 + 25;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSecurityType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.securityType;
        int i4 = i3 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getSecurityExchange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.securityExchange;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public final Integer getPutOrCall() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.putOrCall;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double getPriceDivisor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.priceDivisor;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMultiplier() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.multiplier;
            int i4 = 3 / 0;
        } else {
            d = this.multiplier;
        }
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getMinPriceIncrement() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.minPriceIncrement;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMinOrderQuantity() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            d = this.minOrderQuantity;
            int i4 = 91 / 0;
        } else {
            d = this.minOrderQuantity;
        }
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return d;
    }

    public final Date getMaturityDateUnix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.maturityDateUnix;
        }
        throw null;
    }

    public final Long getMaturityDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.maturityDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getLastUpdateUnix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Long l = this.lastUpdateUnix;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final String getIdSource() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.idSource;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return str;
    }

    public final Integer getExerciseStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.exerciseStyle;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 85 / 0;
        }
        return num;
    }

    public final String getExchangeStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.exchangeStatus;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Exchange getExchange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.exchange;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getDecimalPlaces() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.decimalPlaces;
            int i5 = 41 / 0;
        } else {
            i = this.decimalPlaces;
        }
        int i6 = i3 + 61;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getCurrencyIndex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.currencyIndex;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getContractMultiplier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.contractMultiplier;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getAsset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.asset;
        int i5 = i3 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockDetail)) {
            int i2 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockDetail stockDetail = (StockDetail) other;
        if (!Intrinsics.areEqual(this.stock, stockDetail.stock) || !Intrinsics.areEqual(this.description, stockDetail.description) || !Intrinsics.areEqual((Object) this.minOrderQuantity, (Object) stockDetail.minOrderQuantity) || this.exchange != stockDetail.exchange) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.contractMultiplier, (Object) stockDetail.contractMultiplier)) {
            int i4 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.priceDivisor, (Object) stockDetail.priceDivisor) || !Intrinsics.areEqual((Object) this.multiplier, (Object) stockDetail.multiplier)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.securityType, stockDetail.securityType)) {
            int i6 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.asset, stockDetail.asset)) {
            int i8 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.minPriceIncrement, (Object) stockDetail.minPriceIncrement) || !Intrinsics.areEqual(this.id, stockDetail.id) || !Intrinsics.areEqual(this.idSource, stockDetail.idSource) || this.status != stockDetail.status) {
            return false;
        }
        if (!Intrinsics.areEqual(this.exchangeStatus, stockDetail.exchangeStatus)) {
            int i10 = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.stockStatus, stockDetail.stockStatus) || !Intrinsics.areEqual(this.securityExchange, stockDetail.securityExchange) || this.decimalPlaces != stockDetail.decimalPlaces || this.shortSecurityType != stockDetail.shortSecurityType) {
            return false;
        }
        if (this.shortSecuritySubType != stockDetail.shortSecuritySubType) {
            int i12 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.strikePrice, (Object) stockDetail.strikePrice)) {
            int i14 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i14 % 128;
            return i14 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.maturityDate, stockDetail.maturityDate)) {
            if (Intrinsics.areEqual(this.updateAction, stockDetail.updateAction)) {
                return Intrinsics.areEqual((Object) this.currencyIndex, (Object) stockDetail.currencyIndex) && Intrinsics.areEqual(this.putOrCall, stockDetail.putOrCall) && Intrinsics.areEqual(this.exerciseStyle, stockDetail.exerciseStyle) && !(Intrinsics.areEqual(this.underlyingSymbol, stockDetail.underlyingSymbol) ^ true) && Intrinsics.areEqual(this.maturityDateUnix, stockDetail.maturityDateUnix) && Intrinsics.areEqual(this.lastUpdateUnix, stockDetail.lastUpdateUnix);
            }
            int i15 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i15 % 128;
            int i16 = i15 % 2;
            return false;
        }
        int i17 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i17 % 128;
        if (i17 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final StockDetail copy(String stock, String description, Double minOrderQuantity, Exchange exchange, Double contractMultiplier, Double priceDivisor, Double multiplier, String securityType, String asset, Double minPriceIncrement, String id, String idSource, StockStatus status, String exchangeStatus, String stockStatus, String securityExchange, int decimalPlaces, StockType shortSecurityType, int shortSecuritySubType, Double strikePrice, Long maturityDate, Integer updateAction, Double currencyIndex, Integer putOrCall, Integer exerciseStyle, String underlyingSymbol, Date maturityDateUnix, Long lastUpdateUnix) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(securityType, "");
        Intrinsics.checkNotNullParameter(asset, "");
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(idSource, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(exchangeStatus, "");
        Intrinsics.checkNotNullParameter(stockStatus, "");
        Intrinsics.checkNotNullParameter(securityExchange, "");
        Intrinsics.checkNotNullParameter(shortSecurityType, "");
        StockDetail stockDetail = new StockDetail(stock, description, minOrderQuantity, exchange, contractMultiplier, priceDivisor, multiplier, securityType, asset, minPriceIncrement, id, idSource, status, exchangeStatus, stockStatus, securityExchange, decimalPlaces, shortSecurityType, shortSecuritySubType, strikePrice, maturityDate, updateAction, currencyIndex, putOrCall, exerciseStyle, underlyingSymbol, maturityDateUnix, lastUpdateUnix);
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 88 / 0;
        }
        return stockDetail;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.asset;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.securityType;
        }
        throw null;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.multiplier;
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return d;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.priceDivisor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component5() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            d = this.contractMultiplier;
            int i4 = 13 / 0;
        } else {
            d = this.contractMultiplier;
        }
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Exchange component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Exchange exchange = this.exchange;
        int i4 = i3 + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return exchange;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.minOrderQuantity;
        }
        throw null;
    }

    public final Long component28() {
        Long l;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            l = this.lastUpdateUnix;
            int i4 = 83 / 0;
        } else {
            l = this.lastUpdateUnix;
        }
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final Date component27() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.maturityDateUnix;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 7 / 0;
        }
        return date;
    }

    public final String component26() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.underlyingSymbol;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer component25() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.exerciseStyle;
        int i4 = i3 + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Integer component24() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            num = this.putOrCall;
            int i4 = 26 / 0;
        } else {
            num = this.putOrCall;
        }
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return num;
    }

    public final Double component23() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.currencyIndex;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Integer component22() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.updateAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long component21() {
        Long l;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            l = this.maturityDate;
            int i4 = 51 / 0;
        } else {
            l = this.maturityDate;
        }
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        throw null;
    }

    public final Double component20() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.strikePrice;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final int component19() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.shortSecuritySubType;
        int i6 = i2 + 75;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final StockType component18() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockType stockType = this.shortSecurityType;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockType;
    }

    public final int component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.decimalPlaces;
        int i6 = i3 + 29;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.securityExchange;
        int i4 = i2 + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.stockStatus;
        int i5 = i2 + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.exchangeStatus;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StockStatus component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockDetail> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockDetail[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            StockDetail[] stockDetailArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 != 0) {
                int i5 = 76 / 0;
            }
            int i6 = FlutterError + 65;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return stockDetailArrIsEnabledMessageCompanion;
        }

        private static StockDetail[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 99;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            StockDetail[] stockDetailArr = new StockDetail[i];
            int i6 = i4 + 49;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return stockDetailArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockDetail createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static StockDetail ColorUtilsCompanion(Parcel parcel) {
            Double dValueOf;
            Double dValueOf2;
            Double dValueOf3;
            Integer numValueOf;
            Double dValueOf4;
            int i = 2 % 2;
            int i2 = FlutterError + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i4 = FlutterError + 69;
                int i5 = i4 % 128;
                ColorUtilsCompanion = i5;
                if (i4 % 2 == 0) {
                    throw null;
                }
                int i6 = i5 + 53;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            Exchange exchangeValueOf = parcel.readInt() == 0 ? null : Exchange.valueOf(parcel.readString());
            Double dValueOf5 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf6 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf7 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i8 = ColorUtilsCompanion + 3;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                dValueOf2 = null;
            } else {
                dValueOf2 = Double.valueOf(parcel.readDouble());
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            StockStatus stockStatusValueOf = StockStatus.valueOf(parcel.readString());
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            int i10 = parcel.readInt();
            StockType stockTypeValueOf = StockType.valueOf(parcel.readString());
            int i11 = parcel.readInt();
            if (parcel.readInt() == 0) {
                int i12 = ColorUtilsCompanion + 51;
                FlutterError = i12 % 128;
                if (i12 % 2 != 0) {
                    throw null;
                }
                dValueOf3 = null;
            } else {
                dValueOf3 = Double.valueOf(parcel.readDouble());
            }
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            if (parcel.readInt() == 0) {
                int i13 = FlutterError + 73;
                ColorUtilsCompanion = i13 % 128;
                if (i13 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                int i14 = ColorUtilsCompanion + 15;
                FlutterError = i14 % 128;
                int i15 = i14 % 2;
                dValueOf4 = null;
            } else {
                dValueOf4 = Double.valueOf(parcel.readDouble());
            }
            return new StockDetail(string, string2, dValueOf, exchangeValueOf, dValueOf5, dValueOf6, dValueOf7, string3, string4, dValueOf2, string5, string6, stockStatusValueOf, string7, string8, string9, i10, stockTypeValueOf, i11, dValueOf3, lValueOf, numValueOf, dValueOf4, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), (Date) parcel.readSerializable(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.idSource;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.minPriceIncrement;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockDetail copy$default(StockDetail stockDetail, String str, String str2, Double d, Exchange exchange, Double d2, Double d3, Double d4, String str3, String str4, Double d5, String str5, String str6, StockStatus stockStatus, String str7, String str8, String str9, int i, StockType stockType, int i2, Double d6, Long l, Integer num, Double d7, Integer num2, Integer num3, String str10, Date date, Long l2, int i3, Object obj) {
        Double d8;
        String str11;
        String str12;
        Double d9;
        String str13;
        String str14;
        StockStatus stockStatus2;
        StockStatus stockStatus3;
        String str15;
        String str16;
        StockType stockType2;
        StockType stockType3;
        Long l3;
        Integer num4;
        Integer num5;
        Integer num6;
        String str17;
        int i4 = 2 % 2;
        String str18 = (i3 & 1) != 0 ? stockDetail.stock : str;
        String str19 = (i3 & 2) != 0 ? stockDetail.description : str2;
        Double d10 = (i3 & 4) != 0 ? stockDetail.minOrderQuantity : d;
        Exchange exchange2 = (i3 & 8) != 0 ? stockDetail.exchange : exchange;
        Double d11 = (i3 & 16) != 0 ? stockDetail.contractMultiplier : d2;
        Object obj2 = null;
        if ((i3 & 32) != 0) {
            int i5 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                Double d12 = stockDetail.priceDivisor;
                throw null;
            }
            d8 = stockDetail.priceDivisor;
        } else {
            d8 = d3;
        }
        Double d13 = (i3 & 64) != 0 ? stockDetail.multiplier : d4;
        if ((i3 & 128) != 0) {
            int i6 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str20 = stockDetail.securityType;
                obj2.hashCode();
                throw null;
            }
            str11 = stockDetail.securityType;
        } else {
            str11 = str3;
        }
        if ((i3 & 256) != 0) {
            int i7 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                String str21 = stockDetail.asset;
                throw null;
            }
            str12 = stockDetail.asset;
        } else {
            str12 = str4;
        }
        if ((i3 & 512) != 0) {
            int i8 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            d9 = stockDetail.minPriceIncrement;
        } else {
            d9 = d5;
        }
        if ((i3 & 1024) != 0) {
            int i10 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            str13 = stockDetail.id;
        } else {
            str13 = str5;
        }
        String str22 = (i3 & 2048) != 0 ? stockDetail.idSource : str6;
        if ((i3 & 4096) != 0) {
            int i12 = IsEnabledMessageCompanion + 67;
            str14 = str22;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 != 0) {
                StockStatus stockStatus4 = stockDetail.status;
                throw null;
            }
            stockStatus2 = stockDetail.status;
        } else {
            str14 = str22;
            stockStatus2 = stockStatus;
        }
        if ((i3 & 8192) != 0) {
            int i13 = IsEnabledMessageCompanion + 3;
            stockStatus3 = stockStatus2;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            str15 = stockDetail.exchangeStatus;
        } else {
            stockStatus3 = stockStatus2;
            str15 = str7;
        }
        String str23 = (i3 & 16384) != 0 ? stockDetail.stockStatus : str8;
        String str24 = (i3 & 32768) != 0 ? stockDetail.securityExchange : str9;
        int i15 = (i3 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? stockDetail.decimalPlaces : i;
        if ((i3 & 131072) != 0) {
            StockType stockType4 = stockDetail.shortSecurityType;
            int i16 = IsEnabledMessage + 123;
            str16 = str23;
            IsEnabledMessageCompanion = i16 % 128;
            if (i16 % 2 == 0) {
                int i17 = 3 % 5;
            }
            stockType2 = stockType4;
        } else {
            str16 = str23;
            stockType2 = stockType;
        }
        int i18 = (262144 & i3) != 0 ? stockDetail.shortSecuritySubType : i2;
        Double d14 = (i3 & 524288) != 0 ? stockDetail.strikePrice : d6;
        Long l4 = (i3 & 1048576) != 0 ? stockDetail.maturityDate : l;
        if ((i3 & 2097152) != 0) {
            l3 = l4;
            int i19 = IsEnabledMessage + 35;
            stockType3 = stockType2;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            num4 = stockDetail.updateAction;
        } else {
            stockType3 = stockType2;
            l3 = l4;
            num4 = num;
        }
        Double d15 = (4194304 & i3) != 0 ? stockDetail.currencyIndex : d7;
        Integer num7 = (i3 & 8388608) != 0 ? stockDetail.putOrCall : num2;
        Integer num8 = (i3 & 16777216) != 0 ? stockDetail.exerciseStyle : num3;
        if ((i3 & 33554432) != 0) {
            num6 = num8;
            int i21 = IsEnabledMessageCompanion + 87;
            num5 = num4;
            IsEnabledMessage = i21 % 128;
            int i22 = i21 % 2;
            str17 = stockDetail.underlyingSymbol;
        } else {
            num5 = num4;
            num6 = num8;
            str17 = str10;
        }
        return stockDetail.copy(str18, str19, d10, exchange2, d11, d8, d13, str11, str12, d9, str13, str14, stockStatus3, str15, str16, str24, i15, stockType3, i18, d14, l3, num5, d15, num7, num6, str17, (67108864 & i3) != 0 ? stockDetail.maturityDateUnix : date, (i3 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? stockDetail.lastUpdateUnix : l2);
    }

    static {
        int i = ColorUtils + 99;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
