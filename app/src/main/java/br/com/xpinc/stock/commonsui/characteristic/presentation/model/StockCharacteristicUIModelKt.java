package br.com.xpinc.stock.commonsui.characteristic.presentation.model;

import android.content.Context;
import br.com.xpinc.stock.commonsui.characteristic.R;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Landroid/content/Context;", "p0", "", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Landroid/content/Context;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockCharacteristicUIModelKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static final List<StockCharacteristicUIModel> IsEnabledMessageCompanion(Quote quote, Context context) {
        String str;
        String str2;
        String str3;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        Intrinsics.checkNotNullParameter(context, "");
        StockCharacteristicUIModel[] stockCharacteristicUIModelArr = new StockCharacteristicUIModel[15];
        String string = context.getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String netChangeString = quote.getNetChangeString();
        if (netChangeString == null) {
            netChangeString = "0.0%";
        }
        Double netChange = quote.getNetChange();
        stockCharacteristicUIModelArr[0] = new StockCharacteristicUIModel(string, netChangeString, Integer.valueOf((netChange != null ? netChange.doubleValue() : 0.0d) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? br.com.xpinc.stock.shared.R.color.ColorUtils : br.com.xpinc.stock.shared.R.color.ColorUtilsCompanion));
        String string2 = context.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        stockCharacteristicUIModelArr[1] = new StockCharacteristicUIModel(string2, quote.getValueString(), null, 4, null);
        String string3 = context.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        stockCharacteristicUIModelArr[2] = new StockCharacteristicUIModel(string3, quote.getHighValueString(), null, 4, null);
        String string4 = context.getString(R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String lowValueString = quote.getLowValueString();
        stockCharacteristicUIModelArr[3] = new StockCharacteristicUIModel(string4, lowValueString == null ? " - " : lowValueString, null, 4, null);
        String string5 = context.getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String vWapString = quote.getVWapString();
        stockCharacteristicUIModelArr[4] = new StockCharacteristicUIModel(string5, vWapString == null ? " - " : vWapString, null, 4, null);
        String string6 = context.getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        String openingString = quote.getOpeningString();
        stockCharacteristicUIModelArr[5] = new StockCharacteristicUIModel(string6, openingString == null ? " - " : openingString, null, 4, null);
        String string7 = context.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string7, "");
        String previousClosingString = quote.getPreviousClosingString();
        stockCharacteristicUIModelArr[6] = new StockCharacteristicUIModel(string7, previousClosingString == null ? " - " : previousClosingString, null, 4, null);
        String string8 = context.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string8, "");
        String bestBuyQuantityString = quote.getBestBuyQuantityString();
        stockCharacteristicUIModelArr[7] = new StockCharacteristicUIModel(string8, bestBuyQuantityString == null ? " - " : bestBuyQuantityString, null, 4, null);
        String string9 = context.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string9, "");
        String bestBuyValueString = quote.getBestBuyValueString();
        if (bestBuyValueString == null) {
            int i2 = IsEnabledMessage + 29;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 13;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = " - ";
        } else {
            str = bestBuyValueString;
        }
        stockCharacteristicUIModelArr[8] = new StockCharacteristicUIModel(string9, str, null, 4, null);
        String string10 = context.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string10, "");
        String bestSellValueString = quote.getBestSellValueString();
        stockCharacteristicUIModelArr[9] = new StockCharacteristicUIModel(string10, bestSellValueString == null ? " - " : bestSellValueString, null, 4, null);
        String string11 = context.getString(R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string11, "");
        String financialVolumeString = quote.getFinancialVolumeString();
        if (financialVolumeString == null) {
            int i7 = IsEnabledMessage + 93;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 81 / 0;
            }
            str2 = " - ";
        } else {
            str2 = financialVolumeString;
        }
        stockCharacteristicUIModelArr[10] = new StockCharacteristicUIModel(string11, str2, null, 4, null);
        String string12 = context.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string12, "");
        String numberOfTradesString = quote.getNumberOfTradesString();
        if (numberOfTradesString == null) {
            int i9 = FlutterError + 9;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str3 = " - ";
        } else {
            str3 = numberOfTradesString;
        }
        stockCharacteristicUIModelArr[11] = new StockCharacteristicUIModel(string12, str3, null, 4, null);
        String string13 = context.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string13, "");
        String theoreticalOpeningQtyString = quote.getTheoreticalOpeningQtyString();
        stockCharacteristicUIModelArr[12] = new StockCharacteristicUIModel(string13, theoreticalOpeningQtyString == null ? " - " : theoreticalOpeningQtyString, null, 4, null);
        String string14 = context.getString(R.string.WakelockPlusApiCodec);
        Intrinsics.checkNotNullExpressionValue(string14, "");
        String theoreticalOpeningPriceString = quote.getTheoreticalOpeningPriceString();
        stockCharacteristicUIModelArr[13] = new StockCharacteristicUIModel(string14, theoreticalOpeningPriceString == null ? " - " : theoreticalOpeningPriceString, null, 4, null);
        String string15 = context.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
        Intrinsics.checkNotNullExpressionValue(string15, "");
        String status = quote.getStatus();
        stockCharacteristicUIModelArr[14] = new StockCharacteristicUIModel(string15, status == null ? " - " : status, null, 4, null);
        return CollectionsKt.listOf((Object[]) stockCharacteristicUIModelArr);
    }
}
