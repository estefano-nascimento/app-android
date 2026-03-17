package br.com.xpinc.stock.trading.order.presentation.model.mapper;

import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.trading.externalorder.domain.model.StockTradingExternalOrder;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderAction;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderAdicionalFields;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderDialog;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderItem;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderItemDetail;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderItemDialogInfo;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderPushItem;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingAdicionalFieldsUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingExternalOrderBannerUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderActionUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderDialogUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDetailUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingOrderStatusColor;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailActionUIModel;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailDialogInfoUIModel;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\f\u001a\u00020\u0013*\u00020\u0012¢\u0006\u0004\b\f\u0010\u0014\u001a\u0011\u0010\f\u001a\u00020\u0016*\u00020\u0015¢\u0006\u0004\b\f\u0010\u0017\u001a\u0011\u0010\u0004\u001a\u00020\u0019*\u00020\u0018¢\u0006\u0004\b\u0004\u0010\u001a\u001a\u0011\u0010\b\u001a\u00020\u001b*\u00020\u0007¢\u0006\u0004\b\b\u0010\u001c\u001a\u0011\u0010\f\u001a\u00020\u001e*\u00020\u001d¢\u0006\u0004\b\f\u0010\u001f\u001a\u0011\u0010!\u001a\u00020\u001d*\u00020 ¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010\u0010\u001a\u00020$*\u00020#¢\u0006\u0004\b\u0010\u0010%\u001a\u0011\u0010\f\u001a\u00020#*\u00020&¢\u0006\u0004\b\f\u0010'"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderUIModel;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderUIModel;Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;)V", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItem;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderPushItem;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDetail;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDetail;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderDialog;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderDialogUIModel;", "Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "(Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAction;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderActionUIModel;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;", "FlutterError", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderAdicionalFields;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingAdicionalFieldsUIModel;", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderItemDialogInfo;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDialogInfoUIModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderUIModelMapperKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i6;
        int i9 = ~i2;
        int i10 = (~(i7 | i8 | i9)) | (~(i6 | i2));
        int i11 = ~(i7 | i9);
        int i12 = i6 | i11;
        int i13 = (~(i2 | i4)) | i11 | (~(i8 | i4));
        int i14 = i4 + i6 + i3 + (296844165 * i5) + (1729652556 * i);
        int i15 = i14 * i14;
        int i16 = ((i4 * 599922083) - 580124672) + (599922083 * i6) + (2088888926 * i10) + ((-117189444) * i12) + ((-2088888926) * i13) + ((-1606156288) * i3) + ((-279707648) * i5) + ((-265289728) * i) + (2117271552 * i15);
        int i17 = (i4 * (-1181628991)) + 1322814002 + (i6 * (-1181628991)) + (i10 * (-118)) + (i12 * (-236)) + (i13 * 118) + (i3 * (-1181629109)) + (i5 * (-698251017)) + (i * 1773125444) + (i15 * 938541056);
        return i16 + ((i17 * i17) * (-109772800)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    public static final void IsEnabledMessageCompanion(StockTradingOrderUIModel stockTradingOrderUIModel, StockTradingOrder stockTradingOrder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderUIModel, "");
        Intrinsics.checkNotNullParameter(stockTradingOrder, "");
        List<StockTradingOrderItem> orders = stockTradingOrder.getOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(orders, 10));
        Iterator<T> it = orders.iterator();
        while (it.hasNext()) {
            arrayList.add(ColorUtils((StockTradingOrderItem) it.next()));
        }
        stockTradingOrderUIModel.setOrders(TypeIntrinsics.asMutableList(arrayList));
        List<StockTradingOrderPushItem> pushNotifications = stockTradingOrder.getPushNotifications();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(pushNotifications, 10));
        Iterator<T> it2 = pushNotifications.iterator();
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        while (it2.hasNext()) {
            int i4 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                arrayList2.add(IsEnabledMessage((StockTradingOrderPushItem) it2.next()));
                throw null;
            }
            arrayList2.add(IsEnabledMessage((StockTradingOrderPushItem) it2.next()));
        }
        stockTradingOrderUIModel.setPushNotifications(TypeIntrinsics.asMutableList(arrayList2));
    }

    public static final StockTradingOrderItemUIModel ColorUtils(StockTradingOrderItem stockTradingOrderItem) {
        String str;
        StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModelFlutterError;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItem, "");
        String orderId = stockTradingOrderItem.getOrderId();
        String image = stockTradingOrderItem.getAsset().getImage();
        String symbol = stockTradingOrderItem.getAsset().getSymbol();
        String description = stockTradingOrderItem.getAsset().getDescription();
        String date = stockTradingOrderItem.getStatus().getDate();
        String description2 = stockTradingOrderItem.getStatus().getDescription();
        StockTradingOrderStatusColor.Companion companion = StockTradingOrderStatusColor.INSTANCE;
        int color = StockTradingOrderStatusColor.Companion.ColorUtils(stockTradingOrderItem.getStatus().getId()).getColor();
        int id = stockTradingOrderItem.getSide().getId();
        String description3 = stockTradingOrderItem.getSide().getDescription();
        String description4 = stockTradingOrderItem.getSide().getDescription();
        String description5 = stockTradingOrderItem.getType().getDescription();
        StringBuilder sb = new StringBuilder();
        sb.append(description4);
        sb.append(" | ");
        sb.append(description5);
        String string = sb.toString();
        String description6 = stockTradingOrderItem.getType().getDescription();
        int sentQuantity = stockTradingOrderItem.getSentQuantity();
        int executedQuantity = stockTradingOrderItem.getExecutedQuantity();
        StringBuilder sb2 = new StringBuilder("Qtd. ");
        sb2.append(sentQuantity);
        sb2.append(" | Qtd. Exec ");
        sb2.append(executedQuantity);
        String string2 = sb2.toString();
        double sentPrice = stockTradingOrderItem.getSentPrice();
        String strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(stockTradingOrderItem.getSentPrice()));
        int sentQuantity2 = stockTradingOrderItem.getSentQuantity();
        List<StockTradingOrderItemDetail> detail = stockTradingOrderItem.getDetail();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(detail, 10));
        Iterator<T> it = detail.iterator();
        while (true) {
            str = description6;
            if (!it.hasNext()) {
                break;
            }
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(ColorUtilsCompanion((StockTradingOrderItemDetail) it.next()));
            int i4 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            description6 = str;
        }
        ArrayList arrayList2 = arrayList;
        StockTradingOrderActionUIModel stockTradingOrderActionUIModel = (StockTradingOrderActionUIModel) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), new Object[]{stockTradingOrderItem.getAction()}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1799825254, ErrorTypeConstructor.ColorUtils(), 1799825255);
        StockTradingOrderItemDialogInfo dialogInfo = stockTradingOrderItem.getDialogInfo();
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel = dialogInfo != null ? (StockTradingOrderItemDialogInfoUIModel) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), new Object[]{dialogInfo}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 360030798, ErrorTypeConstructor.ColorUtils(), -360030798) : null;
        StockTradingOrderAdicionalFields adicionalFields = stockTradingOrderItem.getAdicionalFields();
        if (adicionalFields != null) {
            int i6 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            stockTradingAdicionalFieldsUIModelFlutterError = FlutterError(adicionalFields);
        } else {
            stockTradingAdicionalFieldsUIModelFlutterError = null;
        }
        StockTradingOrderItemUIModel stockTradingOrderItemUIModel = new StockTradingOrderItemUIModel(orderId, date, description2, color, sentQuantity2, image, symbol, description, string2, sentPrice, strIsEnabledMessageCompanion, str, id, description3, string, arrayList2, stockTradingOrderActionUIModel, stockTradingOrderItemDialogInfoUIModel, stockTradingAdicionalFieldsUIModelFlutterError);
        int i8 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 66 / 0;
        }
        return stockTradingOrderItemUIModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel IsEnabledMessage(br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderPushItem r24) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingOrderUIModelMapperKt.IsEnabledMessage(br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderPushItem):br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel");
    }

    private static StockTradingOrderItemDetailUIModel ColorUtilsCompanion(StockTradingOrderItemDetail stockTradingOrderItemDetail) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemDetail, "");
        StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel = new StockTradingOrderItemDetailUIModel(stockTradingOrderItemDetail.getKey(), stockTradingOrderItemDetail.isKeyBold(), stockTradingOrderItemDetail.getValue(), stockTradingOrderItemDetail.isValueBold());
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return stockTradingOrderItemDetailUIModel;
    }

    private static StockTradingOrderDialogUIModel IsEnabledMessage(StockTradingOrderDialog stockTradingOrderDialog) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDialog, "");
        StockTradingOrderDialogUIModel stockTradingOrderDialogUIModel = new StockTradingOrderDialogUIModel(stockTradingOrderDialog.getTitle(), stockTradingOrderDialog.getDescription(), stockTradingOrderDialog.getPositiveButton(), stockTradingOrderDialog.getNegativeButton());
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDialogUIModel;
    }

    public static final StockTradingExternalOrderBannerUIModel IsEnabledMessage(StockTradingExternalOrder stockTradingExternalOrder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingExternalOrder, "");
        StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModel = new StockTradingExternalOrderBannerUIModel(stockTradingExternalOrder.getId(), stockTradingExternalOrder.getUrl(), stockTradingExternalOrder.getJavascript());
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderBannerUIModel;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i;
        int i2;
        int i3;
        StockTradingOrderAction stockTradingOrderAction = (StockTradingOrderAction) objArr[0];
        int i4 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderAction, "");
        if (stockTradingOrderAction.getShowDetails()) {
            i = 0;
        } else {
            int i5 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 3;
            }
            i = 8;
        }
        int i7 = stockTradingOrderAction.getShowEdit() ? 0 : 8;
        if (stockTradingOrderAction.getShowCancel()) {
            i2 = 0;
        } else {
            int i8 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            i2 = 8;
        }
        int i10 = stockTradingOrderAction.getShowResend() ? 0 : 8;
        if (stockTradingOrderAction.getShowApprove()) {
            int i11 = IsEnabledMessage + 99;
            ColorUtilsCompanion = i11 % 128;
            i3 = (i11 % 2 != 0 ? 0 : 1) ^ 1;
        } else {
            i3 = 8;
        }
        return new StockTradingOrderActionUIModel(i2, i10, i3, stockTradingOrderAction.getShowReject() ? 0 : 8, i, i7);
    }

    public static final StockTradingOrderDetailUIModel ColorUtils(StockTradingOrderItemUIModel stockTradingOrderItemUIModel) {
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModelColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemUIModel, "");
        String orderId = stockTradingOrderItemUIModel.getOrderId();
        String statusDate = stockTradingOrderItemUIModel.getStatusDate();
        String statusDescription = stockTradingOrderItemUIModel.getStatusDescription();
        int statusColor = stockTradingOrderItemUIModel.getStatusColor();
        String assetSymbol = stockTradingOrderItemUIModel.getAssetSymbol();
        String assetDescription = stockTradingOrderItemUIModel.getAssetDescription();
        int sentQuantity = stockTradingOrderItemUIModel.getSentQuantity();
        String sentExecutedQuantity = stockTradingOrderItemUIModel.getSentExecutedQuantity();
        double sentPrice = stockTradingOrderItemUIModel.getSentPrice();
        String type = stockTradingOrderItemUIModel.getType();
        int sideId = stockTradingOrderItemUIModel.getSideId();
        String sideText = stockTradingOrderItemUIModel.getSideText();
        List<StockTradingOrderItemDetailUIModel> detail = stockTradingOrderItemUIModel.getDetail();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(detail, 10));
        Iterator it = detail.iterator();
        while (it.hasNext()) {
            StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel = (StockTradingOrderItemDetailUIModel) it.next();
            arrayList.add(new br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderItemDetailUIModel(stockTradingOrderItemDetailUIModel.getKey(), stockTradingOrderItemDetailUIModel.isKeyBold(), stockTradingOrderItemDetailUIModel.getValue(), stockTradingOrderItemDetailUIModel.isValueBold()));
            it = it;
            sideText = sideText;
            sideId = sideId;
            type = type;
        }
        String str = type;
        int i2 = sideId;
        String str2 = sideText;
        ArrayList arrayList2 = arrayList;
        StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel = new StockTradingOrderDetailActionUIModel(stockTradingOrderItemUIModel.getAction().getShowCancel(), stockTradingOrderItemUIModel.getAction().getShowResend(), stockTradingOrderItemUIModel.getAction().getShowEdit());
        StockTradingOrderItemDialogInfoUIModel dialogInfo = stockTradingOrderItemUIModel.getDialogInfo();
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModelIsEnabledMessage = null;
        if (dialogInfo != null) {
            int i3 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtilsCompanion(dialogInfo);
                throw null;
            }
            stockTradingOrderDetailDialogInfoUIModelColorUtilsCompanion = ColorUtilsCompanion(dialogInfo);
        } else {
            stockTradingOrderDetailDialogInfoUIModelColorUtilsCompanion = null;
        }
        StockTradingAdicionalFieldsUIModel adicionalInfo = stockTradingOrderItemUIModel.getAdicionalInfo();
        if (adicionalInfo != null) {
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            stockTradingOrderDetailAdicionalFieldsUIModelIsEnabledMessage = IsEnabledMessage(adicionalInfo);
        }
        return new StockTradingOrderDetailUIModel(orderId, statusDate, statusDescription, statusColor, assetSymbol, assetDescription, sentExecutedQuantity, sentQuantity, sentPrice, str, i2, str2, arrayList2, stockTradingOrderDetailActionUIModel, stockTradingOrderDetailDialogInfoUIModelColorUtilsCompanion, stockTradingOrderDetailAdicionalFieldsUIModelIsEnabledMessage);
    }

    private static StockTradingOrderDetailAdicionalFieldsUIModel IsEnabledMessage(StockTradingAdicionalFieldsUIModel stockTradingAdicionalFieldsUIModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingAdicionalFieldsUIModel, "");
            stockTradingAdicionalFieldsUIModel.getOrderId();
            stockTradingAdicionalFieldsUIModel.getOrigClOrderId();
            stockTradingAdicionalFieldsUIModel.getModule();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingAdicionalFieldsUIModel, "");
        String orderId = stockTradingAdicionalFieldsUIModel.getOrderId();
        String origClOrderId = stockTradingAdicionalFieldsUIModel.getOrigClOrderId();
        String module = stockTradingAdicionalFieldsUIModel.getModule();
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = new StockTradingOrderDetailAdicionalFieldsUIModel(orderId, origClOrderId, stockTradingAdicionalFieldsUIModel.getTimeInForce(), stockTradingAdicionalFieldsUIModel.getExpireDate(), module == null ? "" : module, stockTradingAdicionalFieldsUIModel.getUniqueId());
        int i3 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingOrderDetailAdicionalFieldsUIModel;
    }

    private static StockTradingAdicionalFieldsUIModel FlutterError(StockTradingOrderAdicionalFields stockTradingOrderAdicionalFields) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderAdicionalFields, "");
            stockTradingOrderAdicionalFields.getOrderId();
            stockTradingOrderAdicionalFields.getOrigClOrderId();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderAdicionalFields, "");
        String orderId = stockTradingOrderAdicionalFields.getOrderId();
        String origClOrderId = stockTradingOrderAdicionalFields.getOrigClOrderId();
        if (origClOrderId == null) {
            int i3 = IsEnabledMessage + 3;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 12 / 0;
            }
            str = "";
        } else {
            str = origClOrderId;
        }
        return new StockTradingAdicionalFieldsUIModel(orderId, str, stockTradingOrderAdicionalFields.getModule(), stockTradingOrderAdicionalFields.getTimeInForce(), stockTradingOrderAdicionalFields.getExpireDate(), stockTradingOrderAdicionalFields.getUniqueId(), stockTradingOrderAdicionalFields.isCustomerOrder());
    }

    private static StockTradingOrderDetailDialogInfoUIModel ColorUtilsCompanion(StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemDialogInfoUIModel, "");
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = new StockTradingOrderDetailDialogInfoUIModel(stockTradingOrderItemDialogInfoUIModel.getTitle(), stockTradingOrderItemDialogInfoUIModel.getDescription(), stockTradingOrderItemDialogInfoUIModel.getType());
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 88 / 0;
        }
        return stockTradingOrderDetailDialogInfoUIModel;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo = (StockTradingOrderItemDialogInfo) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderItemDialogInfo, "");
        StockTradingOrderItemDialogInfoUIModel stockTradingOrderItemDialogInfoUIModel = new StockTradingOrderItemDialogInfoUIModel(stockTradingOrderItemDialogInfo.getTitle(), stockTradingOrderItemDialogInfo.getDescription(), stockTradingOrderItemDialogInfo.getType());
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderItemDialogInfoUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingOrderItemDialogInfoUIModel IsEnabledMessage(StockTradingOrderItemDialogInfo stockTradingOrderItemDialogInfo) {
        return (StockTradingOrderItemDialogInfoUIModel) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), new Object[]{stockTradingOrderItemDialogInfo}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 360030798, ErrorTypeConstructor.ColorUtils(), -360030798);
    }

    private static StockTradingOrderActionUIModel IsEnabledMessageCompanion(StockTradingOrderAction stockTradingOrderAction) {
        return (StockTradingOrderActionUIModel) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), new Object[]{stockTradingOrderAction}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1799825254, ErrorTypeConstructor.ColorUtils(), 1799825255);
    }
}
