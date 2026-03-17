package br.com.xpinc.stock.exchange.domain.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)BC\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015JL\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b(\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "", "", "account", "", "symbol", "market", "Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;", "dayTradeCustody", "swingTradeCustody", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;)V", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustody;", "toDomain", "()Lbr/com/xpinc/stock/exchange/domain/model/StockCustody;", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;)Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Long;", "getAccount", "Ljava/lang/String;", "getSymbol", "getMarket", "Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;", "getDayTradeCustody", "getSwingTradeCustody", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockCustodyResponse {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    public static final String RESPONSE_SSE_KEY = "Custody";
    private final Long account;
    private final CustodyResponse dayTradeCustody;
    private final String market;
    private final CustodyResponse swingTradeCustody;
    private final String symbol;

    public StockCustodyResponse(@Json(name = "account") Long l, @Json(name = "symbol") String str, @Json(name = "market") String str2, @Json(name = "dayTradeCustody") CustodyResponse custodyResponse, @Json(name = "swingTradeCustody") CustodyResponse custodyResponse2) {
        this.account = l;
        this.symbol = str;
        this.market = str2;
        this.dayTradeCustody = custodyResponse;
        this.swingTradeCustody = custodyResponse2;
    }

    public final StockCustody toDomain() {
        Custody custody;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Long l = this.account;
        String str = this.symbol;
        CustodyResponse custodyResponse = this.dayTradeCustody;
        Custody custody2 = custodyResponse != null ? custodyResponse.toCustody(str, l) : null;
        CustodyResponse custodyResponse2 = this.swingTradeCustody;
        if (custodyResponse2 != null) {
            Custody custody3 = custodyResponse2.toCustody(this.symbol, this.account);
            int i3 = IsEnabledMessage + 39;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            custody = custody3;
        } else {
            custody = null;
        }
        StockCustody stockCustody = new StockCustody(l, str, str, custody2, custody);
        int i5 = FlutterError + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return stockCustody;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse$Companion;", "", "<init>", "()V", "", "RESPONSE_SSE_KEY", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Long l = this.account;
        String str = this.symbol;
        String str2 = this.market;
        CustodyResponse custodyResponse = this.dayTradeCustody;
        CustodyResponse custodyResponse2 = this.swingTradeCustody;
        StringBuilder sb = new StringBuilder("StockCustodyResponse(account=");
        sb.append(l);
        sb.append(", symbol=");
        sb.append(str);
        sb.append(", market=");
        sb.append(str2);
        sb.append(", dayTradeCustody=");
        sb.append(custodyResponse);
        sb.append(", swingTradeCustody=");
        sb.append(custodyResponse2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        Long l;
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int iHashCode3 = 0;
        int iHashCode4 = (i2 % 2 == 0 ? (l = this.account) != null : (l = this.account) != null) ? l.hashCode() : 0;
        String str = this.symbol;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i3 = FlutterError + 33;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        String str2 = this.market;
        if (str2 == null) {
            int i5 = FlutterError + 113;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        CustodyResponse custodyResponse = this.dayTradeCustody;
        int iHashCode5 = custodyResponse == null ? 0 : custodyResponse.hashCode();
        CustodyResponse custodyResponse2 = this.swingTradeCustody;
        if (custodyResponse2 != null) {
            int i7 = IsEnabledMessage + 27;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = custodyResponse2.hashCode();
        }
        return (((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode3;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.symbol;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CustodyResponse getSwingTradeCustody() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        CustodyResponse custodyResponse = this.swingTradeCustody;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return custodyResponse;
        }
        throw null;
    }

    public final String getMarket() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.market;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CustodyResponse getDayTradeCustody() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dayTradeCustody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Long l = this.account;
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 69;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof StockCustodyResponse)) {
            int i3 = IsEnabledMessage + 85;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        StockCustodyResponse stockCustodyResponse = (StockCustodyResponse) other;
        if (!Intrinsics.areEqual(this.account, stockCustodyResponse.account)) {
            int i5 = FlutterError + 51;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.symbol, stockCustodyResponse.symbol)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.market, stockCustodyResponse.market)) {
            int i6 = FlutterError + 117;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.dayTradeCustody, stockCustodyResponse.dayTradeCustody)) {
            return false;
        }
        if (Intrinsics.areEqual(this.swingTradeCustody, stockCustodyResponse.swingTradeCustody)) {
            return true;
        }
        int i8 = IsEnabledMessage + 45;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final StockCustodyResponse copy(@Json(name = "account") Long account, @Json(name = "symbol") String symbol, @Json(name = "market") String market, @Json(name = "dayTradeCustody") CustodyResponse dayTradeCustody, @Json(name = "swingTradeCustody") CustodyResponse swingTradeCustody) {
        int i = 2 % 2;
        StockCustodyResponse stockCustodyResponse = new StockCustodyResponse(account, symbol, market, dayTradeCustody, swingTradeCustody);
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockCustodyResponse;
        }
        throw null;
    }

    public final CustodyResponse component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        CustodyResponse custodyResponse = this.swingTradeCustody;
        int i4 = i2 + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return custodyResponse;
        }
        throw null;
    }

    public final CustodyResponse component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CustodyResponse custodyResponse = this.dayTradeCustody;
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return custodyResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.market;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Long component1() {
        Long l;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            l = this.account;
            int i4 = 39 / 0;
        } else {
            l = this.account;
        }
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        throw null;
    }

    public static /* synthetic */ StockCustodyResponse copy$default(StockCustodyResponse stockCustodyResponse, Long l, String str, String str2, CustodyResponse custodyResponse, CustodyResponse custodyResponse2, int i, Object obj) {
        CustodyResponse custodyResponse3;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            l = stockCustodyResponse.account;
            int i3 = FlutterError + 121;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        Long l2 = l;
        if ((i & 2) != 0) {
            str = stockCustodyResponse.symbol;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 25;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = stockCustodyResponse.market;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            custodyResponse = stockCustodyResponse.dayTradeCustody;
        }
        CustodyResponse custodyResponse4 = custodyResponse;
        if ((i & 16) != 0) {
            int i7 = FlutterError + 107;
            int i8 = i7 % 128;
            IsEnabledMessage = i8;
            if (i7 % 2 != 0) {
                custodyResponse3 = stockCustodyResponse.swingTradeCustody;
                int i9 = 93 / 0;
            } else {
                custodyResponse3 = stockCustodyResponse.swingTradeCustody;
            }
            custodyResponse2 = custodyResponse3;
            int i10 = i8 + 75;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        }
        return stockCustodyResponse.copy(l2, str3, str4, custodyResponse4, custodyResponse2);
    }

    static {
        int i = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
