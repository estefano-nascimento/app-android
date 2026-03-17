package br.com.xpinc.stock.exchange.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014Jd\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b(\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b*\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookItem;", "", "", "position", "", FirebaseAnalytics.Param.PRICE, "qty", "", "orderId", "broker", "entryType", "updateAction", "<init>", "(Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/Double;", "component3", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/model/BookItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getPosition", "Ljava/lang/Double;", "getPrice", "getQty", "Ljava/lang/String;", "getOrderId", "getBroker", "getEntryType", "getUpdateAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BookItem {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String broker;
    private final Integer entryType;
    private final String orderId;
    private final Integer position;
    private final Double price;
    private final Double qty;
    private final String updateAction;

    public BookItem(Integer num, Double d, Double d2, String str, String str2, Integer num2, String str3) {
        this.position = num;
        this.price = d;
        this.qty = d2;
        this.orderId = str;
        this.broker = str2;
        this.entryType = num2;
        this.updateAction = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BookItem(Integer num, Double d, Double d2, String str, String str2, Integer num2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d3;
        Double d4;
        String str4;
        Integer num3 = (i & 1) != 0 ? null : num;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            d3 = null;
        } else {
            d3 = d;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            d4 = null;
        } else {
            d4 = d2;
        }
        String str5 = (i & 8) != 0 ? null : str;
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessageCompanion + 39;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 47 / 0;
            }
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 32) != 0) {
            int i8 = IsEnabledMessageCompanion + 69;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            num2 = Integer.valueOf(BookItemType.UNKNOWN.getCode());
            int i10 = 2 % 2;
        }
        this(num3, d3, d4, str5, str4, num2, (i & 64) != 0 ? null : str3);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.position;
        Double d = this.price;
        Double d2 = this.qty;
        String str = this.orderId;
        String str2 = this.broker;
        Integer num2 = this.entryType;
        String str3 = this.updateAction;
        StringBuilder sb = new StringBuilder("BookItem(position=");
        sb.append(num);
        sb.append(", price=");
        sb.append(d);
        sb.append(", qty=");
        sb.append(d2);
        sb.append(", orderId=");
        sb.append(str);
        sb.append(", broker=");
        sb.append(str2);
        sb.append(", entryType=");
        sb.append(num2);
        sb.append(", updateAction=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.position;
        int iHashCode3 = 1;
        if (num == null) {
            int i5 = i3 + 15;
            IsEnabledMessageCompanion = i5 % 128;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = num.hashCode();
        }
        Double d = this.price;
        int iHashCode4 = d == null ? 0 : d.hashCode();
        Double d2 = this.qty;
        if (d2 == null) {
            int i6 = ColorUtils + 53;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d2.hashCode();
        }
        String str = this.orderId;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.broker;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        Integer num2 = this.entryType;
        if (num2 == null) {
            int i8 = ColorUtils + 7;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                iHashCode3 = 0;
            }
        } else {
            iHashCode3 = num2.hashCode();
        }
        String str3 = this.updateAction;
        return (((((((((((iHashCode * 31) + iHashCode4) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode3) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    public final String getUpdateAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.updateAction;
        }
        throw null;
    }

    public final Double getQty() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.qty;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
        return d;
    }

    public final Double getPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.price;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getPosition() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.position;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public final Integer getEntryType() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            num = this.entryType;
            int i4 = 24 / 0;
        } else {
            num = this.entryType;
        }
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getBroker() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.broker;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.exchange.model.BookItem) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.stock.exchange.model.BookItem) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.position, r6.position) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.price, (java.lang.Object) r6.price) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.qty, (java.lang.Object) r6.qty) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.orderId, r6.orderId)) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.broker, r6.broker) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.entryType, r6.entryType) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r6 = br.com.xpinc.stock.exchange.model.BookItem.ColorUtils + 11;
        br.com.xpinc.stock.exchange.model.BookItem.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if ((r6 % 2) == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.updateAction, r6.updateAction) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r6 = br.com.xpinc.stock.exchange.model.BookItem.IsEnabledMessageCompanion + 5;
        br.com.xpinc.stock.exchange.model.BookItem.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.model.BookItem.ColorUtils
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.model.BookItem.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 70
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.exchange.model.BookItem
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.stock.exchange.model.BookItem r6 = (br.com.xpinc.stock.exchange.model.BookItem) r6
            java.lang.Integer r1 = r5.position
            java.lang.Integer r4 = r6.position
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2b
            return r3
        L2b:
            java.lang.Double r1 = r5.price
            java.lang.Double r4 = r6.price
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L36
            return r3
        L36:
            java.lang.Double r1 = r5.qty
            java.lang.Double r4 = r6.qty
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L41
            return r3
        L41:
            java.lang.String r1 = r5.orderId
            java.lang.String r4 = r6.orderId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r2
            if (r1 == 0) goto L4d
            return r3
        L4d:
            java.lang.String r1 = r5.broker
            java.lang.String r4 = r6.broker
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L58
            return r3
        L58:
            java.lang.Integer r1 = r5.entryType
            java.lang.Integer r4 = r6.entryType
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L6f
            int r6 = br.com.xpinc.stock.exchange.model.BookItem.ColorUtils
            int r6 = r6 + 11
            int r1 = r6 % 128
            br.com.xpinc.stock.exchange.model.BookItem.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L6e
            return r2
        L6e:
            return r3
        L6f:
            java.lang.String r1 = r5.updateAction
            java.lang.String r6 = r6.updateAction
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L83
            int r6 = br.com.xpinc.stock.exchange.model.BookItem.IsEnabledMessageCompanion
            int r6 = r6 + 5
            int r1 = r6 % 128
            br.com.xpinc.stock.exchange.model.BookItem.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L83:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.model.BookItem.equals(java.lang.Object):boolean");
    }

    public final BookItem copy(Integer position, Double price, Double qty, String orderId, String broker, Integer entryType, String updateAction) {
        int i = 2 % 2;
        BookItem bookItem = new BookItem(position, price, qty, orderId, broker, entryType, updateAction);
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 85 / 0;
        }
        return bookItem;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.updateAction;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.entryType;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.broker;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderId;
        }
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.qty;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return d;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        throw null;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.position;
        int i4 = i2 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public static /* synthetic */ BookItem copy$default(BookItem bookItem, Integer num, Double d, Double d2, String str, String str2, Integer num2, String str3, int i, Object obj) {
        Integer num3;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 105;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Integer num4 = bookItem.position;
                throw null;
            }
            num = bookItem.position;
        }
        Integer num5 = num;
        if ((i & 2) != 0) {
            d = bookItem.price;
            int i4 = IsEnabledMessageCompanion + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        Double d3 = d;
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 83;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            d2 = bookItem.qty;
        }
        Double d4 = d2;
        if ((i & 8) != 0) {
            str = bookItem.orderId;
            int i8 = IsEnabledMessageCompanion + 15;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        String str4 = str;
        if ((i & 16) != 0) {
            str2 = bookItem.broker;
        }
        String str5 = str2;
        if ((i & 32) != 0) {
            int i10 = ColorUtils + 1;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                num3 = bookItem.entryType;
                int i11 = 53 / 0;
            } else {
                num3 = bookItem.entryType;
            }
            num2 = num3;
        }
        Integer num6 = num2;
        if ((i & 64) != 0) {
            str3 = bookItem.updateAction;
        }
        return bookItem.copy(num5, d3, d4, str4, str5, num6, str3);
    }

    public BookItem() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
