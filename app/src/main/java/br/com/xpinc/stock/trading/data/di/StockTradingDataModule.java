package br.com.xpinc.stock.trading.data.di;

import br.com.xpinc.stock.trading.data.StockTradingRepository;
import br.com.xpinc.stock.trading.data.StockTradingRepositoryImpl;
import br.com.xpinc.stock.trading.data.StockTradingService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/data/di/StockTradingDataModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/data/StockTradingRepositoryImpl;", "p0", "Lbr/com/xpinc/stock/trading/data/StockTradingRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/data/StockTradingRepositoryImpl;)Lbr/com/xpinc/stock/trading/data/StockTradingRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingDataModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract StockTradingRepository IsEnabledMessage(StockTradingRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/data/di/StockTradingDataModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/trading/data/StockTradingService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/data/StockTradingService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockTradingService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            StockTradingService stockTradingService = (StockTradingService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return stockTradingService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final StockTradingService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingService stockTradingServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = ColorUtils + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingServiceFlutterError;
    }

    static {
        int i = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
