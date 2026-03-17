package br.com.xpinc.stock.trading.order.presentation.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019JV\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0010J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010(R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010,R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010,R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010,"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderUIModel;", "", "", "urlSse", "", "countOrderTerm", "", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "externalOrders", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "orders", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "pushNotifications", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "countExternalOrders", "()I", "countOrderPush", "", "hasExternalOrder", "()Z", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "copy", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderUIModel;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getUrlSse", "I", "getCountOrderTerm", "setCountOrderTerm", "(I)V", "Ljava/util/List;", "getExternalOrders", "setExternalOrders", "(Ljava/util/List;)V", "getOrders", "setOrders", "getPushNotifications", "setPushNotifications"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderUIModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private int countOrderTerm;
    private List<StockTradingExternalOrderBannerUIModel> externalOrders;
    private List<StockTradingOrderItemUIModel> orders;
    private List<StockTradingOrderPushItemUIModel> pushNotifications;
    private final String urlSse;

    public StockTradingOrderUIModel(String str, int i, List<StockTradingExternalOrderBannerUIModel> list, List<StockTradingOrderItemUIModel> list2, List<StockTradingOrderPushItemUIModel> list3) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(list3, "");
        this.urlSse = str;
        this.countOrderTerm = i;
        this.externalOrders = list;
        this.orders = list2;
        this.pushNotifications = list3;
    }

    public /* synthetic */ StockTradingOrderUIModel(String str, int i, List list, ArrayList arrayList, ArrayList arrayList2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            int i3 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str = null;
        }
        int i6 = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            list = new ArrayList();
            int i7 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        this(str, i6, list, (i2 & 8) != 0 ? new ArrayList() : arrayList, (i2 & 16) != 0 ? new ArrayList() : arrayList2);
    }

    public final int countExternalOrders() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            hasExternalOrder();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zHasExternalOrder = hasExternalOrder();
        int i3 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 18 / 0;
        }
        return zHasExternalOrder ? 1 : 0;
    }

    public final int countOrderPush() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int size = i2 % 2 == 0 ? this.pushNotifications.size() >>> countExternalOrders() : this.pushNotifications.size() + countExternalOrders();
        int i3 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 49 / 0;
        }
        return size;
    }

    public final boolean hasExternalOrder() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        boolean zIsEmpty = i2 % 2 == 0 ? this.externalOrders.isEmpty() : !this.externalOrders.isEmpty();
        int i3 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return zIsEmpty;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.urlSse;
        int i2 = this.countOrderTerm;
        List<StockTradingExternalOrderBannerUIModel> list = this.externalOrders;
        List<StockTradingOrderItemUIModel> list2 = this.orders;
        List<StockTradingOrderPushItemUIModel> list3 = this.pushNotifications;
        StringBuilder sb = new StringBuilder("StockTradingOrderUIModel(urlSse=");
        sb.append(str);
        sb.append(", countOrderTerm=");
        sb.append(i2);
        sb.append(", externalOrders=");
        sb.append(list);
        sb.append(", orders=");
        sb.append(list2);
        sb.append(", pushNotifications=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final void setPushNotifications(List<StockTradingOrderPushItemUIModel> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.pushNotifications = list;
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setOrders(List<StockTradingOrderItemUIModel> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.orders = list;
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setExternalOrders(List<StockTradingExternalOrderBannerUIModel> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.externalOrders = list;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCountOrderTerm(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        this.countOrderTerm = i;
        int i6 = i3 + 15;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        String str = this.urlSse;
        if (str == null) {
            int i6 = i3 + 85;
            ColorUtilsCompanion = i6 % 128;
            i = i6 % 2 != 0 ? 1 : 0;
        } else {
            int iHashCode = str.hashCode();
            int i7 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = iHashCode;
        }
        return (((((((i * 31) + this.countOrderTerm) * 31) + this.externalOrders.hashCode()) * 31) + this.orders.hashCode()) * 31) + this.pushNotifications.hashCode();
    }

    public final String getUrlSse() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.urlSse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<StockTradingOrderPushItemUIModel> getPushNotifications() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.pushNotifications;
        }
        throw null;
    }

    public final List<StockTradingOrderItemUIModel> getOrders() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<StockTradingOrderItemUIModel> list = this.orders;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<StockTradingExternalOrderBannerUIModel> getExternalOrders() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<StockTradingExternalOrderBannerUIModel> list = this.externalOrders;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCountOrderTerm() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.countOrderTerm;
        int i6 = i3 + 67;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 38 / 0;
        }
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderUIModel)) {
            return false;
        }
        StockTradingOrderUIModel stockTradingOrderUIModel = (StockTradingOrderUIModel) other;
        if (!Intrinsics.areEqual(this.urlSse, stockTradingOrderUIModel.urlSse)) {
            int i4 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.countOrderTerm != stockTradingOrderUIModel.countOrderTerm) {
            int i6 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.externalOrders, stockTradingOrderUIModel.externalOrders)) {
            int i7 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.orders, stockTradingOrderUIModel.orders)) {
            return Intrinsics.areEqual(this.pushNotifications, stockTradingOrderUIModel.pushNotifications);
        }
        int i9 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final StockTradingOrderUIModel copy(String urlSse, int countOrderTerm, List<StockTradingExternalOrderBannerUIModel> externalOrders, List<StockTradingOrderItemUIModel> orders, List<StockTradingOrderPushItemUIModel> pushNotifications) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(externalOrders, "");
        Intrinsics.checkNotNullParameter(orders, "");
        Intrinsics.checkNotNullParameter(pushNotifications, "");
        StockTradingOrderUIModel stockTradingOrderUIModel = new StockTradingOrderUIModel(urlSse, countOrderTerm, externalOrders, orders, pushNotifications);
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderUIModel;
    }

    public final List<StockTradingOrderPushItemUIModel> component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.pushNotifications;
        }
        throw null;
    }

    public final List<StockTradingOrderItemUIModel> component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<StockTradingOrderItemUIModel> list = this.orders;
        int i4 = i3 + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<StockTradingExternalOrderBannerUIModel> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.externalOrders;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.countOrderTerm;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.urlSse;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrderUIModel copy$default(StockTradingOrderUIModel stockTradingOrderUIModel, String str, int i, List list, List list2, List list3, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = stockTradingOrderUIModel.urlSse;
        }
        String str2 = str;
        if ((i2 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i = stockTradingOrderUIModel.countOrderTerm;
        }
        int i6 = i;
        if ((i2 & 4) != 0) {
            int i7 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                List<StockTradingExternalOrderBannerUIModel> list4 = stockTradingOrderUIModel.externalOrders;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = stockTradingOrderUIModel.externalOrders;
        }
        List list5 = list;
        if ((i2 & 8) != 0) {
            list2 = stockTradingOrderUIModel.orders;
            int i8 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        List list6 = list2;
        if ((i2 & 16) != 0) {
            int i10 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            list3 = stockTradingOrderUIModel.pushNotifications;
        }
        return stockTradingOrderUIModel.copy(str2, i6, list5, list6, list3);
    }

    public StockTradingOrderUIModel() {
        this(null, 0, null, null, null, 31, null);
    }
}
