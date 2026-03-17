package br.com.xpinc.stock.management.position.graph.domain.mapper;

import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\u0005\u0010\u0007\u001a\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\u0002\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;)Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "IsEnabledMessage", "ColorUtils", "", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockPositionGraphMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final StockPositionGraph FlutterError(StockPosition stockPosition) {
        double dDoubleValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPosition, "");
        String stock = stockPosition.getStock();
        Double dayTradeVariation = stockPosition.getDayTradeVariation();
        String strFlutterError = StockPositionTypeColumnEnum.DAY_TRADE_VARIATION.FlutterError(stockPosition.getDayTradeVariation());
        Double dayTradeProfitLoss = stockPosition.getDayTradeProfitLoss();
        String strFlutterError2 = StockPositionTypeColumnEnum.DAY_TRADE_PROFIT_LOSS.FlutterError(stockPosition.getDayTradeProfitLoss());
        Double dayTradeVariation2 = stockPosition.getDayTradeVariation();
        if (dayTradeVariation2 == null && (dayTradeVariation2 = stockPosition.getDayTradeProfitLoss()) == null) {
            int i4 = IsEnabledMessage + 115;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            dDoubleValue = 0.0d;
        } else {
            dDoubleValue = dayTradeVariation2.doubleValue();
            int i6 = ColorUtils + 55;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        StockPositionGraph stockPositionGraph = new StockPositionGraph(stock, dayTradeVariation, strFlutterError, dayTradeProfitLoss, strFlutterError2, dDoubleValue >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, stockPosition.getAveragePriceStatus(), stockPosition.getTotalQuantity(), 64, null);
        int i8 = ColorUtils + 75;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 43 / 0;
        }
        return stockPositionGraph;
    }

    public static final StockPositionGraph IsEnabledMessage(StockPosition stockPosition) {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPosition, "");
        String stock = stockPosition.getStock();
        Double openingPositionVariation = stockPosition.getOpeningPositionVariation();
        String strFlutterError = StockPositionTypeColumnEnum.OPENING_POSITION_VARIATION.FlutterError(stockPosition.getOpeningPositionVariation());
        Double openingProfitLoss = stockPosition.getOpeningProfitLoss();
        String strFlutterError2 = StockPositionTypeColumnEnum.OPENING_PROFIT_LOSS.FlutterError(stockPosition.getOpeningProfitLoss());
        Double openingPositionVariation2 = stockPosition.getOpeningPositionVariation();
        if (((openingPositionVariation2 == null && (openingPositionVariation2 = stockPosition.getOpeningProfitLoss()) == null) ? 0.0d : openingPositionVariation2.doubleValue()) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i4 = ColorUtils + 13;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            z = false;
        }
        return new StockPositionGraph(stock, openingPositionVariation, strFlutterError, openingProfitLoss, strFlutterError2, z, 0, stockPosition.getAveragePriceStatus(), stockPosition.getTotalQuantity(), 64, null);
    }

    public static final StockPositionGraph ColorUtils(StockPosition stockPosition) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPosition, "");
        String stock = stockPosition.getStock();
        Double totalPositionVariation = stockPosition.getTotalPositionVariation();
        String strFlutterError = StockPositionTypeColumnEnum.TOTAL_POSITION_VARIATION.FlutterError(stockPosition.getTotalPositionVariation());
        Double totalProfitLoss = stockPosition.getTotalProfitLoss();
        String strFlutterError2 = StockPositionTypeColumnEnum.TOTAL_PROFIT_LOSS.FlutterError(stockPosition.getTotalProfitLoss());
        Double totalPositionVariation2 = stockPosition.getTotalPositionVariation();
        boolean z = false;
        if (((totalPositionVariation2 == null && (totalPositionVariation2 = stockPosition.getTotalProfitLoss()) == null) ? 0.0d : totalPositionVariation2.doubleValue()) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i4 = ColorUtils + 103;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                z = true;
            }
        }
        return new StockPositionGraph(stock, totalPositionVariation, strFlutterError, totalProfitLoss, strFlutterError2, z, 0, stockPosition.getAveragePriceStatus(), stockPosition.getTotalQuantity(), 64, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph> ColorUtils(java.util.List<br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph> r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt$filterValidGraphsDayTrade$$inlined$sortedByDescending$1 r1 = new br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt$filterValidGraphsDayTrade$$inlined$sortedByDescending$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            java.util.List r6 = kotlin.collections.CollectionsKt.sortedWith(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r6 = r6.iterator()
            int r2 = br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.ColorUtils
            int r2 = r2 + 57
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.IsEnabledMessage = r3
            int r2 = r2 % r0
        L2b:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L7b
            int r2 = br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.ColorUtils
            int r2 = r2 + 111
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L4e
            java.lang.Object r2 = r6.next()
            r3 = r2
            br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph r3 = (br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph) r3
            java.lang.Double r4 = r3.getPercentage()
            r5 = 81
            int r5 = r5 / 0
            if (r4 == 0) goto L2b
            goto L5b
        L4e:
            java.lang.Object r2 = r6.next()
            r3 = r2
            br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph r3 = (br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph) r3
            java.lang.Double r4 = r3.getPercentage()
            if (r4 == 0) goto L2b
        L5b:
            int r4 = br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.ColorUtils
            int r4 = r4 + 1
            int r5 = r4 % 128
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L71
            java.lang.Double r3 = r3.getValue()
            r4 = 22
            int r4 = r4 / 0
            if (r3 == 0) goto L2b
            goto L77
        L71:
            java.lang.Double r3 = r3.getValue()
            if (r3 == 0) goto L2b
        L77:
            r1.add(r2)
            goto L2b
        L7b:
            java.util.List r1 = (java.util.List) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.ColorUtils(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph> FlutterError(java.util.List<br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph> r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt$filterValidGraphsSwingTrade$$inlined$sortedByDescending$1 r1 = new br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt$filterValidGraphsSwingTrade$$inlined$sortedByDescending$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            java.util.List r6 = kotlin.collections.CollectionsKt.sortedWith(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r6 = r6.iterator()
        L22:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L86
            int r2 = br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.IsEnabledMessage
            int r2 = r2 + 61
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.ColorUtils = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r6.next()
            r3 = r2
            br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph r3 = (br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph) r3
            java.lang.Double r4 = r3.getTotalQuantity()
            if (r4 == 0) goto L22
            int r4 = br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.IsEnabledMessage
            int r4 = r4 + 105
            int r5 = r4 % 128
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.ColorUtils = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L58
            java.lang.Double r3 = r3.getTotalQuantity()
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L22
            goto L64
        L58:
            java.lang.Double r3 = r3.getTotalQuantity()
            r4 = 0
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L22
        L64:
            int r3 = br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.ColorUtils
            int r3 = r3 + 27
            int r4 = r3 % 128
            br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L77
            r1.add(r2)
            r2 = 26
            int r2 = r2 / 0
            goto L22
        L77:
            r1.add(r2)
            goto L22
        L7b:
            java.lang.Object r6 = r6.next()
            br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph r6 = (br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph) r6
            r6.getTotalQuantity()
            r6 = 0
            throw r6
        L86:
            java.util.List r1 = (java.util.List) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.graph.domain.mapper.StockPositionGraphMapperKt.FlutterError(java.util.List):java.util.List");
    }
}
