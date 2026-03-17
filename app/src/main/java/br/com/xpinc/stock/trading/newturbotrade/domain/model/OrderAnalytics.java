package br.com.xpinc.stock.trading.newturbotrade.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0014J¦\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b0\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b1\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b2\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b3\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b4\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b5\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b6\u0010\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b7\u0010\u0014R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b8\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b9\u0010\u0014R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b:\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;", "", "", "transactionId", "", "totalValue", "quoteName", "quoteCompany", "buyOrSellLabel", "type", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.QUANTITY, "risk", "variation", "lastPrice", "custody", "orderExpiration", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTransactionId", "Ljava/lang/Double;", "getTotalValue", "getQuoteName", "getQuoteCompany", "getBuyOrSellLabel", "getType", "getPrice", "getQuantity", "getRisk", "getVariation", "getLastPrice", "getCustody", "getOrderExpiration"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrderAnalytics {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String buyOrSellLabel;
    private final String custody;
    private final Double lastPrice;
    private final String orderExpiration;
    private final Double price;
    private final Double quantity;
    private final String quoteCompany;
    private final String quoteName;
    private final String risk;
    private final Double totalValue;
    private final String transactionId;
    private final String type;
    private final String variation;

    public OrderAnalytics(String str, Double d, String str2, String str3, String str4, String str5, Double d2, Double d3, String str6, String str7, Double d4, String str8, String str9) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.transactionId = str;
        this.totalValue = d;
        this.quoteName = str2;
        this.quoteCompany = str3;
        this.buyOrSellLabel = str4;
        this.type = str5;
        this.price = d2;
        this.quantity = d3;
        this.risk = str6;
        this.variation = str7;
        this.lastPrice = d4;
        this.custody = str8;
        this.orderExpiration = str9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OrderAnalytics(String str, Double d, String str2, String str3, String str4, String str5, Double d2, Double d3, String str6, String str7, Double d4, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str10;
        String str11;
        Double d5;
        String str12;
        String str13;
        String str14 = (i & 1) != 0 ? "" : str;
        Object obj = null;
        Double d6 = (i & 2) != 0 ? null : d;
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str10 = "";
        } else {
            str10 = str4;
        }
        if ((i & 32) != 0) {
            int i3 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str11 = "";
        } else {
            str11 = str5;
        }
        if ((i & 64) != 0) {
            int i5 = 2 % 2;
            d5 = null;
        } else {
            d5 = d2;
        }
        Double d7 = (i & 128) != 0 ? null : d3;
        if ((i & 2048) != 0) {
            int i6 = ColorUtilsCompanion + 109;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            if (i6 % 2 != 0) {
                int i8 = 41 / 0;
            }
            int i9 = i7 + 1;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            str12 = null;
        } else {
            str12 = str8;
        }
        if ((i & 4096) != 0) {
            int i12 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            int i14 = 2 % 2;
            str13 = null;
        } else {
            str13 = str9;
        }
        this(str14, d6, str2, str3, str10, str11, d5, d7, str6, str7, d4, str12, str13);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.transactionId;
        Double d = this.totalValue;
        String str2 = this.quoteName;
        String str3 = this.quoteCompany;
        String str4 = this.buyOrSellLabel;
        String str5 = this.type;
        Double d2 = this.price;
        Double d3 = this.quantity;
        String str6 = this.risk;
        String str7 = this.variation;
        Double d4 = this.lastPrice;
        String str8 = this.custody;
        String str9 = this.orderExpiration;
        StringBuilder sb = new StringBuilder("OrderAnalytics(transactionId=");
        sb.append(str);
        sb.append(", totalValue=");
        sb.append(d);
        sb.append(", quoteName=");
        sb.append(str2);
        sb.append(", quoteCompany=");
        sb.append(str3);
        sb.append(", buyOrSellLabel=");
        sb.append(str4);
        sb.append(", type=");
        sb.append(str5);
        sb.append(", price=");
        sb.append(d2);
        sb.append(", quantity=");
        sb.append(d3);
        sb.append(", risk=");
        sb.append(str6);
        sb.append(", variation=");
        sb.append(str7);
        sb.append(", lastPrice=");
        sb.append(d4);
        sb.append(", custody=");
        sb.append(str8);
        sb.append(", orderExpiration=");
        sb.append(str9);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.transactionId;
        int iHashCode5 = 0;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        Double d = this.totalValue;
        if (d == null) {
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 / 3;
            }
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        int iHashCode7 = this.quoteName.hashCode();
        String str2 = this.quoteCompany;
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        int iHashCode8 = this.buyOrSellLabel.hashCode();
        int iHashCode9 = this.type.hashCode();
        Double d2 = this.price;
        int iHashCode10 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.quantity;
        int iHashCode11 = d3 == null ? 0 : d3.hashCode();
        String str3 = this.risk;
        if (str3 == null) {
            int i6 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i6 % 128;
            iHashCode3 = i6 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        String str4 = this.variation;
        if (str4 == null) {
            int i7 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str4.hashCode();
        }
        Double d4 = this.lastPrice;
        int iHashCode12 = d4 == null ? 0 : d4.hashCode();
        String str5 = this.custody;
        int iHashCode13 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.orderExpiration;
        if (str6 != null) {
            int i9 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            iHashCode5 = str6.hashCode();
        }
        return (((((((((((((((((((((((iHashCode6 * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode5;
    }

    public final String getVariation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.variation;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.transactionId;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double getTotalValue() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.totalValue;
            int i4 = 3 / 0;
        } else {
            d = this.totalValue;
        }
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getRisk() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.risk;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return str;
    }

    public final String getQuoteName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.quoteName;
        }
        throw null;
    }

    public final String getQuoteCompany() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.quoteCompany;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return str;
    }

    public final Double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.quantity;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getPrice() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            d = this.price;
            int i4 = 24 / 0;
        } else {
            d = this.price;
        }
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String getOrderExpiration() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.orderExpiration;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getLastPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.lastPrice;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getCustody() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.custody;
        int i4 = i3 + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getBuyOrSellLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buyOrSellLabel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderAnalytics)) {
            return false;
        }
        OrderAnalytics orderAnalytics = (OrderAnalytics) other;
        if (!Intrinsics.areEqual(this.transactionId, orderAnalytics.transactionId) || !Intrinsics.areEqual((Object) this.totalValue, (Object) orderAnalytics.totalValue) || !Intrinsics.areEqual(this.quoteName, orderAnalytics.quoteName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.quoteCompany, orderAnalytics.quoteCompany)) {
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.buyOrSellLabel, orderAnalytics.buyOrSellLabel)) {
            int i4 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.type, orderAnalytics.type)) {
            int i6 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.price, (Object) orderAnalytics.price)) {
            int i8 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.quantity, (Object) orderAnalytics.quantity) || !Intrinsics.areEqual(this.risk, orderAnalytics.risk) || (!Intrinsics.areEqual(this.variation, orderAnalytics.variation)) || !Intrinsics.areEqual((Object) this.lastPrice, (Object) orderAnalytics.lastPrice) || !Intrinsics.areEqual(this.custody, orderAnalytics.custody)) {
            return false;
        }
        if (Intrinsics.areEqual(this.orderExpiration, orderAnalytics.orderExpiration)) {
            return true;
        }
        int i10 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final OrderAnalytics copy(String transactionId, Double totalValue, String quoteName, String quoteCompany, String buyOrSellLabel, String type, Double price, Double quantity, String risk, String variation, Double lastPrice, String custody, String orderExpiration) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quoteName, "");
        Intrinsics.checkNotNullParameter(buyOrSellLabel, "");
        Intrinsics.checkNotNullParameter(type, "");
        OrderAnalytics orderAnalytics = new OrderAnalytics(transactionId, totalValue, quoteName, quoteCompany, buyOrSellLabel, type, price, quantity, risk, variation, lastPrice, custody, orderExpiration);
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return orderAnalytics;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.risk;
        }
        throw null;
    }

    public final Double component8() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.quantity;
            int i4 = 74 / 0;
        } else {
            d = this.quantity;
        }
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.price;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return d;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.buyOrSellLabel;
        int i4 = i2 + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.quoteCompany;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.quoteName;
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.totalValue;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return d;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderExpiration;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.custody;
        int i4 = i2 + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.lastPrice;
        int i4 = i3 + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return d;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.variation;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 5 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ OrderAnalytics copy$default(OrderAnalytics orderAnalytics, String str, Double d, String str2, String str3, String str4, String str5, Double d2, Double d3, String str6, String str7, Double d4, String str8, String str9, int i, Object obj) {
        String str10;
        Double d5;
        String str11;
        int i2 = 2 % 2;
        String str12 = (i & 1) != 0 ? orderAnalytics.transactionId : str;
        Double d6 = (i & 2) != 0 ? orderAnalytics.totalValue : d;
        String str13 = (i & 4) != 0 ? orderAnalytics.quoteName : str2;
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str14 = orderAnalytics.quoteCompany;
                throw null;
            }
            str10 = orderAnalytics.quoteCompany;
        } else {
            str10 = str3;
        }
        String str15 = (i & 16) != 0 ? orderAnalytics.buyOrSellLabel : str4;
        String str16 = (i & 32) != 0 ? orderAnalytics.type : str5;
        if ((i & 64) != 0) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 17;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                d5 = orderAnalytics.price;
                int i6 = 22 / 0;
            } else {
                d5 = orderAnalytics.price;
            }
            int i7 = i4 + 43;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            d5 = d2;
        }
        Double d7 = (i & 128) != 0 ? orderAnalytics.quantity : d3;
        String str17 = (i & 256) != 0 ? orderAnalytics.risk : str6;
        String str18 = (i & 512) != 0 ? orderAnalytics.variation : str7;
        Double d8 = (i & 1024) != 0 ? orderAnalytics.lastPrice : d4;
        if ((i & 2048) != 0) {
            int i9 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                String str19 = orderAnalytics.custody;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str11 = orderAnalytics.custody;
        } else {
            str11 = str8;
        }
        return orderAnalytics.copy(str12, d6, str13, str10, str15, str16, d5, d7, str17, str18, d8, str11, (i & 4096) != 0 ? orderAnalytics.orderExpiration : str9);
    }
}
