package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;", "Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;", "ColorUtilsCompanion", "(Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;)Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockDetailKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final StockDetail ColorUtilsCompanion(rico.com.br.library.bull.socketsdk.data.model.StockDetail stockDetail) {
        Exchange exchangeColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockDetail, "");
        String stock = stockDetail.getStock();
        String description = stockDetail.getDescription();
        Double minOrderQuantity = stockDetail.getMinOrderQuantity();
        rico.com.br.library.bull.socketsdk.data.model.Exchange exchange = stockDetail.getExchange();
        Object obj = null;
        if (exchange != null) {
            int i4 = FlutterError + 31;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                QuoteKt.ColorUtilsCompanion(exchange);
                obj.hashCode();
                throw null;
            }
            exchangeColorUtilsCompanion = QuoteKt.ColorUtilsCompanion(exchange);
        } else {
            exchangeColorUtilsCompanion = null;
        }
        return new StockDetail(stock, description, minOrderQuantity, exchangeColorUtilsCompanion, stockDetail.getContractMultiplier(), stockDetail.getPriceDivisor(), stockDetail.getMultiplier(), stockDetail.getSecurityType(), stockDetail.getAsset(), stockDetail.getMinPriceIncrement(), stockDetail.getId(), stockDetail.getIdSource(), StockStatusKt.IsEnabledMessage(stockDetail.getStatus()), stockDetail.getExchangeStatus(), stockDetail.getStockStatus(), stockDetail.getSecurityExchange(), stockDetail.getDecimalPlaces(), StockTypeKt.IsEnabledMessage(stockDetail.getShortSecurityType()), stockDetail.getShortSecuritySubType(), stockDetail.getStrikePrice(), stockDetail.getMaturityDate(), stockDetail.getUpdateAction(), stockDetail.getCurrencyIndex(), stockDetail.getPutOrCall(), stockDetail.getExerciseStyle(), stockDetail.getUnderlyingSymbol(), stockDetail.getMaturityDateUnix(), stockDetail.getLastUpdateUnix());
    }
}
