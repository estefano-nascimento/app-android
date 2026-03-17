package br.com.xpinc.stock.analysis.watchlist.list.domain;

import br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistMapper;", "", "<init>", "()V", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;", "p1", "Ljava/util/Locale;", "p2", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;Ljava/util/Locale;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    public static final WatchlistMapper INSTANCE = new WatchlistMapper();
    private static int IsEnabledMessage;

    private WatchlistMapper() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO FlutterError(br.com.xpinc.stock.exchange.domain.model.Quote r21, br.com.xpinc.stock.analysis.watchlist.list.domain.model.GraphVO r22, java.util.Locale r23) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.FlutterError(br.com.xpinc.stock.exchange.domain.model.Quote, br.com.xpinc.stock.analysis.watchlist.list.domain.model.GraphVO, java.util.Locale):br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO");
    }

    private static String ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder("https://xpmobilestatic.xpi.com.br/tickers/");
        sb.append(p0);
        sb.append(".png");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public static WatchlistVO ColorUtils(Watchlist p0, List<ExchangeItemVO> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int id = p0.getId();
        WatchlistVO watchlistVO = new WatchlistVO(String.valueOf(id), p0.getTitle(), p0.getName(), p0.getValue(), p0.getSymbols(), false, p1, p0.getAutoCreate());
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlistVO;
    }

    public static Watchlist ColorUtils(WatchlistVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Watchlist watchlist = new Watchlist(Integer.parseInt(p0.getId()), p0.getTitle(), p0.getName(), p0.getValue(), p0.getSymbols(), p0.getAutoCreate());
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlist;
    }

    static {
        int i = ColorUtils + 107;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
