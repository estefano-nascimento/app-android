package br.com.xpinc.stock.exchange.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0014J|\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010-R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u0018\"\u0004\b4\u00105R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00102\u001a\u0004\b6\u0010\u0018\"\u0004\b7\u00105R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00108\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010;R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010\u001d\"\u0004\b>\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010@\u001a\u0004\bA\u0010\u001f\"\u0004\bB\u0010CR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010*\u001a\u0004\bD\u0010\u0014\"\u0004\bE\u0010-R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010*\u001a\u0004\bF\u0010\u0014\"\u0004\bG\u0010-"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "", "", "brokerCode", "Lbr/com/xpinc/stock/exchange/model/BookType;", "type", "", FirebaseAnalytics.Param.QUANTITY, FirebaseAnalytics.Param.PRICE, "", "updated", "Lbr/com/xpinc/stock/exchange/model/BookItemAction;", "updateAction", "", "position", "orderId", "stockString", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/exchange/model/BookType;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lbr/com/xpinc/stock/exchange/model/BookItemAction;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/exchange/model/BookType;", "component3", "()Ljava/lang/Double;", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "()Lbr/com/xpinc/stock/exchange/model/BookItemAction;", "component7", "()Ljava/lang/Integer;", "component8", "component9", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/exchange/model/BookType;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lbr/com/xpinc/stock/exchange/model/BookItemAction;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBrokerCode", "setBrokerCode", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/exchange/model/BookType;", "getType", "setType", "(Lbr/com/xpinc/stock/exchange/model/BookType;)V", "Ljava/lang/Double;", "getQuantity", "setQuantity", "(Ljava/lang/Double;)V", "getPrice", "setPrice", "Ljava/lang/Boolean;", "getUpdated", "setUpdated", "(Ljava/lang/Boolean;)V", "Lbr/com/xpinc/stock/exchange/model/BookItemAction;", "getUpdateAction", "setUpdateAction", "(Lbr/com/xpinc/stock/exchange/model/BookItemAction;)V", "Ljava/lang/Integer;", "getPosition", "setPosition", "(Ljava/lang/Integer;)V", "getOrderId", "setOrderId", "getStockString", "setStockString"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OfferBookEntity {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private String brokerCode;
    private String orderId;
    private Integer position;
    private Double price;
    private Double quantity;
    private String stockString;
    private BookType type;
    private BookItemAction updateAction;
    private Boolean updated;

    public OfferBookEntity(String str, BookType bookType, Double d, Double d2, Boolean bool, BookItemAction bookItemAction, Integer num, String str2, String str3) {
        this.brokerCode = str;
        this.type = bookType;
        this.quantity = d;
        this.price = d2;
        this.updated = bool;
        this.updateAction = bookItemAction;
        this.position = num;
        this.orderId = str2;
        this.stockString = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OfferBookEntity(String str, BookType bookType, Double d, Double d2, Boolean bool, BookItemAction bookItemAction, Integer num, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d3;
        Boolean bool2;
        BookItemAction bookItemAction2;
        Integer num2;
        String str4 = null;
        String str5 = (i & 1) != 0 ? null : str;
        BookType bookType2 = (i & 2) != 0 ? null : bookType;
        Double d4 = (i & 4) != 0 ? null : d;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessage + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 59 / 0;
            }
            int i4 = 2 % 2;
            d3 = null;
        } else {
            d3 = d2;
        }
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            bool2 = null;
        } else {
            bool2 = bool;
        }
        if ((i & 32) != 0) {
            int i8 = ColorUtils + 97;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                throw null;
            }
            bookItemAction2 = null;
        } else {
            bookItemAction2 = bookItemAction;
        }
        if ((i & 64) != 0) {
            int i9 = ColorUtils + 55;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                str4.hashCode();
                throw null;
            }
            num2 = null;
        } else {
            num2 = num;
        }
        String str6 = (i & 128) != 0 ? null : str2;
        if ((i & 256) != 0) {
            int i10 = 2 % 2;
        } else {
            str4 = str3;
        }
        this(str5, bookType2, d4, d3, bool2, bookItemAction2, num2, str6, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.brokerCode;
        BookType bookType = this.type;
        Double d = this.quantity;
        Double d2 = this.price;
        Boolean bool = this.updated;
        BookItemAction bookItemAction = this.updateAction;
        Integer num = this.position;
        String str2 = this.orderId;
        String str3 = this.stockString;
        StringBuilder sb = new StringBuilder("OfferBookEntity(brokerCode=");
        sb.append(str);
        sb.append(", type=");
        sb.append(bookType);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", price=");
        sb.append(d2);
        sb.append(", updated=");
        sb.append(bool);
        sb.append(", updateAction=");
        sb.append(bookItemAction);
        sb.append(", position=");
        sb.append(num);
        sb.append(", orderId=");
        sb.append(str2);
        sb.append(", stockString=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
        return string;
    }

    public final void setUpdated(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.updated = bool;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUpdateAction(BookItemAction bookItemAction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.updateAction = bookItemAction;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setType(BookType bookType) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.type = bookType;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setStockString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.stockString = str;
        int i5 = i3 + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setQuantity(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.quantity = d;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
    }

    public final void setPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.price = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setPosition(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.position = num;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOrderId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.orderId = str;
        if (i4 != 0) {
            int i5 = 7 / 0;
        }
        int i6 = i2 + 41;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setBrokerCode(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.brokerCode = str;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = 2 % 2;
        String str = this.brokerCode;
        int iHashCode7 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 3;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        BookType bookType = this.type;
        if (bookType == null) {
            int i7 = ColorUtils + 59;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = bookType.hashCode();
        }
        Double d = this.quantity;
        int iHashCode8 = d == null ? 0 : d.hashCode();
        Double d2 = this.price;
        int iHashCode9 = d2 == null ? 0 : d2.hashCode();
        Boolean bool = this.updated;
        if (bool == null) {
            int i9 = ColorUtils + 25;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = bool.hashCode();
        }
        BookItemAction bookItemAction = this.updateAction;
        if (bookItemAction == null) {
            int i11 = ColorUtils + 39;
            IsEnabledMessage = i11 % 128;
            iHashCode4 = i11 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode4 = bookItemAction.hashCode();
        }
        Integer num = this.position;
        if (num == null) {
            int i12 = IsEnabledMessage + 69;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = num.hashCode();
        }
        String str2 = this.orderId;
        if (str2 == null) {
            int i14 = IsEnabledMessage + 115;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            iHashCode6 = 0;
        } else {
            iHashCode6 = str2.hashCode();
        }
        String str3 = this.stockString;
        if (str3 != null) {
            int i16 = IsEnabledMessage + 111;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            iHashCode7 = str3.hashCode();
        }
        return (((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7;
    }

    public final Boolean getUpdated() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.updated;
        int i4 = i3 + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final BookItemAction getUpdateAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BookItemAction bookItemAction = this.updateAction;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bookItemAction;
    }

    public final BookType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        BookType bookType = this.type;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bookType;
    }

    public final String getStockString() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.stockString;
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        return str;
    }

    public final Double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.quantity;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getPosition() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.position;
        int i5 = i2 + 109;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBrokerCode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.brokerCode;
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferBookEntity)) {
            return false;
        }
        OfferBookEntity offerBookEntity = (OfferBookEntity) other;
        if (!Intrinsics.areEqual(this.brokerCode, offerBookEntity.brokerCode) || this.type != offerBookEntity.type || !Intrinsics.areEqual((Object) this.quantity, (Object) offerBookEntity.quantity)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.price, (Object) offerBookEntity.price)) {
            int i2 = IsEnabledMessage + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.updated, offerBookEntity.updated)) || this.updateAction != offerBookEntity.updateAction) {
            return false;
        }
        if (!Intrinsics.areEqual(this.position, offerBookEntity.position)) {
            int i4 = ColorUtils + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.orderId, offerBookEntity.orderId))) {
            return Intrinsics.areEqual(this.stockString, offerBookEntity.stockString);
        }
        int i6 = ColorUtils + 39;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final OfferBookEntity copy(String brokerCode, BookType type, Double quantity, Double price, Boolean updated, BookItemAction updateAction, Integer position, String orderId, String stockString) {
        int i = 2 % 2;
        OfferBookEntity offerBookEntity = new OfferBookEntity(brokerCode, type, quantity, price, updated, updateAction, position, orderId, stockString);
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return offerBookEntity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.stockString;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.orderId;
        int i4 = i3 + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.position;
        int i4 = i3 + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final BookItemAction component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        BookItemAction bookItemAction = this.updateAction;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return bookItemAction;
        }
        throw null;
    }

    public final Boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.updated;
        int i4 = i2 + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component4() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            d = this.price;
            int i4 = 16 / 0;
        } else {
            d = this.price;
        }
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double component3() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            d = this.quantity;
            int i4 = 22 / 0;
        } else {
            d = this.quantity;
        }
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final BookType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BookType bookType = this.type;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bookType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.brokerCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OfferBookEntity copy$default(OfferBookEntity offerBookEntity, String str, BookType bookType, Double d, Double d2, Boolean bool, BookItemAction bookItemAction, Integer num, String str2, String str3, int i, Object obj) {
        Double d3;
        BookItemAction bookItemAction2;
        Integer num2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 29;
        ColorUtils = i4 % 128;
        String str4 = (i4 % 2 == 0 || (i & 1) == 0) ? str : offerBookEntity.brokerCode;
        BookType bookType2 = (i & 2) != 0 ? offerBookEntity.type : bookType;
        Double d4 = (i & 4) != 0 ? offerBookEntity.quantity : d;
        if ((i & 8) != 0) {
            int i5 = i3 + 25;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            d3 = offerBookEntity.price;
        } else {
            d3 = d2;
        }
        Boolean bool2 = (i & 16) != 0 ? offerBookEntity.updated : bool;
        if ((i & 32) != 0) {
            int i7 = ColorUtils + 51;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            bookItemAction2 = offerBookEntity.updateAction;
        } else {
            bookItemAction2 = bookItemAction;
        }
        if ((i & 64) != 0) {
            int i9 = IsEnabledMessage + 61;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                Integer num3 = offerBookEntity.position;
                throw null;
            }
            num2 = offerBookEntity.position;
        } else {
            num2 = num;
        }
        return offerBookEntity.copy(str4, bookType2, d4, d3, bool2, bookItemAction2, num2, (i & 128) != 0 ? offerBookEntity.orderId : str2, (i & 256) != 0 ? offerBookEntity.stockString : str3);
    }

    public OfferBookEntity() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
