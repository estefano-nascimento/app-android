package br.com.xpinc.stock.trading.stoptrading.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.BulletSpan;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopType;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b2\b\u0086\b\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008c\u0001B¹\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u001cJ\r\u0010#\u001a\u00020\u0002¢\u0006\u0004\b#\u0010\u001cJ\u000f\u0010$\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b%\u0010\u001cJ\u0015\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0016¢\u0006\u0004\b/\u0010+J\u0015\u00100\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0004¢\u0006\u0004\b0\u0010.J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0016¢\u0006\u0004\b4\u0010+J\r\u00105\u001a\u00020\u0016¢\u0006\u0004\b5\u0010+J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u0010\u001cJ\u0010\u00107\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b9\u00108J\u0010\u0010:\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u0010\u001cJ\u0010\u0010=\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b=\u00108J\u0010\u0010>\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b>\u00108J\u0010\u0010?\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b?\u00108J\u0010\u0010@\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b@\u00108J\u0010\u0010A\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010\u001cJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bH\u0010GJ\u0010\u0010I\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bI\u0010\u001cJ\u0010\u0010J\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\bJ\u0010+J\u0010\u0010K\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\bK\u0010+JÂ\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016HÆ\u0001¢\u0006\u0004\bL\u0010MJ\r\u0010O\u001a\u00020N¢\u0006\u0004\bO\u0010PJ\u001a\u0010S\u001a\u00020\u00162\b\u0010R\u001a\u0004\u0018\u00010QHÖ\u0003¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020NHÖ\u0001¢\u0006\u0004\bU\u0010PJ\u0010\u0010V\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bV\u0010\u001cJ\u001d\u0010[\u001a\u00020Z2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020N¢\u0006\u0004\b[\u0010\\R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010]\u001a\u0004\b^\u0010\u001c\"\u0004\b_\u0010`R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010a\u001a\u0004\bb\u00108\"\u0004\bc\u0010dR\"\u0010\u0006\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010a\u001a\u0004\be\u00108\"\u0004\bf\u0010dR\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010g\u001a\u0004\bh\u0010;\"\u0004\bi\u0010jR\"\u0010\t\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010]\u001a\u0004\bk\u0010\u001c\"\u0004\bl\u0010`R\"\u0010\n\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010a\u001a\u0004\bm\u00108\"\u0004\bn\u0010dR\"\u0010\u000b\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010a\u001a\u0004\bo\u00108\"\u0004\bp\u0010dR\"\u0010\f\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010a\u001a\u0004\bq\u00108\"\u0004\br\u0010dR\"\u0010\r\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010a\u001a\u0004\bs\u00108\"\u0004\bt\u0010dR\"\u0010\u000f\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010u\u001a\u0004\bv\u0010B\"\u0004\bw\u0010xR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010y\u001a\u0004\bz\u0010D\"\u0004\b{\u0010|R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010]\u001a\u0004\b}\u0010\u001c\"\u0004\b~\u0010`R'\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0004\b\u0013\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010G\"\u0006\b\u0081\u0001\u0010\u0082\u0001R'\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0004\b\u0014\u0010\u007f\u001a\u0005\b\u0083\u0001\u0010G\"\u0006\b\u0084\u0001\u0010\u0082\u0001R$\u0010\u0015\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0015\u0010]\u001a\u0005\b\u0085\u0001\u0010\u001c\"\u0005\b\u0086\u0001\u0010`R&\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010+\"\u0006\b\u0089\u0001\u0010\u008a\u0001R%\u0010\u0018\u001a\u00020\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0018\u0010\u0087\u0001\u001a\u0004\b\u0018\u0010+\"\u0006\b\u008b\u0001\u0010\u008a\u0001"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;", "Landroid/os/Parcelable;", "", "symbol", "", FirebaseAnalytics.Param.QUANTITY, "custodyQuantity", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "side", "stockType", "multiplier", "defaultPrice", "limitPriceLoss", "shootingPriceLoss", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "timeInForce", "Ljava/util/Date;", "dateScheduled", "expireDate", "limitPriceGain", "shootingPriceGain", "securityType", "", "byPassOutdatedProfile", "isStopLossGain", "<init>", "(Ljava/lang/String;DDLbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/String;DDDDLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;ZZ)V", "estimatedPrice", "()Ljava/lang/String;", "getEstimatedPriceWithoutSymbol", "stringText", "", "splitStringList", "(Ljava/lang/String;)Ljava/util/List;", "getFormattedLimitPriceLoss", "getFormattedShootingPriceLoss", "getFormattedLimitPriceGain", "getFormattedShootingPriceGain", "message", "Landroid/text/SpannableString;", "formatBulletSpan", "(Ljava/lang/String;)Landroid/text/SpannableString;", "checkLimitPriceGain", "()Z", "actPrice", "checkMarketPriceGain", "(D)Z", "checkLimitPriceLoss", "checkMarketPriceLoss", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;", "getStopType", "()Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;", "isBuySide", "isFuture", "component1", "component2", "()D", "component3", "component4", "()Lbr/com/xpinc/stock/exchange/domain/model/Side;", "component5", "component6", "component7", "component8", "component9", "component10", "()Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "component11", "()Ljava/util/Date;", "component12", "component13", "()Ljava/lang/Double;", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;DDLbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/String;DDDDLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;ZZ)Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSymbol", "setSymbol", "(Ljava/lang/String;)V", "D", "getQuantity", "setQuantity", "(D)V", "getCustodyQuantity", "setCustodyQuantity", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "getSide", "setSide", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)V", "getStockType", "setStockType", "getMultiplier", "setMultiplier", "getDefaultPrice", "setDefaultPrice", "getLimitPriceLoss", "setLimitPriceLoss", "getShootingPriceLoss", "setShootingPriceLoss", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "getTimeInForce", "setTimeInForce", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)V", "Ljava/util/Date;", "getDateScheduled", "setDateScheduled", "(Ljava/util/Date;)V", "getExpireDate", "setExpireDate", "Ljava/lang/Double;", "getLimitPriceGain", "setLimitPriceGain", "(Ljava/lang/Double;)V", "getShootingPriceGain", "setShootingPriceGain", "getSecurityType", "setSecurityType", "Z", "getByPassOutdatedProfile", "setByPassOutdatedProfile", "(Z)V", "setStopLossGain", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingStopTradeUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingStopTradeUIModel> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String FUTURE = "FUTURE";
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private boolean byPassOutdatedProfile;
    private double custodyQuantity;
    private Date dateScheduled;
    private double defaultPrice;
    private String expireDate;
    private boolean isStopLossGain;
    private Double limitPriceGain;
    private double limitPriceLoss;
    private double multiplier;
    private double quantity;
    private String securityType;
    private Double shootingPriceGain;
    private double shootingPriceLoss;
    private Side side;
    private String stockType;
    private String symbol;
    private OrderTimeInForce timeInForce;

    public StockTradingStopTradeUIModel(String str, double d, double d2, Side side, String str2, double d3, double d4, double d5, double d6, OrderTimeInForce orderTimeInForce, Date date, String str3, Double d7, Double d8, String str4, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.symbol = str;
        this.quantity = d;
        this.custodyQuantity = d2;
        this.side = side;
        this.stockType = str2;
        this.multiplier = d3;
        this.defaultPrice = d4;
        this.limitPriceLoss = d5;
        this.shootingPriceLoss = d6;
        this.timeInForce = orderTimeInForce;
        this.dateScheduled = date;
        this.expireDate = str3;
        this.limitPriceGain = d7;
        this.shootingPriceGain = d8;
        this.securityType = str4;
        this.byPassOutdatedProfile = z;
        this.isStopLossGain = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingStopTradeUIModel(String str, double d, double d2, Side side, String str2, double d3, double d4, double d5, double d6, OrderTimeInForce orderTimeInForce, Date date, String str3, Double d7, Double d8, String str4, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        double d9;
        double d10;
        Side side2;
        double d11;
        double d12;
        String str6;
        double d13;
        OrderTimeInForce orderTimeInForce2;
        Date date2;
        Double d14;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str5 = "";
        } else {
            str5 = str;
        }
        if ((i & 2) != 0) {
            int i3 = 2 % 2;
            d9 = 1.0d;
        } else {
            d9 = d;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            d10 = 1.0d;
        } else {
            d10 = d2;
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Side side3 = Side.BUY;
                throw null;
            }
            side2 = Side.BUY;
            int i7 = 2 % 2;
        } else {
            side2 = side;
        }
        String str7 = (i & 16) != 0 ? "" : str2;
        double d15 = (i & 32) == 0 ? d3 : 1.0d;
        if ((i & 64) != 0) {
            int i8 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            d11 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            int i10 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            d11 = d4;
        }
        if ((i & 128) != 0) {
            int i13 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            d12 = d11;
        } else {
            d12 = d5;
        }
        if ((i & 256) != 0) {
            int i14 = IsEnabledMessageCompanion + 11;
            str6 = "";
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            d13 = d11;
        } else {
            str6 = "";
            d13 = d6;
        }
        if ((i & 512) != 0) {
            orderTimeInForce2 = OrderTimeInForce.DAY;
            int i16 = 2 % 2;
        } else {
            orderTimeInForce2 = orderTimeInForce;
        }
        Date date3 = (i & 1024) != 0 ? null : date;
        String str8 = (i & 2048) != 0 ? null : str3;
        Double d16 = (i & 4096) != 0 ? null : d7;
        if ((i & 8192) != 0) {
            int i17 = IsEnabledMessage + 7;
            date2 = date3;
            IsEnabledMessageCompanion = i17 % 128;
            if (i17 % 2 != 0) {
                int i18 = 34 / 0;
            }
            d14 = null;
        } else {
            date2 = date3;
            d14 = d8;
        }
        this(str5, d9, d10, side2, str7, d15, d11, d12, d13, orderTimeInForce2, date2, str8, d16, d14, (i & 16384) != 0 ? str6 : str4, (i & 32768) != 0 ? false : z, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 ? z2 : false);
    }

    public final String estimatedPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(this.limitPriceLoss * this.quantity * this.multiplier));
        int i4 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    public final String getEstimatedPriceWithoutSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return StringsKt.removePrefix(estimatedPrice(), (CharSequence) "R$ ");
        }
        int i3 = 95 / 0;
        return StringsKt.removePrefix(estimatedPrice(), (CharSequence) "R$ ");
    }

    public final List<String> splitStringList(String stringText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stringText, "");
        List<String> listSplit$default = StringsKt.split$default((CharSequence) stringText, new String[]{Global.NEWLINE}, false, 0, 6, (Object) null);
        int i4 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return listSplit$default;
        }
        throw null;
    }

    public final String getFormattedLimitPriceLoss() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            isFuture();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (isFuture()) {
            Object[] objArr = {Double.valueOf(this.limitPriceLoss)};
            return (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        int i3 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(this.limitPriceLoss));
        }
        int i4 = 5 / 0;
        return KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(this.limitPriceLoss));
    }

    public final String getFormattedShootingPriceLoss() {
        int i = 2 % 2;
        if (isFuture()) {
            Object[] objArr = {Double.valueOf(this.shootingPriceLoss)};
            return (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(this.shootingPriceLoss));
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public final String getFormattedLimitPriceGain() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this.limitPriceGain == null) {
            int i4 = i2 + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i2 + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return null;
        }
        if (!(!isFuture())) {
            return (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, new Object[]{this.limitPriceGain}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        int i8 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return KotlinExtensionsKt.IsEnabledMessageCompanion(this.limitPriceGain);
    }

    public final String getFormattedShootingPriceGain() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this.shootingPriceGain != null) {
            if (!isFuture()) {
                return KotlinExtensionsKt.IsEnabledMessageCompanion(this.shootingPriceGain);
            }
            Object[] objArr = {this.shootingPriceGain};
            return (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        int i5 = i3 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        int i6 = 48 / 0;
        return null;
    }

    public final SpannableString formatBulletSpan(String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        SpannableString spannableString = new SpannableString(message);
        spannableString.setSpan(new BulletSpan(10), 0, message.length(), 33);
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return spannableString;
        }
        throw null;
    }

    public final boolean checkLimitPriceGain() {
        double dDoubleValue;
        int i = 2 % 2;
        boolean zIsBuySide = isBuySide();
        double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (zIsBuySide) {
            Double d = this.limitPriceGain;
            if (d != null) {
                int i2 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    dDoubleValue = d.doubleValue();
                    int i3 = 50 / 0;
                } else {
                    dDoubleValue = d.doubleValue();
                }
            } else {
                dDoubleValue = 0.0d;
            }
            Double d2 = this.shootingPriceGain;
            if (d2 != null) {
                int i4 = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    d2.doubleValue();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                dDoubleValue2 = d2.doubleValue();
            }
            if (dDoubleValue < dDoubleValue2) {
                return false;
            }
        } else {
            Double d3 = this.shootingPriceGain;
            double dDoubleValue3 = d3 != null ? d3.doubleValue() : 0.0d;
            Double d4 = this.limitPriceGain;
            if (d4 != null) {
                dDoubleValue2 = d4.doubleValue();
            }
            if (dDoubleValue3 < dDoubleValue2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean checkMarketPriceGain(double r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r5.isBuySide()
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L2c
            java.lang.Double r1 = r5.limitPriceGain
            if (r1 == 0) goto L27
            int r3 = br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessageCompanion
            int r3 = r3 + 87
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L20
            double r3 = r1.doubleValue()
            goto L27
        L20:
            r1.doubleValue()
            r2.hashCode()
            throw r2
        L27:
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 >= 0) goto L4b
            goto L4d
        L2c:
            java.lang.Double r1 = r5.limitPriceGain
            if (r1 == 0) goto L47
            int r3 = br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessage
            int r3 = r3 + 11
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L40
            double r3 = r1.doubleValue()
            goto L47
        L40:
            r1.doubleValue()
            r2.hashCode()
            throw r2
        L47:
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 > 0) goto L4d
        L4b:
            r6 = 0
            goto L4e
        L4d:
            r6 = 1
        L4e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.checkMarketPriceGain(double):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026 A[PHI: r3
      0x0026: PHI (r3v3 boolean) = (r3v1 boolean), (r3v4 boolean) binds: [B:10:0x0024, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028 A[PHI: r3
      0x0028: PHI (r3v4 boolean) = (r3v0 boolean), (r3v5 boolean) binds: [B:8:0x001c, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[PHI: r3
      0x001e: PHI (r3v1 boolean) = (r3v0 boolean), (r3v5 boolean) binds: [B:8:0x001c, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean checkLimitPriceLoss() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessage
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            boolean r1 = r8.isBuySide()
            r3 = r2
            if (r1 == 0) goto L28
            goto L1e
        L17:
            boolean r1 = r8.isBuySide()
            r3 = 1
            if (r1 == 0) goto L28
        L1e:
            double r4 = r8.limitPriceLoss
            double r6 = r8.shootingPriceLoss
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L30
        L26:
            r2 = r3
            goto L30
        L28:
            double r4 = r8.shootingPriceLoss
            double r6 = r8.limitPriceLoss
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto L26
        L30:
            int r1 = br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessageCompanion
            int r1 = r1 + 9
            int r3 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessage = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.checkLimitPriceLoss():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean checkMarketPriceLoss(double r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessage
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1b
            boolean r1 = r6.isBuySide()
            r1 = r1 ^ r3
            if (r1 == r3) goto L19
            r3 = r2
            goto L21
        L19:
            r3 = r2
            goto L38
        L1b:
            boolean r1 = r6.isBuySide()
            if (r1 == 0) goto L38
        L21:
            int r1 = br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessageCompanion
            int r4 = r1 + 13
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessage = r5
            int r4 = r4 % r0
            double r4 = r6.limitPriceLoss
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 <= 0) goto L40
            int r1 = r1 + 33
            int r7 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.IsEnabledMessage = r7
            int r1 = r1 % r0
            goto L3f
        L38:
            double r0 = r6.limitPriceLoss
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 < 0) goto L3f
            goto L40
        L3f:
            r2 = r3
        L40:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel.checkMarketPriceLoss(double):boolean");
    }

    public final StockTradingStopType getStopType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (!this.isStopLossGain) {
            return StockTradingStopType.STOP_LOSS;
        }
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        StockTradingStopType stockTradingStopType = StockTradingStopType.STOP_GAIN_LOSS;
        int i7 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return stockTradingStopType;
    }

    public final boolean isBuySide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = false;
        if (this.side == Side.BUY) {
            int i4 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                z = true;
            }
        }
        int i5 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isFuture() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zAreEqual = Intrinsics.areEqual(this.stockType, "FUTURE");
        int i4 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return zAreEqual;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel$Companion;", "", "<init>", "()V", "", "FUTURE", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.symbol);
        dest.writeDouble(this.quantity);
        dest.writeDouble(this.custodyQuantity);
        dest.writeString(this.side.name());
        dest.writeString(this.stockType);
        dest.writeDouble(this.multiplier);
        dest.writeDouble(this.defaultPrice);
        dest.writeDouble(this.limitPriceLoss);
        dest.writeDouble(this.shootingPriceLoss);
        dest.writeString(this.timeInForce.name());
        dest.writeSerializable(this.dateScheduled);
        dest.writeString(this.expireDate);
        Double d = this.limitPriceGain;
        if (d == null) {
            int i2 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            dest.writeInt(0);
            int i4 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.shootingPriceGain;
        if (d2 == null) {
            int i6 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        dest.writeString(this.securityType);
        dest.writeInt(this.byPassOutdatedProfile ? 1 : 0);
        dest.writeInt(this.isStopLossGain ? 1 : 0);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        double d = this.quantity;
        double d2 = this.custodyQuantity;
        Side side = this.side;
        String str2 = this.stockType;
        double d3 = this.multiplier;
        double d4 = this.defaultPrice;
        double d5 = this.limitPriceLoss;
        double d6 = this.shootingPriceLoss;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        Date date = this.dateScheduled;
        String str3 = this.expireDate;
        Double d7 = this.limitPriceGain;
        Double d8 = this.shootingPriceGain;
        String str4 = this.securityType;
        boolean z = this.byPassOutdatedProfile;
        boolean z2 = this.isStopLossGain;
        StringBuilder sb = new StringBuilder("StockTradingStopTradeUIModel(symbol=");
        sb.append(str);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", custodyQuantity=");
        sb.append(d2);
        sb.append(", side=");
        sb.append(side);
        sb.append(", stockType=");
        sb.append(str2);
        sb.append(", multiplier=");
        sb.append(d3);
        sb.append(", defaultPrice=");
        sb.append(d4);
        sb.append(", limitPriceLoss=");
        sb.append(d5);
        sb.append(", shootingPriceLoss=");
        sb.append(d6);
        sb.append(", timeInForce=");
        sb.append(orderTimeInForce);
        sb.append(", dateScheduled=");
        sb.append(date);
        sb.append(", expireDate=");
        sb.append(str3);
        sb.append(", limitPriceGain=");
        sb.append(d7);
        sb.append(", shootingPriceGain=");
        sb.append(d8);
        sb.append(", securityType=");
        sb.append(str4);
        sb.append(", byPassOutdatedProfile=");
        sb.append(z);
        sb.append(", isStopLossGain=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final void setTimeInForce(OrderTimeInForce orderTimeInForce) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        this.timeInForce = orderTimeInForce;
        int i4 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSymbol(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.symbol = str;
        int i4 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setStopLossGain(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.isStopLossGain = z;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setStockType(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.stockType = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSide(Side side) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(side, "");
        this.side = side;
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setShootingPriceLoss(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.shootingPriceLoss = d;
        int i5 = i3 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setShootingPriceGain(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.shootingPriceGain = d;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
    }

    public final void setSecurityType(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.securityType = str;
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
    }

    public final void setQuantity(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.quantity = d;
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setMultiplier(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.multiplier = d;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
    }

    public final void setLimitPriceLoss(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.limitPriceLoss = d;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
    }

    public final void setLimitPriceGain(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.limitPriceGain = d;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setExpireDate(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.expireDate = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDefaultPrice(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.defaultPrice = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setDateScheduled(Date date) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.dateScheduled = date;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCustodyQuantity(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.custodyQuantity = d;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setByPassOutdatedProfile(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.byPassOutdatedProfile = z;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
    }

    public final boolean isStopLossGain() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isStopLossGain;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode3 = this.symbol.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.quantity);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.custodyQuantity);
        int iHashCode4 = this.side.hashCode();
        int iHashCode5 = this.stockType.hashCode();
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.multiplier);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.defaultPrice);
        int iM5 = UByte$$ExternalSyntheticBackport0.m(this.limitPriceLoss);
        int iM6 = UByte$$ExternalSyntheticBackport0.m(this.shootingPriceLoss);
        int iHashCode6 = this.timeInForce.hashCode();
        Date date = this.dateScheduled;
        if (date == null) {
            int i4 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = date.hashCode();
        }
        String str = this.expireDate;
        if (str == null) {
            int i6 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i6 % 128;
            iHashCode2 = i6 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        Double d = this.limitPriceGain;
        int iHashCode7 = d == null ? 0 : d.hashCode();
        Double d2 = this.shootingPriceGain;
        return (((((((((((((((((((((((((((((((iHashCode3 * 31) + iM) * 31) + iM2) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iM3) * 31) + iM4) * 31) + iM5) * 31) + iM6) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode7) * 31) + (d2 != null ? d2.hashCode() : 0)) * 31) + this.securityType.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.byPassOutdatedProfile)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isStopLossGain);
    }

    public final OrderTimeInForce getTimeInForce() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int i4 = i2 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return orderTimeInForce;
        }
        obj.hashCode();
        throw null;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final String getStockType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.stockType;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final Side getSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.side;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getShootingPriceLoss() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.shootingPriceLoss;
        int i5 = i2 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getShootingPriceGain() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.shootingPriceGain;
        }
        throw null;
    }

    public final String getSecurityType() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.securityType;
            int i4 = 79 / 0;
        } else {
            str = this.securityType;
        }
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getMultiplier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.multiplier;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getLimitPriceLoss() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.limitPriceLoss;
        int i4 = i3 + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getLimitPriceGain() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.limitPriceGain;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return d;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.expireDate;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getDefaultPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.defaultPrice;
        int i4 = i3 + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return d;
    }

    public final Date getDateScheduled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Date date = this.dateScheduled;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
        return date;
    }

    public final double getCustodyQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.custodyQuantity;
        int i4 = i3 + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean getByPassOutdatedProfile() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.byPassOutdatedProfile;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingStopTradeUIModel)) {
            return false;
        }
        StockTradingStopTradeUIModel stockTradingStopTradeUIModel = (StockTradingStopTradeUIModel) other;
        if (!Intrinsics.areEqual(this.symbol, stockTradingStopTradeUIModel.symbol) || Double.compare(this.quantity, stockTradingStopTradeUIModel.quantity) != 0 || Double.compare(this.custodyQuantity, stockTradingStopTradeUIModel.custodyQuantity) != 0) {
            return false;
        }
        if (this.side != stockTradingStopTradeUIModel.side) {
            int i2 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.stockType, stockTradingStopTradeUIModel.stockType) || Double.compare(this.multiplier, stockTradingStopTradeUIModel.multiplier) != 0 || Double.compare(this.defaultPrice, stockTradingStopTradeUIModel.defaultPrice) != 0 || Double.compare(this.limitPriceLoss, stockTradingStopTradeUIModel.limitPriceLoss) != 0 || Double.compare(this.shootingPriceLoss, stockTradingStopTradeUIModel.shootingPriceLoss) != 0 || this.timeInForce != stockTradingStopTradeUIModel.timeInForce) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dateScheduled, stockTradingStopTradeUIModel.dateScheduled)) {
            int i3 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.expireDate, stockTradingStopTradeUIModel.expireDate)) {
            int i5 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.limitPriceGain, (Object) stockTradingStopTradeUIModel.limitPriceGain)) {
            int i7 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.shootingPriceGain, (Object) stockTradingStopTradeUIModel.shootingPriceGain) || !Intrinsics.areEqual(this.securityType, stockTradingStopTradeUIModel.securityType) || this.byPassOutdatedProfile != stockTradingStopTradeUIModel.byPassOutdatedProfile || this.isStopLossGain != stockTradingStopTradeUIModel.isStopLossGain) {
            return false;
        }
        int i9 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final StockTradingStopTradeUIModel copy(String symbol, double quantity, double custodyQuantity, Side side, String stockType, double multiplier, double defaultPrice, double limitPriceLoss, double shootingPriceLoss, OrderTimeInForce timeInForce, Date dateScheduled, String expireDate, Double limitPriceGain, Double shootingPriceGain, String securityType, boolean byPassOutdatedProfile, boolean isStopLossGain) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(stockType, "");
        Intrinsics.checkNotNullParameter(timeInForce, "");
        Intrinsics.checkNotNullParameter(securityType, "");
        StockTradingStopTradeUIModel stockTradingStopTradeUIModel = new StockTradingStopTradeUIModel(symbol, quantity, custodyQuantity, side, stockType, multiplier, defaultPrice, limitPriceLoss, shootingPriceLoss, timeInForce, dateScheduled, expireDate, limitPriceGain, shootingPriceGain, securityType, byPassOutdatedProfile, isStopLossGain);
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStopTradeUIModel;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.shootingPriceLoss;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.limitPriceLoss;
        int i4 = i2 + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.defaultPrice;
        if (i4 != 0) {
            int i5 = 98 / 0;
        }
        int i6 = i3 + 3;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.multiplier;
        int i4 = i3 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.stockType;
            int i4 = 60 / 0;
        } else {
            str = this.stockType;
        }
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Side component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Side side = this.side;
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        return side;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.custodyQuantity;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.quantity;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isStopLossGain;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return z;
    }

    public final boolean component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.byPassOutdatedProfile;
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.securityType;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 7 / 0;
        }
        return str;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.shootingPriceGain;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.limitPriceGain;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.expireDate;
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingStopTradeUIModel> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingStopTradeUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 89;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            StockTradingStopTradeUIModel[] stockTradingStopTradeUIModelArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 != 0) {
                int i5 = 11 / 0;
            }
            return stockTradingStopTradeUIModelArrIsEnabledMessageCompanion;
        }

        private static StockTradingStopTradeUIModel[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            StockTradingStopTradeUIModel[] stockTradingStopTradeUIModelArr = new StockTradingStopTradeUIModel[i];
            int i6 = i3 + 115;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return stockTradingStopTradeUIModelArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingStopTradeUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingStopTradeUIModel stockTradingStopTradeUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 115;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingStopTradeUIModelIsEnabledMessageCompanion;
        }

        private static StockTradingStopTradeUIModel IsEnabledMessageCompanion(Parcel parcel) {
            Double dValueOf;
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            double d = parcel.readDouble();
            double d2 = parcel.readDouble();
            Side sideValueOf = Side.valueOf(parcel.readString());
            String string2 = parcel.readString();
            double d3 = parcel.readDouble();
            double d4 = parcel.readDouble();
            double d5 = parcel.readDouble();
            double d6 = parcel.readDouble();
            OrderTimeInForce orderTimeInForceValueOf = OrderTimeInForce.valueOf(parcel.readString());
            Date date = (Date) parcel.readSerializable();
            String string3 = parcel.readString();
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() != 0) {
                int i4 = ColorUtils + 113;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                dValueOf = Double.valueOf(parcel.readDouble());
            } else {
                dValueOf = null;
            }
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i6 = ColorUtils + 59;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                z = true;
            } else {
                z = false;
            }
            StockTradingStopTradeUIModel stockTradingStopTradeUIModel = new StockTradingStopTradeUIModel(string, d, d2, sideValueOf, string2, d3, d4, d5, d6, orderTimeInForceValueOf, date, string3, dValueOf2, dValueOf, string4, z, parcel.readInt() != 0);
            int i8 = IsEnabledMessageCompanion + 11;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 35 / 0;
            }
            return stockTradingStopTradeUIModel;
        }
    }

    public final Date component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.dateScheduled;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    public final OrderTimeInForce component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return orderTimeInForce;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.symbol;
        int i4 = i3 + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingStopTradeUIModel copy$default(StockTradingStopTradeUIModel stockTradingStopTradeUIModel, String str, double d, double d2, Side side, String str2, double d3, double d4, double d5, double d6, OrderTimeInForce orderTimeInForce, Date date, String str3, Double d7, Double d8, String str4, boolean z, boolean z2, int i, Object obj) {
        String str5;
        double d9;
        double d10;
        OrderTimeInForce orderTimeInForce2;
        Date date2;
        Date date3;
        Double d11;
        Double d12;
        String str6;
        String str7;
        boolean z3;
        int i2 = 2 % 2;
        String str8 = (i & 1) != 0 ? stockTradingStopTradeUIModel.symbol : str;
        double d13 = (i & 2) != 0 ? stockTradingStopTradeUIModel.quantity : d;
        double d14 = (i & 4) != 0 ? stockTradingStopTradeUIModel.custodyQuantity : d2;
        Side side2 = (i & 8) != 0 ? stockTradingStopTradeUIModel.side : side;
        if ((i & 16) != 0) {
            int i3 = IsEnabledMessage + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str5 = stockTradingStopTradeUIModel.stockType;
        } else {
            str5 = str2;
        }
        double d15 = (i & 32) != 0 ? stockTradingStopTradeUIModel.multiplier : d3;
        double d16 = (i & 64) != 0 ? stockTradingStopTradeUIModel.defaultPrice : d4;
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                d9 = stockTradingStopTradeUIModel.limitPriceLoss;
                int i6 = 76 / 0;
            } else {
                d9 = stockTradingStopTradeUIModel.limitPriceLoss;
            }
        } else {
            d9 = d5;
        }
        double d17 = d9;
        double d18 = (i & 256) != 0 ? stockTradingStopTradeUIModel.shootingPriceLoss : d6;
        if ((i & 512) != 0) {
            int i7 = IsEnabledMessageCompanion + 65;
            d10 = d18;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            orderTimeInForce2 = stockTradingStopTradeUIModel.timeInForce;
        } else {
            d10 = d18;
            orderTimeInForce2 = orderTimeInForce;
        }
        if ((i & 1024) != 0) {
            int i9 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            date2 = stockTradingStopTradeUIModel.dateScheduled;
        } else {
            date2 = date;
        }
        String str9 = (i & 2048) != 0 ? stockTradingStopTradeUIModel.expireDate : str3;
        Double d19 = (i & 4096) != 0 ? stockTradingStopTradeUIModel.limitPriceGain : d7;
        if ((i & 8192) != 0) {
            int i11 = IsEnabledMessage + 97;
            date3 = date2;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                Double d20 = stockTradingStopTradeUIModel.shootingPriceGain;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d11 = stockTradingStopTradeUIModel.shootingPriceGain;
        } else {
            date3 = date2;
            d11 = d8;
        }
        if ((i & 16384) != 0) {
            String str10 = stockTradingStopTradeUIModel.securityType;
            int i12 = IsEnabledMessage + 21;
            d12 = d11;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            str6 = str10;
        } else {
            d12 = d11;
            str6 = str4;
        }
        if ((32768 & i) != 0) {
            int i14 = IsEnabledMessage + 3;
            str7 = str6;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            z3 = stockTradingStopTradeUIModel.byPassOutdatedProfile;
        } else {
            str7 = str6;
            z3 = z;
        }
        return stockTradingStopTradeUIModel.copy(str8, d13, d14, side2, str5, d15, d16, d17, d10, orderTimeInForce2, date3, str9, d19, d12, str7, z3, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? stockTradingStopTradeUIModel.isStopLossGain : z2);
    }

    public StockTradingStopTradeUIModel() {
        this(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, null, null, false, false, 131071, null);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 67;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
