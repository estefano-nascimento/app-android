package br.com.xpinc.stock.trading.order.data.model;

import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda56;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingAsset;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderAction;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderAdicionalFields;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderDialog;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderItem;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderItemDetail;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderItemDialogInfo;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderPushItem;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingSide;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingStatus;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingType;
import com.dynatrace.android.agent.Global;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\u0016\u0010\u0000\u001a\u00020\u0007*\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\n\u0010\u0000\u001a\u00020\t*\u00020\n\u001a\n\u0010\u0000\u001a\u00020\u000b*\u00020\f\u001a\n\u0010\u0000\u001a\u00020\r*\u00020\u000e\u001a\n\u0010\u0000\u001a\u00020\u000f*\u00020\u0010\u001a\n\u0010\u0000\u001a\u00020\u0011*\u00020\u0012\u001a\n\u0010\u0000\u001a\u00020\u0013*\u00020\u0014\u001a\n\u0010\u0000\u001a\u00020\u0015*\u00020\u0016\u001a\n\u0010\u0000\u001a\u00020\u0017*\u00020\u0018\u001a\u0016\u0010\u0000\u001a\u00020\u0019*\u00020\u001a2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u001b"}, d2 = {"convertToModel", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemResponse;", "account", "", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderPushItemResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingAsset;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingAssetResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingStatus;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingStatusResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingSide;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingSideResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingType;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingTypeResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDetail;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDetailResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderActionResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderDialogResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderItemDialogInfoResponse;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderAdicionalFieldsResponse;", "order_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderResponseMapperKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i5 | i6;
        int i8 = ~i3;
        int i9 = i7 | i8;
        int i10 = ~(i8 | i5);
        int i11 = (~i7) | i10;
        int i12 = i10 | (~((~i5) | (~i6)));
        int i13 = i5 + i6 + i4 + (1699743442 * i2) + (2071835342 * i);
        int i14 = i13 * i13;
        int i15 = ((i5 * (-557635572)) - 1375207424) + ((-557635572) * i6) + (i9 * (-2106796043)) + (2106796043 * i11) + ((-2106796043) * i12) + (1630535680 * i4) + ((-648019968) * i2) + ((-1801453568) * i) + (1296564224 * i14);
        int i16 = ((i5 * (-355764420)) - 259725689) + (i6 * (-355764420)) + (i9 * 521) + (i11 * AppToAppConstants.ERROR_CARD_IDV_NOT_SUPPORTED) + (i12 * 521) + (i4 * (-355763899)) + (i2 * 2119243930) + (i * (-943812730)) + (i14 * (-597164032));
        if (i15 + (i16 * i16 * 58195968) != 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse = (StockTradingOrderItemDialogInfoResponse) objArr[0];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemDialogInfoResponse, "");
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo = new StockTradingOrderItemDialogInfo(stockTradingOrderItemDialogInfoResponse.getTitle(), stockTradingOrderItemDialogInfoResponse.getDescription(), stockTradingOrderItemDialogInfoResponse.getType());
        int i18 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        return stockTradingOrderItemDialogInfo;
    }

    public static final StockTradingOrder FlutterError(StockTradingOrderResponse stockTradingOrderResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderResponse, "");
        String urlSse = stockTradingOrderResponse.getUrlSse();
        List<StockTradingOrderItemResponse> orders = stockTradingOrderResponse.getOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(orders, 10));
        Iterator<T> it = orders.iterator();
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(FlutterError((StockTradingOrderItemResponse) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        List<StockTradingOrderPushItemResponse> pushNotifications = stockTradingOrderResponse.getPushNotifications();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(pushNotifications, 10));
        Iterator<T> it2 = pushNotifications.iterator();
        while (it2.hasNext()) {
            arrayList3.add(ColorUtilsCompanion((StockTradingOrderPushItemResponse) it2.next()));
        }
        return new StockTradingOrder(urlSse, arrayList2, arrayList3);
    }

    private static /* synthetic */ StockTradingOrderItem FlutterError(StockTradingOrderItemResponse stockTradingOrderItemResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(stockTradingOrderItemResponse, null);
            obj.hashCode();
            throw null;
        }
        StockTradingOrderItem stockTradingOrderItemFlutterError = FlutterError(stockTradingOrderItemResponse, null);
        int i3 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingOrderItemFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static final StockTradingOrderItem FlutterError(StockTradingOrderItemResponse stockTradingOrderItemResponse, String str) {
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemResponse, "");
        String orderId = stockTradingOrderItemResponse.getOrderId();
        StockTradingAsset stockTradingAssetColorUtils = ColorUtils(stockTradingOrderItemResponse.getAsset());
        StockTradingStatus stockTradingStatusIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderItemResponse.getStatus());
        StockTradingSide stockTradingSideColorUtilsCompanion = ColorUtilsCompanion(stockTradingOrderItemResponse.getSide());
        StockTradingType stockTradingTypeIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderItemResponse.getType());
        int executedQuantity = stockTradingOrderItemResponse.getExecutedQuantity();
        int sentQuantity = stockTradingOrderItemResponse.getSentQuantity();
        double sentPrice = stockTradingOrderItemResponse.getSentPrice();
        List<StockTradingOrderItemDetailResponse> detail = stockTradingOrderItemResponse.getDetail();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(detail, 10));
        Iterator<T> it = detail.iterator();
        while (it.hasNext()) {
            arrayList.add(ColorUtilsCompanion((StockTradingOrderItemDetailResponse) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        StockTradingOrderAction stockTradingOrderAction = (StockTradingOrderAction) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{stockTradingOrderItemResponse.getAction()}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 844412486, -844412486);
        StockTradingOrderItemDialogInfoResponse dialogInfo = stockTradingOrderItemResponse.getDialogInfo();
        StockTradingOrderAdicionalFields stockTradingOrderAdicionalFieldsColorUtils = null;
        if (dialogInfo != null) {
            stockTradingOrderItemDialogInfo = (StockTradingOrderItemDialogInfo) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{dialogInfo}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1093153415, -1093153414);
        } else {
            stockTradingOrderItemDialogInfo = null;
        }
        StockTradingOrderAdicionalFieldsResponse adicionalFields = stockTradingOrderItemResponse.getAdicionalFields();
        if (adicionalFields != null) {
            stockTradingOrderAdicionalFieldsColorUtils = ColorUtils(adicionalFields, str);
        } else {
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        StockTradingOrderItem stockTradingOrderItem = new StockTradingOrderItem(orderId, stockTradingAssetColorUtils, stockTradingStatusIsEnabledMessageCompanion, stockTradingSideColorUtilsCompanion, stockTradingTypeIsEnabledMessageCompanion, executedQuantity, sentQuantity, sentPrice, arrayList2, stockTradingOrderAction, stockTradingOrderItemDialogInfo, stockTradingOrderAdicionalFieldsColorUtils);
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderItem;
    }

    private static /* synthetic */ StockTradingOrderPushItem ColorUtilsCompanion(StockTradingOrderPushItemResponse stockTradingOrderPushItemResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderPushItem stockTradingOrderPushItemIsEnabledMessage = IsEnabledMessage(stockTradingOrderPushItemResponse, null);
        int i4 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderPushItemIsEnabledMessage;
        }
        throw null;
    }

    public static final StockTradingOrderPushItem IsEnabledMessage(StockTradingOrderPushItemResponse stockTradingOrderPushItemResponse, String str) {
        boolean zAreEqual;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemResponse, "");
        String confirmationId = stockTradingOrderPushItemResponse.getConfirmationId();
        StockTradingAsset stockTradingAssetColorUtils = ColorUtils(stockTradingOrderPushItemResponse.getAsset());
        StockTradingStatus stockTradingStatusIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderPushItemResponse.getStatus());
        StockTradingSide stockTradingSideColorUtilsCompanion = ColorUtilsCompanion(stockTradingOrderPushItemResponse.getSide());
        StockTradingType stockTradingTypeIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderPushItemResponse.getType());
        String message = stockTradingOrderPushItemResponse.getMessage();
        List<StockTradingOrderItemDetailResponse> detail = stockTradingOrderPushItemResponse.getDetail();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(detail, 10));
        Iterator<T> it = detail.iterator();
        while (it.hasNext()) {
            arrayList.add(ColorUtilsCompanion((StockTradingOrderItemDetailResponse) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        StockTradingOrderAction stockTradingOrderAction = (StockTradingOrderAction) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{stockTradingOrderPushItemResponse.getAction()}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 844412486, -844412486);
        StockTradingOrderDialog stockTradingOrderDialogIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderPushItemResponse.getAcceptDialog());
        StockTradingOrderDialog stockTradingOrderDialogIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(stockTradingOrderPushItemResponse.getRejectDialog());
        if (stockTradingOrderPushItemResponse.getUserAccount() == null || str == null) {
            int i2 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            zAreEqual = true;
        } else {
            int i4 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            zAreEqual = Intrinsics.areEqual(stockTradingOrderPushItemResponse.getUserAccount(), str);
        }
        return new StockTradingOrderPushItem(confirmationId, stockTradingStatusIsEnabledMessageCompanion, stockTradingSideColorUtilsCompanion, stockTradingTypeIsEnabledMessageCompanion, stockTradingAssetColorUtils, message, arrayList2, stockTradingOrderAction, stockTradingOrderDialogIsEnabledMessageCompanion, stockTradingOrderDialogIsEnabledMessageCompanion2, zAreEqual);
    }

    private static StockTradingAsset ColorUtils(StockTradingAssetResponse stockTradingAssetResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingAssetResponse, "");
        StockTradingAsset stockTradingAsset = new StockTradingAsset(stockTradingAssetResponse.getImage(), stockTradingAssetResponse.getSymbol(), stockTradingAssetResponse.getDescription());
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingAsset;
    }

    private static StockTradingStatus IsEnabledMessageCompanion(StockTradingStatusResponse stockTradingStatusResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStatusResponse, "");
        StockTradingStatus stockTradingStatus = new StockTradingStatus(stockTradingStatusResponse.getId(), stockTradingStatusResponse.getDescription(), stockTradingStatusResponse.getDate());
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingSide ColorUtilsCompanion(StockTradingSideResponse stockTradingSideResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingSideResponse, "");
        StockTradingSide stockTradingSide = new StockTradingSide(stockTradingSideResponse.getId(), stockTradingSideResponse.getDescription());
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSide;
    }

    private static StockTradingType IsEnabledMessageCompanion(StockTradingTypeResponse stockTradingTypeResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTypeResponse, "");
        StockTradingType stockTradingType = new StockTradingType(stockTradingTypeResponse.getId(), stockTradingTypeResponse.getDescription());
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingType;
    }

    private static StockTradingOrderItemDetail ColorUtilsCompanion(StockTradingOrderItemDetailResponse stockTradingOrderItemDetailResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemDetailResponse, "");
        String key = stockTradingOrderItemDetailResponse.getKey();
        boolean zIsKeyBold = stockTradingOrderItemDetailResponse.isKeyBold();
        String value = stockTradingOrderItemDetailResponse.getValue();
        if (value == null) {
            int i4 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            value = Global.HYPHEN;
        }
        return new StockTradingOrderItemDetail(key, zIsKeyBold, value, stockTradingOrderItemDetailResponse.isValueBold());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingOrderActionResponse stockTradingOrderActionResponse = (StockTradingOrderActionResponse) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderActionResponse, "");
        StockTradingOrderAction stockTradingOrderAction = new StockTradingOrderAction(stockTradingOrderActionResponse.getShowEdit(), stockTradingOrderActionResponse.getShowCancel(), stockTradingOrderActionResponse.getShowResend(), stockTradingOrderActionResponse.getShowApprove(), stockTradingOrderActionResponse.getShowReject(), stockTradingOrderActionResponse.getShowDetails());
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderAction;
        }
        throw null;
    }

    private static StockTradingOrderDialog IsEnabledMessageCompanion(StockTradingOrderDialogResponse stockTradingOrderDialogResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDialogResponse, "");
        StockTradingOrderDialog stockTradingOrderDialog = new StockTradingOrderDialog(stockTradingOrderDialogResponse.getTitle(), stockTradingOrderDialogResponse.getDescription(), stockTradingOrderDialogResponse.getPositiveButton(), stockTradingOrderDialogResponse.getNegativeButton());
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return stockTradingOrderDialog;
    }

    private static StockTradingOrderAdicionalFields ColorUtils(StockTradingOrderAdicionalFieldsResponse stockTradingOrderAdicionalFieldsResponse, String str) {
        boolean zAreEqual;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderAdicionalFieldsResponse, "");
        String orderId = stockTradingOrderAdicionalFieldsResponse.getOrderId();
        String origClOrderId = stockTradingOrderAdicionalFieldsResponse.getOrigClOrderId();
        String module = stockTradingOrderAdicionalFieldsResponse.getModule();
        int timeInForce = stockTradingOrderAdicionalFieldsResponse.getTimeInForce();
        String expireDate = stockTradingOrderAdicionalFieldsResponse.getExpireDate();
        String uniqueId = stockTradingOrderAdicionalFieldsResponse.getUniqueId();
        if (stockTradingOrderAdicionalFieldsResponse.getUserAccount() == null || str == null) {
            int i2 = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            zAreEqual = true;
        } else {
            int i4 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                zAreEqual = Intrinsics.areEqual(stockTradingOrderAdicionalFieldsResponse.getUserAccount(), str);
                int i5 = 99 / 0;
            } else {
                zAreEqual = Intrinsics.areEqual(stockTradingOrderAdicionalFieldsResponse.getUserAccount(), str);
            }
        }
        return new StockTradingOrderAdicionalFields(orderId, origClOrderId, module, timeInForce, expireDate, uniqueId, zAreEqual);
    }

    private static StockTradingOrderItemDialogInfo ColorUtilsCompanion(StockTradingOrderItemDialogInfoResponse stockTradingOrderItemDialogInfoResponse) {
        return (StockTradingOrderItemDialogInfo) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{stockTradingOrderItemDialogInfoResponse}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1093153415, -1093153414);
    }

    private static StockTradingOrderAction ColorUtils(StockTradingOrderActionResponse stockTradingOrderActionResponse) {
        return (StockTradingOrderAction) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{stockTradingOrderActionResponse}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 844412486, -844412486);
    }
}
