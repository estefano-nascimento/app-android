package br.com.xpinc.stock.trading.externalorder.di;

import br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderRepository;
import br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderRepositoryImpl;
import br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/di/StockTradingExternalOrderDataModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepositoryImpl;", "p0", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepository;", "FlutterError", "(Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepositoryImpl;)Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingExternalOrderDataModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract StockTradingExternalOrderRepository FlutterError(StockTradingExternalOrderRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/di/StockTradingExternalOrderDataModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockTradingExternalOrderService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingExternalOrderService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(StockTradingExternalOrderService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            StockTradingExternalOrderService stockTradingExternalOrderService = (StockTradingExternalOrderService) objIsEnabledMessage2;
            int i3 = ColorUtils + 61;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return stockTradingExternalOrderService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final StockTradingExternalOrderService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderService stockTradingExternalOrderServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = ColorUtils + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingExternalOrderServiceColorUtils;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 23;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
