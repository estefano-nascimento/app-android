package rico.com.br.library.bull.socketsdk.extentions;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import rico.com.br.library.bull.socketsdk.data.model.Exchange;
import rico.com.br.library.bull.socketsdk.data.model.StockDetail;
import rico.com.br.library.bull.socketsdk.data.model.StockType;
import rico.com.br.library.bull.socketsdk.utils.StockStatus;
import rico.com.br.library.bull.socketsdk.utils.StockStatusKt;
import rico.com.br.library.model.StockEntityOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/model/StockEntityOuterClass$StockEntity;", "Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;", "IsEnabledMessageCompanion", "(Lrico/com/br/library/model/StockEntityOuterClass$StockEntity;)Lrico/com/br/library/bull/socketsdk/data/model/StockDetail;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockDetailEntityExtensionKt {
    public static final StockDetail IsEnabledMessageCompanion(StockEntityOuterClass.StockEntity stockEntity) {
        Intrinsics.checkNotNullParameter(stockEntity, "");
        String stock = stockEntity.getStock();
        Double dValueOf = stockEntity.getMinOrderQuantityCase() == StockEntityOuterClass.StockEntity.MinOrderQuantityCase.MINORDERQUANTITY_NOT_SET ? null : Double.valueOf(stockEntity.getMinOrderQuantityValue());
        String description = stockEntity.getDescription();
        String strReplace = description != null ? new Regex("\\s+").replace(description, " ") : null;
        Exchange value = Exchange.INSTANCE.getValue(stockEntity.getExchange());
        Double dValueOf2 = stockEntity.getContractMultiplierCase() == StockEntityOuterClass.StockEntity.ContractMultiplierCase.CONTRACTMULTIPLIER_NOT_SET ? null : Double.valueOf(stockEntity.getContractMultiplierValue());
        Double dValueOf3 = stockEntity.getPriceDivisorCase() == StockEntityOuterClass.StockEntity.PriceDivisorCase.PRICEDIVISOR_NOT_SET ? null : Double.valueOf(stockEntity.getPriceDivisorValue());
        Double dValueOf4 = stockEntity.getMultiplierCase() == StockEntityOuterClass.StockEntity.MultiplierCase.MULTIPLIER_NOT_SET ? null : Double.valueOf(stockEntity.getMultiplierValue());
        String securityType = stockEntity.getSecurityType();
        Intrinsics.checkNotNullExpressionValue(securityType, "");
        String asset = stockEntity.getAsset();
        Intrinsics.checkNotNullExpressionValue(asset, "");
        Double dValueOf5 = stockEntity.getMinPriceIncrementCase() == StockEntityOuterClass.StockEntity.MinPriceIncrementCase.MINPRICEINCREMENT_NOT_SET ? null : Double.valueOf(stockEntity.getMinPriceIncrementValue());
        String id = stockEntity.getID();
        Intrinsics.checkNotNullExpressionValue(id, "");
        String iDSource = stockEntity.getIDSource();
        Intrinsics.checkNotNullExpressionValue(iDSource, "");
        StockStatus stockStatusFlutterError = StockStatusKt.FlutterError(stockEntity.getStatus());
        String exchangeStatus = stockEntity.getExchangeStatus();
        Intrinsics.checkNotNullExpressionValue(exchangeStatus, "");
        String stockStatus = stockEntity.getStockStatus();
        Intrinsics.checkNotNullExpressionValue(stockStatus, "");
        String securityExchange = stockEntity.getSecurityExchange();
        Intrinsics.checkNotNullExpressionValue(securityExchange, "");
        int decimalPlaces = stockEntity.getDecimalPlaces();
        StockType.Companion companion = StockType.INSTANCE;
        String shortSecurityType = stockEntity.getShortSecurityType();
        Intrinsics.checkNotNullExpressionValue(shortSecurityType, "");
        StockType stockTypeFromString = companion.fromString(shortSecurityType);
        int shortSecuritySubType = stockEntity.getShortSecuritySubType();
        double currencyIndex = stockEntity.getCurrencyIndex();
        int exerciseStyle = stockEntity.getExerciseStyle();
        long lastUpdateUnix = stockEntity.getLastUpdateUnix();
        long maturityDate = stockEntity.getMaturityDate();
        Long lValueOf = Long.valueOf(stockEntity.getMaturityDateUnix());
        if (lValueOf.longValue() == 0) {
            lValueOf = null;
        }
        Date dateIsEnabledMessage = lValueOf != null ? DateExtentionKt.IsEnabledMessage(lValueOf.longValue()) : null;
        int putOrCall = stockEntity.getPutOrCall();
        return new StockDetail(stock, strReplace, dValueOf, value, dValueOf2, dValueOf3, dValueOf4, securityType, asset, dValueOf5, id, iDSource, stockStatusFlutterError, exchangeStatus, stockStatus, securityExchange, decimalPlaces, stockTypeFromString, shortSecuritySubType, Double.valueOf(stockEntity.getStrikePrice()), Long.valueOf(maturityDate), Integer.valueOf(stockEntity.getUpdateAction()), Double.valueOf(currencyIndex), Integer.valueOf(putOrCall), Integer.valueOf(exerciseStyle), stockEntity.getUnderlyingSymbol(), dateIsEnabledMessage, Long.valueOf(lastUpdateUnix));
    }
}
