package br.com.xpinc.stock.commonsui.header.presentation.model;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lbr/com/xpinc/stock/commonsui/header/presentation/model/StockHeaderQuoteUIModel;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/commonsui/header/presentation/model/StockHeaderQuoteUIModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockHeaderUIModelKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final StockHeaderQuoteUIModel FlutterError(Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        StockHeaderQuoteUIModel stockHeaderQuoteUIModel = new StockHeaderQuoteUIModel(quote.getNetChange(), quote.getNetChangeString(), quote.getName(), quote.getValueString(), quote.getLastTimeString());
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockHeaderQuoteUIModel;
    }
}
