package br.com.xpinc.stock.trading.custody.presentation.mapper;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt;
import br.com.xpinc.stock.trading.custody.R;
import br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody;
import br.com.xpinc.stock.trading.custody.presentation.model.StockTradingCustodyUiModel;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;", "Ljava/util/Locale;", "p0", "Landroid/content/res/Resources;", "p1", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;Ljava/util/Locale;Landroid/content/res/Resources;)Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "ColorUtilsCompanion", "(Landroid/content/res/Resources;)Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingCustodyUiModelMapperKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static final StockTradingCustodyUiModel ColorUtils(StockTradingCustody stockTradingCustody, Locale locale, Resources resources) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustody, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(resources, "");
        String string = resources.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String strIsEnabledMessage = StringExtensionKt.IsEnabledMessage(stockTradingCustody.getPositionValue(), locale);
        String string2 = resources.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String strIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(stockTradingCustody.getAveragePriceValue());
        String string3 = resources.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String strIsEnabledMessageCompanion2 = KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(stockTradingCustody.getGainLossValue()));
        String string4 = resources.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        StockTradingCustodyUiModel stockTradingCustodyUiModel = new StockTradingCustodyUiModel(string, strIsEnabledMessage, string2, strIsEnabledMessageCompanion, string3, strIsEnabledMessageCompanion2, string4, KotlinExtensionsKt.IsEnabledMessageCompanion(stockTradingCustody.getTotalValue()));
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
        }
        return stockTradingCustodyUiModel;
    }

    public static final StockTradingCustodyUiModel ColorUtilsCompanion(Resources resources) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        String string = resources.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = resources.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = resources.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = resources.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = resources.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = resources.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        String string7 = resources.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string7, "");
        String string8 = resources.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string8, "");
        StockTradingCustodyUiModel stockTradingCustodyUiModel = new StockTradingCustodyUiModel(string, string2, string3, string4, string5, string6, string7, string8);
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingCustodyUiModel;
    }
}
