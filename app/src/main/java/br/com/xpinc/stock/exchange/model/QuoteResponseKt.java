package br.com.xpinc.stock.exchange.model;

import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"mapToQuote", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lbr/com/xpinc/stock/exchange/model/QuoteResponse;", "sec", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "locale", "Ljava/util/Locale;", "fromSnapshot", "", "exchange_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class QuoteResponseKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:123:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.exchange.domain.model.Quote IsEnabledMessage(br.com.xpinc.stock.exchange.model.QuoteResponse r87, br.com.xpinc.stock.exchange.data.model.SecurityListResponse r88, java.util.Locale r89, boolean r90) {
        /*
            Method dump skipped, instruction units count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.model.QuoteResponseKt.IsEnabledMessage(br.com.xpinc.stock.exchange.model.QuoteResponse, br.com.xpinc.stock.exchange.data.model.SecurityListResponse, java.util.Locale, boolean):br.com.xpinc.stock.exchange.domain.model.Quote");
    }

    public static /* synthetic */ Quote IsEnabledMessageCompanion(QuoteResponse quoteResponse, SecurityListResponse securityListResponse, Locale locale) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(quoteResponse, securityListResponse, locale, false);
    }
}
