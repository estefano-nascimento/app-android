package rico.com.br.library.bull.socketsdk.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.utils.StockStatus;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001B«\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010,J\u0012\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b0\u0010,J\u0012\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b1\u0010,J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010)J\u0010\u00103\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b3\u0010)J\u0012\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b4\u0010,J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u0010)J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u0010)J\u0010\u00107\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b9\u0010)J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u0010)J\u0010\u0010;\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b;\u0010)J\u0010\u0010<\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b@\u0010=J\u0012\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bA\u0010,J\u0012\u0010B\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bF\u0010,J\u0012\u0010G\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bG\u0010EJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bH\u0010EJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010)J\u0012\u0010J\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bL\u0010CJÊ\u0002\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0016¢\u0006\u0004\bO\u0010=J\u001a\u0010S\u001a\u00020R2\b\u0010Q\u001a\u0004\u0018\u00010PHÖ\u0003¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\bU\u0010=J\u0010\u0010V\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bV\u0010)J\u001d\u0010[\u001a\u00020Z2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u0016¢\u0006\u0004\b[\u0010\\R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010]\u001a\u0004\b^\u0010)R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010]\u001a\u0004\b_\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010`\u001a\u0004\ba\u0010,R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010b\u001a\u0004\bc\u0010.R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010`\u001a\u0004\bd\u0010,R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010`\u001a\u0004\be\u0010,R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010`\u001a\u0004\bf\u0010,R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010]\u001a\u0004\bg\u0010)R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010]\u001a\u0004\bh\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010`\u001a\u0004\bi\u0010,R\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010]\u001a\u0004\bj\u0010)R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010]\u001a\u0004\bk\u0010)R\u001a\u0010\u0012\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010l\u001a\u0004\bm\u00108R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010]\u001a\u0004\bn\u0010)R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010]\u001a\u0004\bo\u0010)R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010]\u001a\u0004\bp\u0010)R\u001a\u0010\u0017\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010q\u001a\u0004\br\u0010=R\u001a\u0010\u0019\u001a\u00020\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010s\u001a\u0004\bt\u0010?R\u001a\u0010\u001a\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010q\u001a\u0004\bu\u0010=R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010`\u001a\u0004\bv\u0010,R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010w\u001a\u0004\bx\u0010CR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010y\u001a\u0004\bz\u0010ER\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010`\u001a\u0004\b{\u0010,R\u001c\u0010 \u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010y\u001a\u0004\b|\u0010ER\u001c\u0010!\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010y\u001a\u0004\b}\u0010ER\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010]\u001a\u0004\b~\u0010)R\u001d\u0010$\u001a\u0004\u0018\u00010#8\u0007X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010KR\u001d\u0010%\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\r\n\u0004\b%\u0010w\u001a\u0005\b\u0081\u0001\u0010C"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;", "Landroid/os/Parcelable;", "", "stock", "description", "", "minOrderQuantity", "Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "exchange", "contractMultiplier", "priceDivisor", "multiplier", "securityType", "asset", "minPriceIncrement", "id", "idSource", "Lrico/com/br/library/bull/socketsdk/utils/StockStatus;", "status", "exchangeStatus", "stockStatus", "securityExchange", "", "decimalPlaces", "Lrico/com/br/library/bull/socketsdk/data/model/StockType;", "shortSecurityType", "shortSecuritySubType", "strikePrice", "", "maturityDate", "updateAction", "currencyIndex", "putOrCall", "exerciseStyle", "underlyingSymbol", "Ljava/util/Date;", "maturityDateUnix", "lastUpdateUnix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/Exchange;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/utils/StockStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILrico/com/br/library/bull/socketsdk/data/model/StockType;ILjava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "()Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Lrico/com/br/library/bull/socketsdk/utils/StockStatus;", "component14", "component15", "component16", "component17", "()I", "component18", "()Lrico/com/br/library/bull/socketsdk/data/model/StockType;", "component19", "component20", "component21", "()Ljava/lang/Long;", "component22", "()Ljava/lang/Integer;", "component23", "component24", "component25", "component26", "component27", "()Ljava/util/Date;", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lrico/com/br/library/bull/socketsdk/data/model/Exchange;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/utils/StockStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILrico/com/br/library/bull/socketsdk/data/model/StockType;ILjava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Long;)Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getStock", "getDescription", "Ljava/lang/Double;", "getMinOrderQuantity", "Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "getExchange", "getContractMultiplier", "getPriceDivisor", "getMultiplier", "getSecurityType", "getAsset", "getMinPriceIncrement", "getId", "getIdSource", "Lrico/com/br/library/bull/socketsdk/utils/StockStatus;", "getStatus", "getExchangeStatus", "getStockStatus", "getSecurityExchange", "I", "getDecimalPlaces", "Lrico/com/br/library/bull/socketsdk/data/model/StockType;", "getShortSecurityType", "getShortSecuritySubType", "getStrikePrice", "Ljava/lang/Long;", "getMaturityDate", "Ljava/lang/Integer;", "getUpdateAction", "getCurrencyIndex", "getPutOrCall", "getExerciseStyle", "getUnderlyingSymbol", "Ljava/util/Date;", "getMaturityDateUnix", "getLastUpdateUnix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockDetail implements Parcelable {
    public static final Parcelable.Creator<StockDetail> CREATOR = new Creator();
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

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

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

    public /* synthetic */ StockDetail(String str, String str2, Double d, Exchange exchange, Double d2, Double d3, Double d4, String str3, String str4, Double d5, String str5, String str6, StockStatus stockStatus, String str7, String str8, String str9, int i, StockType stockType, int i2, Double d6, Long l, Integer num, Double d7, Integer num2, Integer num3, String str10, Date date, Long l2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : d, (i3 & 8) != 0 ? null : exchange, (i3 & 16) != 0 ? null : d2, (i3 & 32) != 0 ? null : d3, (i3 & 64) != 0 ? null : d4, str3, str4, (i3 & 512) != 0 ? null : d5, str5, str6, stockStatus, str7, str8, str9, i, stockType, i2, (524288 & i3) != 0 ? null : d6, (1048576 & i3) != 0 ? null : l, (2097152 & i3) != 0 ? null : num, (4194304 & i3) != 0 ? null : d7, (8388608 & i3) != 0 ? null : num2, (16777216 & i3) != 0 ? null : num3, (33554432 & i3) != 0 ? null : str10, (67108864 & i3) != 0 ? null : date, (i3 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : l2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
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
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d7.doubleValue());
        }
        Integer num2 = this.putOrCall;
        if (num2 == null) {
            dest.writeInt(0);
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
        int i = this.decimalPlaces;
        StockType stockType = this.shortSecurityType;
        int i2 = this.shortSecuritySubType;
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
        sb.append(i);
        sb.append(", shortSecurityType=");
        sb.append(stockType);
        sb.append(", shortSecuritySubType=");
        sb.append(i2);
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
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.stock;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        Double d = this.minOrderQuantity;
        int iHashCode3 = d == null ? 0 : d.hashCode();
        Exchange exchange = this.exchange;
        int iHashCode4 = exchange == null ? 0 : exchange.hashCode();
        Double d2 = this.contractMultiplier;
        int iHashCode5 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.priceDivisor;
        int iHashCode6 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.multiplier;
        int iHashCode7 = d4 == null ? 0 : d4.hashCode();
        int iHashCode8 = this.securityType.hashCode();
        int iHashCode9 = this.asset.hashCode();
        Double d5 = this.minPriceIncrement;
        int iHashCode10 = d5 == null ? 0 : d5.hashCode();
        int iHashCode11 = this.id.hashCode();
        int iHashCode12 = this.idSource.hashCode();
        int iHashCode13 = this.status.hashCode();
        int iHashCode14 = this.exchangeStatus.hashCode();
        int iHashCode15 = this.stockStatus.hashCode();
        int iHashCode16 = this.securityExchange.hashCode();
        int i = this.decimalPlaces;
        int iHashCode17 = this.shortSecurityType.hashCode();
        int i2 = this.shortSecuritySubType;
        Double d6 = this.strikePrice;
        int iHashCode18 = d6 == null ? 0 : d6.hashCode();
        Long l = this.maturityDate;
        int iHashCode19 = l == null ? 0 : l.hashCode();
        Integer num = this.updateAction;
        int iHashCode20 = num == null ? 0 : num.hashCode();
        Double d7 = this.currencyIndex;
        int iHashCode21 = d7 == null ? 0 : d7.hashCode();
        Integer num2 = this.putOrCall;
        int iHashCode22 = num2 == null ? 0 : num2.hashCode();
        Integer num3 = this.exerciseStyle;
        int iHashCode23 = num3 == null ? 0 : num3.hashCode();
        String str3 = this.underlyingSymbol;
        int iHashCode24 = str3 == null ? 0 : str3.hashCode();
        Date date = this.maturityDateUnix;
        int iHashCode25 = date == null ? 0 : date.hashCode();
        Long l2 = this.lastUpdateUnix;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + i) * 31) + iHashCode17) * 31) + i2) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + (l2 != null ? l2.hashCode() : 0);
    }

    public final Integer getUpdateAction() {
        return this.updateAction;
    }

    public final String getUnderlyingSymbol() {
        return this.underlyingSymbol;
    }

    public final Double getStrikePrice() {
        return this.strikePrice;
    }

    public final String getStockStatus() {
        return this.stockStatus;
    }

    public final String getStock() {
        return this.stock;
    }

    public final StockStatus getStatus() {
        return this.status;
    }

    public final StockType getShortSecurityType() {
        return this.shortSecurityType;
    }

    public final int getShortSecuritySubType() {
        return this.shortSecuritySubType;
    }

    public final String getSecurityType() {
        return this.securityType;
    }

    public final String getSecurityExchange() {
        return this.securityExchange;
    }

    public final Integer getPutOrCall() {
        return this.putOrCall;
    }

    public final Double getPriceDivisor() {
        return this.priceDivisor;
    }

    public final Double getMultiplier() {
        return this.multiplier;
    }

    public final Double getMinPriceIncrement() {
        return this.minPriceIncrement;
    }

    public final Double getMinOrderQuantity() {
        return this.minOrderQuantity;
    }

    public final Date getMaturityDateUnix() {
        return this.maturityDateUnix;
    }

    public final Long getMaturityDate() {
        return this.maturityDate;
    }

    public final Long getLastUpdateUnix() {
        return this.lastUpdateUnix;
    }

    public final String getIdSource() {
        return this.idSource;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getExerciseStyle() {
        return this.exerciseStyle;
    }

    public final String getExchangeStatus() {
        return this.exchangeStatus;
    }

    public final Exchange getExchange() {
        return this.exchange;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDecimalPlaces() {
        return this.decimalPlaces;
    }

    public final Double getCurrencyIndex() {
        return this.currencyIndex;
    }

    public final Double getContractMultiplier() {
        return this.contractMultiplier;
    }

    public final String getAsset() {
        return this.asset;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockDetail)) {
            return false;
        }
        StockDetail stockDetail = (StockDetail) other;
        return Intrinsics.areEqual(this.stock, stockDetail.stock) && Intrinsics.areEqual(this.description, stockDetail.description) && Intrinsics.areEqual((Object) this.minOrderQuantity, (Object) stockDetail.minOrderQuantity) && this.exchange == stockDetail.exchange && Intrinsics.areEqual((Object) this.contractMultiplier, (Object) stockDetail.contractMultiplier) && Intrinsics.areEqual((Object) this.priceDivisor, (Object) stockDetail.priceDivisor) && Intrinsics.areEqual((Object) this.multiplier, (Object) stockDetail.multiplier) && Intrinsics.areEqual(this.securityType, stockDetail.securityType) && Intrinsics.areEqual(this.asset, stockDetail.asset) && Intrinsics.areEqual((Object) this.minPriceIncrement, (Object) stockDetail.minPriceIncrement) && Intrinsics.areEqual(this.id, stockDetail.id) && Intrinsics.areEqual(this.idSource, stockDetail.idSource) && this.status == stockDetail.status && Intrinsics.areEqual(this.exchangeStatus, stockDetail.exchangeStatus) && Intrinsics.areEqual(this.stockStatus, stockDetail.stockStatus) && Intrinsics.areEqual(this.securityExchange, stockDetail.securityExchange) && this.decimalPlaces == stockDetail.decimalPlaces && this.shortSecurityType == stockDetail.shortSecurityType && this.shortSecuritySubType == stockDetail.shortSecuritySubType && Intrinsics.areEqual((Object) this.strikePrice, (Object) stockDetail.strikePrice) && Intrinsics.areEqual(this.maturityDate, stockDetail.maturityDate) && Intrinsics.areEqual(this.updateAction, stockDetail.updateAction) && Intrinsics.areEqual((Object) this.currencyIndex, (Object) stockDetail.currencyIndex) && Intrinsics.areEqual(this.putOrCall, stockDetail.putOrCall) && Intrinsics.areEqual(this.exerciseStyle, stockDetail.exerciseStyle) && Intrinsics.areEqual(this.underlyingSymbol, stockDetail.underlyingSymbol) && Intrinsics.areEqual(this.maturityDateUnix, stockDetail.maturityDateUnix) && Intrinsics.areEqual(this.lastUpdateUnix, stockDetail.lastUpdateUnix);
    }

    public final StockDetail copy(String stock, String description, Double minOrderQuantity, Exchange exchange, Double contractMultiplier, Double priceDivisor, Double multiplier, String securityType, String asset, Double minPriceIncrement, String id, String idSource, StockStatus status, String exchangeStatus, String stockStatus, String securityExchange, int decimalPlaces, StockType shortSecurityType, int shortSecuritySubType, Double strikePrice, Long maturityDate, Integer updateAction, Double currencyIndex, Integer putOrCall, Integer exerciseStyle, String underlyingSymbol, Date maturityDateUnix, Long lastUpdateUnix) {
        Intrinsics.checkNotNullParameter(securityType, "");
        Intrinsics.checkNotNullParameter(asset, "");
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(idSource, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(exchangeStatus, "");
        Intrinsics.checkNotNullParameter(stockStatus, "");
        Intrinsics.checkNotNullParameter(securityExchange, "");
        Intrinsics.checkNotNullParameter(shortSecurityType, "");
        return new StockDetail(stock, description, minOrderQuantity, exchange, contractMultiplier, priceDivisor, multiplier, securityType, asset, minPriceIncrement, id, idSource, status, exchangeStatus, stockStatus, securityExchange, decimalPlaces, shortSecurityType, shortSecuritySubType, strikePrice, maturityDate, updateAction, currencyIndex, putOrCall, exerciseStyle, underlyingSymbol, maturityDateUnix, lastUpdateUnix);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAsset() {
        return this.asset;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSecurityType() {
        return this.securityType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getMultiplier() {
        return this.multiplier;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getPriceDivisor() {
        return this.priceDivisor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getContractMultiplier() {
        return this.contractMultiplier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Exchange getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getMinOrderQuantity() {
        return this.minOrderQuantity;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Long getLastUpdateUnix() {
        return this.lastUpdateUnix;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Date getMaturityDateUnix() {
        return this.maturityDateUnix;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getUnderlyingSymbol() {
        return this.underlyingSymbol;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getExerciseStyle() {
        return this.exerciseStyle;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getPutOrCall() {
        return this.putOrCall;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Double getCurrencyIndex() {
        return this.currencyIndex;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getUpdateAction() {
        return this.updateAction;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Long getMaturityDate() {
        return this.maturityDate;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getStrikePrice() {
        return this.strikePrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getShortSecuritySubType() {
        return this.shortSecuritySubType;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final StockType getShortSecurityType() {
        return this.shortSecurityType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getDecimalPlaces() {
        return this.decimalPlaces;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSecurityExchange() {
        return this.securityExchange;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getStockStatus() {
        return this.stockStatus;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getExchangeStatus() {
        return this.exchangeStatus;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final StockStatus getStatus() {
        return this.status;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockDetail> {
        @Override // android.os.Parcelable.Creator
        public final StockDetail[] newArray(int i) {
            return new StockDetail[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StockDetail createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "");
            return new StockDetail(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Exchange.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readString(), StockStatus.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), StockType.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), (Date) parcel.readSerializable(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIdSource() {
        return this.idSource;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getMinPriceIncrement() {
        return this.minPriceIncrement;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStock() {
        return this.stock;
    }
}
