package br.com.xpinc.stock.trading.basetrade.data;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository;", "", "", "IsEnabledMessage", "()Z", "", "ColorUtils", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockBaseTradeRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    void ColorUtils();

    boolean IsEnabledMessage();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 97;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
